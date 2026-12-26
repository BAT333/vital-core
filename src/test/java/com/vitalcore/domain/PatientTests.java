package com.vitalcore.domain;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertAll;

import java.time.LocalDate;
import java.util.UUID;

import org.junit.jupiter.api.Test;

class PatientTests {

	private static final UUID PATIENT_ID = UUID.fromString("123e4567-e89b-12d3-a456-426614174000");

	@Test
	void shouldExposeValuesAssignedThroughSetters() {
		Patient patient = new Patient();
		LocalDate birthDate = LocalDate.of(1990, 5, 20);

		patient.setId(PATIENT_ID);
		patient.setFullName("Maria Silva");
		patient.setEmail("maria.silva@example.com");
		patient.setBirthDate(birthDate);
		patient.setPhone("+5511999999999");
		patient.setAddress("Rua das Flores, 123");

		assertAll(
				"Patient values assigned through setters",
				() -> assertEquals(PATIENT_ID, patient.getId(), "id"),
				() -> assertEquals("Maria Silva", patient.getFullName(), "fullName"),
				() -> assertEquals("maria.silva@example.com", patient.getEmail(), "email"),
				() -> assertEquals(birthDate, patient.getBirthDate(), "birthDate"),
				() -> assertEquals("+5511999999999", patient.getPhone(), "phone"),
				() -> assertEquals("Rua das Flores, 123", patient.getAddress(), "address"));
	}

	@Test
	void shouldExposeValuesAssignedThroughConstructor() {
		LocalDate birthDate = LocalDate.of(1990, 5, 20);
		Patient patient = new Patient(
				PATIENT_ID,
				"Maria Silva",
				"maria.silva@example.com",
				birthDate,
				"+5511999999999",
				"Rua das Flores, 123");

		assertAll(
				"Patient values assigned through constructor",
				() -> assertEquals(PATIENT_ID, patient.getId(), "id"),
				() -> assertEquals("Maria Silva", patient.getFullName(), "fullName"),
				() -> assertEquals("maria.silva@example.com", patient.getEmail(), "email"),
				() -> assertEquals(birthDate, patient.getBirthDate(), "birthDate"),
				() -> assertEquals("+5511999999999", patient.getPhone(), "phone"),
				() -> assertEquals("Rua das Flores, 123", patient.getAddress(), "address"));
	}
}
