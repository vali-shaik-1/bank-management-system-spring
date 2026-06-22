package com.htc.bms.service;

import java.util.List;
import java.util.Optional;

import com.htc.bms.dto.request.UserRequestDTO;
import com.htc.bms.dto.response.UserResponseDTO;
import com.htc.bms.entity.User;

public interface UserService {

	UserResponseDTO saveUser(UserRequestDTO requestDTO);

	List<UserResponseDTO> getAllUsers();

	void deleteUser(Long userId);

	UserResponseDTO getUserById(Long userId);

	UserResponseDTO updateUser(Long userId, UserRequestDTO requestDTO);
	
	void assignRoleToUser(Long userId, Long roleId);
	
	UserResponseDTO getCurrentUser();

//	List<UserResponseDTO> findAllByRoleName(String roleName);

	//	User saveUser(User user);
//	User getUserById(long id);
//	User updateUser(long userId,User user);
	
}
	
	/*
		    User saveUser(User user);                         
		
		    void deleteUser(long userId) throws ResourceNotFoundException;  
		
		    User updateUser(long userId, User user) throws ResourceNotFoundException; 
		
		    User getUserById(long userId) throws ResourceNotFoundException; 
		
		    List<User> getAllUsers();                          
		
		    List<User> getAllUsersByRole(String roleName);  

	 * 
	 * 
	 * 
	 * */

