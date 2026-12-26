# Contratos JSON dos Agentes

Todos os contratos usam **JSON Schema Draft 2020-12** com `schemaVersion: "2.0.0"` e `additionalProperties: false`.

- `plan-output.schema.json`: plano gerado pelo `Planner`, incluindo regra `if/then` garantindo `nextAgent: "Java & Spring Boot Architect Agent"` quando `requiresArchitectureReview: true`.
- `agent-result.schema.json`: envelope de retorno de Delegation ao `Orchestrator`.
- `error-report.schema.json`: relatório bloqueante com `eventId` para idempotência e `errorMarkdownPath` restrito a `erro/*.md`.

Validação local:
```bash
node .github/scripts/validate-agent-output.js <plan|result|error> <arquivo.json>
```
