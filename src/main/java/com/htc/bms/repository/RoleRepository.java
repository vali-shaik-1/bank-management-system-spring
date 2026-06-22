package com.htc.bms.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.htc.bms.entity.Role;

@Repository
public interface RoleRepository extends JpaRepository<Role, Long> {

	// derived
	Optional<Role> findByRoleName(String roleName);
}
