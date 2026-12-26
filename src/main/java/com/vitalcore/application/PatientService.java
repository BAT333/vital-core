package com.vitalcore.application;

import com.vitalcore.domain.Patient;
import com.vitalcore.domain.PatientRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class PatientService {

	private final PatientRepository patientRepository;

	public PatientService(PatientRepository patientRepository) {
		this.patientRepository = patientRepository;
	}

	public Patient save(Patient patient) {
		if (patient.getId() == null) {
			patient.setId(UUID.randomUUID());
		}
		return patientRepository.save(patient);
	}

	public Optional<Patient> findById(UUID id) {
		return patientRepository.findById(id);
	}

	public List<Patient> findAll() {
		return patientRepository.findAll();
	}

	public void deleteById(UUID id) {
		patientRepository.deleteById(id);
	}
}
