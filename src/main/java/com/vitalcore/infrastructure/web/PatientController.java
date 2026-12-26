package com.vitalcore.infrastructure.web;

import com.vitalcore.application.PatientService;
import com.vitalcore.domain.Patient;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.ArraySchema;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/patients")
@Tag(name = "Patients", description = "Patient CRUD operations.")
public class PatientController {

	private final PatientService patientService;

	public PatientController(PatientService patientService) {
		this.patientService = patientService;
	}

	@PostMapping
	@Operation(summary = "Create a patient", description = "Creates a patient and assigns a generated UUID.")
	@ApiResponses({
			@ApiResponse(responseCode = "201", description = "Patient created.",
					content = @Content(schema = @Schema(implementation = PatientResponse.class))),
			@ApiResponse(responseCode = "400", description = "The request failed validation.", content = @Content)
	})
	public ResponseEntity<PatientResponse> create(@Valid @RequestBody PatientRequest request) {
		Patient saved = patientService.save(toPatient(request));
		PatientResponse response = PatientResponse.from(saved);
		URI location = ServletUriComponentsBuilder.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(saved.getId())
				.toUri();
		return ResponseEntity.created(location).body(response);
	}

	@GetMapping
	@Operation(summary = "List patients", description = "Returns all patients currently stored in the configured JPA repository.")
	@ApiResponse(responseCode = "200", description = "Patients returned.",
			content = @Content(array = @ArraySchema(schema = @Schema(implementation = PatientResponse.class))))
	public List<PatientResponse> findAll() {
		return patientService.findAll().stream().map(PatientResponse::from).toList();
	}

	@GetMapping("/{id}")
	@Operation(summary = "Find a patient", description = "Returns a patient by UUID.")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "Patient found.",
					content = @Content(schema = @Schema(implementation = PatientResponse.class))),
			@ApiResponse(responseCode = "404", description = "Patient not found.", content = @Content)
	})
	public ResponseEntity<PatientResponse> findById(
			@Parameter(description = "Patient UUID.", required = true) @PathVariable UUID id) {
		return patientService.findById(id)
				.map(PatientResponse::from)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@PutMapping("/{id}")
	@Operation(summary = "Replace a patient", description = "Replaces the data of an existing patient.")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "Patient replaced.",
					content = @Content(schema = @Schema(implementation = PatientResponse.class))),
			@ApiResponse(responseCode = "400", description = "The request failed validation.", content = @Content),
			@ApiResponse(responseCode = "404", description = "Patient not found.", content = @Content)
	})
	public ResponseEntity<PatientResponse> replace(
			@Parameter(description = "Patient UUID.", required = true) @PathVariable UUID id,
			@Valid @RequestBody PatientRequest request) {
		if (patientService.findById(id).isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		Patient patient = toPatient(request);
		patient.setId(id);
		return ResponseEntity.ok(PatientResponse.from(patientService.save(patient)));
	}

	@DeleteMapping("/{id}")
	@Operation(summary = "Delete a patient", description = "Deletes an existing patient.")
	@ApiResponses({
			@ApiResponse(responseCode = "204", description = "Patient deleted.", content = @Content),
			@ApiResponse(responseCode = "404", description = "Patient not found.", content = @Content)
	})
	public ResponseEntity<Void> delete(
			@Parameter(description = "Patient UUID.", required = true) @PathVariable UUID id) {
		if (patientService.findById(id).isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		patientService.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	private Patient toPatient(PatientRequest request) {
		return new Patient(
				null,
				request.fullName(),
				request.email(),
				request.birthDate(),
				request.phone(),
				request.address()
		);
	}
}
