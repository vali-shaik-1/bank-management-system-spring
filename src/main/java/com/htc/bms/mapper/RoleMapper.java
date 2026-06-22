package com.htc.bms.mapper;

import org.springframework.stereotype.Component;

import com.htc.bms.dto.request.RoleRequestDTO;
import com.htc.bms.dto.response.RoleResponseDTO;
import com.htc.bms.entity.Role;

@Component
public class RoleMapper {

	// DTO → Entity
	public Role toEntity(RoleRequestDTO requestDTO) {

		Role role = new Role();

		role.setRoleName(requestDTO.getRoleName());

		role.setDescription(requestDTO.getDescription());

		return role;
	}

	// Update Existing Entity
	public void updateEntity(Role role, RoleRequestDTO requestDTO) {

		role.setRoleName(requestDTO.getRoleName());
		role.setDescription(requestDTO.getDescription());
	}

	// Entity → ResponseDTO
	public RoleResponseDTO toResponseDTO(Role role) {

		RoleResponseDTO responseDTO = new RoleResponseDTO();

		responseDTO.setRoleId(role.getRoleId());

		responseDTO.setRoleName(role.getRoleName());

		responseDTO.setDescription(role.getDescription());

		return responseDTO;
	}
}