package com.vitalcore.infrastructure.persistence.repository;

import com.vitalcore.infrastructure.persistence.model.PatientEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

/**
 * Spring Data repository for patient JPA entities.
 */
public interface SpringDataPatientRepository extends JpaRepository<PatientEntity, UUID> {
}
