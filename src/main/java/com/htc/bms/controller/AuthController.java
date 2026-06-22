package com.htc.bms.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;

import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UsernameNotFoundException;

import org.springframework.transaction.annotation.Transactional;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.htc.bms.dto.request.LoginRequestDTO;
import com.htc.bms.dto.response.ApiResponseDTO;
import com.htc.bms.entity.Token;
import com.htc.bms.entity.User;
import com.htc.bms.repository.TokenRepository;
import com.htc.bms.repository.UserRepo;
import com.htc.bms.security.JwtUtil;

import jakarta.servlet.http.HttpServletRequest;

@RestController
@RequestMapping("/api/v1/auth")
public class AuthController {

	@Autowired
	private JwtUtil jwtUtil;

	@Autowired
	private AuthenticationManager authenticationManager;

	@Autowired
	private TokenRepository tokenRepository;

	@Autowired
	private UserRepo userRepository;

	// SAVE TOKEN
	private void saveUserToken(User user, String jwtToken) {
		Token token = Token.builder().user(user).jwtToken(jwtToken).expired(false).revoked(false).build();

		tokenRepository.save(token);
	}

	// REVOKE OLD TOKENS
	private void revokeAllUserTokens(User user) {
		List<Token> validTokens = tokenRepository.findAllValidTokensByUser(user.getUserId());
		if (validTokens.isEmpty())
			return;

		validTokens.forEach(token -> {
			token.setExpired(true);
			token.setRevoked(true);
		});
		tokenRepository.saveAll(validTokens);
	}

	// LOGIN API
	@PostMapping("/login")
	@Transactional
	public ResponseEntity<ApiResponseDTO<String>> login(@RequestBody LoginRequestDTO requestDTO) {
		Authentication authentication = authenticationManager
				.authenticate(new UsernamePasswordAuthenticationToken(requestDTO.getEmail(), requestDTO.getPassword()));

		// FETCH USER
		User user = userRepository.findByEmail(requestDTO.getEmail())
				.orElseThrow(() -> new UsernameNotFoundException("User not found"));

		// REVOKE OLD TOKENS
		revokeAllUserTokens(user);

		// GENERATE NEW JWT
		String jwtToken = jwtUtil.generateToken(authentication.getName());

		// SAVE NEW TOKEN
		saveUserToken(user, jwtToken);

		// RESPONSE
		ApiResponseDTO<String> response = ApiResponseDTO.<String>builder().statusCode(HttpStatus.OK.value())
				.message("Login Successful").data(jwtToken).build();

		return ResponseEntity.ok(response);
	}

	/*
	 * @PostMapping("/logout")
	 * 
	 * @Transactional public ResponseEntity<ApiResponseDTO<String>>
	 * logout(HttpServletRequest request) {
	 * 
	 * String authHeader = request.getHeader("Authorization"); if (authHeader ==
	 * null || !authHeader.startsWith("Bearer ")) { ApiResponseDTO<String> response
	 * = ApiResponseDTO.<String>builder()
	 * .statusCode(HttpStatus.BAD_REQUEST.value()).
	 * message("Authorization header missing").data(null) .build(); return
	 * ResponseEntity.badRequest().body(response); }
	 * 
	 * String jwtToken = authHeader.substring(7); Token storedToken =
	 * tokenRepository.findByJwtToken(jwtToken).orElse(null); if (storedToken !=
	 * null) { storedToken.setExpired(true); storedToken.setRevoked(true);
	 * tokenRepository.save(storedToken); }
	 * 
	 * ApiResponseDTO<String> response =
	 * ApiResponseDTO.<String>builder().statusCode(HttpStatus.OK.value())
	 * .message("Logout successful").data(null).build();
	 * 
	 * return ResponseEntity.ok(response); }
	 */
}