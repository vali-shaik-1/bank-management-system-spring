package com.htc.bms.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.htc.bms.entity.User;

@Repository
public interface UserRepo extends JpaRepository<User, Long> {

	Optional<User> findByEmail(String email);

	List<User> findByLastName(String name);

	List<User> findByRolesRoleName(String roleName);

	
	// CUstom query
	@Query("SELECT u FROM User	u LEFT JOIN FETCH u.roles WHERE u.email=:email")
	Optional<User> findByEmailWithRoles(@Param("email") String email);

}
