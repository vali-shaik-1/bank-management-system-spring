package com.htc.bms.dto.request;

import com.htc.bms.validation.annotation.ValidEmailHTC;
import com.htc.bms.validation.annotation.ValidPassword;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


public class UserRequestDTO {
	
	@NotBlank(message="first name is required")
	private String firstName;

	@NotBlank(message="last name is required")
	private String lastName;
	
	@NotBlank(message="must have email")
	@Email(message="invalid email format")
	@ValidEmailHTC
	private String email;
	
	@NotBlank(message="must have password")
	@Size(min=3,message = "password must contain at least 3 chars")
	@ValidPassword
	private String password;

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}
	
	
	
}
