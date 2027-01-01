package com.vitalcore.application;

import com.vitalcore.domain.Consultation;
import com.vitalcore.domain.ConsultationRepository;
import com.vitalcore.domain.Doctor;
import com.vitalcore.domain.DoctorRepository;
import com.vitalcore.domain.Patient;
import com.vitalcore.domain.PatientRepository;
import com.vitalcore.domain.VitalSigns;
import com.vitalcore.domain.VitalSignsRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.Instant;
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

class ConsultationServiceTests {

	private final Map<UUID, Patient> patients = new HashMap<>();
	private final Map<UUID, Doctor> doctors = new HashMap<>();
	private final Map<UUID, VitalSigns> vitalSigns = new HashMap<>();
	private final Map<UUID, Consultation> consultations = new HashMap<>();
	private ConsultationService consultationService;

	@BeforeEach
	void setUp() {
		PatientRepository patientRepository = mock(PatientRepository.class);
		DoctorRepository doctorRepository = mock(DoctorRepository.class);
		VitalSignsRepository vitalSignsRepository = mock(VitalSignsRepository.class);
		ConsultationRepository consultationRepository = mock(ConsultationRepository.class);

		when(patientRepository.findById(any(UUID.class))).thenAnswer(invocation ->
				Optional.ofNullable(patients.get(invocation.getArgument(0))));
		when(doctorRepository.findById(any(UUID.class))).thenAnswer(invocation ->
				Optional.ofNullable(doctors.get(invocation.getArgument(0))));
		when(vitalSignsRepository.findById(any(UUID.class))).thenAnswer(invocation ->
				Optional.ofNullable(vitalSigns.get(invocation.getArgument(0))));
		when(consultationRepository.save(any(Consultation.class))).thenAnswer(invocation -> {
			Consultation consultation = invocation.getArgument(0);
			consultations.put(consultation.getId(), consultation);
			return consultation;
		});
		when(consultationRepository.findById(any(UUID.class))).thenAnswer(invocation ->
				Optional.ofNullable(consultations.get(invocation.getArgument(0))));
		when(consultationRepository.findAll()).thenAnswer(invocation -> List.copyOf(consultations.values()));

		consultationService = new ConsultationService(
				consultationRepository,
				patientRepository,
				doctorRepository,
				vitalSignsRepository);
	}

	@Test
	void shouldResolveReferencesAssignIdSaveAndFindConsultation() {
		UUID patientId = UUID.randomUUID();
		UUID doctorId = UUID.randomUUID();
		UUID vitalSignsId = UUID.randomUUID();
		patients.put(patientId, new Patient());
		patients.get(patientId).setId(patientId);
		doctors.put(doctorId, new Doctor());
		doctors.get(doctorId).setId(doctorId);
		vitalSigns.put(vitalSignsId, createVitalSigns(vitalSignsId, patientId));

		Consultation saved = consultationService.save(patientId, doctorId, vitalSignsId);

		assertNotNull(saved.getId());
		assertEquals(saved, consultationService.findById(saved.getId()).orElseThrow());
		assertEquals(List.of(saved), consultationService.findAll());
	}

	@Test
	void shouldRejectUnknownPatient() {
		assertThrows(IllegalArgumentException.class,
				() -> consultationService.save(UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID()));
	}

	@Test
	void shouldRejectUnknownDoctor() {
		UUID patientId = UUID.randomUUID();
		patients.put(patientId, new Patient());
		patients.get(patientId).setId(patientId);

		assertThrows(IllegalArgumentException.class,
				() -> consultationService.save(patientId, UUID.randomUUID(), UUID.randomUUID()));
	}

	@Test
	void shouldRejectUnknownVitalSigns() {
		UUID patientId = UUID.randomUUID();
		UUID doctorId = UUID.randomUUID();
		patients.put(patientId, new Patient());
		patients.get(patientId).setId(patientId);
		doctors.put(doctorId, new Doctor());
		doctors.get(doctorId).setId(doctorId);

		assertThrows(IllegalArgumentException.class,
				() -> consultationService.save(patientId, doctorId, UUID.randomUUID()));
	}

	private VitalSigns createVitalSigns(UUID id, UUID patientId) {
		return new VitalSigns(
				id,
				patientId,
				120,
				80,
				72,
				16,
				36.5,
				98,
				List.of(),
				Instant.parse("2026-12-21T18:11:29Z"));
	}
}
