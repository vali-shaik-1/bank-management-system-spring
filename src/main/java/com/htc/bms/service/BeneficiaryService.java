package com.htc.bms.service;

import java.util.List;

import com.htc.bms.dto.request.BeneficiaryRequestDTO;
import com.htc.bms.dto.response.BeneficiaryResponseDTO;

public interface BeneficiaryService {

	BeneficiaryResponseDTO addBeneficiary(BeneficiaryRequestDTO requestDTO);

	List<BeneficiaryResponseDTO> getBeneficiariesByUserId(Long userId);
	
	List<BeneficiaryResponseDTO> getAllBeneficiaries();

	void removeBeneficiary(Long beneficiaryId);
	List<BeneficiaryResponseDTO> getMyBeneficiaries();
}