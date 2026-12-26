package com.vitalcore.infrastructure.web;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;

@Schema(description = "Data used to create or replace a patient.")
public record PatientRequest(
		@Schema(description = "Patient full name.", example = "Maria Silva")
		@NotBlank @Size(max = 255) String fullName,

		@Schema(description = "Patient email address.", example = "maria.silva@example.com")
		@NotBlank @Email @Size(max = 255) String email,

		@Schema(description = "Patient birth date.", example = "1990-05-20")
		@PastOrPresent LocalDate birthDate,

		@Schema(description = "Patient phone number.", example = "+5511999999999")
		@NotBlank @Size(max = 50) String phone,

		@Schema(description = "Patient address.", example = "Rua das Flores, 123")
		@NotBlank @Size(max = 255) String address
) {
}
