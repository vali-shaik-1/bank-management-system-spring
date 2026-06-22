package com.htc.bms.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.stereotype.Service;

import org.springframework.transaction.annotation.Transactional;

import com.htc.bms.dto.request.TransactionRequestDTO;
import com.htc.bms.dto.response.TransactionResponseDTO;

import com.htc.bms.entity.Account;
import com.htc.bms.entity.Transaction;

import com.htc.bms.entity.TransactionStatus;
import com.htc.bms.entity.TransactionType;

import com.htc.bms.exception.AccountNotFoundException;
import com.htc.bms.exception.InsufficientBalanceException;
import com.htc.bms.exception.TransactionNotFoundException;

import com.htc.bms.mapper.TransactionMapper;

import com.htc.bms.repository.AccountRepo;
import com.htc.bms.repository.TransactionRepo;
import com.htc.bms.service.EmailService;
import com.htc.bms.service.TransactionService;
import com.htc.bms.util.AuthorizationUtil;
import com.htc.bms.util.EmailTemplateUtil;

@Service
public class TransactionServiceImpl implements TransactionService {

	@Autowired
	private TransactionRepo transactionRepo;

	@Autowired
	private AccountRepo accountRepo;

	@Autowired
	private TransactionMapper mapper;

	@Autowired
	private EmailService emailService;

	private static final Logger logger = LoggerFactory.getLogger(TransactionServiceImpl.class);

	// Create Transaction
	@Override
	@Transactional
	public TransactionResponseDTO createTransaction(TransactionRequestDTO requestDTO) {

		// DTO -> Entity
		Transaction transaction = mapper.toEntity(requestDTO);

		// Default status
		transaction.setTransactionStatus(TransactionStatus.PENDING);

		// Handle based on type
		switch (requestDTO.getTransactionType()) {

		// switch expression / enhanced switch
		case DEPOSIT -> handleDeposit(transaction, requestDTO);

		case WITHDRAWAL -> handleWithdrawal(transaction, requestDTO);

		case TRANSFER -> handleTransfer(transaction, requestDTO);

		}

		logger.info("Transaction initiated. Type={} Amount={}", requestDTO.getTransactionType(),
				requestDTO.getAmount());

		// Save transaction
		Transaction savedTransaction = transactionRepo.save(transaction);

		logger.info("Transaction completed. TransactionId={}", savedTransaction.getTransactionId());

		// Send Email
		String email = null;
//		if (savedTransaction.getFromAccount() != null) // for deposits email is null
//			email = savedTransaction.getFromAccount().getUser().getEmail();
//		 else 
//			email = savedTransaction.getToAccount().getUser().getEmail();

		email = "trng_testuser25@htcindia.in"; // to mail
		String subject = "Transaction Successful";
		String body = EmailTemplateUtil.transactionSuccessTemplate(savedTransaction);
		//emailService.sendEmail(email, subject, body);

		logger.info("Transaction completed. TransactionId={}", savedTransaction.getTransactionId());
		// Entity -> DTO
		return mapper.toResponseDTO(savedTransaction);
	}

	private void handleTransfer(Transaction transaction, TransactionRequestDTO requestDTO) {
		logger.info("Transfer request from accountId={} to accountId={} amount={}", requestDTO.getFromAccountId(),requestDTO.getToAccountId(), requestDTO.getAmount());

		Account fromAccount = accountRepo.findById(requestDTO.getFromAccountId())
				.orElseThrow(() -> new AccountNotFoundException("Source account not found"));

		Account toAccount = accountRepo.findById(requestDTO.getToAccountId())
				.orElseThrow(() -> new AccountNotFoundException("Destination account not found"));

		// sender iniates transfer

		validateAccountOwnership(fromAccount);
		// From and To Accounts Validation
		if (fromAccount.getAccountId().equals(toAccount.getAccountId()))
			throw new IllegalArgumentException("Cannot transfer to same account");

		// Validate balance
		if (fromAccount.getBalance() < requestDTO.getAmount()) {
			logger.warn("Transfer failed due to insufficient balance. AccountId={}", fromAccount.getAccountId());
			throw new InsufficientBalanceException("Insufficient balance");
		}

		// Deduct sender balance
		fromAccount.setBalance(fromAccount.getBalance() - requestDTO.getAmount());

		// Add receiver balance
		toAccount.setBalance(toAccount.getBalance() + requestDTO.getAmount());

		accountRepo.save(fromAccount);
		accountRepo.save(toAccount);

		transaction.setFromAccount(fromAccount);
		transaction.setToAccount(toAccount);

		// sender rem balance
		transaction.setBalanceAfterTransaction(fromAccount.getBalance());
		transaction.setTransactionStatus(TransactionStatus.SUCCESS);

	}

