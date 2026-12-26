package com.vitalcore.vital_core;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.vitalcore")
@EnableJpaRepositories(basePackages = "com.vitalcore.infrastructure.persistence.repository")
@EntityScan(basePackages = "com.vitalcore.infrastructure.persistence.model")
public class VitalCoreApplication {

	public static void main(String[] args) {
		SpringApplication.run(VitalCoreApplication.class, args);
	}

}
