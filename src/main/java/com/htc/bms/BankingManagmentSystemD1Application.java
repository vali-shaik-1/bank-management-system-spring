package com.htc.bms;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class BankingManagmentSystemD1Application {

	public static void main(String[] args) {
		SpringApplication.run(BankingManagmentSystemD1Application.class, args);
	}

	/*
	 * @Bean CommandLineRunner run(UserService uservice,BranchService bservice ) {
	 * return args ->{ User user = new User(); user.setFirstName("srijan");
	 * user.setLastName("sundar"); user.setEmail("srija@gmail.com");
	 * user.setPassword("12345W");
	 * 
	 * uservice.saveUser(user);
	 * 
	 * Branch branch = new Branch(); branch.setBranchName("Chennai Central");
	 * branch.setIfscCode("HTC001"); branch.setLocation("mpez");
	 * 
	 * bservice.saveBranch(branch);
	 * 
	 * 
	 * System.out.println(uservice.getAllUsers());
	 */
	// };
	// }

}


/*

{
	  "ROLE": {
	    "roleName": "ROLE_CUSTOMER",
	    "description": "Customer role with banking access"
	  },

	  "USER": {
	    "firstName": "Vali",
	    "lastName": "Mohammed",
	    "email": "vali@example.com",
	    "password": "Vali@123",
	    "phoneNumber": "9876543210",
	    "dateOfBirth": "2002-05-15",
	    "gender": "MALE",
	    "aadhaarNumber": "123412341234",
	    "panNumber": "ABCDE1234F",
	    "address": "Chennai, Tamil Nadu",
	    "city": "Chennai",
	    "state": "Tamil Nadu",
	    "pincode": "600001",
	    "roles": [
	      {
	        "roleId": 1
	      }
	    ]
	  },

	  "BRANCH": {
	    "branchName": "Chennai Main Branch",
	    "branchCode": "CHN001",
	    "ifscCode": "SBIN0001234",
	    "branchAddress": "Anna Salai, Chennai",
	    "city": "Chennai",
	    "state": "Tamil Nadu",
	    "pincode": "600002",
	    "phoneNumber": "04412345678"
	  },

	  "ACCOUNT": {
	    "accountType": "SAVINGS",
	    "balance": 50000,
	    "accountStatus": "ACTIVE",
	    "userId": 1,
	    "branchId": 1
	  },

	  "BENEFICIARY": {
	    "beneficiaryName": "Rahul Kumar",
	    "beneficiaryAccountNo": "ACC174750002",
	    "bankName": "Spring Bank",
	    "ifscCode": "SBIN0001234",
	    "nickname": "Rahul Friend",
	    "userId": 1
	  },

	  "TRANSACTION_DEPOSIT": {
	    "amount": 10000,
	    "toAccountId": 2,
	    "transactionType": "DEPOSIT"
	  },

	  "TRANSACTION_WITHDRAWAL": {
	    "amount": 5000,
	    "fromAccountId": 1,
	    "transactionType": "WITHDRAWAL"
	  },

	  "TRANSACTION_TRANSFER": {
	    "amount": 2500,
	    "fromAccountId": 1,
	    "toAccountId": 2,
	    "transactionType": "TRANSFER"
	  },

	  "LOAN": {
	    "loanType": "HOME_LOAN",
	    "loanAmount": 500000,
	    "interestRate": 8.5,
	    "loanStatus": "PENDING",
	    "loanTermMonths": 120,
	    "userId": 1
	  },

	  "PROFILE": {
	    "fatherName": "Mohammed Ibrahim",
	    "motherName": "Ayesha Begum",
	    "occupation": "Software Engineer",
	    "annualIncome": 700000,
	    "maritalStatus": "SINGLE",
	    "nationality": "Indian",
	    "userId": 1
	  },

	  "LOGIN_REQUEST": {
	    "email": "vali@example.com",
	    "password": "Vali@123"
	  },

	  "CHANGE_PASSWORD": {
	    "oldPassword": "Vali@123",
	    "newPassword": "Vali@456"
	  },

	  "MINI_STATEMENT_REQUEST": {
	    "accountId": 1
	  },

	  "DATE_RANGE_STATEMENT": {
	    "accountId": 1,
	    "fromDate": "2026-05-01T00:00:00",
	    "toDate": "2026-05-31T23:59:59"
	  },

	  "BALANCE_RESPONSE": {
	    "accountId": 1,
	    "accountNumber": "ACC174750001",
	    "availableBalance": 47500
	  },

	  "ERROR_RESPONSE": {
	    "timestamp": "2026-05-18T01:00:00",
	    "status": 404,
	    "error": "Account Not Found",
	    "message": "Account not found with id 1",
	    "path": "/api/v1/accounts/1"
	  },

	  "ENUMS": {
	    "AccountType": [
	      "SAVINGS",
	      "CURRENT",
	      "FIXED_DEPOSIT"
	    ],

	    "AccountStatus": [
	      "ACTIVE",
	      "INACTIVE",
	      "CLOSED",
	      "FROZEN"
	    ],

	    "TransactionType": [
	      "DEPOSIT",
	      "WITHDRAWAL",
	      "TRANSFER"
	    ],

	    "TransactionStatus": [
	      "PENDING",
	      "SUCCESS",
	      "FAILED"
	    ],

	    "LoanStatus": [
	      "PENDING",
	      "APPROVED",
	      "REJECTED",
	      "CLOSED"
	    ]
	  }
	}

*/
