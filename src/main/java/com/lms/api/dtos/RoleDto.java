package com.lms.api.dtos;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.Pattern;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoleDto {

	private Long roleId;

	@NotBlank(message = "Role name is required")
	@Pattern(regexp = "^ROLE_[A-Z]+(_[A-Z]+)*$", message = "Role name must start with 'ROLE_' and contain uppercase letters and underscores")
	private String roleName;

	// getters and setters
}
