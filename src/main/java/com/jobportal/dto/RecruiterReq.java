package com.jobportal.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public record RecruiterReq(
		@NotBlank(message = "Name requrired")
		String name,
		@NotBlank(message = "company requrired")
		String company,
		@NotBlank(message = "email requrired")
		 @Email(message = "Invalid email format")
		String email,
		@NotBlank(message = "password requrired")
		String password) {

}
