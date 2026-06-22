package com.htc.bms.service;

import java.time.LocalDate;
import java.util.List;

import com.htc.bms.dto.response.StatementJdbcResponseDTO;

public interface StatementJdbcService {

	List<StatementJdbcResponseDTO> getStatementByAccountNumber(String accountNo, LocalDate fromDate, LocalDate toDate);
}