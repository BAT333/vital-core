package com.vitalcore.infrastructure.web;

import com.vitalcore.domain.VitalSigns;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Schema(description = "Vital signs representation returned by the API.")
public record VitalSignsResponse(
		UUID id,
		UUID patientId,
		int systolicBloodPressure,
		int diastolicBloodPressure,
		int heartRate,
		int respiratoryRate,
		double temperature,
		double oxygenSaturation,
		List<String> symptoms,
		Instant collectedAt
) {
	public static VitalSignsResponse from(VitalSigns vitalSigns) {
		return new VitalSignsResponse(
				vitalSigns.getId(),
				vitalSigns.getPatientId(),
				vitalSigns.getSystolicBloodPressure(),
				vitalSigns.getDiastolicBloodPressure(),
				vitalSigns.getHeartRate(),
				vitalSigns.getRespiratoryRate(),
				vitalSigns.getTemperature(),
				vitalSigns.getOxygenSaturation(),
				List.copyOf(vitalSigns.getSymptoms()),
				vitalSigns.getCollectedAt()
		);
	}
}
