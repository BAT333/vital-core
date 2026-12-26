package com.vitalcore.domain;

import java.util.UUID;

public class Doctor {

	private UUID id;
	private String fullName;
	private String crm;
	private String specialty;
	private String phone;
	private String email;

	public Doctor() {
	}

	public Doctor(UUID id, String fullName, String crm, String specialty, String phone, String email) {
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
