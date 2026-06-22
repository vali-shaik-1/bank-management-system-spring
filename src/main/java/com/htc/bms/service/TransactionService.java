package com.htc.bms.service;

import java.util.List;

import com.htc.bms.dto.request.TransactionRequestDTO;
import com.htc.bms.dto.response.TransactionResponseDTO;

import com.htc.bms.entity.TransactionStatus;
import com.htc.bms.entity.TransactionType;

public interface TransactionService {

	TransactionResponseDTO createTransaction(TransactionRequestDTO requestDTO);

	TransactionResponseDTO getTransactionById(Long transactionId);

	List<TransactionResponseDTO> getAllTransactions();

	List<TransactionResponseDTO> getTransactionsByStatus(TransactionStatus status);

	List<TransactionResponseDTO> getTransactionsByType(TransactionType type);

	List<TransactionResponseDTO> getOutgoingTransactions(Long accountId);

	List<TransactionResponseDTO> getIncomingTransactions(Long accountId);
	
	
	
	//bank transactions should be immutable i.e no update and delete trnx()
}