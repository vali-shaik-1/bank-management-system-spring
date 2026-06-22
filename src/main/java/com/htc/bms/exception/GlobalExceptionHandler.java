package com.htc.bms.exception;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import com.htc.bms.dto.response.ErrorResponseDTO;
import com.htc.bms.util.SecurityUtil;

import jakarta.servlet.http.HttpServletRequest;

@RestControllerAdvice
public class GlobalExceptionHandler {

	private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandler.class);
	// USER EXCEPTIONS

	// User not found
	@ExceptionHandler(UserNotFoundException.class)
	public ResponseEntity<ErrorResponseDTO> handleUserNotFoundException(UserNotFoundException ex,
			HttpServletRequest request) {

		 logger.error("User not found: {}", ex.getMessage());
		return buildErrorResponse(HttpStatus.NOT_FOUND, "User Not Found", ex.getMessage(), request);
	}

	// Duplicate email
	@ExceptionHandler(EmailAlreadyExistsException.class)
	public ResponseEntity<ErrorResponseDTO> handleEmailAlreadyExistsException(EmailAlreadyExistsException ex,
			HttpServletRequest request) {

		logger.warn("Duplicate resource detected: {}", ex.getMessage());
		return buildErrorResponse(HttpStatus.CONFLICT, "Email Already Exists", ex.getMessage(), request);
	}

	// ROLE EXCEPTIONS

	// Role not found
	@ExceptionHandler(RoleNotFoundException.class)
	public ResponseEntity<ErrorResponseDTO> handleRoleNotFoundException(RoleNotFoundException ex,
			HttpServletRequest request) {

		return buildErrorResponse(HttpStatus.NOT_FOUND, "Role Not Found", ex.getMessage(), request);
	}

	// Duplicate role
	@ExceptionHandler(RoleAlreadyExistsException.class)
	public ResponseEntity<ErrorResponseDTO> handleRoleAlreadyExistsException(RoleAlreadyExistsException ex,
			HttpServletRequest request) {

		logger.warn("Duplicate resource detected: {}", ex.getMessage());
		return buildErrorResponse(HttpStatus.CONFLICT, "Role Already Exists", ex.getMessage(), request);
	}

	// BRANCH EXCEPTIONS

	// Branch not found
	@ExceptionHandler(BranchNotFoundException.class)
	public ResponseEntity<ErrorResponseDTO> handleBranchNotFoundException(BranchNotFoundException ex,
			HttpServletRequest request) {

		return buildErrorResponse(HttpStatus.NOT_FOUND, "Branch Not Found", ex.getMessage(), request);
	}

	// Duplicate IFSC
	@ExceptionHandler(DuplicateIfscException.class)
	public ResponseEntity<ErrorResponseDTO> handleDuplicateIfscException(DuplicateIfscException ex,
			HttpServletRequest request) {

		logger.warn("Duplicate resource detected: {}", ex.getMessage());
		return buildErrorResponse(HttpStatus.CONFLICT, "IFSC Already Exists", ex.getMessage(), request);
	}

	// ACCOUNT EXCEPTIONS

	// Account not found
	@ExceptionHandler(AccountNotFoundException.class)
	public ResponseEntity<ErrorResponseDTO> handleAccountNotFoundException(AccountNotFoundException ex,
			HttpServletRequest request) {

		logger.error("Account not found: {}", ex.getMessage());
		return buildErrorResponse(HttpStatus.NOT_FOUND, "Account Not Found", ex.getMessage(), request);
	}

	// LOAN EXCEPTIONS

	// Loan not found
	@ExceptionHandler(LoanNotFoundException.class)
	public ResponseEntity<ErrorResponseDTO> handleLoanNotFoundException(LoanNotFoundException ex,
			HttpServletRequest request) {
		logger.error("Loan not found: {}", ex.getMessage());
		return buildErrorResponse(HttpStatus.NOT_FOUND, "Loan Not Found", ex.getMessage(), request);
	}

	// PROFILE EXCEPTIONS

	// Profile not found
	@ExceptionHandler(ProfileNotFoundException.class)
	public ResponseEntity<ErrorResponseDTO> handleProfileNotFoundException(ProfileNotFoundException ex,
			HttpServletRequest request) {

		logger.error("Profile not found: {}", ex.getMessage());
		return buildErrorResponse(HttpStatus.NOT_FOUND, "Profile Not Found", ex.getMessage(), request);
	}

	// Duplicate profile
	@ExceptionHandler(DuplicateProfileException.class)
	public ResponseEntity<ErrorResponseDTO> handleDuplicateProfileException(DuplicateProfileException ex,
			HttpServletRequest request) {

		return buildErrorResponse(HttpStatus.CONFLICT, "Profile Already Exists", ex.getMessage(), request);
	}

	// BENEFICIARY EXCEPTIONS

	// Beneficiary not found
	@ExceptionHandler(BeneficiaryNotFoundException.class)
	public ResponseEntity<ErrorResponseDTO> handleBeneficiaryNotFoundException(BeneficiaryNotFoundException ex,
			HttpServletRequest request) {

		logger.error("Beneficiary not found: {}", ex.getMessage());
		return buildErrorResponse(HttpStatus.NOT_FOUND, "Beneficiary Not Found", ex.getMessage(), request);
	}

	// Duplicate beneficiary
	@ExceptionHandler(DuplicateBeneficiaryException.class)
	public ResponseEntity<ErrorResponseDTO> handleDuplicateBeneficiaryException(DuplicateBeneficiaryException ex,
			HttpServletRequest request) {

		return buildErrorResponse(HttpStatus.CONFLICT, "Beneficiary Already Exists", ex.getMessage(), request);
	}

	// TRANSACTION EXCEPTIONS

	// Transaction not found
	@ExceptionHandler(TransactionNotFoundException.class)
	public ResponseEntity<ErrorResponseDTO> handleTransactionNotFoundException(TransactionNotFoundException ex,
			HttpServletRequest request) {

		return buildErrorResponse(HttpStatus.NOT_FOUND, "Transaction Not Found", ex.getMessage(), request);
	}

	// Insufficient balance
	@ExceptionHandler(InsufficientBalanceException.class)
	public ResponseEntity<ErrorResponseDTO> handleInsufficientBalanceException(InsufficientBalanceException ex,
			HttpServletRequest request) {

		 logger.warn("Transaction rejected: {}", ex.getMessage());
		return buildErrorResponse(HttpStatus.BAD_REQUEST, "Insufficient Balance", ex.getMessage(), request);
	}

	// SECURITY EXCEPTIONS

	// Unauthorized access to another user's resource
	@ExceptionHandler(AccessDeniedException.class)
	public ResponseEntity<ErrorResponseDTO> handleAccessDeniedException(AccessDeniedException ex,
			HttpServletRequest request) {
	    logger.warn("Unauthorized access attempt: {}", ex.getMessage());
		logger.warn("Security violation by user [{}]: {}", SecurityUtil.getCurrentLoggedInUsername(), ex.getMessage());
		return buildErrorResponse(HttpStatus.FORBIDDEN, "Access Denied", ex.getMessage(), request);
	}

	// BUSINESS VALIDATION EXCEPTIONS

	// Invalid business request
	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<ErrorResponseDTO> handleIllegalArgumentException(IllegalArgumentException ex,
			HttpServletRequest request) {

		return buildErrorResponse(HttpStatus.BAD_REQUEST, "Invalid Request", ex.getMessage(), request);
	}

	// DTO VALIDATION EXCEPTIONS
	
	// @Valid validation failures
	@ExceptionHandler(MethodArgumentNotValidException.class)
	public ResponseEntity<Map<String, Object>> handleValidationExceptions(MethodArgumentNotValidException ex,
			HttpServletRequest request) {

		Map<String, String> validationErrors = new HashMap<>();

		ex.getBindingResult().getFieldErrors()
				.forEach(error -> validationErrors.put(error.getField(), error.getDefaultMessage()));

		Map<String, Object> response = new HashMap<>();

		response.put("timestamp", LocalDateTime.now());
		response.put("status", HttpStatus.BAD_REQUEST.value());
		response.put("error", "Validation Failed");
		response.put("messages", validationErrors);
		response.put("path", request.getRequestURI());

		return new ResponseEntity<>(response, HttpStatus.BAD_REQUEST);
	}

	// FALLBACK EXCEPTION

	// Any unhandled exception
	@ExceptionHandler(Exception.class)
	public ResponseEntity<ErrorResponseDTO> handleGenericException(Exception ex, HttpServletRequest request) {

		logger.error("Unexpected exception occurred", ex);
		return buildErrorResponse(HttpStatus.INTERNAL_SERVER_ERROR, "Internal Server Error", ex.getMessage(), request);
	}

	// COMMON HELPER METHOD
	private ResponseEntity<ErrorResponseDTO> buildErrorResponse(HttpStatus status, String error, String message,
			HttpServletRequest request) {

		ErrorResponseDTO response = ErrorResponseDTO.builder().timestamp(LocalDateTime.now()).status(status.value())
				.error(error).message(message).path(request.getRequestURI()).build();

		return new ResponseEntity<>(response, status);
	}
}