package com.htc.bms.mapper;

import org.springframework.stereotype.Component;

import com.htc.bms.dto.request.ProfileRequestDTO;
import com.htc.bms.dto.response.ProfileResponseDTO;
import com.htc.bms.entity.Profile;
import com.htc.bms.entity.User;

@Component
public class ProfileMapper {

	// DTO → Entity
	public Profile toEntity(ProfileRequestDTO requestDTO, User user) {

		Profile profile = new Profile();

		profile.setUser(user);

		profile.setAddressLine(requestDTO.getAddressLine1());

		profile.setPhoneNumber(requestDTO.getPhoneNumber());

		profile.setDob(requestDTO.getDateOfBirth());

		profile.setOccupation(requestDTO.getOccupation());

		profile.setPanNumber(requestDTO.getPanNumber());

		profile.setGender(requestDTO.getGender());

		profile.setCity(requestDTO.getCity());

		profile.setState(requestDTO.getState());

		profile.setCountry(requestDTO.getCountry());

		profile.setPostalCode(requestDTO.getPostalCode());

		return profile;
	}

	// Update Existing Entity
	public void updateEntity(Profile profile, ProfileRequestDTO requestDTO) {

		profile.setAddressLine(requestDTO.getAddressLine1());

		profile.setPhoneNumber(requestDTO.getPhoneNumber());

		profile.setDob(requestDTO.getDateOfBirth());

		profile.setOccupation(requestDTO.getOccupation());

		profile.setPanNumber(requestDTO.getPanNumber());

		profile.setGender(requestDTO.getGender());

		profile.setCity(requestDTO.getCity());

		profile.setState(requestDTO.getState());

		profile.setCountry(requestDTO.getCountry());

		profile.setPostalCode(requestDTO.getPostalCode());
	}

	// Entity → ResponseDTO
	public ProfileResponseDTO toResponseDTO(Profile profile) {

		ProfileResponseDTO responseDTO = new ProfileResponseDTO();

		responseDTO.setProfileId(profile.getProfileId());

		responseDTO.setUserId(profile.getUser().getUserId());

		responseDTO.setAddressLine1(profile.getAddressLine());

		responseDTO.setPhoneNumber(profile.getPhoneNumber());

		responseDTO.setDateOfBirth(profile.getDob());

		responseDTO.setOccupation(profile.getOccupation());

		responseDTO.setPanNumber(profile.getPanNumber());

		responseDTO.setGender(profile.getGender());

		responseDTO.setCity(profile.getCity());

		responseDTO.setState(profile.getState());

		responseDTO.setCountry(profile.getCountry());

		responseDTO.setPostalCode(profile.getPostalCode());

		responseDTO.setKycVerified(profile.getKycVerified());

		return responseDTO;
	}
}