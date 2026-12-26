# Vital-Core Agents Bundle (v3 — Arquitetura Híbrida)

Estrutura completa da arquitetura multiagente do `vital-core`, implementando o padrão híbrido:
- **Delegation (`agent`)** para toda a orquestração interna controlada pelo `Orchestrator`.
- **Handoff (`request_agent_handoff`)** somente na fronteira da conversa principal (opcional/interativo).
- **Docs Agent** acionado automaticamente após aprovação do `Code Reviewer`, seguindo `.github/skills/java-spring-boot-docs/SKILL.md`.
- **Contratos JSON Schema Draft 2020-12** com `schemaVersion`, regras condicionais (`if`/`then`) e `additionalProperties: false` em objetos internos.
- **Gatekeeper determinístico (`check-retry.js`)** com lock de concorrência, idempotência por `eventId`, gravação atômica e fail-closed.

## Estrutura de pastas (`.github/`)

```text
vital-core/
└── .github/
    ├── agents/
    │   ├── vital-core-orchestrator.agent.md
    │   ├── planner.agent.md
    │   ├── java-spring-boot-architect.agent.md
    │   ├── java-developer.agent.md
    │   ├── test-case-reviewer.agent.md
    │   ├── code-reviewer.agent.md
    │   └── docs-agent.agent.md
    ├── schemas/
    │   ├── plan-output.schema.json
    │   ├── agent-result.schema.json
    │   └── error-report.schema.json
    ├── scripts/
    │   ├── check-retry.js
    │   └── validate-agent-output.js
    ├── erro/
    │   └── README.md
    └── docs/
        ├── MULTI-AGENT-ARCHITECTURE.md
        ├── AGENT-CONTRACTS.md
        └── RETRY-POLICY.md
```

## Fluxo Interno (Delegation)

```text
Orchestrator
  -> Planner (plan-output.schema.json)
  -> [Architect se requiresArchitectureReview = true]
  -> Java Developer (agent-result.schema.json | error-report.schema.json)
  -> Test Case Reviewer (agent-result.schema.json | error-report.schema.json)
  -> Code Reviewer (agent-result.schema.json | error-report.schema.json)
  -> Docs Agent (atualiza README PT-BR e docs/ via java-spring-boot-docs)
  -> DONE
```
