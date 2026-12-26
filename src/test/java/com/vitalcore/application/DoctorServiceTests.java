package com.vitalcore.application;

import com.vitalcore.domain.Doctor;
import com.vitalcore.domain.DoctorRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class DoctorServiceTests {

	private DoctorService doctorService;
	private final Map<UUID, Doctor> doctors = new HashMap<>();

	@BeforeEach
	void setUp() {
		DoctorRepository repository = mock(DoctorRepository.class);
		when(repository.save(any(Doctor.class))).thenAnswer(invocation -> {
			Doctor doctor = invocation.getArgument(0);
			doctors.put(doctor.getId(), doctor);
			return doctor;
		});
		when(repository.findById(any(UUID.class))).thenAnswer(invocation ->
				java.util.Optional.ofNullable(doctors.get(invocation.getArgument(0))));
		when(repository.findAll()).thenAnswer(invocation -> new java.util.ArrayList<>(doctors.values()));
		org.mockito.Mockito.doAnswer(invocation -> {
			doctors.remove(invocation.getArgument(0));
			return null;
		}).when(repository).deleteById(any(UUID.class));
		doctorService = new DoctorService(repository);
	}

	@Test
	void shouldAssignIdAndSaveDoctorWithoutId() {
		Doctor savedDoctor = doctorService.save(createDoctor(null));

		assertNotNull(savedDoctor.getId());
		assertTrue(doctorService.findById(savedDoctor.getId()).isPresent());
	}

	@Test
	void shouldListAndDeleteDoctors() {
		Doctor savedDoctor = doctorService.save(createDoctor(UUID.randomUUID()));

		assertEquals(1, doctorService.findAll().size());

		doctorService.deleteById(savedDoctor.getId());

		assertFalse(doctorService.findById(savedDoctor.getId()).isPresent());
	}

	private Doctor createDoctor(UUID id) {
		return new Doctor(id, "Ana Souza", "CRM/SP 123456", "Cardiology", "+5511999999999", "ana.souza@example.com");
	}
}
