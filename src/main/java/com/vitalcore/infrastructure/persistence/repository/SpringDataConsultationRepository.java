package com.vitalcore.infrastructure.persistence.repository;

import com.vitalcore.infrastructure.persistence.model.ConsultationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataConsultationRepository extends JpaRepository<ConsultationEntity, UUID> {
}
