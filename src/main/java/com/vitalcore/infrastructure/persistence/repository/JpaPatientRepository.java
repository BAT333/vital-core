package com.vitalcore.infrastructure.persistence.repository;

import com.vitalcore.domain.Patient;
import com.vitalcore.domain.PatientRepository;
import com.vitalcore.infrastructure.persistence.model.PatientEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

/**
 * JPA infrastructure adapter for the patient domain repository port.
 * It maps between {@link PatientEntity} and {@link Patient}.
 */
public class JpaPatientRepository implements PatientRepository {

	private final SpringDataPatientRepository springDataRepository;

	/**
	 * Creates an adapter around the Spring Data patient repository.
	 *
	 * @param springDataRepository Spring Data repository used for persistence
	 */
	public JpaPatientRepository(SpringDataPatientRepository springDataRepository) {
		this.springDataRepository = springDataRepository;
	}

	@Override
	public Patient save(Patient patient) {
		PatientEntity savedEntity = springDataRepository.save(toEntity(patient));
		return toDomain(savedEntity);
	}

	@Override
	public Optional<Patient> findById(UUID id) {
		return springDataRepository.findById(id).map(JpaPatientRepository::toDomain);
	}

	@Override
	public List<Patient> findAll() {
		return springDataRepository.findAll().stream()
				.map(JpaPatientRepository::toDomain)
				.toList();
	}

	@Override
	public void deleteById(UUID id) {
		springDataRepository.deleteById(id);
	}

	private static PatientEntity toEntity(Patient patient) {
		return new PatientEntity(
				patient.getId(),
				patient.getFullName(),
				patient.getEmail(),
				patient.getBirthDate(),
				patient.getPhone(),
				patient.getAddress());
	}

	private static Patient toDomain(PatientEntity entity) {
		return new Patient(
				entity.getId(),
				entity.getFullName(),
				entity.getEmail(),
				entity.getBirthDate(),
				entity.getPhone(),
				entity.getAddress());
	}
}
