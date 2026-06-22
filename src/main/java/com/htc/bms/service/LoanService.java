package com.htc.bms.service;



import java.util.List;

import com.htc.bms.dto.request.LoanRequestDTO;
import com.htc.bms.dto.response.LoanResponseDTO;
import com.htc.bms.entity.Loan;

public interface LoanService {
	
	LoanResponseDTO applyLoan(LoanRequestDTO requestDTO);

	LoanResponseDTO getLoanById(Long loanId);

	List<LoanResponseDTO> getAllLoans();

	List<LoanResponseDTO> getLoansByUserId(Long userId);

	LoanResponseDTO updateLoanStatus(Long loanId, String status);

	void deleteLoan(Long loanId);
	
	List<LoanResponseDTO> getMyLoans();
	
//
//    Loan applyLoan(Loan loan);
//	
//    Loan getLoanById(Long loanId);
//
//    List<Loan> getAllLoans();
//
//    List<Loan> getLoansByUserId(Long userId);
//
//    Loan updateLoanStatus(Long loanId, String status);
//
//    void deleteLoan(Long loanId);
}
