package com.htc.bms.service;


import java.util.List;

import com.htc.bms.dto.request.ProfileRequestDTO;
import com.htc.bms.dto.response.ProfileResponseDTO;

public interface ProfileService {

	ProfileResponseDTO createProfile(ProfileRequestDTO requestDTO);

	ProfileResponseDTO updateProfile(Long profileId, ProfileRequestDTO requestDTO) ;

	void deleteProfile(Long profileId);

	ProfileResponseDTO getProfileById(Long profileId);

	List<ProfileResponseDTO> getAllProfiles();
	
	ProfileResponseDTO getMyProfile();
	
//	Profile saveProfile(Profile profile);
//
//	Profile updateProfile(long id, Profile profile);
//
//	boolean deleteProfile(long id);
//
//	Optional<Profile> getProfileById(long id);
//
//	List<Profile> getAllProfiles();
}
