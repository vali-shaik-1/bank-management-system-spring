package com.htc.bms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.htc.bms.dto.request.LoanRequestDTO;
import com.htc.bms.dto.response.LoanResponseDTO;
import com.htc.bms.entity.Loan;
import com.htc.bms.service.LoanService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/loans")
public class LoanController {

	@Autowired
	private LoanService loanService;
	
	
	@GetMapping("/me")
	public ResponseEntity<List<LoanResponseDTO>> getMyLoans() {

	    return ResponseEntity.ok(loanService.getMyLoans());
	}

	// Apply for Loan
	@PostMapping
	public ResponseEntity<LoanResponseDTO> applyLoan(@Valid @RequestBody LoanRequestDTO loanRequestDTO) {

		LoanResponseDTO savedLoan = loanService.applyLoan(loanRequestDTO);

		return new ResponseEntity<>(savedLoan, HttpStatus.CREATED);
	}

	// Get Loan By ID
	@GetMapping("/{loanId}")
	public ResponseEntity<LoanResponseDTO> getLoanById(@PathVariable Long loanId) {

		LoanResponseDTO loan = loanService.getLoanById(loanId);

		return ResponseEntity.ok(loan);
	}

	//All Loans
	@GetMapping
	public ResponseEntity<List<LoanResponseDTO>> getAllLoans() {

		List<LoanResponseDTO> loans = loanService.getAllLoans();

		return ResponseEntity.ok(loans);
	}

	// Get Loans By User ID
	@GetMapping("/user/{userId}")
	public ResponseEntity<List<LoanResponseDTO>> getLoansByUserId(@PathVariable Long userId) {
		List<LoanResponseDTO> loans = loanService.getLoansByUserId(userId);
		return ResponseEntity.ok(loans);
	}

	// Update Loan Status
	@PutMapping("/{loanId}/status")
	public ResponseEntity<LoanResponseDTO> updateLoanStatus(@PathVariable Long loanId, @RequestParam String status) {
		LoanResponseDTO updatedLoan = loanService.updateLoanStatus(loanId, status);
		return ResponseEntity.ok(updatedLoan);
	}

	// Delete Loan
	@DeleteMapping("/{loanId}")
	public ResponseEntity<String> deleteLoan(@PathVariable Long loanId) {
		loanService.deleteLoan(loanId);
		return ResponseEntity.ok("Loan deleted successfully");
	}
}