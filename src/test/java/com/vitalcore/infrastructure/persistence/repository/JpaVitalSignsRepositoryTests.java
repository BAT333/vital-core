package com.vitalcore.infrastructure.persistence.repository;

import static org.junit.jupiter.api.Assertions.assertAll;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

import com.vitalcore.domain.VitalSigns;
import com.vitalcore.domain.VitalSignsRepository;
import com.vitalcore.vital_core.VitalCoreApplication;
import java.time.Instant;
import java.util.List;
import java.util.UUID;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

@SpringBootTest(classes = VitalCoreApplication.class)
@Transactional
class JpaVitalSignsRepositoryTests {

	private static final UUID VITAL_SIGNS_ID = UUID.fromString("00000000-0000-0000-0000-000000000201");
	private static final UUID SECOND_VITAL_SIGNS_ID = UUID.fromString("00000000-0000-0000-0000-000000000202");
	private static final UUID PATIENT_ID = UUID.fromString("00000000-0000-0000-0000-000000000211");
	private static final UUID SECOND_PATIENT_ID = UUID.fromString("00000000-0000-0000-0000-000000000212");
	private static final UUID UNKNOWN_PATIENT_ID = UUID.fromString("00000000-0000-0000-0000-000000000299");
	private static final UUID UNKNOWN_VITAL_SIGNS_ID = UUID.fromString("00000000-0000-0000-0000-000000000299");

	@Autowired
	private VitalSignsRepository repository;

	@Test
	void shouldSaveAndFindVitalSignsByIdWithAllMappedFields() {
		VitalSigns vitalSigns = createVitalSigns(VITAL_SIGNS_ID, PATIENT_ID);

		VitalSigns savedVitalSigns = repository.save(vitalSigns);

		assertVitalSignsEquals(vitalSigns, savedVitalSigns);
		VitalSigns foundVitalSigns = repository.findById(VITAL_SIGNS_ID).orElseThrow();
		assertVitalSignsEquals(vitalSigns, foundVitalSigns);
	}

	@Test
	void shouldReturnEmptyWhenVitalSignsDoesNotExist() {
		assertTrue(repository.findById(UNKNOWN_VITAL_SIGNS_ID).isEmpty());
	}

	@Test
	void shouldFindVitalSignsByPatientIdAndPreserveSymptomsAndTimestamp() {
		VitalSigns matching = createVitalSigns(VITAL_SIGNS_ID, PATIENT_ID);
		VitalSigns otherPatient = createVitalSigns(
				SECOND_VITAL_SIGNS_ID,
				SECOND_PATIENT_ID,
				118,
				76,
				68,
				14,
				37.1,
				97,
				List.of("dizziness", "fatigue"),
				Instant.parse("2026-12-22T09:30:00Z"));
		repository.save(matching);
		repository.save(otherPatient);

		List<VitalSigns> found = repository.findByPatientId(PATIENT_ID);

		assertEquals(1, found.size());
		assertVitalSignsEquals(matching, found.getFirst());
	}

	@Test
	void shouldReturnEmptyWhenPatientHasNoVitalSigns() {
		repository.save(createVitalSigns(VITAL_SIGNS_ID, PATIENT_ID));

		assertTrue(repository.findByPatientId(UNKNOWN_PATIENT_ID).isEmpty());
	}

	private VitalSigns createVitalSigns(UUID id, UUID patientId) {
		return createVitalSigns(
				id,
				patientId,
				120,
				80,
				72,
				16,
				36.5,
				98,
				List.of("headache", "nausea"),
				Instant.parse("2026-12-21T18:11:29Z"));
	}

	private VitalSigns createVitalSigns(
			UUID id,
			UUID patientId,
			int systolicBloodPressure,
			int diastolicBloodPressure,
			int heartRate,
			int respiratoryRate,
			double temperature,
			double oxygenSaturation,
			List<String> symptoms,
			Instant collectedAt) {
		return new VitalSigns(
				id,
				patientId,
				systolicBloodPressure,
				diastolicBloodPressure,
				heartRate,
				respiratoryRate,
				temperature,
				oxygenSaturation,
				symptoms,
				collectedAt);
	}

	private void assertVitalSignsEquals(VitalSigns expected, VitalSigns actual) {
		assertAll(
				() -> assertEquals(expected.getId(), actual.getId()),
				() -> assertEquals(expected.getPatientId(), actual.getPatientId()),
				() -> assertEquals(expected.getSystolicBloodPressure(), actual.getSystolicBloodPressure()),
				() -> assertEquals(expected.getDiastolicBloodPressure(), actual.getDiastolicBloodPressure()),
				() -> assertEquals(expected.getHeartRate(), actual.getHeartRate()),
				() -> assertEquals(expected.getRespiratoryRate(), actual.getRespiratoryRate()),
				() -> assertEquals(expected.getTemperature(), actual.getTemperature()),
				() -> assertEquals(expected.getOxygenSaturation(), actual.getOxygenSaturation()),
				() -> assertEquals(expected.getSymptoms(), actual.getSymptoms()),
				() -> assertEquals(expected.getCollectedAt(), actual.getCollectedAt()));
	}
}
