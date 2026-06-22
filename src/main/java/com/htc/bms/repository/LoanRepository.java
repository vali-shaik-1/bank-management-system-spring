package com.htc.bms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.htc.bms.entity.Loan;

public interface LoanRepository extends JpaRepository<Loan, Long>{

	 List<Loan> findByUserUserId(Long userId);
}
