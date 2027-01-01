# Vital-Core Product Overview

## Product Purpose

`vital-core` is a Java and Spring Boot study project for preventive health triage and vital-sign risk assessment.

The project combines REST API development, Clean Architecture, SOLID principles, and a from-scratch AI engine. Its goal is educational: model progressively more complex decisions while keeping domain behavior independent of frameworks and infrastructure.

## Current Scope

The repository currently contains:

- A Spring Boot application entry point.
- A mutable `Patient` domain class.
- A `PatientRepository` domain port.
- JPA persistence adapters for patients and vital-sign assessments.
- In-memory H2 database configuration.
- A `PatientService` application service.
- A `PatientController` REST adapter with patient CRUD endpoints.
- Doctor domain, application, JPA persistence, and REST CRUD support.
- Doctor REST endpoints under `/api/doctors`.
- Springdoc/OpenAPI documentation.
- A Spring Boot application context test.
- Repository and application-service tests.
- Vital signs assessments associated with existing patients.
- JPA/H2 vital-sign persistence and REST endpoints under `/api/vital-signs`.
- A mutable `Consultation` domain class with a UUID associating `Patient`, `Doctor`, and `VitalSigns` references.
- A consultation application flow that resolves existing patient, doctor, and vital-sign IDs, assigns a UUID, and persists the consultation.
- JPA/H2 consultation persistence and REST endpoints under `/api/consultations`.
- Maven configuration for Java 25 and Spring Boot 4.2.0.

The application persists patient, doctor, vital-sign, and consultation data in H2 memory. Restarting or stopping the application can clear records.

The implemented consultation flow rejects null domain references, resolves existing reference IDs, assigns a UUID to the consultation, and supports create, find-by-ID, and list operations. `POST /api/consultations` returns `201 Created` for a valid request and `400 Bad Request` when a referenced record is unknown. `GET /api/consultations/{id}` returns `200 OK` or `404 Not Found`, and `GET /api/consultations` returns the list. The flow does not validate that the vital signs' patient ID matches the consultation's patient ID.

The consultation implementation does not yet include an AI assessment flow or security configuration. AI and authentication/authorization remain planned.

Known test-review gaps remain: explicit null/absent reference-ID cases are missing, and JPA tests do not assert complete persisted association/scalar mapping. These unresolved gaps must not be interpreted as corrected.

## Implemented Consultation Flow

The minimum implemented consultation flow is:

1. `ConsultationController` receives `patientId`, `doctorId`, and `vitalSignsId` in `ConsultationRequest`.
2. `ConsultationService` retrieves the existing patient, doctor, and vital-sign records through domain repository ports.
3. The service creates a mutable `Consultation`, assigns a UUID, and saves it through `ConsultationRepository`.
4. `JpaConsultationRepository` maps the domain objects to JPA entities and Spring Data persists them.
5. The REST adapter returns consultation IDs in `ConsultationResponse`.

This implemented flow does not invoke AI and does not apply authenticated identity or authorization.

## Intended AI Product Flow

The following AI flow is planned and is not currently available:

1. A web adapter receives an HTTP request.
2. The adapter maps request DTO data into application input.
3. A use case retrieves required domain objects through repository ports.
4. The use case invokes an AI model port.
5. The model returns a domain result with explainable contributing factors.
6. The use case requests persistence through a domain repository port.
7. The web adapter maps the domain result to an HTTP response.

This flow describes planned behavior and must not be presented as already available.

## Architectural Responsibilities

| Responsibility | Package | Product role |
| :--- | :--- | :--- |
| Business entities and rules | `com.vitalcore.domain` | Protect valid domain behavior |
| Operation orchestration | `com.vitalcore.application` | Execute use cases through domain ports |
| From-scratch prediction | `com.vitalcore.ai` | Implement explainable models |
| HTTP API | `com.vitalcore.infrastructure.web` | Translate network input and output |
| Persistence | `com.vitalcore.infrastructure.persistence` | Store and retrieve domain data |
| Authentication and roles | `com.vitalcore.infrastructure.security` | Supply external identity context |

## AI Learning Progression

| Level | Approach | Status |
| :--- | :--- | :--- |
| Level 1 | Statistical rules | Planned |
| Level 2 | Classical machine learning | Planned |
| Level 3 | Neural networks | Planned |

All implementations must be pure Java and expose explainable factors. External ML/DL libraries are not permitted inside `com.vitalcore.ai`.

## Quality Requirements

- English identifiers and code.
- Responsibility-based package organization.
- Clean Architecture dependency boundaries.
- SOLID and Clean Code practices.
- Pure-Java AI implementations.
- Verifiable behavior through Maven tests.

## Safety and Usage

`vital-core` is an educational triage simulation and preventive-monitoring study tool. It is not a medical diagnosis system and must not replace professional medical evaluation.
