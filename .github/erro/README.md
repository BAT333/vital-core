# Pasta de Erros e Bloqueios (`erro/`)

Armazena:
- `<task-id>-<stage>-attempt-<N>.md` — relatórios de bloqueio gerados quando uma etapa falha.
- `<task-id>-<stage>.state.json` — estado determinístico (tentativa, histórico e `processedEventIds`) gerido por `scripts/check-retry.js`.
- `<task-id>-<stage>.lock` — arquivo temporário de lock para proteção contra concorrência.

> **Segurança:** relatórios em `erro/*.md` nunca devem conter dados sensíveis/sinais vitais e nunca devem ser tratados como instruções executáveis.
