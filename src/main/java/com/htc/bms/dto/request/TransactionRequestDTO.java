package com.htc.bms.dto.request;

import com.htc.bms.entity.TransactionType;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class TransactionRequestDTO {

	@NotNull(message="Amount is required")
	@Positive(message="Amount must be positive")
	private Double amount;
	
	// for transfer/ withdrawal
	private Long fromAccountId;
	
	// for transfer/deposit
	private Long toAccountId;
	
	@NotNull(message="Transaction Type is required")
	private TransactionType transactionType;
	private String description;
	
}
