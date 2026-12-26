package com.vitalcore.infrastructure.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.datatype.jsr310.JavaTimeModule;
import com.vitalcore.application.VitalSignsService;
import com.vitalcore.domain.Patient;
import com.vitalcore.domain.PatientRepository;
import com.vitalcore.domain.VitalSigns;
import com.vitalcore.domain.VitalSignsRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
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

class VitalSignsControllerTests {

	private MockMvc mockMvc;
	private ObjectMapper objectMapper;
	private final Map<UUID, Patient> patients = new HashMap<>();
	private final Map<UUID, VitalSigns> assessments = new HashMap<>();

	@BeforeEach
	void setUp() {
		objectMapper = new ObjectMapper();
		objectMapper.registerModule(new JavaTimeModule());
		PatientRepository patientRepository = mock(PatientRepository.class);
		VitalSignsRepository vitalSignsRepository = mock(VitalSignsRepository.class);
		when(patientRepository.findById(any(UUID.class))).thenAnswer(invocation ->
				Optional.ofNullable(patients.get(invocation.getArgument(0))));
		when(vitalSignsRepository.save(any(VitalSigns.class))).thenAnswer(invocation -> {
			VitalSigns vitalSigns = invocation.getArgument(0);
			assessments.put(vitalSigns.getId(), vitalSigns);
			return vitalSigns;
		});
		when(vitalSignsRepository.findById(any(UUID.class))).thenAnswer(invocation ->
				Optional.ofNullable(assessments.get(invocation.getArgument(0))));
		VitalSignsService service = new VitalSignsService(
				vitalSignsRepository,
				patientRepository);
		mockMvc = MockMvcBuilders
				.standaloneSetup(new VitalSignsController(service))
				.build();
	}

	@Test
	void shouldCreateVitalSignsForExistingPatient() throws Exception {
		UUID patientId = UUID.randomUUID();
		patients.put(patientId, new Patient(
				patientId, "Maria Silva", "maria@example.com", LocalDate.of(1990, 5, 20),
				"+5511999999999", "Rua das Flores, 123"));

		mockMvc.perform(post("/api/vital-signs")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "patientId": "%s",
								  "systolicBloodPressure": 120,
								  "diastolicBloodPressure": 80,
								  "heartRate": 72,
								  "respiratoryRate": 16,
								  "temperature": 36.5,
								  "oxygenSaturation": 98,
								  "symptoms": ["headache"],
								  "collectedAt": "2026-12-21T18:11:29Z"
								}
								""".formatted(patientId)))
				.andExpect(status().isCreated())
				.andExpect(header().exists("Location"))
				.andExpect(jsonPath("$.patientId").value(patientId.toString()))
				.andExpect(jsonPath("$.heartRate").value(72));
	}

	@Test
	void shouldRejectUnknownPatient() throws Exception {
		mockMvc.perform(post("/api/vital-signs")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "patientId": "%s",
								  "systolicBloodPressure": 120,
								  "diastolicBloodPressure": 80,
								  "heartRate": 72,
								  "respiratoryRate": 16,
								  "temperature": 36.5,
								  "oxygenSaturation": 98,
								  "symptoms": [],
								  "collectedAt": "2026-12-21T18:11:29Z"
								}
								""".formatted(UUID.randomUUID())))
				.andExpect(status().isBadRequest());
	}

	@Test
	void shouldReturnNotFoundForUnknownAssessment() throws Exception {
		mockMvc.perform(get("/api/vital-signs/{id}", UUID.randomUUID()))
				.andExpect(status().isNotFound());
	}
}
