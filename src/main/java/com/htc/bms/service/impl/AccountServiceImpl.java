package com.htc.bms.service.impl;

import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PostFilter;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.htc.bms.dto.request.AccountRequestDTO;
import com.htc.bms.dto.response.AccountResponseDTO;
import com.htc.bms.dto.response.BalanceResponseDTO;
import com.htc.bms.entity.Account;
import com.htc.bms.entity.AccountStatus;
import com.htc.bms.entity.Branch;
import com.htc.bms.entity.User;
import com.htc.bms.exception.AccountNotFoundException;
import com.htc.bms.exception.BranchNotFoundException;
import com.htc.bms.exception.UserNotFoundException;
import com.htc.bms.mapper.AccountMapper;
import com.htc.bms.repository.AccountRepo;
import com.htc.bms.repository.BranchRepo;
import com.htc.bms.repository.UserRepo;
import com.htc.bms.service.AccountService;
import com.htc.bms.util.AuthorizationUtil;
import com.htc.bms.util.SecurityUtil;

@Service
public class AccountServiceImpl implements AccountService {

	@Autowired
	private AccountRepo accountRepo;

	@Autowired
	private UserRepo userRepo;

	@Autowired
	private BranchRepo branchRepo;

	@Autowired
	private AccountMapper mapper;

	private static final Logger logger = LoggerFactory.getLogger(AccountServiceImpl.class);

	// Create Account
	@Override
	public AccountResponseDTO createAccount(AccountRequestDTO requestDTO) {

		// Fetch User
		User user = userRepo.findById(requestDTO.getUserId())
				.orElseThrow(() -> new UserNotFoundException("User not found with id: " + requestDTO.getUserId()));

		// Fetch Branch
		Branch branch = branchRepo.findById(requestDTO.getBranchId()).orElseThrow(
				() -> new BranchNotFoundException("Branch not found with id: " + requestDTO.getBranchId()));

		// DTO -> Entity
		Account account = mapper.toEntity(requestDTO);

		// Set Relationships
		account.setUser(user);

		account.setBranch(branch);

		// Generate Account Number
		account.setAccountNo(generateAccountNumber());

		logger.info("Creating account for userId={} branchId={}", requestDTO.getUserId(), requestDTO.getBranchId());

		// Save Account
		Account savedAccount = accountRepo.save(account);

		logger.info("Account created successfully. AccountNo={}", savedAccount.getAccountNo());

		// Entity -> ResponseDTO
		return mapper.toResponseDTO(savedAccount);
	}

	// Temporary Account Number Generation
	private String generateAccountNumber() {
		return "ACC" + System.currentTimeMillis();
	}

	// Update Account
	@Override
	public AccountResponseDTO updateAccount(Long accountId, AccountRequestDTO requestDTO) {

		Account existingAccount = accountRepo.findById(accountId)
				.orElseThrow(() -> new AccountNotFoundException("Account not found with id: " + accountId));

		// Update Allowed Fields
		existingAccount.setAccountType(requestDTO.getAccountType());

		existingAccount.setBalance(requestDTO.getBalance());

		existingAccount.setAccountStatus(requestDTO.getAccountStatus());

		Account updatedAccount = accountRepo.save(existingAccount);

		return mapper.toResponseDTO(updatedAccount);
	}

	// Close Account (Soft Delete Style)
	@Override
	public void deleteAccount(Long accountId) {

		Account account = accountRepo.findById(accountId)
				.orElseThrow(() -> new AccountNotFoundException("Account not found with id: " + accountId));

		account.setAccountStatus(AccountStatus.CLOSED);
		logger.warn("Closing account. AccountId={}", accountId);
		accountRepo.save(account);
	}

	// Get Account By ID
	@Override
	public AccountResponseDTO getAccountById(Long accountId) {

		Account account = accountRepo.findById(accountId)
				.orElseThrow(() -> new AccountNotFoundException("Account not found with id: " + accountId));

		validateAccountOwnership(account);
		return mapper.toResponseDTO(account);
	}

	// Get All Accounts
	@Override
	@PostFilter("hasRole('ADMIN') || " + "hasRole('MANAGER') || " + "filterObject.userEmail == authentication.name")
	public List<AccountResponseDTO> getAllAccounts() {
		return accountRepo.findAll().stream().map(mapper::toResponseDTO).toList();
	}

	// Get Accounts By User ID
	@Override
	public List<AccountResponseDTO> getAccountsByUserId(Long userId) {
		User user = userRepo.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));

		AuthorizationUtil.validateResourceOwnership(user.getEmail(), "You cannot access another user's accounts");
		return accountRepo.findByUser(user).stream().map(mapper::toResponseDTO).toList();
	}

	// Get Accounts By Branch ID
	@Override
	public List<AccountResponseDTO> getAccountsByBranchId(Long branchId) {
		Branch branch = branchRepo.findById(branchId)
				.orElseThrow(() -> new BranchNotFoundException("Branch not found with id: " + branchId));

		return accountRepo.findByBranch(branch).stream().map(mapper::toResponseDTO).toList();
	}

	@Override
	public BalanceResponseDTO getAvailableBalance(Long accountId) {
		Account account = accountRepo.findById(accountId)
				.orElseThrow(() -> new AccountNotFoundException("Account not found"));

		AuthorizationUtil.validateResourceOwnership(account.getUser().getEmail(),
				"You cannot view another user's balance");

		BalanceResponseDTO dto = new BalanceResponseDTO();

		dto.setAccountId(account.getAccountId());

		dto.setAccountNumber(account.getAccountNo());

		dto.setAvailableBalance(account.getBalance());

		return dto;
	}

	@Override
	public BalanceResponseDTO getAvailableBalance(String accountNo) {
		Account account = accountRepo.findByAccountNo(accountNo)
				.orElseThrow(() -> new AccountNotFoundException("Account not found"));

		AuthorizationUtil.validateResourceOwnership(account.getUser().getEmail(),
				"You cannot view another user's balance");

		BalanceResponseDTO dto = new BalanceResponseDTO();

		dto.setAccountId(account.getAccountId());

		dto.setAccountNumber(account.getAccountNo());

		dto.setAvailableBalance(account.getBalance());

		return dto;
	}

	@Override
	public BalanceResponseDTO getAccountByAccountNo(String accountNo) {
		Account account = accountRepo.findByAccountNo(accountNo)
				.orElseThrow(() -> new AccountNotFoundException("Account not found"));

		BalanceResponseDTO dto = new BalanceResponseDTO();

		dto.setAccountId(account.getAccountId());

		dto.setAccountNumber(account.getAccountNo());

		dto.setAvailableBalance(account.getBalance());

		return dto;
	}

	private void validateAccountOwnership(Account account) {

		String loggedInEmail = SecurityUtil.getCurrentLoggedInUsername();

		String accountOwnerEmail = account.getUser().getEmail();

		boolean isOwner = loggedInEmail.equals(accountOwnerEmail);

		boolean isAdmin = SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream()
				.anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN")); // by passing the rights for admin

		if (!isOwner && !isAdmin)
			throw new AccessDeniedException("You cannot access another user's account");
	}

	@Override
	public List<AccountResponseDTO> getMyAccounts() {

		String email = SecurityUtil.getCurrentLoggedInUsername();

		User user = userRepo.findByEmail(email)
				.orElseThrow(() -> new UserNotFoundException("Logged in user not found"));

		return accountRepo.findByUser(user).stream().map(mapper::toResponseDTO).toList();
	}
}