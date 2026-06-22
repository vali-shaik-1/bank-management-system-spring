package com.htc.bms.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import com.htc.bms.dto.request.UserPrinciple;
import com.htc.bms.entity.User;
import com.htc.bms.repository.UserRepo;

@Service
public class CustomUserDetailService implements UserDetailsService {

	@Autowired
	private UserRepo repo;
	
	@Override
	public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
		User user = repo.findByEmailWithRoles(username).orElseThrow(()-> new UsernameNotFoundException(username));
		return new UserPrinciple(user);
	}

}
