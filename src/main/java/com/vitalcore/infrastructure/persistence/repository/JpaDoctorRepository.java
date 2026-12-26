package com.vitalcore.infrastructure.persistence.repository;

import com.vitalcore.domain.Doctor;
import com.vitalcore.domain.DoctorRepository;
import com.vitalcore.infrastructure.persistence.model.DoctorEntity;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public class JpaDoctorRepository implements DoctorRepository {

	private final SpringDataDoctorRepository springDataRepository;

	public JpaDoctorRepository(SpringDataDoctorRepository springDataRepository) {
		this.springDataRepository = springDataRepository;
	}

	@Override
	public Doctor save(Doctor doctor) {
		return toDomain(springDataRepository.save(toEntity(doctor)));
	}

	@Override
	public Optional<Doctor> findById(UUID id) {
		return springDataRepository.findById(id).map(JpaDoctorRepository::toDomain);
	}

	@Override
	public List<Doctor> findAll() {
		return springDataRepository.findAll().stream()
				.map(JpaDoctorRepository::toDomain)
				.toList();
	}

	@Override
	public void deleteById(UUID id) {
		springDataRepository.deleteById(id);
	}

	private static DoctorEntity toEntity(Doctor doctor) {
		return new DoctorEntity(
				doctor.getId(),
				doctor.getFullName(),
				doctor.getCrm(),
				doctor.getSpecialty(),
				doctor.getPhone(),
				doctor.getEmail());
	}

	private static Doctor toDomain(DoctorEntity entity) {
		return new Doctor(
				entity.getId(),
				entity.getFullName(),
				entity.getCrm(),
				entity.getSpecialty(),
				entity.getPhone(),
				entity.getEmail());
	}
}
