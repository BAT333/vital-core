package com.vitalcore.infrastructure.persistence.repository;

import com.vitalcore.domain.Consultation;
import com.vitalcore.domain.ConsultationRepository;
import com.vitalcore.domain.Doctor;
import com.vitalcore.domain.Patient;
import com.vitalcore.domain.VitalSigns;
import com.vitalcore.infrastructure.persistence.model.ConsultationEntity;
import com.vitalcore.infrastructure.persistence.model.DoctorEntity;
import com.vitalcore.infrastructure.persistence.model.PatientEntity;
import com.vitalcore.infrastructure.persistence.model.VitalSignsEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class JpaConsultationRepository implements ConsultationRepository {

	private final SpringDataConsultationRepository springDataRepository;

	public JpaConsultationRepository(SpringDataConsultationRepository springDataRepository) {
		this.springDataRepository = springDataRepository;
	}

	@Override
	public Consultation save(Consultation consultation) {
		return toDomain(springDataRepository.save(toEntity(consultation)));
	}

	@Override
	public Optional<Consultation> findById(UUID id) {
		return springDataRepository.findById(id).map(JpaConsultationRepository::toDomain);
	}

	@Override
	public List<Consultation> findAll() {
		return springDataRepository.findAll().stream()
				.map(JpaConsultationRepository::toDomain)
				.toList();
	}

	private static ConsultationEntity toEntity(Consultation consultation) {
		return new ConsultationEntity(
				consultation.getId(),
				toEntity(consultation.getPatient()),
				toEntity(consultation.getDoctor()),
				toEntity(consultation.getVitalSigns()));
	}

	private static Consultation toDomain(ConsultationEntity entity) {
		return new Consultation(
				entity.getId(),
				toDomain(entity.getPatient()),
				toDomain(entity.getDoctor()),
				toDomain(entity.getVitalSigns()));
	}

	private static PatientEntity toEntity(Patient patient) {
		return new PatientEntity(
				patient.getId(),
				patient.getFullName(),
				patient.getEmail(),
				patient.getBirthDate(),
				patient.getPhone(),
				patient.getAddress());
	}

	private static Patient toDomain(PatientEntity entity) {
		return new Patient(
				entity.getId(),
				entity.getFullName(),
				entity.getEmail(),
				entity.getBirthDate(),
				entity.getPhone(),
				entity.getAddress());
	}

	private static DoctorEntity toEntity(Doctor doctor) {
		return new DoctorEntity(
				doctor.getId(),
				doctor.getFullName(),
				doctor.getCrm(),
				doctor.getSpecialty(),
				doctor.getPhone(),
				doctor.getEmail());
	}

	private static Doctor toDomain(DoctorEntity entity) {
		return new Doctor(
				entity.getId(),
				entity.getFullName(),
				entity.getCrm(),
				entity.getSpecialty(),
				entity.getPhone(),
				entity.getEmail());
	}

	private static VitalSignsEntity toEntity(VitalSigns vitalSigns) {
		return new VitalSignsEntity(
				vitalSigns.getId(),
				vitalSigns.getPatientId(),
				vitalSigns.getSystolicBloodPressure(),
				vitalSigns.getDiastolicBloodPressure(),
				vitalSigns.getHeartRate(),
				vitalSigns.getRespiratoryRate(),
				vitalSigns.getTemperature(),
				vitalSigns.getOxygenSaturation(),
				vitalSigns.getSymptoms(),
				vitalSigns.getCollectedAt());
	}

	private static VitalSigns toDomain(VitalSignsEntity entity) {
		return new VitalSigns(
				entity.getId(),
				entity.getPatientId(),
				entity.getSystolicBloodPressure(),
				entity.getDiastolicBloodPressure(),
				entity.getHeartRate(),
				entity.getRespiratoryRate(),
				entity.getTemperature(),
				entity.getOxygenSaturation(),
				entity.getSymptoms(),
				entity.getCollectedAt());
	}
}
