package com.vitalcore.application;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import com.vitalcore.domain.Patient;
import com.vitalcore.domain.PatientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class PatientServiceTests {

	private PatientService patientService;
	private final Map<UUID, Patient> patients = new HashMap<>();

	@BeforeEach
	void setUp() {
		PatientRepository repository = mock(PatientRepository.class);
		when(repository.save(any(Patient.class))).thenAnswer(invocation -> {
			Patient patient = invocation.getArgument(0);
			patients.put(patient.getId(), patient);
			return patient;
		});
		when(repository.findById(any(UUID.class))).thenAnswer(invocation ->
				java.util.Optional.ofNullable(patients.get(invocation.getArgument(0))));
		when(repository.findAll()).thenAnswer(invocation -> new java.util.ArrayList<>(patients.values()));
		org.mockito.Mockito.doAnswer(invocation -> {
			patients.remove(invocation.getArgument(0));
			return null;
		}).when(repository).deleteById(any(UUID.class));
		patientService = new PatientService(repository);
	}

	@Test
	void shouldAssignIdAndSavePatientWithoutId() {
		Patient patient = createPatient(null);

		Patient savedPatient = patientService.save(patient);

		assertNotNull(savedPatient.getId());
		assertSame(patient, savedPatient);
		assertTrue(patientService.findById(savedPatient.getId()).isPresent());
	}

	@Test
	void shouldPreserveProvidedIdWhenSavingPatient() {
		UUID id = UUID.randomUUID();
		Patient patient = createPatient(id);

		Patient savedPatient = patientService.save(patient);

		assertEquals(id, savedPatient.getId());
	}

	@Test
	void shouldFindPatientById() {
		Patient savedPatient = patientService.save(createPatient(UUID.randomUUID()));

		assertSame(savedPatient, patientService.findById(savedPatient.getId()).orElseThrow());
	}

	@Test
	void shouldReturnEmptyWhenPatientDoesNotExist() {
		assertTrue(patientService.findById(UUID.randomUUID()).isEmpty());
	}

	@Test
	void shouldListSavedPatients() {
		patientService.save(createPatient(UUID.randomUUID()));
		patientService.save(createPatient(UUID.randomUUID()));

		assertEquals(2, patientService.findAll().size());
	}

	@Test
	void shouldDeletePatientById() {
		Patient savedPatient = patientService.save(createPatient(UUID.randomUUID()));

		patientService.deleteById(savedPatient.getId());

		assertFalse(patientService.findById(savedPatient.getId()).isPresent());
	}

	private Patient createPatient(UUID id) {
		return new Patient(
				id,
				"Maria Silva",
				"maria.silva@example.com",
				LocalDate.of(1990, 5, 20),
				"+5511999999999",
				"Rua das Flores, 123");
	}
}
