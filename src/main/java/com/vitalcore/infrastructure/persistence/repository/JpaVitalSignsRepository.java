package com.vitalcore.infrastructure.persistence.repository;

import com.vitalcore.domain.VitalSigns;
import com.vitalcore.domain.VitalSignsRepository;
import com.vitalcore.infrastructure.persistence.model.VitalSignsEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * JPA infrastructure adapter for the vital-signs domain repository port.
 * It maps between {@link VitalSignsEntity} and {@link VitalSigns}.
 */
public class JpaVitalSignsRepository implements VitalSignsRepository {

	private final SpringDataVitalSignsRepository springDataRepository;

	/**
	 * Creates an adapter around the Spring Data vital-signs repository.
	 *
	 * @param springDataRepository Spring Data repository used for persistence
	 */
	public JpaVitalSignsRepository(SpringDataVitalSignsRepository springDataRepository) {
		this.springDataRepository = springDataRepository;
	}

	@Override
	public VitalSigns save(VitalSigns vitalSigns) {
		VitalSignsEntity savedEntity = springDataRepository.save(toEntity(vitalSigns));
		return toDomain(savedEntity);
	}

	@Override
	public Optional<VitalSigns> findById(UUID id) {
		return springDataRepository.findById(id).map(JpaVitalSignsRepository::toDomain);
	}

	@Override
	public List<VitalSigns> findByPatientId(UUID patientId) {
		return springDataRepository.findByPatientId(patientId).stream()
				.map(JpaVitalSignsRepository::toDomain)
				.toList();
	}

	private static VitalSignsEntity toEntity(VitalSigns vitalSigns) {
		return new VitalSignsEntity(
				vitalSigns.getId(),
				vitalSigns.getPatientId(),
				vitalSigns.getSystolicBloodPressure(),
				vitalSigns.getDiastolicBloodPressure(),
				vitalSigns.getHeartRate(),
				vitalSigns.getRespiratoryRate(),
				vitalSigns.getTemperature(),
				vitalSigns.getOxygenSaturation(),
				vitalSigns.getSymptoms(),
				vitalSigns.getCollectedAt());
	}

	private static VitalSigns toDomain(VitalSignsEntity entity) {
		return new VitalSigns(
				entity.getId(),
				entity.getPatientId(),
				entity.getSystolicBloodPressure(),
				entity.getDiastolicBloodPressure(),
				entity.getHeartRate(),
				entity.getRespiratoryRate(),
				entity.getTemperature(),
				entity.getOxygenSaturation(),
				entity.getSymptoms(),
				entity.getCollectedAt());
	}
}
