package com.htc.bms.mapper;

import org.springframework.stereotype.Component;

import com.htc.bms.dto.response.LoanResponseDTO;
import com.htc.bms.entity.Loan;

@Component
public class LoanMapper {

	public LoanResponseDTO toResponseDTO(Loan loan) {

		LoanResponseDTO responseDTO = new LoanResponseDTO();

		responseDTO.setLoanId(loan.getLoanId());

		responseDTO.setLoanAmount(loan.getLoanAmount());

		responseDTO.setInterestRate(loan.getInterestRate());

		responseDTO.setTenureMonths(loan.getTenureMonths());

		responseDTO.setLoanType(loan.getLoanType());

		responseDTO.setStatus(loan.getStatus());

		responseDTO.setAppliedDate(loan.getAppliedDate());

		responseDTO.setApprovedDate(loan.getApprovedDate());

		responseDTO.setUserId(loan.getUser().getUserId());

		responseDTO.setUserEmail(loan.getUser().getEmail());

		return responseDTO;
	}
}