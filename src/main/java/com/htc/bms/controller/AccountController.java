package com.htc.bms.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.validation.annotation.Validated;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.htc.bms.dto.request.AccountRequestDTO;
import com.htc.bms.dto.response.AccountResponseDTO;
import com.htc.bms.dto.response.BalanceResponseDTO;
import com.htc.bms.service.AccountService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/accounts")
@Validated
public class AccountController {

	private final AccountService accountService;

	public AccountController(AccountService accountService) {

		this.accountService = accountService;
	}
	
	
	@GetMapping("/me")
	public ResponseEntity<List<AccountResponseDTO>> getMyAccounts() {

	    return ResponseEntity.ok(accountService.getMyAccounts());
	}

	// Create Account
	@PostMapping("/create")
	public ResponseEntity<AccountResponseDTO> createAccount(@Valid @RequestBody AccountRequestDTO requestDTO) {
		AccountResponseDTO responseDTO = accountService.createAccount(requestDTO);
		return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
	}

	// Get Account By ID
	@GetMapping("/{accountId}")
	public ResponseEntity<AccountResponseDTO> getAccountById(@PathVariable Long accountId) {
		return ResponseEntity.ok(accountService.getAccountById(accountId));
	}
	
	
	// Get All Accounts
	@GetMapping
	public ResponseEntity<List<AccountResponseDTO>> getAllAccounts() {
		return ResponseEntity.ok(accountService.getAllAccounts());
	}

	// Update Account
	@PutMapping("/{accountId}")
	public ResponseEntity<AccountResponseDTO> updateAccount(@PathVariable Long accountId,@Valid @RequestBody AccountRequestDTO requestDTO) {
		return ResponseEntity.ok(accountService.updateAccount(accountId, requestDTO));
	}

	// Close Account
	@DeleteMapping("/{accountId}")
	public ResponseEntity<String> deleteAccount(@PathVariable Long accountId) {accountService.deleteAccount(accountId);
		return ResponseEntity.ok("Account closed successfully");
	}

	// Get Accounts By User ID
	@GetMapping("/user/{userId}")
	public ResponseEntity<List<AccountResponseDTO>> getAccountsByUserId(@PathVariable Long userId) {
		return ResponseEntity.ok(accountService.getAccountsByUserId(userId));
	}

	// Get Accounts By Branch ID
	@GetMapping("/branch/{branchId}")
	public ResponseEntity<List<AccountResponseDTO>> getAccountsByBranchId(@PathVariable Long branchId) {
		return ResponseEntity.ok(accountService.getAccountsByBranchId(branchId));
	}
	
	// get balance by id
	@GetMapping("/{accountId}/balance")
	public ResponseEntity<BalanceResponseDTO> getBalanceById(@PathVariable Long accountId) {
		return ResponseEntity.ok(accountService.getAvailableBalance(accountId));
	}
	// get balance by Acc No
	@GetMapping("/balance/{accountNo}")
	public ResponseEntity<BalanceResponseDTO> getBalanceByAccNo(@PathVariable String accountNo) {
		return ResponseEntity.ok(accountService.getAvailableBalance(accountNo));
	}
	
	// Get Account By Account No
		@GetMapping("/info/{accountNo}")
		public ResponseEntity<BalanceResponseDTO> getAccountByAccountNo(@PathVariable String accountNo) {
			return ResponseEntity.ok(accountService.getAccountByAccountNo(accountNo));
		}

}