	private void handleWithdrawal(Transaction transaction, TransactionRequestDTO requestDTO) {
		Account fromAccount = accountRepo.findById(requestDTO.getFromAccountId())
				.orElseThrow(() -> new AccountNotFoundException("Source account not found"));

		// account validation
		validateAccountOwnership(fromAccount);

		// Validate balance
		if (fromAccount.getBalance() < requestDTO.getAmount())
			throw new InsufficientBalanceException("Insufficient balance");

		// Deduct balance
		fromAccount.setBalance(fromAccount.getBalance() - requestDTO.getAmount());

		accountRepo.save(fromAccount);

		transaction.setFromAccount(fromAccount);
		transaction.setBalanceAfterTransaction(fromAccount.getBalance());
		transaction.setTransactionStatus(TransactionStatus.SUCCESS);
	}

	private void handleDeposit(Transaction transaction, TransactionRequestDTO requestDTO) {
		Account toAccount = accountRepo.findById(requestDTO.getToAccountId())
				.orElseThrow(() -> new AccountNotFoundException("Destination account not found"));

		// Add balance
		toAccount.setBalance(toAccount.getBalance() + requestDTO.getAmount());

		// Save updated account
		accountRepo.save(toAccount);

		// Set transaction account
		transaction.setToAccount(toAccount);

		// Store remaining balance

		transaction.setBalanceAfterTransaction(toAccount.getBalance());

		// Success
		transaction.setTransactionStatus(TransactionStatus.SUCCESS);
	}

	// Get Transaction By ID
	@Override
	public TransactionResponseDTO getTransactionById(Long transactionId) {

		Transaction transaction = transactionRepo.findById(transactionId)
				.orElseThrow(() -> new TransactionNotFoundException("Transaction not found with id: " + transactionId));

		// Ownership validation
		if (transaction.getFromAccount() != null)
			validateAccountOwnership(transaction.getFromAccount());
		else if (transaction.getToAccount() != null)
			validateAccountOwnership(transaction.getToAccount());

		return mapper.toResponseDTO(transaction);
	}

	// Get All Transactions
	@Override
	@PreAuthorize("hasAnyRole('EMPLOYEE','MANAGER','ADMIN')")
	public List<TransactionResponseDTO> getAllTransactions() {

		return transactionRepo.findAll().stream().map(mapper::toResponseDTO).toList();
	}

	// Get By Status
	@Override
	public List<TransactionResponseDTO> getTransactionsByStatus(TransactionStatus status) {

		return transactionRepo.findByTransactionStatus(status).stream().map(mapper::toResponseDTO).toList();
	}

	// Get By Type
	@Override
	public List<TransactionResponseDTO> getTransactionsByType(TransactionType type) {
		return transactionRepo.findByTransactionType(type).stream().map(mapper::toResponseDTO).toList();
	}

	// Outgoing Transactions
	@Override
	public List<TransactionResponseDTO> getOutgoingTransactions(Long accountId) {

		Account account = accountRepo.findById(accountId)
				.orElseThrow(() -> new AccountNotFoundException("Account not found"));

		// Ownership validation
		validateAccountOwnership(account);

		return transactionRepo.findByFromAccount_AccountId(accountId).stream().map(mapper::toResponseDTO).toList();
	}

	// Incoming Transactions
	@Override
	public List<TransactionResponseDTO> getIncomingTransactions(Long accountId) {

		Account account = accountRepo.findById(accountId)
				.orElseThrow(() -> new AccountNotFoundException("Account not found"));

		// Ownership validation
		validateAccountOwnership(account);

		return transactionRepo.findByToAccount_AccountId(accountId).stream().map(mapper::toResponseDTO).toList();
	}

	private void validateAccountOwnership(Account account) {
		AuthorizationUtil.validateResourceOwnership(account.getUser().getEmail(),
				"You cannot access another user's account transactions");
	}
}