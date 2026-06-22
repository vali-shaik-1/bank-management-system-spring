package com.htc.bms.dto.request;

import com.htc.bms.entity.AccountStatus;
import com.htc.bms.entity.AccountType;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.Setter;


@Getter
@Setter
public class AccountRequestDTO {

	@NotNull(message = "Account type is required")
	private AccountType accountType;

	@NotNull(message = "Balance is required")
	@Positive(message = "Balance must be positive")
	private Double balance;

	@NotNull(message = "Account status is required")
	private AccountStatus accountStatus;

	@NotNull(message = "User ID is required")
	private Long userId;

	@NotNull(message = "Branch ID is required")
	private Long branchId;

	// getters/setters
}