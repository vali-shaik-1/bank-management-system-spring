package com.htc.bms.dto.response;

import java.time.LocalDate;

import com.htc.bms.entity.LoanStatus;
import com.htc.bms.entity.LoanType;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class LoanResponseDTO {

	private Long loanId;

    private Double loanAmount;

    private Double interestRate;

    private Integer tenureMonths;

    private LoanType loanType;

    private LoanStatus status;

    private LocalDate appliedDate;

    private LocalDate approvedDate;

    private Long userId;
    
    private String userEmail;
}
