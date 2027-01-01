package com.vitalcore.infrastructure.web;

import com.vitalcore.application.ConsultationService;
import com.vitalcore.domain.Consultation;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/consultations")
public class ConsultationController {

	private final ConsultationService consultationService;

	public ConsultationController(ConsultationService consultationService) {
		this.consultationService = consultationService;
	}

	@PostMapping
	public ResponseEntity<ConsultationResponse> create(
			@Valid @RequestBody ConsultationRequest request) {
		Consultation consultation = consultationService.save(
				request.patientId(),
				request.doctorId(),
				request.vitalSignsId());
		ConsultationResponse response = ConsultationResponse.from(consultation);
		URI location = ServletUriComponentsBuilder.fromCurrentRequest()
				.path("/{id}")
				.buildAndExpand(consultation.getId())
				.toUri();
		return ResponseEntity.created(location).body(response);
	}

	@GetMapping("/{id}")
	public ResponseEntity<ConsultationResponse> findById(@PathVariable UUID id) {
		return consultationService.findById(id)
				.map(ConsultationResponse::from)
				.map(ResponseEntity::ok)
				.orElseGet(() -> ResponseEntity.notFound().build());
	}

	@GetMapping
	public List<ConsultationResponse> findAll() {
		return consultationService.findAll().stream()
				.map(ConsultationResponse::from)
				.toList();
	}

	@ExceptionHandler(IllegalArgumentException.class)
	public ResponseEntity<Void> handleIllegalArgumentException(IllegalArgumentException exception) {
		return ResponseEntity.badRequest().build();
	}
}
