package com.htc.bms.dto.response;

import java.time.LocalDateTime;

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
public class StatementResponseDTO {

    private Long transactionId;

    private Double amount;

    private TransactionType transactionType;

    private TransactionStatus transactionStatus;

    private String sourceAccountNo;

    private String destinationAccountNo;

    private LocalDateTime createdAt;
    
    private Double balanceAfterTransaction;
  
}