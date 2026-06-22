package com.htc.bms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.validation.annotation.Validated;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.htc.bms.dto.request.BeneficiaryRequestDTO;
import com.htc.bms.dto.response.BeneficiaryResponseDTO;

import com.htc.bms.service.BeneficiaryService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/beneficiaries")
@Validated
public class BeneficiaryController {

	@Autowired
	private  BeneficiaryService beneficiaryService;
	
	
	@GetMapping("/me")
	public ResponseEntity<List<BeneficiaryResponseDTO>> getMyBeneficiaries() {

	    return ResponseEntity.ok(
	            beneficiaryService.getMyBeneficiaries());
	}

	// Add Beneficiary
	@PostMapping
	public ResponseEntity<BeneficiaryResponseDTO> addBeneficiary(@Valid @RequestBody BeneficiaryRequestDTO requestDTO) {
		BeneficiaryResponseDTO responseDTO = beneficiaryService.addBeneficiary(requestDTO);
		return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
	}

	// Get Beneficiaries By User
	@GetMapping("/user/{userId}")
	public ResponseEntity<List<BeneficiaryResponseDTO>> getBeneficiariesByUserId(@PathVariable Long userId) {
		return ResponseEntity.ok(beneficiaryService.getBeneficiariesByUserId(userId));
	}

	// Remove Beneficiary
	@DeleteMapping("/{beneficiaryId}")
	public ResponseEntity<String> removeBeneficiary(@PathVariable Long beneficiaryId) {
		beneficiaryService.removeBeneficiary(beneficiaryId);
		return ResponseEntity.ok("Beneficiary removed successfully");
	}
	
	// get all Beneficiaries
	@GetMapping
	public ResponseEntity<List<BeneficiaryResponseDTO>> getAllBeneficiaries() {

	    return ResponseEntity.ok(
	            beneficiaryService.getAllBeneficiaries());
	}
	
}