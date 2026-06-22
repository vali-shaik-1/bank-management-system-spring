package com.htc.bms.exception;

public class DuplicateAccountNumberException extends RuntimeException {

	public DuplicateAccountNumberException(String message) {

		super(message);
	}
}