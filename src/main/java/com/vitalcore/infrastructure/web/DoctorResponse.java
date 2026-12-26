package com.vitalcore.infrastructure.web;

import com.vitalcore.domain.Doctor;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.UUID;

@Schema(description = "Doctor representation returned by the API.")
public record DoctorResponse(
		@Schema(description = "Doctor UUID.", format = "uuid",
				requiredMode = Schema.RequiredMode.REQUIRED) UUID id,
		@Schema(description = "Doctor full name.",
				requiredMode = Schema.RequiredMode.REQUIRED) String fullName,
		@Schema(description = "Doctor CRM registration.",
				requiredMode = Schema.RequiredMode.REQUIRED) String crm,
		@Schema(description = "Doctor specialty.",
				requiredMode = Schema.RequiredMode.REQUIRED) String specialty,
		@Schema(description = "Doctor phone number.",
				requiredMode = Schema.RequiredMode.REQUIRED) String phone,
		@Schema(description = "Doctor email address.", format = "email",
				requiredMode = Schema.RequiredMode.REQUIRED) String email) {
	public static DoctorResponse from(Doctor doctor) {
		return new DoctorResponse(
				doctor.getId(),
				doctor.getFullName(),
				doctor.getCrm(),
				doctor.getSpecialty(),
				doctor.getPhone(),
				doctor.getEmail());
	}
}
