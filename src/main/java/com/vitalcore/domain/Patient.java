package com.vitalcore.domain;

import java.time.LocalDate;
import java.util.UUID;

public class Patient {

	private UUID id;
	private String fullName;
	private String email;
	private LocalDate birthDate;
	private String phone;
	private String address;

	public Patient() {
	}

	public Patient(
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
