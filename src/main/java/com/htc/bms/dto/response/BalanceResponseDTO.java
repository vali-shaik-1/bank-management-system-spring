package com.htc.bms.dto.response;

public class BalanceResponseDTO {

	private Long accountId;

	private String accountNumber;

	private Double availableBalance;

	public Long getAccountId() {
		return accountId;
	}

	public void setAccountId(Long accountId) {

		this.accountId = accountId;
	}

	public String getAccountNumber() {
		return accountNumber;
	}

	public void setAccountNumber(String accountNumber) {

		this.accountNumber = accountNumber;
	}

	public Double getAvailableBalance() {
		return availableBalance;
	}

	public void setAvailableBalance(Double availableBalance) {

		this.availableBalance = availableBalance;
	}
}