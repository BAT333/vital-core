package com.vitalcore.infrastructure.persistence.repository;

import com.vitalcore.domain.Consultation;
import com.vitalcore.domain.ConsultationRepository;
import com.vitalcore.domain.Doctor;
import com.vitalcore.domain.DoctorRepository;
import com.vitalcore.domain.Patient;
import com.vitalcore.domain.PatientRepository;
import com.vitalcore.domain.VitalSigns;
import com.vitalcore.domain.VitalSignsRepository;
import com.vitalcore.vital_core.VitalCoreApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@SpringBootTest(classes = VitalCoreApplication.class)
@Transactional
class JpaConsultationRepositoryTests {

	private static final UUID CONSULTATION_ID = UUID.fromString("00000000-0000-0000-0000-000000000301");
	private static final UUID PATIENT_ID = UUID.fromString("00000000-0000-0000-0000-000000000311");
	private static final UUID DOCTOR_ID = UUID.fromString("00000000-0000-0000-0000-000000000321");
	private static final UUID VITAL_SIGNS_ID = UUID.fromString("00000000-0000-0000-0000-000000000331");

	@Autowired
	private ConsultationRepository consultationRepository;

	@Autowired
	private PatientRepository patientRepository;

	@Autowired
	private DoctorRepository doctorRepository;

	@Autowired
	private VitalSignsRepository vitalSignsRepository;

	@Test
	void shouldSaveFindByIdAndFindAllWithCompleteMapping() {
		Patient patient = patientRepository.save(createPatient());
		Doctor doctor = doctorRepository.save(createDoctor());
		VitalSigns vitalSigns = vitalSignsRepository.save(createVitalSigns(patient.getId()));
		Consultation consultation = new Consultation(
				CONSULTATION_ID,
				patient,
				doctor,
				vitalSigns);

		Consultation saved = consultationRepository.save(consultation);

		assertConsultationEquals(consultation, saved);
		assertConsultationEquals(consultation, consultationRepository.findById(CONSULTATION_ID).orElseThrow());
		assertEquals(1, consultationRepository.findAll().size());
	}

	@Test
	void shouldReturnEmptyWhenConsultationDoesNotExist() {
		assertTrue(consultationRepository.findById(UUID.randomUUID()).isEmpty());
	}

	private Patient createPatient() {
		return new Patient(
				PATIENT_ID,
				"Maria Silva",
				"maria@example.com",
				LocalDate.of(1990, 5, 20),
				"+5511999999999",
				"Rua das Flores, 123");
	}

	private Doctor createDoctor() {
		return new Doctor(
				DOCTOR_ID,
				"Joao Souza",
				"123456",
			 "Cardiology",
				"+5511888888888",
				"joao@example.com");
	}

	private VitalSigns createVitalSigns(UUID patientId) {
		return new VitalSigns(
				VITAL_SIGNS_ID,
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

	private void assertConsultationEquals(Consultation expected, Consultation actual) {
		assertEquals(expected.getId(), actual.getId());
		assertEquals(expected.getPatient().getId(), actual.getPatient().getId());
		assertEquals(expected.getDoctor().getId(), actual.getDoctor().getId());
		assertEquals(expected.getVitalSigns().getId(), actual.getVitalSigns().getId());
	}
}
