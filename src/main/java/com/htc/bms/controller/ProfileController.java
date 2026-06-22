package com.htc.bms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.htc.bms.dto.request.ProfileRequestDTO;
import com.htc.bms.dto.response.ProfileResponseDTO;
import com.htc.bms.service.ProfileService;
import com.htc.bms.service.impl.ProfileServiceImpl;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/v1/profiles")
public class ProfileController {

	@Autowired
	private ProfileServiceImpl profileService;

	@GetMapping("/me")
	public ResponseEntity<ProfileResponseDTO> getMyProfile() {

		return ResponseEntity.ok(profileService.getMyProfile());
	}

	// Create Profile
	@PostMapping
	public ResponseEntity<ProfileResponseDTO> createProfile(@Valid @RequestBody ProfileRequestDTO requestDTO) {

		ProfileResponseDTO responseDTO = profileService.createProfile(requestDTO);

		return new ResponseEntity<>(responseDTO, HttpStatus.CREATED);
	}

	// Get Profile By ID
	@GetMapping("/{profileId}")
	public ResponseEntity<ProfileResponseDTO> getProfileById(@PathVariable Long profileId) {

		ProfileResponseDTO responseDTO = profileService.getProfileById(profileId);

		return ResponseEntity.ok(responseDTO);
	}

	// Get All Profiles
	@GetMapping
	public ResponseEntity<List<ProfileResponseDTO>> getAllProfiles() {

		List<ProfileResponseDTO> profiles = profileService.getAllProfiles();

		return ResponseEntity.ok(profiles);
	}

	// Update Profile
	@PutMapping("/{profileId}")
	public ResponseEntity<ProfileResponseDTO> updateProfile(@PathVariable Long profileId,

			@Valid @RequestBody ProfileRequestDTO requestDTO) {

		ProfileResponseDTO responseDTO = profileService.updateProfile(profileId, requestDTO);

		return ResponseEntity.ok(responseDTO);
	}

	// Delete Profile
	@DeleteMapping("/{profileId}")
	public ResponseEntity<Void> deleteProfile(@PathVariable Long profileId) {

		profileService.deleteProfile(profileId);

		return ResponseEntity.noContent().build();
	}
}