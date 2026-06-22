package com.htc.bms.service.impl;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import com.htc.bms.dto.request.ProfileRequestDTO;
import com.htc.bms.dto.response.ProfileResponseDTO;
import com.htc.bms.entity.Profile;
import com.htc.bms.entity.User;
import com.htc.bms.exception.DuplicateProfileException;
import com.htc.bms.exception.ProfileNotFoundException;
import com.htc.bms.exception.UserNotFoundException;
import com.htc.bms.mapper.ProfileMapper;
import com.htc.bms.repository.ProfileRepo;
import com.htc.bms.repository.UserRepo;
import com.htc.bms.service.ProfileService;
import com.htc.bms.util.AuthorizationUtil;
import com.htc.bms.util.SecurityUtil;

@Service
public class ProfileServiceImpl implements ProfileService {

	private final ProfileRepo profileRepository;

	private final UserRepo userRepository;

	private final ProfileMapper mapper;

	// Constructor Injection
	public ProfileServiceImpl(ProfileRepo profileRepository, UserRepo userRepository,
			ProfileMapper mapper) {

		this.profileRepository = profileRepository;
		this.userRepository = userRepository;
		this.mapper = mapper;
	}

	// Create Profile
	@Override
	public ProfileResponseDTO createProfile(ProfileRequestDTO requestDTO) {

		// Check User Exists
		User user = userRepository.findById(requestDTO.getUserId())
				.orElseThrow(() -> new UserNotFoundException("User not found with id: " + requestDTO.getUserId()));

		// Check Duplicate Profile
		if (profileRepository.findByUserUserId(requestDTO.getUserId()).isPresent()) {

			throw new DuplicateProfileException("User already has a profile");
		}

		// DTO → Entity
		Profile profile = mapper.toEntity(requestDTO, user);

		Profile savedProfile = profileRepository.save(profile);

		return mapper.toResponseDTO(savedProfile);
	}

	// Get Profile By ID
	@Override
	public ProfileResponseDTO getProfileById(Long profileId) throws AccessDeniedException {

		Profile profile = profileRepository.findById(profileId)
				.orElseThrow(() -> new ProfileNotFoundException("Profile not found with id: " + profileId));

		AuthorizationUtil.validateResourceOwnership(profile.getUser().getEmail(),"You cannot access another user's profile");

		return mapper.toResponseDTO(profile);
	}

	// Get All Profiles
	@Override
	public List<ProfileResponseDTO> getAllProfiles() {

		return profileRepository.findAll().stream().map(mapper::toResponseDTO).collect(Collectors.toList());
	}

	// Update Profile
	@Override
	public ProfileResponseDTO updateProfile(Long profileId, ProfileRequestDTO requestDTO) throws AccessDeniedException {

		Profile profile = profileRepository.findById(profileId)
				.orElseThrow(() -> new ProfileNotFoundException("Profile not found with id: " + profileId));

		AuthorizationUtil.validateResourceOwnership(profile.getUser().getEmail(),"You cannot update another user's profile");
		
		mapper.updateEntity(profile, requestDTO);

		Profile updatedProfile = profileRepository.save(profile);

		return mapper.toResponseDTO(updatedProfile);
	}

	// Delete Profile
	@Override
	@PreAuthorize("hasRole('ADMIN')")
	public void deleteProfile(Long profileId) {

		Profile profile = profileRepository.findById(profileId)
				.orElseThrow(() -> new ProfileNotFoundException("Profile not found with id: " + profileId));

		profileRepository.delete(profile);
	}
	
	@Override
	public ProfileResponseDTO getMyProfile() {

	    String email = SecurityUtil.getCurrentLoggedInUsername();

	    User user = userRepository.findByEmail(email)
	            .orElseThrow(() ->
	                    new UserNotFoundException("Logged in user not found"));

	    Profile profile = profileRepository.findByUserUserId(user.getUserId())
	            .orElseThrow(() ->
	                    new ProfileNotFoundException("Profile not found"));

	    return mapper.toResponseDTO(profile);
	}
	
	
	//profile validation
//	private void validateProfileOwnership(Profile profile) throws AccessDeniedException {
//
//		String loggedInEmail = SecurityUtil.getCurrentLoggedInUsername();
//
//		String ownerEmail = profile.getUser().getEmail();
//
//		boolean isOwner = loggedInEmail.equals(ownerEmail);
//
//		boolean isAdmin = SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream()
//				.anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));
//
//		if (!isOwner && !isAdmin) 
//			throw new AccessDeniedException("You cannot access another user's profile");
//	}
}