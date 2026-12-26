# ADR 001: JPA/H2 Persistence

## Status

Accepted

## Context

Vital-Core requires persistence beyond the previous process-local array/map-based repositories while preserving Clean Architecture and domain repository ports.

## Decision

Use Spring Data JPA for persistence adapters and H2 in-memory as the configured datasource. JPA entities remain in infrastructure; adapters map between entities and domain objects.

## Alternatives Considered

- **Array/map repositories:** simple for study, but do not provide database persistence and lose data when the process ends.
- **JDBC directly:** would require more infrastructure mapping code and does not use the selected Spring Data JPA dependency.
- **A durable external database:** viable for production but requires additional infrastructure and credentials not requested for this study configuration.

## Consequences / Trade-offs

- Spring Data JPA provides CRUD and derived query support.
- H2 requires no external database process and is suitable for tests and local study.
- H2 memory does not provide durable or shared data.
- Domain ports remain independent of Spring Data and JPA.
