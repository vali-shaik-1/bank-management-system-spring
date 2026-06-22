package com.htc.bms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.htc.bms.entity.Account;
import com.htc.bms.entity.Branch;
import com.htc.bms.entity.User;

@Repository
public interface AccountRepo extends JpaRepository<Account, Long> {

	Optional<Account> findByAccountNo(String accountNo);
	List<Account> findByBranch(Branch branch);
	List<Account> findByUser(User user);
	//List<Account> findByBalanceGreaterThanZero(double amount);
	
	
	@Query("SELECT acc FROM Account acc ORDER BY acc.balance DESC")
	List<Account> findAllAccountsOrderByBalanceDesc();
}
