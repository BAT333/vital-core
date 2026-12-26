package com.vitalcore.infrastructure.persistence.repository;

import com.vitalcore.domain.Doctor;
import com.vitalcore.domain.DoctorRepository;
import com.vitalcore.vital_core.VitalCoreApplication;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

@SpringBootTest(classes = VitalCoreApplication.class)
@Transactional
class JpaDoctorRepositoryTests {

	private static final UUID DOCTOR_ID = UUID.fromString("00000000-0000-0000-0000-000000000201");

	@Autowired
	private DoctorRepository repository;

	@Test
	void shouldSaveFindAndDeleteDoctor() {
		Doctor doctor = new Doctor(
				DOCTOR_ID,
				"Ana Souza",
				"CRM/SP 123456",
				"Cardiology",
				"+5511999999999",
				"ana.souza@example.com");

		repository.save(doctor);

		Doctor foundDoctor = repository.findById(DOCTOR_ID).orElseThrow();
		assertEquals(doctor.getFullName(), foundDoctor.getFullName());
		assertEquals(doctor.getCrm(), foundDoctor.getCrm());
		assertEquals(doctor.getSpecialty(), foundDoctor.getSpecialty());
		assertEquals(doctor.getPhone(), foundDoctor.getPhone());
		assertEquals(doctor.getEmail(), foundDoctor.getEmail());

		repository.deleteById(DOCTOR_ID);

		assertFalse(repository.findById(DOCTOR_ID).isPresent());
	}
}
