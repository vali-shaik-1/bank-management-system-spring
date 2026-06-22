package com.htc.bms.mapper;

import org.springframework.stereotype.Component;

import com.htc.bms.dto.response.StatementResponseDTO;

import com.htc.bms.entity.Transaction;

@Component
public class StatementMapper {

	public StatementResponseDTO toResponseDTO(Transaction transaction) {

		StatementResponseDTO dto = new StatementResponseDTO();

		dto.setTransactionId(transaction.getTransactionId());

		dto.setAmount(transaction.getAmount());

		dto.setTransactionType(transaction.getTransactionType());

		dto.setTransactionStatus(transaction.getTransactionStatus());

		if (transaction.getFromAccount() != null) {

			dto.setSourceAccountNo(transaction.getFromAccount().getAccountNo());
		}

		if (transaction.getToAccount() != null) {

			dto.setDestinationAccountNo(transaction.getToAccount().getAccountNo());
		}

		dto.setBalanceAfterTransaction(transaction.getBalanceAfterTransaction());
		dto.setCreatedAt(transaction.getCreatedAt());

		return dto;
	}
}