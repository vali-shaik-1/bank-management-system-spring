package com.htc.bms.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.htc.bms.entity.Beneficiary;

@Repository
public interface BeneficiaryRepository extends JpaRepository<Beneficiary, Long> {

	List<Beneficiary> findByOwnerUser_UserId(Long userId);    //beneficiary.ownerUser.userId  (nested property traversal 




	    @Query("""
	            SELECT CASE
	                     WHEN COUNT(b) > 0 THEN true
	                     ELSE false
	                   END
	            FROM Beneficiary b
	            WHERE b.ownerUser.userId = :userId
	              AND b.beneficiaryAccount.accountId = :accountId
	           """)
	    boolean existsBeneficiary(@Param("userId") Long userId,
	                              @Param("accountId") Long accountId);

	
}