package com.htc.bms.util;


import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.core.context.SecurityContextHolder;

public class AuthorizationUtil {

	private AuthorizationUtil() {

	}

	public static void validateResourceOwnership(String ownerEmail, String message) throws AccessDeniedException {

		String loggedInEmail = SecurityUtil.getCurrentLoggedInUsername();

		boolean isOwner = loggedInEmail.equals(ownerEmail);

		boolean isAdmin = SecurityContextHolder.getContext().getAuthentication().getAuthorities().stream()
				.anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));

		if (!isOwner && !isAdmin) 
			throw new AccessDeniedException(message);
	}

	public static boolean isAdmin() {

		return SecurityContextHolder.getContext()
				.getAuthentication()
				.getAuthorities().stream()
				.anyMatch(auth -> auth.getAuthority().equals("ROLE_ADMIN"));
	}
}