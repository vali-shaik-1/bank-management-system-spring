package com.htc.bms.dto.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BeneficiaryResponseDTO {

	private Long beneficiaryId;

	private Long ownerUserId;

	private Long beneficiaryAccountId;

	private String beneficiaryAccountNo;

	private String nickName;

	private Boolean active;

	
}