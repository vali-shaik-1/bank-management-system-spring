package com.htc.bms.dto.response;

import com.htc.bms.entity.TransactionStatus;
import com.htc.bms.entity.TransactionType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TransactionResponseDTO {

	private Long transactionId;

	private Double amount;

	private Long fromAccountId;

	private Long toAccountId;

	private TransactionType transactionType;

	private TransactionStatus transactionStatus;

	private String description;

	
}