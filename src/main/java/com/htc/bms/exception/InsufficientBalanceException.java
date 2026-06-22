package com.htc.bms.exception;

public class InsufficientBalanceException extends RuntimeException {

	public InsufficientBalanceException(String message) {

		super(message);
	}
}