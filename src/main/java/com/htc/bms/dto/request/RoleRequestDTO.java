package com.htc.bms.dto.request;

import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class RoleRequestDTO {

	@NotBlank(message="required roleName")
	private String roleName;
	
	@NotBlank(message="required description")
	private String description;
}
