# Consultation API

The consultation flow associates an existing patient, doctor, and vital-signs
record. It uses the configured H2 in-memory database and Spring Data JPA.

## Domain Model

`com.vitalcore.domain.Consultation` is a mutable Java class with:

| Component | Type | Requirement |
| :--- | :--- | :--- |
| `id` | `UUID` | Assigned by `ConsultationService` on create |
| `patient` | `Patient` | Must not be `null` |
| `doctor` | `Doctor` | Must not be `null` |
| `vitalSigns` | `VitalSigns` | Must not be `null` |

Both constructors validate all three domain references. Mutators also reject
null values. The consultation does not compare or validate identifiers across
the associated objects, and it does not contain encounter date, status,
diagnosis, or other clinical encounter data.

`ConsultationRepository` is the domain persistence port. It supports `save`,
`findById`, and `findAll`.

## Application Flow

`ConsultationService` receives `patientId`, `doctorId`, and `vitalSignsId`.
It resolves the existing objects through `PatientRepository`,
`DoctorRepository`, and `VitalSignsRepository`, rejects unknown references,
assigns a UUID, and saves the consultation through `ConsultationRepository`.

Unknown references are reported as `IllegalArgumentException` by the
application service.

## Persistence

`ConsultationEntity` is the Jakarta Persistence representation for
consultations. It stores required many-to-one associations to
`PatientEntity`, `DoctorEntity`, and `VitalSignsEntity`.

`SpringDataConsultationRepository` provides Spring Data JPA operations for
`ConsultationEntity`. `JpaConsultationRepository` adapts
`SpringDataConsultationRepository` to the domain `ConsultationRepository`
port and maps domain objects to persistence entities and back.

`ConsultationConfiguration` provides the repository adapter and application
service beans using constructor injection.

## REST API

`ConsultationRequest` requires all three UUID fields with Bean Validation
`@NotNull`. Requests with a missing reference ID are rejected by the web
adapter.

### Create a consultation

`POST /api/consultations`

```json
{
  "patientId": "3fa85f64-5717-4562-b3fc-2c963f66afa6",
  "doctorId": "4ca95f64-5717-4562-b3fc-2c963f66afa7",
  "vitalSignsId": "5da85f64-5717-4562-b3fc-2c963f66afa8"
}
```

The endpoint returns `201 Created`, a `Location` header, and:

```json
{
  "id": "6ea85f64-5717-4562-b3fc-2c963f66afa9",
  "patientId": "3fa85f64-5717-4562-b3fc-2c963f66afa6",
  "doctorId": "4ca95f64-5717-4562-b3fc-2c963f66afa7",
  "vitalSignsId": "5da85f64-5717-4562-b3fc-2c963f66afa8"
}
```

An unknown referenced record produces `400 Bad Request`.

### Find a consultation

`GET /api/consultations/{id}`

This endpoint returns `200 OK` or `404 Not Found`.

### List consultations

`GET /api/consultations`

This endpoint returns an array of consultation responses.

`ConsultationController` is the HTTP adapter. It maps
`ConsultationRequest` and `ConsultationResponse` and delegates all business
operations to `ConsultationService`. It does not access repositories directly.

## Planned and Not Implemented

The implemented flow does not include consultation update or delete operations,
AI assessment, authentication, or authorization. These behaviors are not
exposed by the consultation API.

## Known Test Gaps

The consultation domain, application, persistence, and REST areas have tests.
The test review identified unresolved gaps:

- explicit null or absent reference-ID cases;
- JPA assertions covering complete persisted association and scalar mapping.

These gaps are not represented as corrected.

`vital-core` is an educational preventive-monitoring simulation, not a
clinical diagnosis system.
