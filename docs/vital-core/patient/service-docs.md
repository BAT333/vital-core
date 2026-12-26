# Patient Service

## Implemented Scope

`com.vitalcore.application.PatientService` orchestrates patient operations through `com.vitalcore.domain.PatientRepository`.

It provides:

- `save(Patient patient)`
- `findById(UUID id)`
- `findAll()`
- `deleteById(UUID id)`

When `save` receives a patient without an identifier, it assigns a random UUID before delegating to the repository.

## Dependency Direction

The application service depends on the domain entity and repository port. It does not depend on HTTP, persistence frameworks, or Spring types.

The application service can receive any `PatientRepository` implementation through constructor injection.

## Tests

`PatientServiceTests` verifies identifier assignment, preservation of provided identifiers, lookup, listing, missing records, and deletion.

## Limitations

- This is an application service, not a REST endpoint.
- With the default configuration, repository contents use the H2 in-memory database and are lost when the application/database ends.
