# Vital-Core Architecture

## Architectural Style

`vital-core` follows Clean Architecture with responsibility-based packages. Domain rules are independent of Spring, HTTP, persistence, and security frameworks.

The repository starts with domain entities, application services, REST adapters, and JPA/H2 persistence. Future features include AI implementations and additional infrastructure adapters.

## Implemented Structure

```text
src/main/java/
  com/vitalcore/
    domain/
      Patient.java
      PatientRepository.java
      Doctor.java
      DoctorRepository.java
      VitalSigns.java
      VitalSignsRepository.java
      Consultation.java
      ConsultationRepository.java
    application/
      PatientService.java
      DoctorService.java
      VitalSignsService.java
      ConsultationService.java
    infrastructure/
      web/
        PatientController.java
        PatientRequest.java
        PatientResponse.java
        DoctorController.java
        DoctorRequest.java
        DoctorResponse.java
        VitalSignsController.java
        VitalSignsRequest.java
        VitalSignsResponse.java
        ConsultationController.java
        ConsultationRequest.java
        ConsultationResponse.java
      persistence/
        model/
          PatientEntity.java
          DoctorEntity.java
          VitalSignsEntity.java
          ConsultationEntity.java
        repository/
          JpaPatientRepository.java
          JpaDoctorRepository.java
          JpaVitalSignsRepository.java
          SpringDataPatientRepository.java
          SpringDataDoctorRepository.java
          SpringDataVitalSignsRepository.java
          JpaConsultationRepository.java
          SpringDataConsultationRepository.java
      config/
        PatientConfiguration.java
        DoctorConfiguration.java
        VitalSignsConfiguration.java
        ConsultationConfiguration.java
        OpenApiConfiguration.java
    vital_core/
      VitalCoreApplication.java
```

The implemented patient area contains `Patient`, the `PatientRepository` domain port, `PatientService`, the JPA adapter, the patient REST web adapter, and Spring configuration.
`com.vitalcore.vital_core.VitalCoreApplication` is the Spring entry point.

The web adapter exposes `/api/patients` CRUD operations and delegates to `PatientService`. `PatientConfiguration` creates the application and repository beans. `OpenApiConfiguration` provides application metadata for Springdoc/OpenAPI.

The implemented doctor area contains `Doctor`, `DoctorRepository`, `DoctorService`, JPA persistence, the REST web adapter, and Spring configuration. `/api/doctors` provides CRUD operations.

The implemented vital signs area contains `VitalSigns`, `VitalSignsRepository`, `VitalSignsService`, JPA persistence, the REST web adapter, and Spring configuration. `/api/vital-signs` creates assessments and retrieves assessments by ID or patient.

The implemented consultation area contains `Consultation`, `ConsultationRepository`, `ConsultationService`, JPA persistence, a REST web adapter, and Spring configuration. `Consultation` is a mutable domain class with a UUID and `Patient`, `Doctor`, and `VitalSigns` references. Its constructor and mutators reject null references. It does not compare or validate IDs between the referenced objects.

The consultation flow resolves existing `Patient`, `Doctor`, and `VitalSigns` records by their IDs, assigns a random consultation UUID, persists the consultation, and supports create, find-by-ID, and list operations. The REST adapter exposes `/api/consultations`; `POST` uses `ConsultationRequest`, returns `201 Created` with a `Location` header and `ConsultationResponse`, and unknown references produce `400 Bad Request`. `GET /api/consultations/{id}` returns `200 OK` or `404 Not Found`, while `GET /api/consultations` returns the consultation list.

### Implemented Persistence

The application uses Spring Data JPA repositories and H2:

- `PatientEntity`, `DoctorEntity`, `VitalSignsEntity`, and `ConsultationEntity` are Jakarta Persistence entities.
- `ConsultationEntity` stores required many-to-one associations to patient, doctor, and vital-sign records.
- `vital_signs_symptoms` stores the element collection associated with vital-sign assessments.
- `JpaPatientRepository`, `JpaDoctorRepository`, `JpaVitalSignsRepository`, and `JpaConsultationRepository` adapt Spring Data repositories to domain ports.
- Configuration in `application.properties` uses `jdbc:h2:mem:vital-core`.
- `spring.jpa.hibernate.ddl-auto=create-drop` recreates the in-memory schema according to the application lifecycle.

H2 is an in-memory database: restarting or stopping the application clears persisted records.

### Verification Status and Known Gaps

The consultation domain, application, persistence, and REST areas have tests. However, the test review identified unresolved gaps: explicit null/absent reference-ID cases are missing, and JPA tests do not assert complete persisted association/scalar mapping. These gaps are not considered corrected.

AI implementations and security configuration remain planned and are not part of the implemented consultation flow.

## Target Package Structure

This structure describes the planned organization. It must not be interpreted as an inventory of implemented classes:

```text
src/main/java/com/vitalcore/
  domain/
  application/
  ai/
    math/
    level1_rules/
    level2_ml/
    level3_neural/
  infrastructure/
    web/
    persistence/
      model/
      repository/
    security/
    config/
```

## Layer Responsibilities

### Domain

- Entities, immutable value objects, and domain services.
- Domain ports for repository and AI capabilities.
- Valid business state transitions.
- Pure Java only.
- No Spring, JPA, HTTP, persistence, or security dependencies.

### Application

- Use cases and operation orchestration.
- Coordination of domain entities and domain ports.
- Application authorization policies when a policy is operation-specific.
- No HTTP request/response types, SQL, JPA, Spring Data, or framework security context.

### AI

- Pure-Java vectors, matrices, algorithms, and models.
- Implementations of domain AI ports.
- Explainable factors for each prediction.
- No external ML/DL libraries and no infrastructure dependencies.

### Infrastructure

#### Web

- REST controllers and HTTP DTOs.
- Request validation and response mapping.
- Delegation to application use cases.
- No business rules or direct repository access.

#### Persistence

- `model` contains persistence representations and framework annotations.
- `repository` implements domain repository ports.
- Repository adapters map between persistence models and domain objects.
- Persistence code must not perform domain state transitions.

#### Security

- Extracts authenticated identity and roles from Spring Security or another framework.
- Supplies identity data to application use cases.
- Must not contain domain calculations or entity-specific business rules.

#### Config

- Creates Spring beans.
- Connects application use cases to AI and persistence implementations.
- Contains framework composition only.

## Dependency Rule

```text
Infrastructure
      |
      v
Application -> Domain
      |
      v
AI implementation -> Domain port

Persistence implementation -> Domain repository port
```

Infrastructure may depend inward on application and domain abstractions. Application and domain do not depend outward on infrastructure.

## SOLID Guidelines

- Follow the Single Responsibility Principle.
- Depend on domain abstractions rather than concrete implementations.
- Keep use cases open to interchangeable implementations through ports.
- Use constructor injection.
- Prefer immutable records for DTOs and value objects when mutation is unnecessary.
- Replace magic numbers with named constants.
- Keep classes focused on one responsibility.

## Verification

Run the Spring context and unit tests with:

```bash
./mvnw test
```

## Safety

`vital-core` is an educational preventive-monitoring simulation. It must not be presented or used as a clinical diagnosis system.
