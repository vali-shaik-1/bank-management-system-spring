package com.htc.bms.service;

import java.util.List;
import java.util.Optional;

import com.htc.bms.dto.request.BranchRequestDTO;
import com.htc.bms.dto.response.BranchResponseDTO;
import com.htc.bms.entity.Branch;

public interface BranchService {
	
	BranchResponseDTO saveBranch(BranchRequestDTO requestDTO);

	BranchResponseDTO updateBranch(Long branchId, BranchRequestDTO requestDTO);

	void deleteBranch(Long branchId);

	BranchResponseDTO getBranchById(Long branchId);

	List<BranchResponseDTO> getAllBranches();

//	Branch saveBranch(Branch branch);
//
//	Branch updateBranch(Long branchId, Branch branch);
//
//	void deleteBranch(Long branchId);
//
//	Optional<Branch> getBranchById(Long branchId);
//
//	Optional<Branch> getBranchByName(String branchName);
//
//	Optional<Branch> getBranchByIfsc(String ifscCode);
//
//	List<Branch> getAllBranches();
}