package com.htc.bms.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import com.htc.bms.dto.request.RoleRequestDTO;
import com.htc.bms.dto.response.RoleResponseDTO;
import com.htc.bms.entity.Role;
import com.htc.bms.exception.RoleAlreadyExistsException;
import com.htc.bms.exception.RoleNotFoundException;
import com.htc.bms.mapper.RoleMapper;
import com.htc.bms.repository.RoleRepository;
import com.htc.bms.service.RoleService;

@Service
public class RoleServiceImpl implements RoleService {

	private final RoleRepository roleRepository;

	private final RoleMapper mapper;

	public RoleServiceImpl(RoleRepository roleRepository, RoleMapper mapper) {

		this.roleRepository = roleRepository;
		this.mapper = mapper;
	}

	// Create Role
	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public RoleResponseDTO createRole(RoleRequestDTO requestDTO) {

		if (roleRepository.findByRoleName(requestDTO.getRoleName()).isPresent()) 
			throw new RoleAlreadyExistsException("Role already exists");

		Role role = mapper.toEntity(requestDTO);

		Role savedRole = roleRepository.save(role);

		return mapper.toResponseDTO(savedRole);
	}

	// Update Role
	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public RoleResponseDTO updateRole(Long roleId, RoleRequestDTO requestDTO) {

		Role role = roleRepository.findById(roleId)
				.orElseThrow(() -> new RoleNotFoundException("Role not found with id: " + roleId));

		mapper.updateEntity(role, requestDTO);

		Role updatedRole = roleRepository.save(role);

		return mapper.toResponseDTO(updatedRole);
	}

	// Delete Role
	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public void deleteRole(Long roleId) {

		Role role = roleRepository.findById(roleId)
				.orElseThrow(() -> new RoleNotFoundException("Role not found with id: " + roleId));

		roleRepository.delete(role);
	}

	// Get Role By ID
	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public RoleResponseDTO getRoleById(Long roleId) {

		Role role = roleRepository.findById(roleId)
				.orElseThrow(() -> new RoleNotFoundException("Role not found with id: " + roleId));

		return mapper.toResponseDTO(role);
	}

	// Get All Roles
	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public List<RoleResponseDTO> getAllRoles() {

		return roleRepository.findAll().stream().map(mapper::toResponseDTO).collect(Collectors.toList());
	}

	// Get Role By Name
	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public RoleResponseDTO getRoleByName(String roleName) {

		Role role = roleRepository.findByRoleName(roleName)
				.orElseThrow(() -> new RoleNotFoundException("Role not found"));

		return mapper.toResponseDTO(role);
	}
}