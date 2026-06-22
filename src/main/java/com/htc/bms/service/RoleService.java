package com.htc.bms.service;

import java.util.List;

import com.htc.bms.dto.request.RoleRequestDTO;
import com.htc.bms.dto.response.RoleResponseDTO;

public interface RoleService {

	RoleResponseDTO createRole(RoleRequestDTO requestDTO);

	RoleResponseDTO updateRole(Long roleId, RoleRequestDTO requestDTO);

	void deleteRole(Long roleId);

	RoleResponseDTO getRoleById(Long roleId);

	List<RoleResponseDTO> getAllRoles();

	RoleResponseDTO getRoleByName(String roleName);
}