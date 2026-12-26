package com.vitalcore.application;

import com.vitalcore.domain.Patient;
import com.vitalcore.domain.PatientRepository;
import com.vitalcore.domain.VitalSigns;
import com.vitalcore.domain.VitalSignsRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class VitalSignsServiceTests {

	private final Map<UUID, Patient> patients = new HashMap<>();
	private final Map<UUID, VitalSigns> assessments = new HashMap<>();
	private VitalSignsService vitalSignsService;

	@BeforeEach
	void setUp() {
		PatientRepository patientRepository = mock(PatientRepository.class);
		VitalSignsRepository vitalSignsRepository = mock(VitalSignsRepository.class);
		when(patientRepository.save(any(Patient.class))).thenAnswer(invocation -> {
			Patient patient = invocation.getArgument(0);
			patients.put(patient.getId(), patient);
			return patient;
		});
		when(patientRepository.findById(any(UUID.class))).thenAnswer(invocation ->
				Optional.ofNullable(patients.get(invocation.getArgument(0))));
		when(vitalSignsRepository.save(any(VitalSigns.class))).thenAnswer(invocation -> {
			VitalSigns vitalSigns = invocation.getArgument(0);
			assessments.put(vitalSigns.getId(), vitalSigns);
			return vitalSigns;
		});
		when(vitalSignsRepository.findById(any(UUID.class))).thenAnswer(invocation ->
				Optional.ofNullable(assessments.get(invocation.getArgument(0))));
		vitalSignsService = new VitalSignsService(vitalSignsRepository, patientRepository);
	}

	@Test
	void shouldAssignIdAndSaveAssessmentForExistingPatient() {
		UUID patientId = UUID.randomUUID();
		patients.put(patientId, new Patient(
				patientId, "Maria Silva", "maria@example.com", LocalDate.of(1990, 5, 20),
				"+5511999999999", "Rua das Flores, 123"));

		VitalSigns saved = vitalSignsService.save(createVitalSigns(patientId));

		assertNotNull(saved.getId());
		assertEquals(saved, vitalSignsService.findById(saved.getId()).orElseThrow());
	}

	@Test
	void shouldRejectUnknownPatient() {
		assertThrows(IllegalArgumentException.class,
				() -> vitalSignsService.save(createVitalSigns(UUID.randomUUID())));
	}

	private VitalSigns createVitalSigns(UUID patientId) {
		return new VitalSigns(
				null,
				patientId,
				120,
				80,
				72,
				16,
				36.5,
				98,
				List.of("headache"),
				Instant.parse("2026-12-21T18:11:29Z"));
	}
}
