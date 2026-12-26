# AGENTS.md - Vital-Core

## Project Purpose

`vital-core` is a Java and Spring Boot API for preventive health triage and vital-sign risk assessment.

The project is also a from-scratch AI study project. AI implementations evolve in stages:

1. Statistical and rule-based models.
2. Classical machine-learning models.
3. Neural-network models.

Do not use external machine-learning or deep-learning libraries in `com.vitalcore.ai`.

## Current Repository State

- Java 25 and Spring Boot 4.2.0 are configured in `pom.xml`.
- `com.vitalcore.vital_core.VitalCoreApplication` starts the Spring application.
- `Patient`, `Doctor`, and `VitalSigns` domain classes are implemented.
- Use cases/application services, REST controllers, repositories, JPA/H2 persistence models, and persistence adapters exist.
- AI models and security configuration remain planned.
- The test suite was validated with 32 passing tests.

Do not describe planned classes or behaviors as implemented.

## Language Conventions

- Use English for code, packages, class names, methods, variables, tests, commits, comments, and technical documentation.
- Use Portuguese (PT-BR) for explanations directed to the developer.

## Repository Structure

Use responsibility-based packages instead of mixing domain, application, HTTP, persistence, security, and AI logic:

```text
com.vitalcore/
  domain/
  application/
  ai/
  infrastructure/
    web/
    persistence/
      model/
      repository/
    security/
    config/
```

Package responsibilities:

- `domain`: entities, immutable value objects, domain services, and repository or model ports.
- `application`: use cases and orchestration. Application code depends on domain abstractions.
- `ai`: pure-Java implementations that adapt domain model ports.
- `infrastructure.web`: HTTP controllers and request/response DTOs.
- `infrastructure.persistence.model`: persistence representations and framework annotations.
- `infrastructure.persistence.repository`: repository implementations and domain/model mapping.
- `infrastructure.security`: authentication context, identity, roles, and authorization adapters.
- `infrastructure.config`: dependency injection and framework configuration.

The package `com.vitalcore.vital_core` is only an entry-point package for the current initial implementation. New feature code must use the responsibility-based packages above.

## Clean Architecture

Source dependencies point toward the domain core:

```text
infrastructure -> application -> domain
infrastructure -> ai -> domain
```

- `domain` must not import `application`, `ai`, `infrastructure`, Spring, or HTTP classes.
- `application` must not import `infrastructure`, Spring, HTTP, persistence, or security framework classes.
- `ai` must not import `application`, `infrastructure`, or Spring; it may implement domain ports using pure Java.
- `infrastructure.persistence.model` must not contain business rules.
- `infrastructure.persistence.repository` maps persistence models to and from domain objects; it must not implement domain state transitions.
- `infrastructure.web` must only map HTTP input/output and delegate to application use cases.
- `infrastructure.security` must extract identity and roles from the framework boundary; domain-specific permissions belong in the domain or application policy.

## SOLID and Clean Code

- Follow the Single Responsibility Principle.
- Keep methods small and clear.
- Use constructor injection.
- Depend on abstractions, such as domain repository ports.
- Use immutable records for DTOs and immutable value objects when mutation is unnecessary.
- Replace magic numbers with named constants.
- Keep domain entities responsible for valid domain behavior and state transitions.
- Keep controllers free of business logic and direct repository access.
- Keep use cases independent of HTTP and persistence frameworks.

## AI Rules

- Implement vectors, matrices, dot products, activation functions, loss functions, and gradient descent in pure Java.
- AI implementations adapt domain ports.
- Every risk prediction must expose the factors that contributed to the result.
- `vital-core` is an educational preventive-monitoring simulation, not a clinical diagnosis system.

## Scope and Verification

- Make only the changes requested for the current task.
- Do not add extra classes, packages, endpoints, tests, dependencies, or configuration.
- Run `./mvnw test` before completing Java work.
