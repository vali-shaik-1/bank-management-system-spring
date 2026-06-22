package com.htc.bms.dto.request;

import com.htc.bms.entity.LoanType;


import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class LoanRequestDTO {

	@NotNull(message="loan amount is required")
	@Positive(message="Loan amount must be positive")
	private Double loanAmount;
	
	@NotNull(message="intrest rate is required")
	@Positive(message="intrest rate must be positive")
	private Double interestRate;
	
	@NotNull(message="tenure months is required")
	@Positive(message="tenure must be positive")
	private Integer tenureMonths;

	@NotNull(message = "Loan type is required")
	private LoanType loanType;
	
//	@NotNull(message = "user id is required")
//	private Long userId;

	public Double getLoanAmount() {
		return loanAmount;
	}

	public void setLoanAmount(Double loanAmount) {
		this.loanAmount = loanAmount;
	}

	public Double getInterestRate() {
		return interestRate;
	}

	public void setInterestRate(Double interestRate) {
		this.interestRate = interestRate;
	}

	public Integer getTenureMonths() {
		return tenureMonths;
	}

	public void setTenureMonths(Integer tenureMonths) {
		this.tenureMonths = tenureMonths;
	}

	public LoanType getLoanType() {
		return loanType;
	}

	public void setLoanType(LoanType loanType) {
		this.loanType = loanType;
	}

//	public Long getUserId() {
//		return userId;
//	}
//
//	public void setUserId(Long userId) {
//		this.userId = userId;
//	}
	
	
	
	
	
}
