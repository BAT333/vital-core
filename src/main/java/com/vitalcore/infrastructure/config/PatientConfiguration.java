package com.vitalcore.infrastructure.config;

import com.vitalcore.application.PatientService;
import com.vitalcore.domain.PatientRepository;
import com.vitalcore.infrastructure.persistence.repository.JpaPatientRepository;
import com.vitalcore.infrastructure.persistence.repository.SpringDataPatientRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class PatientConfiguration {

	@Bean
	public PatientRepository patientRepository(SpringDataPatientRepository springDataRepository) {
		return new JpaPatientRepository(springDataRepository);
	}

	@Bean
	public PatientService patientService(PatientRepository patientRepository) {
		return new PatientService(patientRepository);
	}
}
