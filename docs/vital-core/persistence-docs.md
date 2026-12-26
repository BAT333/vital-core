# Persistence with Spring Data JPA and H2

## Implemented Scope

The application uses Spring Data JPA for patient and vital-sign persistence. The default datasource is H2 in memory.

## Dependencies

`pom.xml` contains:

- `org.springframework.boot:spring-boot-starter-data-jpa`
- `com.h2database:h2` with runtime scope

## Configuration

`src/main/resources/application.properties` configures:

```properties
spring.datasource.url=jdbc:h2:mem:vital-core;DB_CLOSE_DELAY=-1;DB_CLOSE_ON_EXIT=FALSE
spring.datasource.driver-class-name=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=
spring.jpa.hibernate.ddl-auto=create-drop
spring.jpa.open-in-view=false
```

The H2 database is process-local and in memory. `create-drop` creates the schema for the application lifecycle and removes it when the persistence context closes.

## Mappings

| Domain/port | JPA entity | Table |
| :--- | :--- | :--- |
| `PatientRepository` | `PatientEntity` | `patients` |
| `VitalSignsRepository` | `VitalSignsEntity` | `vital_signs` |

Vital-sign symptoms use a JPA element collection stored in `vital_signs_symptoms`.

## Repository Flow

```text
Application service
  -> domain repository port
  -> Jpa*Repository adapter
  -> Spring Data JPA repository
  -> JPA entity/H2
```

The adapters perform domain/entity mapping. Domain and application code do not depend on JPA types.

## Limitations

- H2 data is not durable across application restarts.
- This is a study/test configuration, not a production datasource setup.
- No migration tool or seed data is configured.
