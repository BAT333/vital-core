package com.vitalcore.infrastructure.web;

import com.vitalcore.application.DoctorService;
import com.vitalcore.domain.Doctor;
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
@RequestMapping("/api/doctors")
@Tag(name = "Doctors", description = "Doctor CRUD operations.")
public class DoctorController {

	private final DoctorService doctorService;

	public DoctorController(DoctorService doctorService) {
		this.doctorService = doctorService;
	}

	@PostMapping
	@Operation(summary = "Create a doctor", description = "Creates a doctor and assigns a generated UUID.")
	@ApiResponses({
			@ApiResponse(responseCode = "201", description = "Doctor created.",
					content = @Content(schema = @Schema(implementation = DoctorResponse.class))),
			@ApiResponse(responseCode = "400", description = "The request failed validation.", content = @Content)
	})
	public ResponseEntity<DoctorResponse> create(@Valid @RequestBody DoctorRequest request) {
		Doctor saved = doctorService.save(toDoctor(request));
		URI location = ServletUriComponentsBuilder.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(saved.getId())
				.toUri();
		return ResponseEntity.created(location).body(DoctorResponse.from(saved));
	}

	@GetMapping
	@Operation(summary = "List doctors", description = "Returns all doctors currently stored.")
	@ApiResponse(responseCode = "200", description = "Doctors returned.",
			content = @Content(array = @ArraySchema(schema = @Schema(implementation = DoctorResponse.class))))
	public List<DoctorResponse> findAll() {
		return doctorService.findAll().stream().map(DoctorResponse::from).toList();
	}

	@GetMapping("/{id}")
	@Operation(summary = "Find a doctor", description = "Returns a doctor by UUID.")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "Doctor returned.",
					content = @Content(schema = @Schema(implementation = DoctorResponse.class))),
			@ApiResponse(responseCode = "404", description = "Doctor not found.", content = @Content)
	})
	public ResponseEntity<DoctorResponse> findById(
			@Parameter(description = "Doctor UUID.", required = true) @PathVariable UUID id) {
		return doctorService.findById(id)
				.map(DoctorResponse::from)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@PutMapping("/{id}")
	@Operation(summary = "Replace a doctor", description = "Replaces the data of an existing doctor.")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "Doctor replaced.",
					content = @Content(schema = @Schema(implementation = DoctorResponse.class))),
			@ApiResponse(responseCode = "400", description = "The request failed validation.", content = @Content),
			@ApiResponse(responseCode = "404", description = "Doctor not found.", content = @Content)
	})
	public ResponseEntity<DoctorResponse> replace(
			@Parameter(description = "Doctor UUID.", required = true) @PathVariable UUID id,
			@Valid @RequestBody DoctorRequest request) {
		if (doctorService.findById(id).isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		Doctor doctor = toDoctor(request);
		doctor.setId(id);
		return ResponseEntity.ok(DoctorResponse.from(doctorService.save(doctor)));
	}

	@DeleteMapping("/{id}")
	@Operation(summary = "Delete a doctor", description = "Deletes an existing doctor.")
	@ApiResponses({
			@ApiResponse(responseCode = "204", description = "Doctor deleted."),
			@ApiResponse(responseCode = "404", description = "Doctor not found.", content = @Content)
	})
	public ResponseEntity<Void> delete(
			@Parameter(description = "Doctor UUID.", required = true) @PathVariable UUID id) {
		if (doctorService.findById(id).isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		doctorService.deleteById(id);
		return ResponseEntity.noContent().build();
	}

	private Doctor toDoctor(DoctorRequest request) {
		return new Doctor(
				null,
				request.fullName(),
				request.crm(),
				request.specialty(),
				request.phone(),
				request.email());
	}
}
