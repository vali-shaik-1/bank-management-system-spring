package com.htc.bms.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.htc.bms.dto.request.BeneficiaryRequestDTO;
import com.htc.bms.dto.response.BeneficiaryResponseDTO;

import com.htc.bms.entity.Account;
import com.htc.bms.entity.Beneficiary;
import com.htc.bms.entity.User;

import com.htc.bms.exception.AccountNotFoundException;
import com.htc.bms.exception.BeneficiaryNotFoundException;
import com.htc.bms.exception.DuplicateBeneficiaryException;
import com.htc.bms.exception.UserNotFoundException;

import com.htc.bms.mapper.BeneficiaryMapper;

import com.htc.bms.repository.AccountRepo;
import com.htc.bms.repository.BeneficiaryRepository;
import com.htc.bms.repository.UserRepo;

import com.htc.bms.service.BeneficiaryService;

import com.htc.bms.util.AuthorizationUtil;
import com.htc.bms.util.SecurityUtil;

@Service
public class BeneficiaryServiceImpl implements BeneficiaryService {

	@Autowired
	private BeneficiaryRepository beneficiaryRepository;

	@Autowired
	private UserRepo userRepository;

	@Autowired
	private AccountRepo accountRepository;

	@Autowired
	private BeneficiaryMapper mapper;

	// Add Beneficiary
	@Override
	public BeneficiaryResponseDTO addBeneficiary(BeneficiaryRequestDTO requestDTO) {

		// Validate owner user
		User ownerUser = userRepository.findById(requestDTO.getOwnerUserId())
				.orElseThrow(() -> new UserNotFoundException("User not found with id: " + requestDTO.getOwnerUserId()));

		// Ownership validation
		AuthorizationUtil.validateResourceOwnership(ownerUser.getEmail(),
				"You cannot add beneficiary for another user");

		// Validate beneficiary account
		Account beneficiaryAccount = accountRepository.findById(requestDTO.getBeneficiaryAccountId())
				.orElseThrow(() -> new AccountNotFoundException("Beneficiary account not found"));

		// Prevent self-beneficiary
		if (beneficiaryAccount.getUser().getUserId().equals(ownerUser.getUserId())) 
			throw new IllegalArgumentException("Cannot add your own account as beneficiary");
	

		if (beneficiaryRepository.existsBeneficiary(ownerUser.getUserId(), beneficiaryAccount.getAccountId())) 
			throw new DuplicateBeneficiaryException("Beneficiary already exists");
		// DTO -> Entity
		Beneficiary beneficiary = mapper.toEntity(requestDTO);

		// Set relationships
		beneficiary.setOwnerUser(ownerUser);

		beneficiary.setBeneficiaryAccount(beneficiaryAccount);

		// Save
		Beneficiary savedBeneficiary = beneficiaryRepository.save(beneficiary);

		// Entity -> DTO
		return mapper.toResponseDTO(savedBeneficiary);
	}

	// Get Beneficiaries By User
	@Override
	public List<BeneficiaryResponseDTO> getBeneficiariesByUserId(Long userId) {

		User ownerUser = userRepository.findById(userId).orElseThrow(() -> new UserNotFoundException("User not found"));

		// Ownership validation
		AuthorizationUtil.validateResourceOwnership(ownerUser.getEmail(),"You cannot access another user's beneficiaries");

		return beneficiaryRepository.findByOwnerUser_UserId(userId).stream().map(mapper::toResponseDTO).toList();
	}

	// Remove Beneficiary
	@Override
	public void removeBeneficiary(Long beneficiaryId) {

		Beneficiary beneficiary = beneficiaryRepository.findById(beneficiaryId)
				.orElseThrow(() -> new BeneficiaryNotFoundException("Beneficiary not found with id: " + beneficiaryId));

		// Ownership validation
		AuthorizationUtil.validateResourceOwnership(beneficiary.getOwnerUser().getEmail(),"You cannot delete another user's beneficiary");

		beneficiaryRepository.delete(beneficiary);
	}
	
	@Override
	public List<BeneficiaryResponseDTO> getMyBeneficiaries() {

	    String email = SecurityUtil.getCurrentLoggedInUsername();

	    User user = userRepository.findByEmail(email)
	            .orElseThrow(() ->
	                    new UserNotFoundException("Logged in user not found"));

	    return beneficiaryRepository
	            .findByOwnerUser_UserId(user.getUserId())
	            .stream()
	            .map(mapper::toResponseDTO)
	            .toList();
	}

	@Override
	public List<BeneficiaryResponseDTO> getAllBeneficiaries() {
		// TODO Auto-generated method stub
		List<Beneficiary>allBenificiaries = beneficiaryRepository.findAll();
		return allBenificiaries.stream()
				.map(mapper::toResponseDTO)
				.toList();
	}
}