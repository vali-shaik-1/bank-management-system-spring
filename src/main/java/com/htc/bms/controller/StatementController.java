package com.htc.bms.controller;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.htc.bms.dto.response.StatementJdbcResponseDTO;
import com.htc.bms.dto.response.StatementResponseDTO;
import com.htc.bms.service.StatementJdbcService;
import com.htc.bms.service.StatementService;

@RestController
@RequestMapping("/api/v1/statements")
public class StatementController {

	@Autowired
	private StatementService statementService;
	
	@Autowired
	private StatementJdbcService statementJdbcService;

	// Full Statement
	@GetMapping("/{accountId}")
	public ResponseEntity<List<StatementResponseDTO>> getStatement(@PathVariable Long accountId) {

		return ResponseEntity.ok(statementService.getAccountStatement(accountId));
	}

	// Mini Statement
	@GetMapping("/{accountId}/mini")
	public ResponseEntity<List<StatementResponseDTO>> getMiniStatement(@PathVariable Long accountId) {

		return ResponseEntity.ok(statementService.getMiniStatement(accountId));
	}

	// Statement By Date Range
	@GetMapping("/{accountId}/range")
	public ResponseEntity<List<StatementResponseDTO>> getStatementByDateRange(@PathVariable Long accountId,
			@RequestParam LocalDate fromDate, @RequestParam LocalDate toDate) {

		return ResponseEntity.ok(statementService.getStatementByDateRange(accountId, fromDate, toDate));
	}

	// Download PDF Statement
	@GetMapping("/pdf/{accountId}")
	public ResponseEntity<byte[]> downloadPdfStatement(@PathVariable Long accountId, @RequestParam LocalDate fromDate,
			@RequestParam LocalDate toDate) {

		byte[] pdf = statementService.downloadPdfStatement(accountId, fromDate, toDate);

		return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=statement.pdf")
				.contentType(MediaType.APPLICATION_PDF).body(pdf);
	}

	// Download Excel Statement
	@GetMapping("/excel/{accountId}")
	public ResponseEntity<byte[]> downloadExcelStatement(@PathVariable Long accountId, @RequestParam LocalDate fromDate,
			@RequestParam LocalDate toDate) {

		byte[] excel = statementService.downloadExcelStatement(accountId, fromDate, toDate);

		return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=statement.xlsx")
				.contentType(MediaType.APPLICATION_OCTET_STREAM).body(excel);
	}

	// Download PDF By Account Number
	@GetMapping("/account-number/{accountNo}/pdf")
	public ResponseEntity<byte[]> downloadPdfStatementByAccountNo(@PathVariable String accountNo,
			@RequestParam LocalDate fromDate, @RequestParam LocalDate toDate) {

		byte[] pdf = statementService.downloadPdfStatementByAccountNo(accountNo, fromDate, toDate);

		return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=statement.pdf")
				.contentType(MediaType.APPLICATION_PDF).body(pdf);
	}

	// Download Excel By Account Number
	@GetMapping("/account-number/{accountNo}/excel")
	public ResponseEntity<byte[]> downloadExcelStatementByAccountNo(@PathVariable String accountNo,
			@RequestParam LocalDate fromDate, @RequestParam LocalDate toDate) {

		byte[] excel = statementService.downloadExcelStatementByAccountNo(accountNo, fromDate, toDate);

		return ResponseEntity.ok().header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=statement.xlsx")
				.contentType(MediaType.APPLICATION_OCTET_STREAM).body(excel);
	}

	// Email PDF Statement
	@GetMapping("/email/pdf/{accountId}")
	public ResponseEntity<String> emailPdfStatement(@PathVariable Long accountId,
			@RequestParam LocalDate fromDate, @RequestParam LocalDate toDate) {

		statementService.emailPdfStatement(accountId, fromDate, toDate);

		return ResponseEntity.ok("PDF statement sent successfully");
	}

	
	
	// Email Excel Statement
	@GetMapping("/email/excel/{accountId}")
	public ResponseEntity<String> emailExcelStatement(@PathVariable Long accountId,
			@RequestParam LocalDate fromDate, @RequestParam LocalDate toDate) {

		statementService.emailExcelStatement(accountId, fromDate, toDate);

		return ResponseEntity.ok("Excel statement sent successfully");
	}
	
	
	
	@GetMapping("/jdbc/account-number/{accountNo}")
	public ResponseEntity<List<StatementJdbcResponseDTO>> getJdbcStatement(@PathVariable String accountNo,

			@RequestParam LocalDate fromDate,

			@RequestParam LocalDate toDate) {

		return ResponseEntity.ok(statementJdbcService.getStatementByAccountNumber(accountNo, fromDate, toDate));
	}
}