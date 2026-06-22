package com.htc.bms.dto.response;

import java.time.LocalDateTime;

import com.htc.bms.entity.TransactionType;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StatementJdbcResponseDTO {

	private Long transactionId;

	private Double amount;

	private TransactionType transactionType;

	private String fromAccountNo;

	private String toAccountNo;

	private Double balanceAfterTransaction;

	private LocalDateTime createdAt;
}