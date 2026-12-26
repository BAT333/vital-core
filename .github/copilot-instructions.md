# Vital-Core Copilot Instructions

## Project Overview

`vital-core` is a Java 25 and Spring Boot 4.2.0 API for preventive health triage and vital-sign risk assessment. It is also a from-scratch AI study project.

Before implementing a feature, inspect `docs/CONTEXT-MAP.md`, `docs/ARCHITECTURE.md`, and `docs/PRODUCT.md`. Separate current implementation from planned architecture.

## Strict Scope

- Create or modify only what the task explicitly requests.
- Do not add extra classes, packages, endpoints, tests, dependencies, or configuration.
- Do not describe planned packages or behavior as implemented.
- If requirements are ambiguous, state assumptions or ask before inventing behavior.

## Language

- Code, packages, class names, methods, variables, tests, commits, comments, and technical documentation use English.
- Developer explanations use Portuguese (PT-BR).

## Package Responsibilities

- `domain`: entities, immutable value objects, domain services, and ports.
- `application`: use cases and operation orchestration.
- `ai`: pure-Java AI math and model implementations.
- `infrastructure.web`: HTTP controllers and DTOs.
- `infrastructure.persistence.model`: persistence representations.
- `infrastructure.persistence.repository`: domain repository adapters and mapping.
- `infrastructure.security`: authenticated identity and framework security adaptation.
- `infrastructure.config`: dependency injection and framework configuration.

Do not mix MVC, persistence, security, application, and domain responsibilities in one package or class.

## Clean Architecture

Dependencies point inward:

```text
Infrastructure -> Application -> Domain
Infrastructure -> AI -> Domain
```

- `domain` must not import Spring or infrastructure.
- `application` must not import HTTP, persistence, security framework, or Spring infrastructure types.
- `ai` must not import Spring or infrastructure.
- Infrastructure may depend on domain abstractions and AI implementations.

## SOLID and Clean Code

- Apply the Single Responsibility Principle.
- Keep methods small and clear.
- Use constructor injection.
- Depend on abstractions instead of concrete implementations.
- Prefer immutable `record` types for DTOs and immutable value objects when mutation is unnecessary.
- Replace magic numbers with named constants.
- Keep controllers as HTTP adapters with no business logic.
- Keep use cases independent of HTTP and persistence frameworks.
- Keep persistence models free of domain state-transition rules.

## From-Scratch AI

- Do not use external ML or DL libraries in `com.vitalcore.ai`.
- Implement math and algorithms in pure Java.
- AI implementations must adapt domain ports.
- Predictions must include explainable factors.
- Add the educational-simulation disclaimer to clinical or product documentation.

## Verification

- Verify Java changes with `./mvnw test`.
- Do not introduce Maven dependencies for external AI libraries.
