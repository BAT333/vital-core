---
name: 'Java development'
description: 'Use when creating or updating Java source and test files.'
applyTo: "src/**/*.java"
---

# Java Development Rules

## Language and Style

- Use English for identifiers, comments, Javadoc, tests, and exceptions.
- Prefer immutable `record` types for DTOs and immutable value objects.
- Use constructor injection for required dependencies.
- Keep methods small and give each class one clear responsibility.
- Replace magic numbers with named constants.
- Use meaningful names instead of abbreviations.

## Package and Responsibility Boundaries

- `com.vitalcore.domain`: entities, immutable value objects, domain services, and ports.
- `com.vitalcore.application`: use cases and orchestration.
- `com.vitalcore.ai`: pure-Java AI implementations of domain ports.
- `com.vitalcore.infrastructure.web`: Spring controllers and HTTP DTOs.
- `com.vitalcore.infrastructure.persistence.model`: persistence representations.
- `com.vitalcore.infrastructure.persistence.repository`: repository implementations and mapping.
- `com.vitalcore.infrastructure.security`: identity and framework security adaptation.
- `com.vitalcore.infrastructure.config`: Spring bean configuration.

Do not mix MVC, persistence, security, application, and domain responsibilities in the same class or package.

## Clean Architecture

- Domain code must not import Spring, HTTP, persistence, security, or infrastructure packages.
- Application code must not import HTTP, persistence, security framework, or Spring infrastructure types.
- AI code must not import Spring or infrastructure packages.
- Controllers must only map HTTP input/output and delegate to use cases.
- Repository implementations must implement domain ports and map persistence models to domain objects.
- Persistence models must not implement domain state-transition rules.
- Security code must extract identity and roles at the infrastructure boundary.

## SOLID

- Depend on domain abstractions instead of concrete implementations.
- Keep implementations interchangeable through ports.
- Avoid unnecessary public APIs and implementation-specific exposure.
- Extract a collaborator only when it represents a real responsibility.

## From-Scratch AI

- Do not use Weka, DL4J, Smile, TensorFlow, or another external ML/DL library inside `com.vitalcore.ai`.
- Implement vectors, matrices, dot products, activation functions, losses, gradients, and training in pure Java.
- AI implementations must explain which factors contribute to a result.

## Testing and Verification

- Add focused tests only for behavior introduced or changed by the task.
- Run `./mvnw test` before completing Java work.
