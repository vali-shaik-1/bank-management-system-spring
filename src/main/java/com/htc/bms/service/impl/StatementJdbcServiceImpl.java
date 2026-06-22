package com.htc.bms.service.impl;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import com.htc.bms.dto.response.StatementJdbcResponseDTO;
import com.htc.bms.mapper.StatementJdbcRowMapper;
import com.htc.bms.service.StatementJdbcService;


@Service
public class StatementJdbcServiceImpl implements StatementJdbcService {

	private final JdbcTemplate jdbcTemplate;

	private final StatementJdbcRowMapper rowMapper;

	public StatementJdbcServiceImpl(JdbcTemplate jdbcTemplate, StatementJdbcRowMapper rowMapper) {

		this.jdbcTemplate = jdbcTemplate;
		this.rowMapper = rowMapper;
	}

	@Override
	public List<StatementJdbcResponseDTO> getStatementByAccountNumber(String accountNo, LocalDate fromDate,
			LocalDate toDate) {

		String sql = """
				SELECT
				    t.transaction_id,
				    t.amount,
				    t.transaction_type,

				    fa.account_no AS from_account_no,

				    ta.account_no AS to_account_no,

				    t.balance_after_transaction,
				    t.created_at

				FROM `625365_bms_transactions` t

				LEFT JOIN `625365_bms_accounts` fa
				    ON t.from_account_id = fa.account_id

				LEFT JOIN `625365_bms_accounts` ta
				    ON t.to_account_id = ta.account_id

				WHERE (
				    fa.account_no = ?
				    OR ta.account_no = ?
				)

				AND t.created_at BETWEEN ? AND ?

				ORDER BY t.created_at DESC
				""";

		return jdbcTemplate.query(sql, rowMapper, accountNo, accountNo, fromDate.atStartOfDay(),
				toDate.atTime(23, 59, 59));
		}
}