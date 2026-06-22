package com.htc.bms.service.impl;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.htc.bms.dto.response.StatementResponseDTO;
import com.htc.bms.entity.Account;
import com.htc.bms.entity.Transaction;

import com.htc.bms.exception.AccountNotFoundException;

import com.htc.bms.mapper.StatementMapper;

import com.htc.bms.repository.AccountRepo;
import com.htc.bms.repository.TransactionRepo;

import com.htc.bms.service.EmailService;
import com.htc.bms.service.StatementService;

import com.htc.bms.util.AuthorizationUtil;
import com.htc.bms.util.EmailTemplateUtil;
import com.htc.bms.util.StatementExcelGenerator;
import com.htc.bms.util.StatementPdfGenerator;

@Service
public class StatementServiceImpl implements StatementService {

	@Autowired
	private TransactionRepo transactionRepo;

	@Autowired
	private AccountRepo accountRepo;

	@Autowired
	private StatementMapper mapper;

	@Autowired
	private EmailService emailService;

	// Full Statement
	@Override
	public List<StatementResponseDTO> getAccountStatement(Long accountId) {

		Account account = accountRepo.findById(accountId)
				.orElseThrow(() -> new AccountNotFoundException("Account not found"));

		// Ownership validation
		validateAccountOwnership(account);

		List<Transaction> transactions = transactionRepo.findByFromAccount_AccountIdOrToAccount_AccountId(accountId,
				accountId);

		return transactions.stream().map(mapper::toResponseDTO).toList();
	}

	// Mini Statement
	@Override
	public List<StatementResponseDTO> getMiniStatement(Long accountId) {

		return getAccountStatement(accountId).stream().limit(5).toList();
	}

	// Statement By Date Range
	@Override
	public List<StatementResponseDTO> getStatementByDateRange(Long accountId, LocalDate fromDate, LocalDate toDate) {

		Account account = accountRepo.findById(accountId)
				.orElseThrow(() -> new AccountNotFoundException("Account not found"));

		// Ownership validation
		validateAccountOwnership(account);

		return getStatementsByAccountNumber(account.getAccountNo(), fromDate, toDate);
	}

	// Download PDF Statement
	@Override
	public byte[] downloadPdfStatement(Long accountId, LocalDate fromDate, LocalDate toDate) {

		List<StatementResponseDTO> statements = getStatementByDateRange(accountId, fromDate, toDate);

		Account account = accountRepo.findById(accountId)
				.orElseThrow(() -> new AccountNotFoundException("Account not found"));

		String accountHolder = account.getUser().getFirstName() + " " + account.getUser().getLastName();

		
		return StatementPdfGenerator.generatePdf(accountId, accountHolder, account.getAccountNo(),
				fromDate.atStartOfDay(), toDate.atTime(23, 59, 59), statements);
	}

	// Download Excel Statement
	@Override
	public byte[] downloadExcelStatement(Long accountId, LocalDate fromDate, LocalDate toDate) {

		List<StatementResponseDTO> statements = getStatementByDateRange(accountId, fromDate, toDate);

		Account account = accountRepo.findById(accountId)
				.orElseThrow(() -> new AccountNotFoundException("Account not found"));

		String accountHolder = account.getUser().getFirstName() + " " + account.getUser().getLastName();

		return StatementExcelGenerator.generateExcel(accountId, accountHolder, account.getAccountNo(),
				fromDate.atStartOfDay(), toDate.atTime(23, 59, 59), statements);
	}

	// Download PDF By Account Number
	@Override
	public byte[] downloadPdfStatementByAccountNo(String accountNo, LocalDate fromDate, LocalDate toDate) {

		Account account = accountRepo.findByAccountNo(accountNo)
				.orElseThrow(() -> new AccountNotFoundException("Account not found"));

		// Ownership validation
		validateAccountOwnership(account);

		String accountHolder = account.getUser().getFirstName() + " " + account.getUser().getLastName();

		List<StatementResponseDTO> statements = getStatementsByAccountNumber(accountNo, fromDate, toDate);

		return StatementPdfGenerator.generatePdf(account.getAccountId(), accountHolder, accountNo,
				fromDate.atStartOfDay(), toDate.atTime(23, 59, 59), statements);
	}

