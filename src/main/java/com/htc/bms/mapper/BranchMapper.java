package com.htc.bms.mapper;

import org.springframework.stereotype.Component;

import com.htc.bms.dto.request.BranchRequestDTO;
import com.htc.bms.dto.response.BranchResponseDTO;
import com.htc.bms.entity.Branch;

@Component
public class BranchMapper {

	// DTO -> Entity
	public Branch toEntity(BranchRequestDTO requestDTO) {

		Branch branch = new Branch();

		branch.setBranchName(requestDTO.getBranchName());
		branch.setIfscCode(requestDTO.getIfscCode());
		branch.setLocation(requestDTO.getLocation());

		return branch;
	}

	// Entity -> ResponseDTO
	public BranchResponseDTO toResponseDTO(Branch branch) {

		BranchResponseDTO responseDTO = new BranchResponseDTO();

		responseDTO.setBranchId(branch.getBranchId());
		responseDTO.setBranchName(branch.getBranchName());
		responseDTO.setIfscCode(branch.getIfscCode());
		responseDTO.setLocation(branch.getLocation());

		return responseDTO;
	}

	// Update Existing Entity
	public void updateEntity(Branch branch, BranchRequestDTO requestDTO) {

		branch.setBranchName(requestDTO.getBranchName());
		branch.setIfscCode(requestDTO.getIfscCode());
		branch.setLocation(requestDTO.getLocation());
	}
}