package com.vitalcore.infrastructure.persistence.repository;

import com.vitalcore.infrastructure.persistence.model.DoctorEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.UUID;

public interface SpringDataDoctorRepository extends JpaRepository<DoctorEntity, UUID> {
}