	// Download Excel By Account Number
	@Override
	public byte[] downloadExcelStatementByAccountNo(String accountNo, LocalDate fromDate, LocalDate toDate) {

		Account account = accountRepo.findByAccountNo(accountNo)
				.orElseThrow(() -> new AccountNotFoundException("Account not found"));

		// Ownership validation
		validateAccountOwnership(account);

		String accountHolder = account.getUser().getFirstName() + " " + account.getUser().getLastName();

		List<StatementResponseDTO> statements = getStatementsByAccountNumber(accountNo, fromDate, toDate);

		return StatementExcelGenerator.generateExcel(account.getAccountId(), accountHolder, accountNo,
				fromDate.atStartOfDay(), toDate.atTime(23, 59, 59), statements);
	}

//	// Email PDF Statement
//	@Override
//	public void emailPdfStatement(String email, Long accountId, LocalDate fromDate, LocalDate toDate) {
//
//		byte[] pdf = downloadPdfStatementByAccountNo(accountRepo.findById(accountId)
//				.orElseThrow(() -> new AccountNotFoundException("Account not found")).getAccountNo(), fromDate, toDate);
//
//		emailService.sendEmailWithAttachment(email, "HTC Bank Statement", "Please find attached PDF statement", pdf,
//				"statement.pdf");
//	}
//
//	// Email Excel Statement
//	@Override
//	public void emailExcelStatement(String email, Long accountId, LocalDate fromDate, LocalDate toDate) {
//		byte[] excel = downloadExcelStatementByAccountNo(accountRepo.findById(accountId)
//				.orElseThrow(() -> new AccountNotFoundException("Account not found")).getAccountNo(), fromDate, toDate);
//
//		emailService.sendEmailWithAttachment(email, "HTC Bank Excel Statement", "Please find attached Excel statement",
//				excel, "statement.xlsx");
//	}
	
	
	
	// Email PDF Statement
	@Override
	public void emailPdfStatement(Long accountId, LocalDate fromDate, LocalDate toDate) {
		Account account = accountRepo.findById(accountId)
							.orElseThrow(() -> new AccountNotFoundException("Account not found"));

		// Ownership validation
		validateAccountOwnership(account);

		// Fetch account owner's email
//		String email = account.getUser().getEmail();
		String email = "trng_testuser25@htcindia.in";  // AS OF NOW HARD-CODED

		// Generate PDF
		byte[] pdf = downloadPdfStatementByAccountNo(account.getAccountNo(), fromDate, toDate);

		// Send email
//		emailService.sendEmailWithAttachment(email, "HTC Bank Statement", "Please find attached PDF statement", pdf,"statement.pdf");
		
		String body = EmailTemplateUtil.statementTemplate(account.getUser().getFirstName(), account.getAccountNo(),
				fromDate, toDate);

		emailService.sendEmailWithAttachment(email, "HTC Bank Statement", body, pdf, "statement.pdf");
	}
	
	
	// Email Excel Statement
	@Override
	public void emailExcelStatement(Long accountId, LocalDate fromDate, LocalDate toDate) {
		Account account = accountRepo.findById(accountId)
							.orElseThrow(() -> new AccountNotFoundException("Account not found"));

		// Ownership validation
		validateAccountOwnership(account);

		// Fetch email automatically
//		String email = account.getUser().getEmail();
		
		String email = "trng_testuser25@htcindia.in";  // AS OF NOW HARD-CODED

		// Generate Excel
		byte[] excel = downloadExcelStatementByAccountNo(account.getAccountNo(), fromDate, toDate);

		// Send email
		//emailService.sendEmailWithAttachment(email, "HTC Bank Excel Statement", "Please find attached Excel statement",excel, "statement.xlsx");
		
		String body = EmailTemplateUtil.statementTemplate(account.getUser().getFirstName(), account.getAccountNo(),
				fromDate, toDate);

		emailService.sendEmailWithAttachment(email, "HTC Bank Excel Statement", body, excel, "statement.xlsx");
	}

	// Common reusable statement fetch method
	private List<StatementResponseDTO> getStatementsByAccountNumber(String accountNo, LocalDate fromDate,
			LocalDate toDate) {
		List<Transaction> transactions = transactionRepo.findStatementByAccountNumber(accountNo, fromDate, toDate);
		return transactions.stream().map(mapper::toResponseDTO).toList();
	}

	// Ownership validation
	private void validateAccountOwnership(Account account) {
		AuthorizationUtil.validateResourceOwnership(account.getUser().getEmail(),
				"You cannot access another user's statement");
	}
}