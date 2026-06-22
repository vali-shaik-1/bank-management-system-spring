package com.htc.bms.mapper;

import org.springframework.stereotype.Component;

import com.htc.bms.dto.request.TransactionRequestDTO;
import com.htc.bms.dto.response.TransactionResponseDTO;

import com.htc.bms.entity.Transaction;
import com.htc.bms.entity.TransactionStatus;

@Component
public class TransactionMapper {

	// DTO -> Entity
	public Transaction toEntity(TransactionRequestDTO requestDTO) {

		Transaction transaction = new Transaction();

		transaction.setAmount(requestDTO.getAmount());

		transaction.setTransactionType(requestDTO.getTransactionType());

		transaction.setDescription(requestDTO.getDescription());

		// Default Status
		transaction.setTransactionStatus(TransactionStatus.PENDING);

		return transaction;
	}

	// Entity -> ResponseDTO
	public TransactionResponseDTO toResponseDTO(Transaction transaction) {

		TransactionResponseDTO responseDTO = new TransactionResponseDTO();

		responseDTO.setTransactionId(transaction.getTransactionId());

		responseDTO.setAmount(transaction.getAmount());

		// Null-safe mapping
		if (transaction.getFromAccount() != null)
			responseDTO.setFromAccountId(transaction.getFromAccount().getAccountId());

		if (transaction.getToAccount() != null) 
			responseDTO.setToAccountId(transaction.getToAccount().getAccountId());

		responseDTO.setTransactionType(transaction.getTransactionType());

		responseDTO.setTransactionStatus(transaction.getTransactionStatus());

		responseDTO.setDescription(transaction.getDescription());

		return responseDTO;
	}
}