package com.vitalcore.domain;

import java.util.Objects;
import java.util.UUID;

public class Consultation {

	private UUID id;
	private Patient patient;
	private Doctor doctor;
	private VitalSigns vitalSigns;

	public Consultation(Patient patient, Doctor doctor, VitalSigns vitalSigns) {
		this(null, patient, doctor, vitalSigns);
	}

	public Consultation(UUID id, Patient patient, Doctor doctor, VitalSigns vitalSigns) {
		this.id = id;
		setPatient(patient);
		setDoctor(doctor);
		setVitalSigns(vitalSigns);
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public Patient getPatient() {
		return patient;
	}

	public void setPatient(Patient patient) {
		this.patient = requireNonNull(patient, "patient");
	}

	public Doctor getDoctor() {
		return doctor;
	}

	public void setDoctor(Doctor doctor) {
		this.doctor = requireNonNull(doctor, "doctor");
	}

	public VitalSigns getVitalSigns() {
		return vitalSigns;
	}

	public void setVitalSigns(VitalSigns vitalSigns) {
		this.vitalSigns = requireNonNull(vitalSigns, "vitalSigns");
	}

	private static <T> T requireNonNull(T value, String fieldName) {
		return Objects.requireNonNull(value, fieldName + " must not be null");
	}
}
