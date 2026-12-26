package com.vitalcore.infrastructure.web;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.DecimalMax;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PastOrPresent;
import jakarta.validation.constraints.Size;

import java.time.Instant;
import java.util.List;
import java.util.UUID;

@Schema(description = "Vital signs captured for a patient.")
public record VitalSignsRequest(
		@Schema(description = "Associated patient UUID.")
		@NotNull UUID patientId,

		@Schema(description = "Systolic blood pressure in mmHg.", example = "120")
		@Min(1) @Max(300) int systolicBloodPressure,

		@Schema(description = "Diastolic blood pressure in mmHg.", example = "80")
		@Min(1) @Max(200) int diastolicBloodPressure,

		@Schema(description = "Heart rate in beats per minute.", example = "72")
		@Min(1) @Max(300) int heartRate,

		@Schema(description = "Respiratory rate in breaths per minute.", example = "16")
		@Min(1) @Max(100) int respiratoryRate,

		@Schema(description = "Temperature in degrees Celsius.", example = "36.5")
		@DecimalMin("30.0") @DecimalMax("45.0") double temperature,

		@Schema(description = "Peripheral oxygen saturation in percent.", example = "98")
		@DecimalMin("50.0") @DecimalMax("100.0") double oxygenSaturation,

		@Schema(description = "Reported symptoms.", example = "[\"headache\", \"fatigue\"]")
		@Size(max = 50) List<@Size(max = 255) String> symptoms,

		@Schema(description = "UTC collection timestamp.", example = "2026-12-21T18:11:29Z")
		@NotNull @PastOrPresent Instant collectedAt
) {
}
