# Doctor API

The doctor API is implemented under `/api/doctors` and provides CRUD operations backed by JPA/H2 persistence.

## Data model

| Field | JSON | Validation |
| :--- | :--- | :--- |
| Full name | `fullName` | Required, at most 255 characters |
| CRM | `crm` | Required, at most 50 characters |
| Specialty | `specialty` | Required, at most 255 characters |
| Phone | `phone` | Required, at most 50 characters |
| Email | `email` | Required, valid email, at most 255 characters |

## Endpoints

| Method | Path | Success status | Description |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/doctors` | `201 Created` | Creates a doctor and generates a UUID |
| `GET` | `/api/doctors` | `200 OK` | Lists doctors |
| `GET` | `/api/doctors/{id}` | `200 OK` or `404 Not Found` | Finds a doctor by UUID |
| `PUT` | `/api/doctors/{id}` | `200 OK` or `404 Not Found` | Replaces an existing doctor |
| `DELETE` | `/api/doctors/{id}` | `204 No Content` or `404 Not Found` | Deletes an existing doctor |

Invalid request bodies are rejected with `400 Bad Request`.

Unknown doctor IDs are rejected with `404 Not Found` by find, replace and delete operations.

The `crm` field is stored and validated only as a required text value in the
HTTP DTO; the API does not declare it unique or verify a professional
registration.

## OpenAPI metadata

`OpenApiConfiguration` provides the application title, API version, and
educational-use description for Springdoc/OpenAPI metadata. The `Doctors` tag
and operation summaries/responses are declared on `DoctorController`.
`DoctorRequest` and `DoctorResponse` declare field descriptions and examples
used by the generated schema.

In this revision, runtime validation confirmed `/v3/api-docs` with HTTP 200
and availability of the Swagger UI. The generated document is OpenAPI 3.1.0
for the `Vital-Core API` application (version `0.0.1-SNAPSHOT`) and includes
the `Doctors` tag, paths `/api/doctors` and `/api/doctors/{id}`, and
`DoctorRequest`/`DoctorResponse` schemas.

## Create example

```json
{
  "fullName": "Ana Souza",
  "crm": "CRM/SP 123456",
  "specialty": "Cardiology",
  "phone": "+5511999999999",
  "email": "ana.souza@example.com"
}
```

The response includes the generated UUID:

```json
{
  "id": "00000000-0000-0000-0000-000000000201",
  "fullName": "Ana Souza",
  "crm": "CRM/SP 123456",
  "specialty": "Cardiology",
  "phone": "+5511999999999",
  "email": "ana.souza@example.com"
}
```

## Replace example

`PUT /api/doctors/{id}` replaces all mutable fields represented by `DoctorRequest`.

```json
{
  "fullName": "Ana Souza",
  "crm": "CRM/SP 123456",
  "specialty": "Neurology",
  "phone": "+5511988888888",
  "email": "ana.souza@example.com"
}
```

## Delete example

`DELETE /api/doctors/{id}` returns `204 No Content` when the doctor exists. The response has no body.

## Implementation map

- `com.vitalcore.domain.Doctor` and `com.vitalcore.domain.DoctorRepository` define the domain model and persistence port.
- `com.vitalcore.application.DoctorService` generates IDs and orchestrates save, find and delete operations.
- `com.vitalcore.infrastructure.web.DoctorController`, `DoctorRequest` and `DoctorResponse` implement the HTTP adapter.
- `com.vitalcore.infrastructure.persistence.model.DoctorEntity` and `JpaDoctorRepository` implement JPA/H2 persistence.
- `com.vitalcore.infrastructure.config.DoctorConfiguration` creates the application and repository beans.

The Doctor API is educational preventive-monitoring functionality and must not
be presented as a clinical diagnosis or medical credential verification
system.
