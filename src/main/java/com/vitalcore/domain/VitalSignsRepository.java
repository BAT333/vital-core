package com.vitalcore.domain;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface VitalSignsRepository {

	VitalSigns save(VitalSigns vitalSigns);

	Optional<VitalSigns> findById(UUID id);

	List<VitalSigns> findByPatientId(UUID patientId);
}
