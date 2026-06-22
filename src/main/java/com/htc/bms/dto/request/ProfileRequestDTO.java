package com.htc.bms.dto.request;

import java.time.LocalDate;

import com.htc.bms.entity.Gender;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ProfileRequestDTO {

	@NotNull(message = "User ID is required")
	private Long userId;

	@NotBlank(message = "Address is required")
	@Size(max = 200, message = "Address cannot exceed 200 characters")
	private String addressLine1;

	@NotBlank(message = "Phone number is required")				// Indian mobile validation
	@Pattern(regexp = "^[6-9]\\d{9}$", message = "Invalid phone number")
	private String phoneNumber;

	@Past(message = "Date of birth must be in the past")    //Date must be earlier than current date
	private LocalDate dateOfBirth;

	@Size(max = 100, message = "Occupation cannot exceed 100 characters")
	private String occupation;

	@Pattern(regexp = "^[A-Z]{5}[0-9]{4}[A-Z]{1}$", message = "Invalid PAN number") // 10 alpha numeric characters
	private String panNumber;


	private Gender gender;

	@NotBlank(message = "City is required")
	@Size(max = 50)
	private String city;

	@NotBlank(message = "State is required")
	@Size(max = 50)
	private String state;

	@NotBlank(message = "Country is required")
	@Size(max = 50)
	private String country;

	@NotBlank(message = "Postal code is required")
	@Pattern(regexp = "^[0-9]{6}$", message = "Invalid postal code")
	private String postalCode;

}