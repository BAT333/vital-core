package com.vitalcore.infrastructure.config;

import com.vitalcore.application.ConsultationService;
import com.vitalcore.domain.ConsultationRepository;
import com.vitalcore.domain.DoctorRepository;
import com.vitalcore.domain.PatientRepository;
import com.vitalcore.domain.VitalSignsRepository;
import com.vitalcore.infrastructure.persistence.repository.JpaConsultationRepository;
import com.vitalcore.infrastructure.persistence.repository.SpringDataConsultationRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class ConsultationConfiguration {

	@Bean
	public ConsultationRepository consultationRepository(
			SpringDataConsultationRepository springDataRepository) {
		return new JpaConsultationRepository(springDataRepository);
	}

	@Bean
	public ConsultationService consultationService(
			ConsultationRepository consultationRepository,
			PatientRepository patientRepository,
			DoctorRepository doctorRepository,
			VitalSignsRepository vitalSignsRepository) {
		return new ConsultationService(
				consultationRepository,
				patientRepository,
				doctorRepository,
				vitalSignsRepository);
	}
}
