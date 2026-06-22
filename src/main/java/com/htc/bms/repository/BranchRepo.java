package com.htc.bms.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.htc.bms.entity.Branch;

@Repository
public interface BranchRepo extends JpaRepository<Branch, Long> {

	Optional<Branch> findByBranchName(String branchName);
	Optional<Branch> findByIfscCode(String ifscCode);
}
