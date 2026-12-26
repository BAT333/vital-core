# Política de Retry e Gatekeeper (`check-retry.js`)

- Limite: **máximo de 2 tentativas por `taskId` + `stage`**.
- `attempt 1` falha -> `RETRY_ALLOWED` (`exit 0`): permite 1 nova tentativa.
- `attempt 2` falha -> `STOP_AND_ESCALATE` (`exit 1`): bloqueia e exige intervenção humana.
- Idempotência: o mesmo `eventId` não consome duas tentativas.
- Concorrência: protegido por arquivo `.lock` com tratamento de stale lock.
- Fail-closed: qualquer falha interna ou arquivo corrompido resulta em bloqueio seguro.
- Reset manual:
  ```bash
  node .github/scripts/check-retry.js <task-id> <stage> --reset --reason="justificativa-humana"
  ```
