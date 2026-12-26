package com.vitalcore.infrastructure.persistence.repository;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.vitalcore.domain.Patient;
import com.vitalcore.domain.PatientRepository;
import com.vitalcore.vital_core.VitalCoreApplication;
import java.time.LocalDate;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest(classes = VitalCoreApplication.class)
@Transactional
class JpaPatientRepositoryTests {

	private static final UUID PATIENT_ID = UUID.fromString("00000000-0000-0000-0000-000000000101");
	private static final UUID SECOND_PATIENT_ID = UUID.fromString("00000000-0000-0000-0000-000000000102");
	private static final UUID UNKNOWN_PATIENT_ID = UUID.fromString("00000000-0000-0000-0000-000000000199");

	@Autowired
	private PatientRepository repository;

	@Test
	void shouldSaveAndFindPatientByIdWithAllMappedFields() {
		Patient patient = createPatient(PATIENT_ID);

		repository.save(patient);

		Patient foundPatient = repository.findById(PATIENT_ID).orElseThrow();
		assertPatientEquals(patient, foundPatient);
	}

	@Test
	void shouldReturnEmptyWhenPatientDoesNotExist() {
		assertTrue(repository.findById(UNKNOWN_PATIENT_ID).isEmpty());
	}

	@Test
	void shouldListAllSavedPatients() {
		repository.save(createPatient(PATIENT_ID));
		repository.save(createPatient(
				SECOND_PATIENT_ID,
				"Joao Souza",
				"joao.souza@example.com",
				LocalDate.of(1985, 8, 14),
				"+5511888888888",
				"Avenida Paulista, 456"));

		assertEquals(2, repository.findAll().size());
	}

	@Test
	void shouldReplacePatientWhenSameIdIsSaved() {
		Patient originalPatient = createPatient(PATIENT_ID);
		Patient replacementPatient = createPatient(
				PATIENT_ID,
				"Maria de Souza",
				"maria.desouza@example.com",
				LocalDate.of(1992, 11, 3),
				"+5511777777777",
				"Rua Nova, 789");

		repository.save(originalPatient);
		repository.save(replacementPatient);

		assertEquals(1, repository.findAll().size());
		assertPatientEquals(replacementPatient, repository.findById(PATIENT_ID).orElseThrow());
	}

	@Test
	void shouldDeletePatientById() {
		repository.save(createPatient(PATIENT_ID));

		repository.deleteById(PATIENT_ID);

		assertFalse(repository.findById(PATIENT_ID).isPresent());
	}

	private Patient createPatient(UUID id) {
		return createPatient(
				id,
				"Maria Silva",
				"maria.silva@example.com",
				LocalDate.of(1990, 5, 20),
				"+5511999999999",
				"Rua das Flores, 123");
	}

	private Patient createPatient(
			UUID id,
			String fullName,
			String email,
			LocalDate birthDate,
			String phone,
			String address) {
		return new Patient(id, fullName, email, birthDate, phone, address);
	}

	private void assertPatientEquals(Patient expected, Patient actual) {
		assertAll(
				() -> assertEquals(expected.getId(), actual.getId()),
				() -> assertEquals(expected.getFullName(), actual.getFullName()),
				() -> assertEquals(expected.getEmail(), actual.getEmail()),
				() -> assertEquals(expected.getBirthDate(), actual.getBirthDate()),
				() -> assertEquals(expected.getPhone(), actual.getPhone()),
				() -> assertEquals(expected.getAddress(), actual.getAddress()));
	}
}
