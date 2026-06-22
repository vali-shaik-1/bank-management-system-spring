package com.htc.bms.mapper;

import java.sql.ResultSet;
import java.sql.SQLException;

import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import com.htc.bms.dto.response.StatementJdbcResponseDTO;
import com.htc.bms.entity.TransactionType;

@Component
public class StatementJdbcRowMapper implements RowMapper<StatementJdbcResponseDTO> {

	@Override
	public StatementJdbcResponseDTO mapRow(ResultSet rs, int rowNum) throws SQLException {

		StatementJdbcResponseDTO dto = new StatementJdbcResponseDTO();

		dto.setTransactionId(rs.getLong("transaction_id"));

		dto.setAmount(rs.getDouble("amount"));

		dto.setTransactionType(TransactionType.valueOf(rs.getString("transaction_type")));

		dto.setFromAccountNo(rs.getString("from_account_no"));

		dto.setToAccountNo(rs.getString("to_account_no"));

		dto.setBalanceAfterTransaction(rs.getDouble("balance_after_transaction"));

		dto.setCreatedAt(rs.getTimestamp("created_at").toLocalDateTime());

		return dto;
	}
}