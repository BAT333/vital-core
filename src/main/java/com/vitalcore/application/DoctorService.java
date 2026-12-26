package com.vitalcore.application;

import com.vitalcore.domain.Doctor;
import com.vitalcore.domain.DoctorRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class DoctorService {

	private final DoctorRepository doctorRepository;

	public DoctorService(DoctorRepository doctorRepository) {
		this.doctorRepository = doctorRepository;
	}

	public Doctor save(Doctor doctor) {
		if (doctor.getId() == null) {
			doctor.setId(UUID.randomUUID());
		}
		return doctorRepository.save(doctor);
	}

	public Optional<Doctor> findById(UUID id) {
		return doctorRepository.findById(id);
	}

	public List<Doctor> findAll() {
		return doctorRepository.findAll();
	}

	public void deleteById(UUID id) {
		doctorRepository.deleteById(id);
	}
}
