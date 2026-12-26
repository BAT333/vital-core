---
name: java-spring-boot-docs
description: Creates, updates, and reviews technical documentation for vital-core (Javadoc, OpenAPI/Swagger, Portuguese README.md, ADRs, domain-scoped API docs, and general docs in AI-Studies/vital-core/docs) following repository scope and standards without inventing unimplemented behavior.
---

# Java & Spring Boot Documentation Skill

## 1. Objective & Source of Truth

Generate or review clear technical documentation that accurately reflects the existing code, without duplicating rules already defined in repository instructions or `docs/`.

Always inspect before documenting:
- Repository instructions (e.g., Copilot instructions).
- `AI-Studies/vital-core/docs/CONTEXT-MAP.md`, `AI-Studies/vital-core/docs/ARCHITECTURE.md`, and `AI-Studies/vital-core/docs/PRODUCT.md` (when present).
- The classes, interfaces, controllers, DTOs, and tests directly involved.

**Golden rule:** explicitly separate what **is implemented** from what is **planned**. Never document endpoints, fields, status codes, or workflows not confirmed in the code.

## 2. What to Document (as requested)

1. **Javadoc (Java)**
   - Document the public contract: purpose, invariants, preconditions, `@param`, `@return`, and `@throws`.
   - Avoid stating the obvious (e.g., do not write "Returns the name" for `getName()`).
   - For domain/AI types, highlight business rules, units of measure, nullability, and determinism.

2. **API Contracts (OpenAPI / Springdoc / Endpoints)**
   - Save API documentation inside `AI-Studies/vital-core/docs/<application-name>/<main-domain>/` (e.g., `AI-Studies/vital-core/docs/vital-core/patient/`).
   - Name files using the pattern `<subdomain-or-purpose>.md` (e.g., `patient-docs.md`, `doctor-docs.md`, `exams-docs.md`, `vital-signs-docs.md`).
   - Describe method, path, parameters, request/response bodies, validations (`Bean Validation`), and actual HTTP status codes.
   - Use minimal, realistic examples based on existing DTOs.
   - Never invent error codes or authentication schemes that do not exist in the current configuration.

3. **General & Domain Docs (`AI-Studies/vital-core/docs`)**
   - Save general technical guides, flows, integrations, or domain-specific docs inside `AI-Studies/vital-core/docs/<application-name>/<main-domain>/<subdomain-or-purpose>.md` (e.g., `AI-Studies/vital-core/docs/vital-core/patient/exams-docs.md`, `AI-Studies/vital-core/docs/vital-core/patient/doctor-docs.md`).
   - For cross-cutting guides not tied to a single domain (e.g., setup, authentication), save them at `AI-Studies/vital-core/docs/<application-name>/<purpose>.md` (e.g., `setup-docs.md`, `authentication-docs.md`).
   - Keep repository-wide root docs (`CONTEXT-MAP.md`, `ARCHITECTURE.md`, `PRODUCT.md`) at `AI-Studies/vital-core/docs/`.

4. **ADRs (Architecture Decision Records)**
   - Keep it lean: **Context**, **Decision**, **Alternatives Considered**, **Consequences / Trade-offs**, and **Status** (`Proposed`, `Accepted`, `Deprecated`, `Superseded`).

5. **README.md (Portuguese — PT-BR)**
   - Write `README.md` in **Brazilian Portuguese (PT-BR)**.
   - Environment requirements (exact Java/Maven/Spring Boot versions found in `pom.xml` or `build.gradle`).
   - How to run and test (actual project commands, e.g., `./mvnw test`).
   - Required product notices (e.g., educational/simulation disclaimer when applicable).

6. **Docs Sync (`AI-Studies/vital-core/docs`)**
   - When a change affects project context, architecture, boundaries, endpoints, or product behavior, update the corresponding files in `AI-Studies/vital-core/docs/` to keep everything accurate and in sync.
   - Update only the sections impacted by the change; do not rewrite unrelated docs.

## 3. Language & Style Rules

- **Skill instructions, code, Javadoc, OpenAPI specs, class/method names, and technical docs:** English (unless instructed otherwise).
- **`README.md`:** Brazilian Portuguese (PT-BR).
- **Developer explanations in conversation:** Brazilian Portuguese (PT-BR).
- Be concise, objective, and scannable (use short tables and lists when helpful).
- Do not modify production code while documenting unless explicitly requested.
- Do not add new documentation dependencies (such as Swagger/Springdoc) without authorization.

## 4. Procedure

1. Identify the requested documentation type and reference files.
2. Read the actual code and extract contracts, validations, exceptions, and constraints.
3. Mark gaps or ambiguities as **Not Verified**.
4. Generate only the requested documentation, keeping it as concise as possible while remaining complete.
5. Place domain-scoped API and general docs under `AI-Studies/vital-core/docs/<application-name>/<main-domain>/<subdomain-or-purpose>.md` (or `AI-Studies/vital-core/docs/<application-name>/<purpose>.md` for cross-cutting docs).
6. Check whether `AI-Studies/vital-core/docs/` root docs need updates to stay in sync with the documented changes, and update only what is affected.
7. At the end, briefly list what was documented/updated and any points requiring human confirmation.

## 5. Quick Quality Checklist

- [ ] Every endpoint, field, exception, and command mentioned exists in the current code/configuration.
- [ ] Planned items are clearly separated from implemented ones.
- [ ] Domain-scoped API and general docs are saved under `AI-Studies/vital-core/docs/<application-name>/<main-domain>/<subdomain-or-purpose>.md`.
- [ ] `README.md` is written in Portuguese (PT-BR).
- [ ] Impacted root files in `AI-Studies/vital-core/docs/` were checked and updated when needed.
- [ ] No business or architectural rules are contradicted.
- [ ] No production file or `pom.xml` was modified without explicit request.
