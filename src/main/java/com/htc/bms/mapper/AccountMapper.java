package com.htc.bms.mapper;

import org.springframework.stereotype.Component;

import com.htc.bms.dto.request.AccountRequestDTO;
import com.htc.bms.dto.response.AccountResponseDTO;
import com.htc.bms.entity.Account;

@Component
public class AccountMapper {

	// DTO → Entity
	public Account toEntity(AccountRequestDTO requestDTO) {

		Account account = new Account();

		account.setAccountType(requestDTO.getAccountType());

		account.setBalance(requestDTO.getBalance());

		account.setAccountStatus(requestDTO.getAccountStatus());

		return account;
	}

	// Entity → ResponseDTO
	public AccountResponseDTO toResponseDTO(Account account) {

		AccountResponseDTO responseDTO = new AccountResponseDTO();

		responseDTO.setAccountId(account.getAccountId());

		responseDTO.setAccountNo(account.getAccountNo());

		responseDTO.setAccountType(account.getAccountType());

		responseDTO.setBalance(account.getBalance());

		responseDTO.setAccountStatus(account.getAccountStatus());

		responseDTO.setUserId(account.getUser().getUserId());

		responseDTO.setUserName(account.getUser().getFirstName() + " " + account.getUser().getLastName());

		responseDTO.setBranchId(account.getBranch().getBranchId());

		responseDTO.setBranchName(account.getBranch().getBranchName());
		
		responseDTO.setUserEmail(account.getUser().getEmail());
		

		return responseDTO;
	}
}