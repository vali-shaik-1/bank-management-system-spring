package com.htc.bms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.validation.annotation.Validated;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import org.springframework.web.bind.annotation.RestController;

import com.htc.bms.dto.request.TransactionRequestDTO;
import com.htc.bms.dto.response.TransactionResponseDTO;

import com.htc.bms.entity.TransactionStatus;
import com.htc.bms.entity.TransactionType;

import com.htc.bms.service.TransactionService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/transactions")
@Validated
public class TransactionController {

	@Autowired
	private TransactionService transactionService;

	// Create Transaction
	@PostMapping
	public ResponseEntity<TransactionResponseDTO> createTransaction(@Valid @RequestBody TransactionRequestDTO requestDTO) {
		TransactionResponseDTO responseDTO = transactionService.createTransaction(requestDTO);
		return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
	}

	// Get Transaction By ID
	@GetMapping("/{transactionId}")
	public ResponseEntity<TransactionResponseDTO> getTransactionById(@PathVariable Long transactionId) {
		return ResponseEntity.ok(transactionService.getTransactionById(transactionId));
	}

	// Get All Transactions
	@GetMapping
	public ResponseEntity<List<TransactionResponseDTO>> getAllTransactions() {
		return ResponseEntity.ok(transactionService.getAllTransactions());
	}
	
	// user - trans
	@GetMapping("/user/{accountId}")
	public ResponseEntity<List<TransactionResponseDTO>> getAllTransactionsByUser(@PathVariable Long accountId) {
		return ResponseEntity.ok(transactionService.getOutgoingTransactions(accountId));
	}

	// Get By Status
	@GetMapping("/status")
	public ResponseEntity<List<TransactionResponseDTO>> getTransactionsByStatus(@RequestParam TransactionStatus status) {
		return ResponseEntity.ok(transactionService.getTransactionsByStatus(status));
	}

	// Get By Type
	@GetMapping("/type")
	public ResponseEntity<List<TransactionResponseDTO>> getTransactionsByType(@RequestParam TransactionType type) {
		return ResponseEntity.ok(transactionService.getTransactionsByType(type));
	}

	// Outgoing Transactions
	@GetMapping("/account/{accountId}/outgoing")
	public ResponseEntity<List<TransactionResponseDTO>> getOutgoingTransactions(@PathVariable Long accountId) {
		return ResponseEntity.ok(transactionService.getOutgoingTransactions(accountId));
	}

	// Incoming Transactions
	@GetMapping("/account/{accountId}/incoming")
	public ResponseEntity<List<TransactionResponseDTO>> getIncomingTransactions(@PathVariable Long accountId) {
		return ResponseEntity.ok(transactionService.getIncomingTransactions(accountId));
	}
}