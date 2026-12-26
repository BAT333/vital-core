package com.vitalcore.infrastructure.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.vitalcore.application.DoctorService;
import com.vitalcore.domain.Doctor;
import com.vitalcore.domain.DoctorRepository;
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

class DoctorControllerTests {

	private MockMvc mockMvc;
	private ObjectMapper objectMapper;

	@BeforeEach
	void setUp() {
		objectMapper = new ObjectMapper();
		DoctorRepository repository = mock(DoctorRepository.class);
		when(repository.save(any(Doctor.class))).thenAnswer(invocation -> invocation.getArgument(0));
		when(repository.findById(any(UUID.class))).thenReturn(Optional.empty());
		mockMvc = MockMvcBuilders
				.standaloneSetup(new DoctorController(new DoctorService(repository)))
				.build();
	}

	@Test
	void shouldCreateDoctor() throws Exception {
		DoctorRequest request = new DoctorRequest(
				"Ana Souza",
				"CRM/SP 123456",
				"Cardiology",
				"+5511999999999",
				"ana.souza@example.com");

		mockMvc.perform(post("/api/doctors")
						.contentType(MediaType.APPLICATION_JSON)
						.content(objectMapper.writeValueAsString(request)))
				.andExpect(status().isCreated())
				.andExpect(header().exists("Location"))
				.andExpect(jsonPath("$.id").exists())
				.andExpect(jsonPath("$.fullName").value("Ana Souza"));
	}

	@Test
	void shouldRejectInvalidDoctor() throws Exception {
		mockMvc.perform(post("/api/doctors")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "fullName": "",
								  "crm": "",
								  "specialty": "",
								  "phone": "",
								  "email": "invalid"
								}
								"""))
				.andExpect(status().isBadRequest());
	}

	@Test
	void shouldReturnNotFoundForUnknownDoctor() throws Exception {
		mockMvc.perform(get("/api/doctors/{id}", UUID.randomUUID()))
				.andExpect(status().isNotFound());
	}
}
