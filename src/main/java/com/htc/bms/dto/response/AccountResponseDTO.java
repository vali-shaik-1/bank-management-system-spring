package com.htc.bms.dto.response;

import com.htc.bms.entity.AccountStatus;
import com.htc.bms.entity.AccountType;

import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class AccountResponseDTO {

	private Long accountId;

	private String accountNo;

	private AccountType accountType;

	private Double balance;

	private AccountStatus accountStatus;

	private Long userId;

	private String userName;

	private Long branchId;

	private String branchName;
	
	private String userEmail;

	// getters/setters
}