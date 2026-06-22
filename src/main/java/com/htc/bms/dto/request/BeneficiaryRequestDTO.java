package com.htc.bms.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BeneficiaryRequestDTO {

	@NotNull(message = "Owner user id is required")
	private Long ownerUserId;

	@NotNull(message = "Beneficiary account id is required")
	private Long beneficiaryAccountId;

	@NotBlank(message = "Nickname is required")
	private String nickName;

}