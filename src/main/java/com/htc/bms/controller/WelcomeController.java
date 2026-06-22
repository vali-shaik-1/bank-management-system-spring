package com.htc.bms.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletRequest;

@RestController
public class WelcomeController {

	@GetMapping("/")
	public String getWelcome(HttpServletRequest req) {
		return "Homepage "+req.getSession().getId();
	}
}
