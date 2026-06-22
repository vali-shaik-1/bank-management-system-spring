package com.htc.bms.mapper;

import org.springframework.stereotype.Component;

import com.htc.bms.dto.request.UserRequestDTO;
import com.htc.bms.dto.response.UserResponseDTO;
import com.htc.bms.entity.User;

@Component
public class UserMapper {

	// DTO → Entity
	public User toEntity(UserRequestDTO requestDTO) {

		User user = new User();

		user.setFirstName(requestDTO.getFirstName());

		user.setLastName(requestDTO.getLastName());

		user.setEmail(requestDTO.getEmail());

		user.setPassword(requestDTO.getPassword());

		return user;
	}

	// Update Existing Entity
	public void updateEntity(User user, UserRequestDTO requestDTO) {

		user.setFirstName(requestDTO.getFirstName());

		user.setLastName(requestDTO.getLastName());

		user.setEmail(requestDTO.getEmail());

		user.setPassword(requestDTO.getPassword());
	}

	// Entity → ResponseDTO
	public UserResponseDTO toResponseDTO(User user) {

		UserResponseDTO responseDTO = new UserResponseDTO();

		responseDTO.setUserId(user.getUserId());

		responseDTO.setFirstName(user.getFirstName());

		responseDTO.setLastName(user.getLastName());

		responseDTO.setEmail(user.getEmail());

		return responseDTO;
	}
}