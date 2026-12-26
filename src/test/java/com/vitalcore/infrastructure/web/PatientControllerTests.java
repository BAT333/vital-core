package com.vitalcore.infrastructure.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.vitalcore.application.PatientService;
import com.vitalcore.domain.Patient;
import com.vitalcore.domain.PatientRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.Optional;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.header;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

class PatientControllerTests {

	private MockMvc mockMvc;
	private ObjectMapper objectMapper;

	@BeforeEach
	void setUp() {
		objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		PatientRepository repository = mock(PatientRepository.class);
		when(repository.save(any(Patient.class))).thenAnswer(invocation -> invocation.getArgument(0));
		when(repository.findById(any(UUID.class))).thenReturn(Optional.empty());
		mockMvc = MockMvcBuilders
				.standaloneSetup(new PatientController(new PatientService(repository)))
				.build();
	}

	@Test
	void shouldCreatePatient() throws Exception {
		PatientRequest request = new PatientRequest(
				"Maria Silva",
				"maria.silva@example.com",
				java.time.LocalDate.of(1990, 5, 20),
				"+5511999999999",
				"Rua das Flores, 123"
		);

		mockMvc.perform(post("/api/patients")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request)))
				.andExpect(status().isCreated())
				.andExpect(header().exists("Location"))
				.andExpect(jsonPath("$.id").exists())
				.andExpect(jsonPath("$.fullName").value("Maria Silva"));
	}

	@Test
	void shouldRejectInvalidPatient() throws Exception {
		mockMvc.perform(post("/api/patients")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "fullName": "",
								  "email": "invalid",
								  "birthDate": "1990-05-20",
								  "phone": "",
								  "address": ""
								}
								"""))
				.andExpect(status().isBadRequest());
	}

	@Test
	void shouldReturnNotFoundForUnknownPatient() throws Exception {
		mockMvc.perform(get("/api/patients/{id}", UUID.randomUUID()))
				.andExpect(status().isNotFound());
	}
}
