package com.htc.bms.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.htc.bms.dto.request.RoleRequestDTO;
import com.htc.bms.dto.response.RoleResponseDTO;
import com.htc.bms.service.RoleService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/roles")
public class RoleController {

	private final RoleService roleService;

	public RoleController(RoleService roleService) {

		this.roleService = roleService;
	}

	// Create Role
	@PostMapping
	public ResponseEntity<RoleResponseDTO> createRole(@Valid @RequestBody RoleRequestDTO requestDTO) {

		RoleResponseDTO responseDTO = roleService.createRole(requestDTO);

		return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
	}

	// Get All Roles
	@GetMapping
	public ResponseEntity<List<RoleResponseDTO>> getAllRoles() {

		return ResponseEntity.ok(roleService.getAllRoles());
	}

	// Get Role By ID
	@GetMapping("/{roleId}")
	public ResponseEntity<RoleResponseDTO> getRoleById(@PathVariable Long roleId) {

		return ResponseEntity.ok(roleService.getRoleById(roleId));
	}

	// Get Role By Name
	@GetMapping("/search")
	public ResponseEntity<RoleResponseDTO> getRoleByName(@RequestParam String roleName) {

		return ResponseEntity.ok(roleService.getRoleByName(roleName));
	}

	// Update Role
	@PutMapping("/{roleId}")
	public ResponseEntity<RoleResponseDTO> updateRole(@PathVariable Long roleId,

			@Valid @RequestBody RoleRequestDTO requestDTO) {

		return ResponseEntity.ok(roleService.updateRole(roleId, requestDTO));
	}

	// Delete Role
	@DeleteMapping("/{roleId}")
	public ResponseEntity<Void> deleteRole(@PathVariable Long roleId) {

		roleService.deleteRole(roleId);

		return ResponseEntity.noContent().build();
	}
}