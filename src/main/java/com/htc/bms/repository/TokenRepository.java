package com.htc.bms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.htc.bms.entity.Token;

@Repository
public interface TokenRepository extends JpaRepository<Token, Long> {

	@Query("SELECT t FROM Token t WHERE t.user.userId=:userid AND t.expired=false AND t.revoked=false")
	List<Token> findAllValidTokensByUser(Long userid);

	Optional<Token> findByJwtToken(String jwtToken);

}
