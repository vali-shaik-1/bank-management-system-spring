package com.htc.bms.mapper;

import org.springframework.stereotype.Component;

import com.htc.bms.dto.request.BeneficiaryRequestDTO;
import com.htc.bms.dto.response.BeneficiaryResponseDTO;

import com.htc.bms.entity.Beneficiary;

@Component
public class BeneficiaryMapper {

	// DTO -> Entity
	public Beneficiary toEntity(BeneficiaryRequestDTO requestDTO) {
		Beneficiary beneficiary = new Beneficiary();
		beneficiary.setNickName(requestDTO.getNickName());
		return beneficiary;
	}

	// Entity -> ResponseDTO
	public BeneficiaryResponseDTO toResponseDTO(Beneficiary beneficiary) {

		BeneficiaryResponseDTO responseDTO = new BeneficiaryResponseDTO();

		responseDTO.setBeneficiaryId(beneficiary.getBeneficiaryId());

		responseDTO.setOwnerUserId(beneficiary.getOwnerUser().getUserId());

		responseDTO.setBeneficiaryAccountId(beneficiary.getBeneficiaryAccount().getAccountId());

		responseDTO.setBeneficiaryAccountNo(beneficiary.getBeneficiaryAccount().getAccountNo());

		responseDTO.setNickName(beneficiary.getNickName());

		responseDTO.setActive(beneficiary.getActive());

		return responseDTO;
	}
}