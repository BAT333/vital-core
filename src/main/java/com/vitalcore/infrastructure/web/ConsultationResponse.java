package com.vitalcore.infrastructure.web;

import com.vitalcore.domain.Consultation;

import java.util.UUID;

public record ConsultationResponse(
		UUID id,
		UUID patientId,
		UUID doctorId,
		UUID vitalSignsId
) {
	public static ConsultationResponse from(Consultation consultation) {
		return new ConsultationResponse(
				consultation.getId(),
				consultation.getPatient().getId(),
				consultation.getDoctor().getId(),
				consultation.getVitalSigns().getId());
	}
}
