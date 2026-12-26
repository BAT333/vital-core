package com.vitalcore.infrastructure.persistence.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.util.UUID;

@Entity
@Table(name = "doctors")
public class DoctorEntity {

	@Id
	private UUID id;

	@Column(nullable = false)
	private String fullName;

	@Column(nullable = false)
	private String crm;

	@Column(nullable = false)
	private String specialty;

	@Column(nullable = false)
	private String phone;

	@Column(nullable = false)
	private String email;

	public DoctorEntity() {
	}

	public DoctorEntity(UUID id, String fullName, String crm, String specialty, String phone, String email) {
		this.id = id;
		this.fullName = fullName;
		this.crm = crm;
		this.specialty = specialty;
		this.phone = phone;
		this.email = email;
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

	public String getCrm() {
		return crm;
	}

	public void setCrm(String crm) {
		this.crm = crm;
	}

	public String getSpecialty() {
		return specialty;
	}

	public void setSpecialty(String specialty) {
		this.specialty = specialty;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
}
