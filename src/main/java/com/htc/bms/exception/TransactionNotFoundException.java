package com.htc.bms.exception;

public class TransactionNotFoundException extends RuntimeException{

	public TransactionNotFoundException(String message) {
		super(message);
	}
}
