package com.vitalcore.infrastructure.persistence.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.LocalDate;
import java.util.UUID;

/**
 * Jakarta Persistence representation of a patient stored in the {@code patients} table.
 * This model belongs to the persistence infrastructure and must not contain domain
 * state-transition rules.
 */
@Entity
@Table(name = "patients")
public class PatientEntity {

	@Id
	private UUID id;

	@Column(nullable = false)
	private String fullName;

	@Column(nullable = false)
	private String email;

	@Column(nullable = false)
	private LocalDate birthDate;

	@Column(nullable = false)
	private String phone;

	@Column(nullable = false)
	private String address;

	public PatientEntity() {
	}

	public PatientEntity(
			UUID id,
			String fullName,
			String email,
			LocalDate birthDate,
			String phone,
			String address) {
		this.id = id;
		this.fullName = fullName;
		this.email = email;
		this.birthDate = birthDate;
		this.phone = phone;
		this.address = address;
	}

	public UUID getId() {
		return id;
	}

	public void setId(UUID id) {
		this.id = id;
	}

	public String getFullName() {
		return fullName;
	}

	public void setFullName(String fullName) {
		this.fullName = fullName;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public LocalDate getBirthDate() {
		return birthDate;
	}

	public void setBirthDate(LocalDate birthDate) {
		this.birthDate = birthDate;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		this.address = address;
	}
}
