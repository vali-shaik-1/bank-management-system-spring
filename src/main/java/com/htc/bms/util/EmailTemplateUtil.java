package com.htc.bms.util;

import java.time.LocalDate;

import com.htc.bms.entity.Account;
import com.htc.bms.entity.Transaction;
import com.htc.bms.entity.TransactionType;
import com.htc.bms.entity.User;

public class EmailTemplateUtil {

	private EmailTemplateUtil() {

	}

	public static String transactionSuccessTemplate(Transaction transaction) {

		Account customerAccount;

		// Determine customer account
		switch (transaction.getTransactionType()) 
		{
			case DEPOSIT -> customerAccount = transaction.getToAccount();

			case WITHDRAWAL, TRANSFER -> customerAccount = transaction.getFromAccount();

			default -> throw new IllegalArgumentException("Invalid transaction type");
		}

		return """
				Dear %s,

				Your transaction was successful.

				Transaction Type : %s

				Amount : ₹%s

				Available Balance : ₹%s

				Thank you,
				HTC Bank
				
				""".formatted(customerAccount.getUser().getFirstName(),
				transaction.getTransactionType(),
				transaction.getAmount(),
				transaction.getBalanceAfterTransaction());
	}

	public static String welcomeTemplate(User user) {

		return """
				Dear %s,

				Welcome to Spring Bank.

				Your account has been created successfully.

				Thank you for choosing Spring Bank.

				Regards,
				HTC Bank

				""".formatted(user.getFirstName());
	}
	
	
	
	public static String statementTemplate(String customerName, String accountNo, LocalDate fromDate,
			LocalDate toDate) {

		return """
				Dear %s,

				Your account statement has been generated successfully.

				Account Number : %s
				Statement Period : %s to %s

				Regards,
				HTC Spring Bank
				
				""".formatted(customerName, accountNo, fromDate, toDate);
	}
}