package com.vitalcore.application;

import com.vitalcore.domain.PatientRepository;
import com.vitalcore.domain.VitalSigns;
import com.vitalcore.domain.VitalSignsRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class VitalSignsService {

	private final VitalSignsRepository vitalSignsRepository;
	private final PatientRepository patientRepository;

	public VitalSignsService(VitalSignsRepository vitalSignsRepository, PatientRepository patientRepository) {
		this.vitalSignsRepository = vitalSignsRepository;
		this.patientRepository = patientRepository;
	}

	public VitalSigns save(VitalSigns vitalSigns) {
		if (patientRepository.findById(vitalSigns.getPatientId()).isEmpty()) {
			throw new IllegalArgumentException("Patient not found.");
		}
		if (vitalSigns.getId() == null) {
			vitalSigns.setId(UUID.randomUUID());
		}
		return vitalSignsRepository.save(vitalSigns);
	}

	public Optional<VitalSigns> findById(UUID id) {
		return vitalSignsRepository.findById(id);
	}

	public List<VitalSigns> findByPatientId(UUID patientId) {
		return vitalSignsRepository.findByPatientId(patientId);
	}
}
