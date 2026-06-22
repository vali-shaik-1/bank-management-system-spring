package com.htc.bms.service.impl;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.access.prepost.PostAuthorize;
import org.springframework.security.access.prepost.PostFilter;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.htc.bms.dto.request.LoanRequestDTO;
import com.htc.bms.dto.response.LoanResponseDTO;
import com.htc.bms.entity.Loan;
import com.htc.bms.entity.LoanStatus;
import com.htc.bms.entity.User;
import com.htc.bms.exception.LoanNotFoundException;
import com.htc.bms.exception.UserNotFoundException;
import com.htc.bms.mapper.LoanMapper;
import com.htc.bms.repository.LoanRepository;
import com.htc.bms.repository.UserRepo;
import com.htc.bms.service.LoanService;
import com.htc.bms.util.AuthorizationUtil;
import com.htc.bms.util.SecurityUtil;

@Service
public class LoanServiceImpl implements LoanService {

	private final LoanRepository loanRepository;

	private final UserRepo userRepository;

	private final LoanMapper mapper;

	private static final Logger logger = LoggerFactory.getLogger(LoanServiceImpl.class);

	public LoanServiceImpl(LoanRepository loanRepository, UserRepo userRepository, LoanMapper mapper) {

		this.loanRepository = loanRepository;
		this.userRepository = userRepository;
		this.mapper = mapper;
	}

	// Apply Loan
	@Override
	public LoanResponseDTO applyLoan(LoanRequestDTO requestDTO) {

		// Validate user (JWT validates the owner)
		String email = SecurityUtil.getCurrentLoggedInUsername();

		User user = userRepository.findByEmail(email).orElseThrow(() -> new UserNotFoundException("User not found"));

		// DTO -> Entity
		Loan loan = new Loan();

		loan.setLoanAmount(requestDTO.getLoanAmount());

		loan.setInterestRate(requestDTO.getInterestRate());

		loan.setTenureMonths(requestDTO.getTenureMonths());

		loan.setLoanType(requestDTO.getLoanType());

		loan.setStatus(LoanStatus.PENDING);

		loan.setAppliedDate(LocalDate.now());

		loan.setUser(user);

		logger.info("Loan application submitted. UserId={}", user.getUserId());
		// Save
		Loan savedLoan = loanRepository.save(loan);

		logger.info("Loan created successfully. LoanId={}", savedLoan.getLoanId());
		// Entity -> DTO
		return mapper.toResponseDTO(savedLoan);
	}

	// Get Loan By ID
	@Override
	@PostAuthorize("hasRole('ADMIN') || " + "hasRole('MANAGER') || " + "returnObject.userEmail == authentication.name")
	public LoanResponseDTO getLoanById(Long loanId) {

		Loan loan = loanRepository.findById(loanId)
				.orElseThrow(() -> new LoanNotFoundException("Loan not found with id: " + loanId));
		return mapper.toResponseDTO(loan);
	}

	// Get All Loans
	@Override
	@PostFilter("hasRole('ADMIN') || " + "hasRole('MANAGER') || " + "filterObject.userEmail == authentication.name")
	@Transactional(readOnly = true)
	public List<LoanResponseDTO> getAllLoans() {

		return loanRepository.findAll().stream().map(mapper::toResponseDTO).collect(Collectors.toList());
	}

	// Get Loans By User ID
	@Override
	public List<LoanResponseDTO> getLoansByUserId(Long userId) {

		User user = userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));

		// Ownership validation
		AuthorizationUtil.validateResourceOwnership(user.getEmail(), "You cannot access another user's loans");

		return loanRepository.findByUserUserId(userId).stream().map(mapper::toResponseDTO).collect(Collectors.toList());
	}

	// Update Loan Status
	@Override
	@Transactional
	@PreAuthorize("hasAnyRole('MANAGER','ADMIN')")
	public LoanResponseDTO updateLoanStatus(Long loanId, String status) {

		logger.info("Loan status update requested. LoanId={} Status={}", loanId, status);

		Loan loan = loanRepository.findById(loanId)
				.orElseThrow(() -> new LoanNotFoundException("Loan not found with id: " + loanId));

		loan.setStatus(LoanStatus.valueOf(status.toUpperCase()));

		if (status.equalsIgnoreCase("APPROVED"))
			loan.setApprovedDate(LocalDate.now());

		Loan updatedLoan = loanRepository.save(loan);
		
		logger.info("Loan status updated successfully. LoanId={}", loanId);
		return mapper.toResponseDTO(updatedLoan);
	}

	// Delete Loan
	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public void deleteLoan(Long loanId) {

		Loan loan = loanRepository.findById(loanId)
				.orElseThrow(() -> new LoanNotFoundException("Loan not found with id: " + loanId));

		// Ownership validation
		AuthorizationUtil.validateResourceOwnership(loan.getUser().getEmail(), "You cannot delete another user's loan");

		loanRepository.delete(loan);
	}
	
	@Override
	public List<LoanResponseDTO> getMyLoans() {

	    String email = SecurityUtil.getCurrentLoggedInUsername();

	    User user = userRepository.findByEmail(email)
	            .orElseThrow(() ->
	                    new UserNotFoundException("Logged in user not found"));

	    return loanRepository.findByUserUserId(user.getUserId())
	            .stream()
	            .map(mapper::toResponseDTO)
	            .toList();
	}
}