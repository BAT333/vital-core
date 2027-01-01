package com.vitalcore.domain;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.UUID;

import org.junit.jupiter.api.Test;

class ConsultationTests {

	@Test
	void shouldAssociatePatientDoctorAndVitalSignsAndAllowMutation() {
		Patient patient = new Patient();
		Doctor doctor = new Doctor();
		VitalSigns vitalSigns = new VitalSigns();
		UUID id = UUID.randomUUID();

		Consultation consultation = new Consultation(patient, doctor, vitalSigns);
		consultation.setId(id);

		assertEquals(id, consultation.getId());
		assertSame(patient, consultation.getPatient());
		assertSame(doctor, consultation.getDoctor());
		assertSame(vitalSigns, consultation.getVitalSigns());
	}

	@Test
	void shouldRejectNullReferences() {
		assertThrows(NullPointerException.class,
				() -> new Consultation(null, new Doctor(), new VitalSigns()));
		assertThrows(NullPointerException.class,
				() -> new Consultation(new Patient(), null, new VitalSigns()));
		assertThrows(NullPointerException.class,
				() -> new Consultation(new Patient(), new Doctor(), null));
	}

	@Test
	void shouldRejectNullReferencesWhenMutated() {
		Consultation consultation = new Consultation(new Patient(), new Doctor(), new VitalSigns());

		assertThrows(NullPointerException.class, () -> consultation.setPatient(null));
		assertThrows(NullPointerException.class, () -> consultation.setDoctor(null));
		assertThrows(NullPointerException.class, () -> consultation.setVitalSigns(null));
	}

	@Test
	void shouldNotRequirePatientIdToMatchVitalSignsPatientId() {
		VitalSigns vitalSigns = new VitalSigns();
		vitalSigns.setPatientId(UUID.randomUUID());

		assertDoesNotThrow(() -> new Consultation(new Patient(), new Doctor(), vitalSigns));
	}
}
