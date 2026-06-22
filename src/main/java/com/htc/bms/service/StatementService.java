package com.htc.bms.service;

import java.time.LocalDate;
import java.util.List;

import com.htc.bms.dto.response.StatementResponseDTO;

public interface StatementService {

	List<StatementResponseDTO> getAccountStatement(Long accountId);

	List<StatementResponseDTO> getMiniStatement(Long accountId);

	List<StatementResponseDTO> getStatementByDateRange(Long accountId, LocalDate fromDate, LocalDate toDate);

	byte[] downloadPdfStatement(Long accountId, LocalDate fromDate, LocalDate toDate);

	byte[] downloadPdfStatementByAccountNo(String accountNo, LocalDate fromDate, LocalDate toDate);

	byte[] downloadExcelStatement(Long accountId, LocalDate fromDate, LocalDate toDate);

	byte[] downloadExcelStatementByAccountNo(String accountNo, LocalDate fromDate, LocalDate toDate);

	// Email
//	void emailPdfStatement(String email, Long accountId, LocalDate fromDate, LocalDate toDate);
//	void emailExcelStatement(String email, Long accountId, LocalDate fromDate, LocalDate toDate);
	
	void emailPdfStatement(Long accountId, LocalDate fromDate, LocalDate toDate);
	void emailExcelStatement(Long accountId, LocalDate fromDate, LocalDate toDate);
}