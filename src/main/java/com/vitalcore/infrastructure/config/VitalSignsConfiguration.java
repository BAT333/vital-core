package com.vitalcore.infrastructure.config;

import com.vitalcore.application.VitalSignsService;
import com.vitalcore.domain.PatientRepository;
import com.vitalcore.domain.VitalSignsRepository;
import com.vitalcore.infrastructure.persistence.repository.JpaVitalSignsRepository;
import com.vitalcore.infrastructure.persistence.repository.SpringDataVitalSignsRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class VitalSignsConfiguration {

	@Bean
	public VitalSignsRepository vitalSignsRepository(SpringDataVitalSignsRepository springDataRepository) {
		return new JpaVitalSignsRepository(springDataRepository);
	}

	@Bean
	public VitalSignsService vitalSignsService(
			VitalSignsRepository vitalSignsRepository,
			PatientRepository patientRepository) {
		return new VitalSignsService(vitalSignsRepository, patientRepository);
	}
}
