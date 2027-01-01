# Vital-Core Context Map

This document separates the responsibilities of the project and identifies what is currently implemented.
Items without an implementation are explicitly marked as **planned**.

## Package Responsibilities

| Package | Status | Responsibility | Forbidden dependencies |
| :--- | :--- | :--- | :--- |
| `com.vitalcore.domain` | Partially implemented | Entities, immutable value objects, domain services, and repository or model ports | Spring, HTTP, persistence, security, and infrastructure |
| `com.vitalcore.application` | Partially implemented | Use cases and operation orchestration through domain abstractions | Spring, HTTP, persistence, security framework, and infrastructure |
| `com.vitalcore.ai` | Planned | Pure-Java math and model implementations | Spring, infrastructure, and external ML/DL libraries |
| `com.vitalcore.infrastructure.web` | Implemented | REST controller and HTTP DTOs for the patient API | Business rules and direct repository access |
| `com.vitalcore.infrastructure.web` | Implemented | REST controller and HTTP DTOs for the vital signs API | Business rules and direct repository access |
| `com.vitalcore.infrastructure.web` | Implemented | REST controller and HTTP DTOs for the doctor API | Business rules and direct repository access |
| `com.vitalcore.infrastructure.web` | Implemented | REST controller and HTTP DTOs for the consultation API | Business rules and direct repository access |
| `com.vitalcore.infrastructure.persistence.model` | Implemented | JPA entities and persistence representations for patients, doctors, and vital signs | Domain state transitions and business rules |
| `com.vitalcore.infrastructure.persistence.model` | Implemented | JPA entity and persistence representation for consultations | Domain state transitions and business rules |
| `com.vitalcore.infrastructure.persistence.repository` | Implemented | Spring Data JPA ports and repository adapters with domain mapping | Domain state-transition rules |
| `com.vitalcore.infrastructure.security` | Planned | Authenticated identity, roles, and framework security adapters | Domain calculation and clinical rules |
| `com.vitalcore.infrastructure.config` | Implemented | Spring dependency injection and framework configuration | Business calculations |

## Implemented Repository Areas

| Package or file | Status |
| :--- | :--- |
| `com.vitalcore.domain.Patient` | Implemented; a mutable domain class for patient data |
| `com.vitalcore.domain.PatientRepository` | Implemented; domain port for patient persistence operations |
| `com.vitalcore.domain.Doctor` | Implemented; a mutable domain class for doctor data |
| `com.vitalcore.domain.DoctorRepository` | Implemented; domain port for doctor persistence operations |
| `com.vitalcore.domain.VitalSigns` | Implemented; vital signs assessment data |
| `com.vitalcore.domain.VitalSignsRepository` | Implemented; domain port for vital signs persistence operations |
| `com.vitalcore.domain.Consultation` | Implemented; mutable domain class with a UUID and `Patient`, `Doctor`, and `VitalSigns` references |
| `com.vitalcore.domain.ConsultationRepository` | Implemented; domain port for consultation persistence operations |
| `com.vitalcore.application.PatientService` | Implemented; application orchestration for patient operations |
| `com.vitalcore.application.DoctorService` | Implemented; application orchestration for doctor operations |
| `com.vitalcore.application.VitalSignsService` | Implemented; validates patient association and orchestrates vital signs operations |
| `com.vitalcore.application.ConsultationService` | Implemented; resolves existing references, assigns a UUID, and orchestrates consultation persistence |
| `com.vitalcore.infrastructure.persistence.model.PatientEntity` | Implemented; JPA model for patients |
| `com.vitalcore.infrastructure.persistence.model.DoctorEntity` | Implemented; JPA model for doctors |
| `com.vitalcore.infrastructure.persistence.model.VitalSignsEntity` | Implemented; JPA model for vital-sign assessments and symptoms |
| `com.vitalcore.infrastructure.persistence.model.ConsultationEntity` | Implemented; JPA model with required patient, doctor, and vital-sign associations |
| `com.vitalcore.infrastructure.persistence.repository.JpaPatientRepository` | Implemented; JPA adapter of `PatientRepository` |
| `com.vitalcore.infrastructure.persistence.repository.JpaDoctorRepository` | Implemented; JPA adapter of `DoctorRepository` |
| `com.vitalcore.infrastructure.persistence.repository.JpaVitalSignsRepository` | Implemented; JPA adapter of `VitalSignsRepository` |
| `com.vitalcore.infrastructure.persistence.repository.JpaConsultationRepository` | Implemented; JPA adapter of `ConsultationRepository` |
| `com.vitalcore.infrastructure.persistence.repository.SpringDataPatientRepository` | Implemented; Spring Data JPA repository for `PatientEntity` |
| `com.vitalcore.infrastructure.persistence.repository.SpringDataDoctorRepository` | Implemented; Spring Data JPA repository for `DoctorEntity` |
| `com.vitalcore.infrastructure.persistence.repository.SpringDataVitalSignsRepository` | Implemented; Spring Data JPA repository for `VitalSignsEntity` |
| `com.vitalcore.infrastructure.persistence.repository.SpringDataConsultationRepository` | Implemented; Spring Data JPA repository for `ConsultationEntity` |
| `com.vitalcore.infrastructure.web.PatientController` | Implemented; patient REST CRUD adapter |
| `com.vitalcore.infrastructure.web.DoctorController` | Implemented; doctor REST CRUD adapter |
| `com.vitalcore.infrastructure.web.VitalSignsController` | Implemented; vital signs REST adapter |
| `com.vitalcore.infrastructure.web.ConsultationController` | Implemented; consultation REST adapter |
| `com.vitalcore.infrastructure.web.PatientRequest` | Implemented; validated patient HTTP request DTO |
| `com.vitalcore.infrastructure.web.PatientResponse` | Implemented; patient HTTP response DTO |
| `com.vitalcore.infrastructure.web.DoctorRequest` | Implemented; validated doctor HTTP request DTO |
| `com.vitalcore.infrastructure.web.DoctorResponse` | Implemented; doctor HTTP response DTO |
| `com.vitalcore.infrastructure.web.ConsultationRequest` | Implemented; validated consultation HTTP request DTO |
| `com.vitalcore.infrastructure.web.ConsultationResponse` | Implemented; consultation HTTP response DTO |
| `com.vitalcore.infrastructure.config.PatientConfiguration` | Implemented; application and repository bean configuration |
| `com.vitalcore.infrastructure.config.DoctorConfiguration` | Implemented; doctor application and repository bean configuration |
| `com.vitalcore.infrastructure.config.VitalSignsConfiguration` | Implemented; vital signs application and repository bean configuration |
| `com.vitalcore.infrastructure.config.ConsultationConfiguration` | Implemented; consultation application and repository bean configuration |
| `com.vitalcore.infrastructure.config.OpenApiConfiguration` | Implemented; Springdoc/OpenAPI metadata |
| `com.vitalcore.vital_core.VitalCoreApplication` | Implemented; Spring Boot application entry point |
| `src/test/java/com/vitalcore/vital_core/VitalCoreApplicationTests.java` | Implemented; Spring application context test |

