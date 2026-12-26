package com.vitalcore.infrastructure.persistence.model;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

/**
 * Jakarta Persistence representation of a vital-signs assessment stored in
 * {@code vital_signs}. Reported symptoms are stored in {@code vital_signs_symptoms}.
 * This model belongs to persistence infrastructure and must not contain domain
 * state-transition rules.
 */
@Entity
@Table(name = "vital_signs")
public class VitalSignsEntity {

	@Id
	private UUID id;

	@Column(nullable = false)
	private UUID patientId;

	@Column(nullable = false)
	private int systolicBloodPressure;

	@Column(nullable = false)
	private int diastolicBloodPressure;

	@Column(nullable = false)
	private int heartRate;

	@Column(nullable = false)
	private int respiratoryRate;

	@Column(nullable = false)
	private double temperature;

	@Column(nullable = false)
	private double oxygenSaturation;

	@ElementCollection(fetch = FetchType.EAGER)
	@CollectionTable(name = "vital_signs_symptoms", joinColumns = @JoinColumn(name = "vital_signs_id"))
	@Column(name = "symptom")
	private List<String> symptoms = new ArrayList<>();

	@Column(nullable = false)
	private Instant collectedAt;

	public VitalSignsEntity() {
	}

	public VitalSignsEntity(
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
		this.id = id;
		this.patientId = patientId;
		this.systolicBloodPressure = systolicBloodPressure;
		this.diastolicBloodPressure = diastolicBloodPressure;
		this.heartRate = heartRate;
		this.respiratoryRate = respiratoryRate;
		this.temperature = temperature;
		this.oxygenSaturation = oxygenSaturation;
		this.symptoms = symptoms == null ? new ArrayList<>() : new ArrayList<>(symptoms);
		this.collectedAt = collectedAt;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public UUID getPatientId() {
		return patientId;
	}

	public void setPatientId(UUID patientId) {
		this.patientId = patientId;
	}

	public int getSystolicBloodPressure() {
		return systolicBloodPressure;
	}

	public void setSystolicBloodPressure(int systolicBloodPressure) {
		this.systolicBloodPressure = systolicBloodPressure;
	}

	public int getDiastolicBloodPressure() {
		return diastolicBloodPressure;
	}

	public void setDiastolicBloodPressure(int diastolicBloodPressure) {
		this.diastolicBloodPressure = diastolicBloodPressure;
	}

	public int getHeartRate() {
		return heartRate;
	}

	public void setHeartRate(int heartRate) {
		this.heartRate = heartRate;
	}

	public int getRespiratoryRate() {
		return respiratoryRate;
	}

	public void setRespiratoryRate(int respiratoryRate) {
		this.respiratoryRate = respiratoryRate;
	}

	public double getTemperature() {
		return temperature;
	}

	public void setTemperature(double temperature) {
		this.temperature = temperature;
	}

	public double getOxygenSaturation() {
		return oxygenSaturation;
	}

	public void setOxygenSaturation(double oxygenSaturation) {
		this.oxygenSaturation = oxygenSaturation;
	}

	public List<String> getSymptoms() {
		return symptoms;
	}

	public void setSymptoms(List<String> symptoms) {
		this.symptoms = symptoms == null ? new ArrayList<>() : new ArrayList<>(symptoms);
	}

	public Instant getCollectedAt() {
		return collectedAt;
	}

	public void setCollectedAt(Instant collectedAt) {
		this.collectedAt = collectedAt;
	}
}
