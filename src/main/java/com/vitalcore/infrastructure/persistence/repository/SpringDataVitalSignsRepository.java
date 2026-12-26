package com.vitalcore.infrastructure.persistence.repository;

import com.vitalcore.infrastructure.persistence.model.VitalSignsEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.UUID;

/**
 * Spring Data repository for vital-sign JPA entities.
 */
public interface SpringDataVitalSignsRepository extends JpaRepository<VitalSignsEntity, UUID> {

	/**
	 * Finds assessments associated with the supplied patient identifier.
	 *
	 * @param patientId patient identifier
	 * @return matching assessments, or an empty list when none exist
	 */
	List<VitalSignsEntity> findByPatientId(UUID patientId);
}
