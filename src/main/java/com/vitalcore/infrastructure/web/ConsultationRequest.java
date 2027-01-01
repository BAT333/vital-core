package com.vitalcore.infrastructure.web;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

@Schema(description = "References required to create a consultation.")
public record ConsultationRequest(
		@NotNull UUID patientId,
		@NotNull UUID doctorId,
		@NotNull UUID vitalSignsId
) {
}
