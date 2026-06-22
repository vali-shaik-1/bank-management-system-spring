package com.htc.bms.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class BranchRequestDTO {

	@NotBlank(message ="required branch name")
	private String branchName;
	
	@Pattern(message = "Invalid Ifsc code format", regexp = "^[A-Z]{4}0[A-Z0-9]{6}$") // 11 CHARACTER-ALPHANUMERIC
	private String ifscCode;
	
	@NotBlank(message="Location is required")
	@Size(min=3,max=100)
	private String location;
}
