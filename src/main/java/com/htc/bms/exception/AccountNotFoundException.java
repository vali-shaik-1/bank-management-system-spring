package com.htc.bms.exception;

public class AccountNotFoundException extends RuntimeException {

	public AccountNotFoundException(String message) {

		super(message);
	}
}