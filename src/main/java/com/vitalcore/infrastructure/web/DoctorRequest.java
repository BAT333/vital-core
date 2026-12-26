package com.vitalcore.infrastructure.web;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "Data used to create or replace a doctor.")
public record DoctorRequest(
		@Schema(description = "Doctor full name.", example = "Ana Souza",
				requiredMode = Schema.RequiredMode.REQUIRED, maxLength = 255)
		@NotBlank @Size(max = 255) String fullName,

		@Schema(description = "Doctor CRM registration.", example = "CRM/SP 123456",
				requiredMode = Schema.RequiredMode.REQUIRED, maxLength = 50)
		@NotBlank @Size(max = 50) String crm,

		@Schema(description = "Doctor specialty.", example = "Cardiology",
				requiredMode = Schema.RequiredMode.REQUIRED, maxLength = 255)
		@NotBlank @Size(max = 255) String specialty,

		@Schema(description = "Doctor phone number.", example = "+5511999999999",
				requiredMode = Schema.RequiredMode.REQUIRED, maxLength = 50)
		@NotBlank @Size(max = 50) String phone,

		@Schema(description = "Doctor email address.", example = "ana.souza@example.com",
				format = "email", requiredMode = Schema.RequiredMode.REQUIRED, maxLength = 255)
		@NotBlank @Email @Size(max = 255) String email
) {
}
