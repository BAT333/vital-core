package com.vitalcore.infrastructure.config;

import com.vitalcore.application.DoctorService;
import com.vitalcore.domain.DoctorRepository;
import com.vitalcore.infrastructure.persistence.repository.JpaDoctorRepository;
import com.vitalcore.infrastructure.persistence.repository.SpringDataDoctorRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DoctorConfiguration {

	@Bean
	public DoctorRepository doctorRepository(SpringDataDoctorRepository springDataRepository) {
		return new JpaDoctorRepository(springDataRepository);
	}

	@Bean
	public DoctorService doctorService(DoctorRepository doctorRepository) {
		return new DoctorService(doctorRepository);
	}
}
