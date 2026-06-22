package com.htc.bms.service;

import java.util.List;

import com.htc.bms.dto.request.AccountRequestDTO;
import com.htc.bms.dto.response.AccountResponseDTO;
import com.htc.bms.dto.response.BalanceResponseDTO;

public interface AccountService {

	AccountResponseDTO createAccount(AccountRequestDTO requestDTO);

	AccountResponseDTO updateAccount(Long accountId, AccountRequestDTO requestDTO);

	void deleteAccount(Long accountId) ;

	AccountResponseDTO getAccountById(Long accountId);
	
	List<AccountResponseDTO> getMyAccounts();

	List<AccountResponseDTO> getAllAccounts();

	List<AccountResponseDTO> getAccountsByUserId(Long userId);

	List<AccountResponseDTO> getAccountsByBranchId(Long branchId);
	
	BalanceResponseDTO getAvailableBalance(Long accountId);

	BalanceResponseDTO getAvailableBalance(String accountNo);
	
	BalanceResponseDTO getAccountByAccountNo(String accountNo);
}