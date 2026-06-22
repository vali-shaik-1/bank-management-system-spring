package com.htc.bms.repository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.htc.bms.entity.Transaction;
import com.htc.bms.entity.TransactionStatus;
import com.htc.bms.entity.TransactionType;

@Repository
public interface TransactionRepo extends JpaRepository<Transaction, Long> {

	@Query("SELECT t FROM Transaction t WHERE t.transactionStatus = :status")
	List<Transaction> findByTransactionStatus(TransactionStatus status);

	List<Transaction> findByTransactionType(TransactionType type);

	List<Transaction> findByFromAccount_AccountId(Long accountId);

	List<Transaction> findByToAccount_AccountId(Long accountId);
	
	List<Transaction> findByFromAccount_AccountIdOrToAccount_AccountId(Long fromAccountId, Long toAccountId);

	@Query("""
			 SELECT t
			 FROM Transaction t
			 WHERE
			 (
			     t.fromAccount.accountNo = :accountNo
			     OR
			     t.toAccount.accountNo = :accountNo
			 )
			 AND
			 DATE(t.createdAt)
			 BETWEEN :fromDate AND :toDate
			 ORDER BY t.createdAt DESC
			 
			""")
	List<Transaction> findStatementByAccountNumber(@Param("accountNo") String accountNo,
			@Param("fromDate") LocalDate fromDate, @Param("toDate") LocalDate toDate);
	

	
	
	
	
	
	
	
	
	
//	List<Transaction> findByCreatedAtBetweenAndFromAccount_AccountIdOrCreatedAtBetweenAndToAccount_AccountId(
//			LocalDateTime fromDate1, LocalDateTime toDate1, Long fromAccountId,
//			LocalDateTime fromDate2, LocalDateTime toDate2, Long toAccountId);
//	
//	
//	@Query("""
//			    SELECT t
//			    FROM Transaction t
//			    WHERE (t.createdAt BETWEEN :fromDate1 AND :toDate1
//			           AND t.fromAccount.accountId = :fromAccountId)
//			       OR (t.createdAt BETWEEN :fromDate2 AND :toDate2
//			           AND t.toAccount.accountId = :toAccountId)
//			""")
//	List<Transaction> findTransactions(@Param("fromDate1") LocalDateTime fromDate1,
//										@Param("toDate1") LocalDateTime toDate1,
//										@Param("fromAccountId") Long fromAccountId,
//										@Param("fromDate2") LocalDateTime fromDate2,
//										@Param("toDate2") LocalDateTime toDate2,
//										@Param("toAccountId") Long toAccountId);
}