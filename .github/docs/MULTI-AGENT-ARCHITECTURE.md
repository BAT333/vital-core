# Arquitetura Multiagente (`vital-core`)

Este projeto adota uma **arquitetura híbrida**:
- **Delegation (`agent`)** para toda a orquestração interna do pipeline (`Orchestrator` controla cada transição).
- **Handoff (`request_agent_handoff`)** exclusivamente opcional na fronteira da conversa principal.

## Fluxo Oficial
1. `PLANNING` -> `Planner`
2. `ARCHITECTURE` -> `Java & Spring Boot Architect Agent` (obrigatório se `requiresArchitectureReview: true`)
3. `DEVELOPMENT` -> `Java Developer`
4. `TESTING` -> `Test Case Reviewer`
5. `CODE_REVIEW` -> `Code Reviewer`
6. `DOCUMENTATION` -> `Docs Agent` (skill `.github/skills/java-spring-boot-docs/SKILL.md`)
7. `DONE` -> conclusão consolidada
