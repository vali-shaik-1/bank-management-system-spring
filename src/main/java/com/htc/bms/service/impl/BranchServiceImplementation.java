package com.htc.bms.service.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.htc.bms.dto.request.BranchRequestDTO;
import com.htc.bms.dto.response.BranchResponseDTO;
import com.htc.bms.entity.Branch;
import com.htc.bms.exception.BranchNotFoundException;
import com.htc.bms.exception.DuplicateIfscException;
import com.htc.bms.mapper.BranchMapper;
import com.htc.bms.repository.BranchRepo;
import com.htc.bms.service.BranchService;

@Service
public class BranchServiceImplementation implements BranchService {

	@Autowired
	private BranchRepo branchRepository;

	@Autowired
	private BranchMapper branchMapper;

	// Create Branch
	@Override
	public BranchResponseDTO saveBranch(BranchRequestDTO requestDTO) {

		// Duplicate IFSC validation
		if (branchRepository.findByIfscCode(requestDTO.getIfscCode()).isPresent()) {

			throw new DuplicateIfscException("IFSC code already exists");
		}

		// DTO -> Entity
		Branch branch = branchMapper.toEntity(requestDTO);

		Branch savedBranch = branchRepository.save(branch);

		// Entity -> DTO
		return branchMapper.toResponseDTO(savedBranch);
	}

	// Get Branch By ID
	@Override
	public BranchResponseDTO getBranchById(Long branchId) {
		Branch branch = branchRepository.findById(branchId)
				.orElseThrow(() -> new BranchNotFoundException("Branch not found with id: " + branchId));

		return branchMapper.toResponseDTO(branch);
	}

	// Get All Branches
	@Override
	public List<BranchResponseDTO> getAllBranches() {

		return branchRepository.findAll().stream().map(branchMapper::toResponseDTO).toList();
	}

	// Update Branch
	@Override
	public BranchResponseDTO updateBranch(Long branchId, BranchRequestDTO requestDTO) {

		Branch branch = branchRepository.findById(branchId)
				.orElseThrow(() -> new BranchNotFoundException("Branch not found with id: " + branchId));

		// Duplicate IFSC validation
		branchRepository.findByIfscCode(requestDTO.getIfscCode())
		.ifPresent(existingBranch -> {
			if (!existingBranch.getBranchId().equals(branchId))
				throw new DuplicateIfscException("IFSC code already exists");
		});

		// Update entity
		branchMapper.updateEntity(branch, requestDTO);

		Branch updatedBranch = branchRepository.save(branch);

		return branchMapper.toResponseDTO(updatedBranch);
	}

	// Delete Branch
	@Override
	public void deleteBranch(Long branchId) {

		Branch branch = branchRepository.findById(branchId)
				.orElseThrow(() -> new BranchNotFoundException("Branch not found with id: " + branchId));

		branchRepository.delete(branch);
	}
}