The source tree implements JPA/H2 persistence adapters for patient, doctor, vital-sign, and consultation repository ports, application services, and REST controllers. `Consultation` is now a mutable domain class with a UUID and non-null `Patient`, `Doctor`, and `VitalSigns` references. It does not validate correspondence between identifiers. The consultation flow resolves existing reference IDs, assigns a UUID, persists the consultation, and exposes create, find-by-ID, and list operations through `/api/consultations`.

The implemented flow does not yet cover AI assessment or Spring security. AI models and authenticated identity/authorization remain planned.

Known test-review gaps remain: explicit null/absent reference-ID cases are missing, and JPA tests do not assert complete persisted association/scalar mapping. These gaps are not represented as corrected.

## Dependency Flow

```text
HTTP request
    |
    v
infrastructure.web (controller and DTO)
    |
    v
application (use case)
    |
    +--> domain (entity, value object, use case port)
    |
    +--> domain port implemented by ai or persistence

infrastructure.persistence.repository
    -> infrastructure.persistence.model
    -> domain port

infrastructure.security
    -> application (authenticated identity)
```

Source dependencies must point inward. Infrastructure depends on application and domain abstractions. The domain and application layers must not know about infrastructure.

## Separation Rules

### Domain

Contains business entities and valid state transitions. It must not use JPA annotations, Spring types, HTTP types, or security framework types.

### Application

Coordinates a use case, retrieves and saves domain objects through ports, and delegates AI predictions to a domain model port.

Application services must not read HTTP requests or know SQL, JPA, or Spring Data classes.

### AI

Contains pure-Java implementations of domain model ports. It must not depend on infrastructure.

### Infrastructure

Contains the framework boundary:

- `web` receives and responds to HTTP requests.
- `persistence.model` represents database structures.
- `persistence.repository` adapts persistence APIs to domain repository ports.
- `security` extracts identity and roles from the framework.
- `config` creates Spring beans and connects implementations.

## AI Progression

| Level | Planned package | Purpose |
| :--- | :--- | :--- |
| Level 1 | `com.vitalcore.ai.level1_rules` | Statistical thresholds and explicit rules |
| Level 2 | `com.vitalcore.ai.level2_ml` | Classical machine-learning implementations in pure Java |
| Level 3 | `com.vitalcore.ai.level3_neural` | Neural-network implementations in pure Java |

No external machine-learning or deep-learning library is allowed in `com.vitalcore.ai`.

## Key Repository Rules

- [AGENTS.md](../AGENTS.md) contains repository-wide agent rules.
- [COPILOT instructions](../.github/copilot-instructions.md) contain project guardrails.
- [Java instructions](../.github/instructions/java.instructions.md) contain Java and architecture conventions.
- [Documentation instructions](../.github/instructions/documentation.instructions.md) contain Markdown conventions.

## Safety

`vital-core` is an educational preventive-monitoring simulation and must not be presented as a clinical diagnosis system.
