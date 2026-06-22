package com.htc.bms.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.htc.bms.entity.Profile;

@Repository
public interface ProfileRepo extends JpaRepository<Profile, Long> {
	Optional<Profile> findByUserUserId(Long userId);	//Nested Property Query Method
}
