package com.vitalcore.infrastructure.web;

import com.vitalcore.application.VitalSignsService;
import com.vitalcore.domain.VitalSigns;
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
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/vital-signs")
@Tag(name = "Vital Signs", description = "Vital signs assessments.")
public class VitalSignsController {

	private final VitalSignsService vitalSignsService;

	public VitalSignsController(VitalSignsService vitalSignsService) {
		this.vitalSignsService = vitalSignsService;
	}

	@PostMapping
	@Operation(summary = "Create a vital signs assessment")
	@ApiResponses({
			@ApiResponse(responseCode = "201", description = "Assessment created.",
					content = @Content(schema = @Schema(implementation = VitalSignsResponse.class))),
			@ApiResponse(responseCode = "400", description = "Invalid request or unknown patient.", content = @Content)
	})
	public ResponseEntity<VitalSignsResponse> create(@Valid @RequestBody VitalSignsRequest request) {
		VitalSigns saved = vitalSignsService.save(toVitalSigns(request));
		VitalSignsResponse response = VitalSignsResponse.from(saved);
		URI location = ServletUriComponentsBuilder.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(saved.getId())
				.toUri();
		return ResponseEntity.created(location).body(response);
	}

	@GetMapping("/{id}")
	@Operation(summary = "Find a vital signs assessment")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "Assessment found.",
					content = @Content(schema = @Schema(implementation = VitalSignsResponse.class))),
			@ApiResponse(responseCode = "404", description = "Assessment not found.", content = @Content)
	})
	public ResponseEntity<VitalSignsResponse> findById(
			@Parameter(description = "Assessment UUID.", required = true) @PathVariable UUID id) {
		return vitalSignsService.findById(id)
				.map(VitalSignsResponse::from)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@GetMapping
	@Operation(summary = "Find assessments by patient")
	@ApiResponse(responseCode = "200", description = "Assessments returned.",
			content = @Content(array = @ArraySchema(schema = @Schema(implementation = VitalSignsResponse.class))))
	public List<VitalSignsResponse> findByPatientId(
			@Parameter(description = "Patient UUID.", required = true) @RequestParam UUID patientId) {
		return vitalSignsService.findByPatientId(patientId).stream()
				.map(VitalSignsResponse::from)
				.toList();
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Void> handleIllegalArgumentException(IllegalArgumentException exception) {
		return ResponseEntity.badRequest().build();
	}

	private VitalSigns toVitalSigns(VitalSignsRequest request) {
		return new VitalSigns(
				null,
				request.patientId(),
				request.systolicBloodPressure(),
				request.diastolicBloodPressure(),
				request.heartRate(),
				request.respiratoryRate(),
				request.temperature(),
				request.oxygenSaturation(),
				request.symptoms() == null ? List.of() : request.symptoms(),
				request.collectedAt()
		);
	}
}
