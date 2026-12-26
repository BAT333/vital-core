package com.vitalcore.infrastructure.config;

import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.context.annotation.Configuration;

@Configuration
@OpenAPIDefinition(
		info = @Info(
				title = "Vital-Core API",
				version = "0.0.1-SNAPSHOT",
				description = "Educational preventive-monitoring API. This API is not a clinical diagnosis system."
		),
		tags = @Tag(
				name = "Doctors",
				description = "Doctor CRUD operations."
		)
)
public class OpenApiConfiguration {
}
