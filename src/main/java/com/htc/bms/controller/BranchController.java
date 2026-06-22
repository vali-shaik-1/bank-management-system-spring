package com.htc.bms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.htc.bms.dto.request.BranchRequestDTO;
import com.htc.bms.dto.response.BranchResponseDTO;
import com.htc.bms.service.BranchService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/branches")
public class BranchController {

	@Autowired
	private BranchService branchService;

	// Create Branch
	@PostMapping
	public ResponseEntity<BranchResponseDTO> createBranch(@Valid @RequestBody BranchRequestDTO requestDTO) {
		BranchResponseDTO responseDTO = branchService.saveBranch(requestDTO);
		return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
	}

	// Get Branch By ID
	@GetMapping("/{branchId}")
	public ResponseEntity<BranchResponseDTO> getBranchById(@PathVariable Long branchId) {
		return ResponseEntity.ok(branchService.getBranchById(branchId));
	}

	// Get All Branches
	@GetMapping
	public ResponseEntity<List<BranchResponseDTO>> getAllBranches() {
		return ResponseEntity.ok(branchService.getAllBranches());
	}

	// Update Branch
	@PutMapping("/{branchId}")
	public ResponseEntity<BranchResponseDTO> updateBranch(@PathVariable Long branchId,@Valid @RequestBody BranchRequestDTO requestDTO) {
		return ResponseEntity.ok(branchService.updateBranch(branchId, requestDTO));
	}

	// Delete Branch
	@DeleteMapping("/{branchId}")
	public ResponseEntity<String> deleteBranch(@PathVariable Long branchId) {
		branchService.deleteBranch(branchId);
		return ResponseEntity.ok("Branch deleted successfully");
	}
}