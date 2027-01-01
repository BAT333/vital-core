package com.vitalcore.infrastructure.web;

import com.vitalcore.application.ConsultationService;
import com.vitalcore.domain.Consultation;
import com.vitalcore.domain.ConsultationRepository;
import com.vitalcore.domain.Doctor;
import com.vitalcore.domain.DoctorRepository;
import com.vitalcore.domain.Patient;
import com.vitalcore.domain.PatientRepository;
import com.vitalcore.domain.VitalSigns;
import com.vitalcore.domain.VitalSignsRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.time.Instant;
import java.util.HashMap;
import java.util.List;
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

class ConsultationControllerTests {

	private final Map<UUID, Patient> patients = new HashMap<>();
	private final Map<UUID, Doctor> doctors = new HashMap<>();
	private final Map<UUID, VitalSigns> vitalSigns = new HashMap<>();
	private final Map<UUID, Consultation> consultations = new HashMap<>();
	private MockMvc mockMvc;

	@BeforeEach
	void setUp() {
		PatientRepository patientRepository = mock(PatientRepository.class);
		DoctorRepository doctorRepository = mock(DoctorRepository.class);
		VitalSignsRepository vitalSignsRepository = mock(VitalSignsRepository.class);
		ConsultationRepository consultationRepository = mock(ConsultationRepository.class);

		when(patientRepository.findById(any(UUID.class))).thenAnswer(invocation ->
				Optional.ofNullable(patients.get(invocation.getArgument(0))));
		when(doctorRepository.findById(any(UUID.class))).thenAnswer(invocation ->
				Optional.ofNullable(doctors.get(invocation.getArgument(0))));
		when(vitalSignsRepository.findById(any(UUID.class))).thenAnswer(invocation ->
				Optional.ofNullable(vitalSigns.get(invocation.getArgument(0))));
		when(consultationRepository.save(any(Consultation.class))).thenAnswer(invocation -> {
			Consultation consultation = invocation.getArgument(0);
			consultations.put(consultation.getId(), consultation);
			return consultation;
		});
		when(consultationRepository.findById(any(UUID.class))).thenAnswer(invocation ->
				Optional.ofNullable(consultations.get(invocation.getArgument(0))));
		when(consultationRepository.findAll()).thenAnswer(invocation -> List.copyOf(consultations.values()));

		ConsultationService service = new ConsultationService(
				consultationRepository,
				patientRepository,
				doctorRepository,
				vitalSignsRepository);
		mockMvc = MockMvcBuilders
				.standaloneSetup(new ConsultationController(service))
				.build();
	}

	@Test
	void shouldCreateConsultationForExistingReferences() throws Exception {
		UUID patientId = UUID.randomUUID();
		UUID doctorId = UUID.randomUUID();
		UUID vitalSignsId = UUID.randomUUID();
		addReferences(patientId, doctorId, vitalSignsId);

		mockMvc.perform(post("/api/consultations")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "patientId": "%s",
								  "doctorId": "%s",
								  "vitalSignsId": "%s"
								}
								""".formatted(patientId, doctorId, vitalSignsId)))
				.andExpect(status().isCreated())
				.andExpect(header().exists("Location"))
				.andExpect(jsonPath("$.id").exists())
				.andExpect(jsonPath("$.patientId").value(patientId.toString()))
				.andExpect(jsonPath("$.doctorId").value(doctorId.toString()))
				.andExpect(jsonPath("$.vitalSignsId").value(vitalSignsId.toString()));
	}

	@Test
	void shouldRejectUnknownReference() throws Exception {
		mockMvc.perform(post("/api/consultations")
						.contentType(MediaType.APPLICATION_JSON)
						.content("""
								{
								  "patientId": "%s",
								  "doctorId": "%s",
								  "vitalSignsId": "%s"
								}
								""".formatted(UUID.randomUUID(), UUID.randomUUID(), UUID.randomUUID())))
				.andExpect(status().isBadRequest());
	}

	@Test
	void shouldReturnConsultationById() throws Exception {
		UUID patientId = UUID.randomUUID();
		UUID doctorId = UUID.randomUUID();
		UUID vitalSignsId = UUID.randomUUID();
		addReferences(patientId, doctorId, vitalSignsId);
		Consultation consultation = new Consultation(
				UUID.randomUUID(),
				patients.get(patientId),
				doctors.get(doctorId),
				vitalSigns.get(vitalSignsId));
		consultations.put(consultation.getId(), consultation);

		mockMvc.perform(get("/api/consultations/{id}", consultation.getId()))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(consultation.getId().toString()));
	}

	@Test
	void shouldReturnNotFoundForUnknownConsultation() throws Exception {
		mockMvc.perform(get("/api/consultations/{id}", UUID.randomUUID()))
				.andExpect(status().isNotFound());
	}

	@Test
	void shouldListConsultations() throws Exception {
		UUID patientId = UUID.randomUUID();
		UUID doctorId = UUID.randomUUID();
		UUID vitalSignsId = UUID.randomUUID();
		addReferences(patientId, doctorId, vitalSignsId);
		Consultation consultation = new Consultation(
				UUID.randomUUID(),
				patients.get(patientId),
				doctors.get(doctorId),
				vitalSigns.get(vitalSignsId));
		consultations.put(consultation.getId(), consultation);

		mockMvc.perform(get("/api/consultations"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$[0].id").value(consultation.getId().toString()));
	}

	private void addReferences(UUID patientId, UUID doctorId, UUID vitalSignsId) {
		Patient patient = new Patient();
		patient.setId(patientId);
		patients.put(patientId, patient);

		Doctor doctor = new Doctor();
		doctor.setId(doctorId);
		doctors.put(doctorId, doctor);

		vitalSigns.put(vitalSignsId, new VitalSigns(
				vitalSignsId,
				patientId,
				120,
				80,
				72,
				16,
				36.5,
				98,
				List.of(),
				Instant.parse("2026-12-21T18:11:29Z")));
	}
}
