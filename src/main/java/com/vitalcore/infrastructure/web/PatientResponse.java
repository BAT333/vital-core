package com.vitalcore.infrastructure.web;

import com.vitalcore.domain.Patient;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDate;
import java.util.UUID;

@Schema(description = "Patient representation returned by the API.")
public record PatientResponse(
		UUID id,
		String fullName,
		String email,
		LocalDate birthDate,
		String phone,
		String address
) {
	public static PatientResponse from(Patient patient) {
		return new PatientResponse(
				patient.getId(),
				patient.getFullName(),
				patient.getEmail(),
				patient.getBirthDate(),
				patient.getPhone(),
				patient.getAddress()
		);
	}
}
