package com.htc.bms.controller;

import org.springframework.beans.factory.annotation.Autowired;

import org.springframework.http.ResponseEntity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import org.springframework.web.bind.annotation.RestController;

import com.htc.bms.service.EmailService;

@RestController
@RequestMapping("/api/v1/email")
public class EmailTestController {

	@Autowired
	private EmailService emailService;

	@GetMapping("/test")
	public ResponseEntity<String> testEmail() {

		emailService.sendEmail(

				"trng_testuser25@htcindia.in",
				"Spring Bank Test Mail",
				"Email service working successfully");

		return ResponseEntity.ok("Email Sent Successfully");
	}
	
	@PostMapping("/send")
	public String sendMail() {

	    emailService.sendEmail(
	            "trng_testuser25@htcindia.in",
	            "Spring Bank",
	            "Email service working");

	    return "Mail Sent Successfully";
	}
}