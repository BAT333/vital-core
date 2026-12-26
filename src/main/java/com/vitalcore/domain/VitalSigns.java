package com.vitalcore.domain;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class VitalSigns {

	private UUID id;
	private UUID patientId;
	private int systolicBloodPressure;
	private int diastolicBloodPressure;
	private int heartRate;
	private int respiratoryRate;
	private double temperature;
	private double oxygenSaturation;
	private List<String> symptoms = new ArrayList<>();
	private Instant collectedAt;

	public VitalSigns() {
	}

	public VitalSigns(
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
