package com.htc.bms.security;

import java.security.Key;

import java.util.Date;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.htc.bms.service.impl.CustomUserDetailService;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

	@Autowired
	private CustomUserDetailService customUserDetailService;

	// Secret key
	private static final String SECRET_KEY = "springbankingsystemsecurityjwtsecretkey123456";

	// Generate signing key
	private Key getSigningKey() {
		return Keys.hmacShaKeyFor(SECRET_KEY.getBytes());
	}

	// Generate token
	public String generateToken(String email) {

		UserDetails userDetails = customUserDetailService.loadUserByUsername(email);

		List<String> roles = userDetails.getAuthorities().stream().map(authority -> authority.getAuthority())
				.collect(Collectors.toList());

		return Jwts.builder()
				.setSubject(userDetails.getUsername())
				.claim("roles", roles).setIssuedAt(new Date())
				.setExpiration(new Date(System.currentTimeMillis() + 1000 * 60 * 60))
				.signWith(getSigningKey(), SignatureAlgorithm.HS256)
				.compact();
	}

	
	
	// Validate token
	public boolean isTokenValid(String token, UserDetails userDetails) {
		String extractedEmail = extractUsername(token);
		return extractedEmail.equals(userDetails.getUsername()) && !isTokenExpired(token);
	}

	// Check expiration
	private boolean isTokenExpired(String token) {
		return extractAllClaims(token).getExpiration().before(new Date());
	}

	// Extract claims
	private Claims extractAllClaims(String token) {
		return Jwts.parserBuilder()
				.setSigningKey(getSigningKey())
				.build()
				.parseClaimsJws(token)
				.getBody();
	}

	// Extract email
	public String extractUsername(String token) {
		return extractClaim(token, Claims::getSubject);
	}

	public Date extractExpiration(String token) {
		return extractClaim(token, Claims::getExpiration);
	}

	public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
	}
}