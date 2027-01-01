package com.vitalcore.application;

import com.vitalcore.domain.Consultation;
import com.vitalcore.domain.ConsultationRepository;
import com.vitalcore.domain.Doctor;
import com.vitalcore.domain.DoctorRepository;
import com.vitalcore.domain.Patient;
import com.vitalcore.domain.PatientRepository;
import com.vitalcore.domain.VitalSigns;
import com.vitalcore.domain.VitalSignsRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class ConsultationService {

	private final ConsultationRepository consultationRepository;
	private final PatientRepository patientRepository;
	private final DoctorRepository doctorRepository;
	private final VitalSignsRepository vitalSignsRepository;

	public ConsultationService(
			ConsultationRepository consultationRepository,
			PatientRepository patientRepository,
			DoctorRepository doctorRepository,
			VitalSignsRepository vitalSignsRepository) {
		this.consultationRepository = consultationRepository;
		this.patientRepository = patientRepository;
		this.doctorRepository = doctorRepository;
		this.vitalSignsRepository = vitalSignsRepository;
	}

	public Consultation save(UUID patientId, UUID doctorId, UUID vitalSignsId) {
		Patient patient = patientRepository.findById(patientId)
				.orElseThrow(() -> new IllegalArgumentException("Patient not found."));
		Doctor doctor = doctorRepository.findById(doctorId)
				.orElseThrow(() -> new IllegalArgumentException("Doctor not found."));
		VitalSigns vitalSigns = vitalSignsRepository.findById(vitalSignsId)
				.orElseThrow(() -> new IllegalArgumentException("Vital signs not found."));

		Consultation consultation = new Consultation(patient, doctor, vitalSigns);
		consultation.setId(UUID.randomUUID());
		return consultationRepository.save(consultation);
	}

	public Optional<Consultation> findById(UUID id) {
		return consultationRepository.findById(id);
	}

	public List<Consultation> findAll() {
		return consultationRepository.findAll();
	}
}
