package com.vitalcore.infrastructure.persistence.model;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "consultations")
public class ConsultationEntity {

	@Id
	private UUID id;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "patient_id", nullable = false)
	private PatientEntity patient;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "doctor_id", nullable = false)
	private DoctorEntity doctor;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "vital_signs_id", nullable = false)
	private VitalSignsEntity vitalSigns;

	public ConsultationEntity() {
	}

	public ConsultationEntity(
			UUID id,
			PatientEntity patient,
			DoctorEntity doctor,
			VitalSignsEntity vitalSigns) {
		this.id = id;
		this.patient = patient;
		this.doctor = doctor;
		this.vitalSigns = vitalSigns;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public PatientEntity getPatient() {
		return patient;
	}

	public void setPatient(PatientEntity patient) {
		this.patient = patient;
	}

	public DoctorEntity getDoctor() {
		return doctor;
	}

	public void setDoctor(DoctorEntity doctor) {
		this.doctor = doctor;
	}

	public VitalSignsEntity getVitalSigns() {
		return vitalSigns;
	}

	public void setVitalSigns(VitalSignsEntity vitalSigns) {
		this.vitalSigns = vitalSigns;
	}
}
