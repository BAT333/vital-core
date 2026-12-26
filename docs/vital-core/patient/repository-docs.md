# Patient Repository

## Implemented Scope

The patient repository is defined as the `com.vitalcore.domain.PatientRepository` domain port and implemented through Spring Data JPA.

The port defines:

- `save(Patient patient)`
- `findById(UUID id)`
- `findAll()`
- `deleteById(UUID id)`

## Infrastructure Adapters

- `SpringDataPatientRepository` extends Spring Data `JpaRepository<PatientEntity, UUID>`.
- `JpaPatientRepository` implements `PatientRepository` and maps `PatientEntity` values to and from `Patient`.
- `PatientEntity` is the Jakarta Persistence representation mapped to the `patients` table.

`PatientConfiguration` exposes `JpaPatientRepository` as the `PatientRepository` bean.

## Dependency Direction

Infrastructure depends on the domain port and entity. Domain code does not depend on JPA or Spring Data.

## Tests

`JpaPatientRepositoryTests` verifies JPA/H2 save, lookup, listing, replacement, and deletion behavior.

## Limitations

- The default datasource is H2 in memory.
- Records are lost when the application or database process ends.
- JPA/H2 configuration is not a production database configuration.
