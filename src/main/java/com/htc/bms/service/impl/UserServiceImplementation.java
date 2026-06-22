package com.htc.bms.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import com.htc.bms.dto.request.UserRequestDTO;
import com.htc.bms.dto.response.UserResponseDTO;
import com.htc.bms.entity.Role;
import com.htc.bms.entity.User;
import com.htc.bms.exception.EmailAlreadyExistsException;
import com.htc.bms.exception.RoleAlreadyExistsException;
import com.htc.bms.exception.RoleNotFoundException;
import com.htc.bms.exception.UserNotFoundException;
import com.htc.bms.mapper.UserMapper;
import com.htc.bms.repository.RoleRepository;
import com.htc.bms.repository.UserRepo;
import com.htc.bms.service.EmailService;
import com.htc.bms.service.UserService;
import com.htc.bms.util.EmailTemplateUtil;
import com.htc.bms.util.SecurityUtil;

@Service
public class UserServiceImplementation implements UserService {

	@Autowired
	private UserRepo userRepository;

	@Autowired
	private RoleRepository roleRepository;

	@Autowired
	private UserMapper mapper;

	@Autowired
	private BCryptPasswordEncoder bCryptPasswordEncoder;

	@Autowired
	private EmailService emailService;

	
	private static final Logger logger = LoggerFactory.getLogger(UserServiceImplementation.class);

	// Create User
	@Override
	public UserResponseDTO saveUser(UserRequestDTO requestDTO) {

		// Duplicate Email Validation
		if (userRepository.findByEmail(requestDTO.getEmail()).isPresent())
			throw new EmailAlreadyExistsException("Email already registered");

		logger.info("Creating user with email={}", requestDTO.getEmail());
		// DTO → Entity
		User user = mapper.toEntity(requestDTO);

		user.setPassword(bCryptPasswordEncoder.encode(user.getPassword()));
		User savedUser = userRepository.save(user);

		// Send Email Confirmation

//		String subject = "Welcome to Spring Bank";
//		String body = EmailTemplateUtil.welcomeTemplate(savedUser);
//		emailService.sendEmail(savedUser.getEmail(), subject, body);

		//EmailTemplateUtil.welcomeTemplate(savedUser);

		logger.info("User created successfully. UserId={}", savedUser.getUserId());
		// Entity → DTO
		return mapper.toResponseDTO(savedUser);
	}

	// Delete User
	@Override
	public void deleteUser(Long userId) {
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));

		userRepository.delete(user);
	}

	// Update User
	@Override
	public UserResponseDTO updateUser(Long userId, UserRequestDTO requestDTO) {

		User existingUser = userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));

		// Duplicate Email Check
		userRepository.findByEmail(requestDTO.getEmail()).ifPresent(user -> {
			if (!user.getUserId().equals(userId)) {
				throw new EmailAlreadyExistsException("Email already registered");
			}
		});

		mapper.updateEntity(existingUser, requestDTO);

		// Encode Password
		existingUser.setPassword(bCryptPasswordEncoder.encode(requestDTO.getPassword()));

		// save
		User updatedUser = userRepository.save(existingUser);
		return mapper.toResponseDTO(updatedUser);
	}

	// Get User By ID
	@Override
	public UserResponseDTO getUserById(Long userId) {
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("User not found with id: " + userId));

		return mapper.toResponseDTO(user);
	}

	// Get All Users
	@Override
	public List<UserResponseDTO> getAllUsers() {
		return userRepository.findAll().stream().map(mapper::toResponseDTO).collect(Collectors.toList());
	}

	@Override
	public void assignRoleToUser(Long userId, Long roleId) {

		// fetch user
		User user = userRepository.findById(userId)
				.orElseThrow(() -> new UserNotFoundException("No Such User is found with id : " + userId));

		// fetch role
		Role role = roleRepository.findById(roleId)
				.orElseThrow(() -> new RoleNotFoundException("Role not found with id :" + roleId));

		if (user.getRoles().contains(role))
			throw new RoleAlreadyExistsException("role already assigned to user");

		// assigning role
		user.getRoles().add(role);

		// save
		userRepository.save(user);
	}
	
	
	@Override
	public UserResponseDTO getCurrentUser() {

	    String email = SecurityUtil.getCurrentLoggedInUsername();

	    User user = userRepository.findByEmail(email)
	            .orElseThrow(() ->
	                    new UserNotFoundException("Logged in user not found"));

	    return mapper.toResponseDTO(user);
	}
}