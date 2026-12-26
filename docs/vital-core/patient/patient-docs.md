# Vital-Core Patient API

The implemented REST API exposes patient CRUD operations through `PatientController`.

## OpenAPI Documentation

When the application is running:

- The Springdoc Swagger UI and OpenAPI endpoints are standard application endpoints provided by the added Springdoc dependency. Their runtime availability should be confirmed when the application is running.

The API is an educational preventive-monitoring simulation and is not a clinical diagnosis system.

## Base Path

```text
/api/patients
```

## Patient Resource

### Request and response fields

| Field | Type | Required | Description |
| :--- | :--- | :--- | :--- |
| `id` | UUID | Response only | Generated identifier. |
| `fullName` | string | Yes | Full name; must not be blank and has a maximum length of 255 characters. |
| `email` | string | Yes | Valid email address; must not be blank and has a maximum length of 255 characters. |
| `birthDate` | ISO-8601 date | No | Birth date. If provided, it must not be in the future. |
| `phone` | string | Yes | Phone number; must not be blank and has a maximum length of 50 characters. |
| `address` | string | Yes | Address; must not be blank and has a maximum length of 255 characters. |

Create and replace operations use the same request shape, without `id`.

## Endpoints

| Method | Path | Success | Description |
| :--- | :--- | :--- | :--- |
| `POST` | `/api/patients` | `201 Created` | Creates a patient and assigns a UUID. |
| `GET` | `/api/patients` | `200 OK` | Lists all patients. |
| `GET` | `/api/patients/{id}` | `200 OK` | Gets a patient by UUID. |
| `PUT` | `/api/patients/{id}` | `200 OK` | Replaces an existing patient. |
| `DELETE` | `/api/patients/{id}` | `204 No Content` | Deletes an existing patient. |

Unknown resource IDs return `404 Not Found`. Request validation failures return `400 Bad Request`.

## Examples

### Create a patient

Request:

```http
POST /api/patients
Content-Type: application/json

{
  "fullName": "Maria Silva",
  "email": "maria.silva@example.com",
  "birthDate": "1990-05-20",
  "phone": "+5511999999999",
  "address": "Rua das Flores, 123"
}
```

Response:

```http
201 Created
Location: http://localhost:8080/api/patients/{id}
Content-Type: application/json
```

```json
{
  "id": "00000000-0000-0000-0000-000000000000",
  "fullName": "Maria Silva",
  "email": "maria.silva@example.com",
  "birthDate": "1990-05-20",
  "phone": "+5511999999999",
  "address": "Rua das Flores, 123"
}
```

The example UUID is illustrative; create operations return a generated UUID.

## Storage

The current persistence adapter is `JpaPatientRepository`, backed by Spring Data JPA and the configured H2 in-memory database.
