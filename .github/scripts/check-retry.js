#!/usr/bin/env node
/**
 * Gatekeeper determinístico de limite de tentativas (máximo: 2 por taskId + stage).
 * Características: lock file (concorrência), idempotência por eventId, gravação atômica e fail-closed.
 *
 * Uso:
 *   node .github/scripts/check-retry.js <task-id> <stage> <event-id>
 *   node .github/scripts/check-retry.js <task-id> <stage> --reset --reason="aprovado-por-humano"
 */
const fs = require('fs');
const path = require('path');

const MAX_ATTEMPTS = 2;
const LOCK_STALE_MS = 10000;
const VALID_STAGES = new Set(['PLANNING', 'ARCHITECTURE', 'DEVELOPMENT', 'TESTING', 'CODE_REVIEW', 'DOCUMENTATION']);
const SAFE_ID_RE = /^[a-zA-Z0-9_-]{1,80}$/;

function failClosed(message, code = 1, extra = {}) {
  console.log(JSON.stringify({
    status: 'BLOCKED',
    blocksProgression: true,
    requiresHumanIntervention: true,
    action: 'STOP_AND_ESCALATE',
    reason: message,
    ...extra
  }, null, 2));
  process.exit(code);
}

const args = process.argv.slice(2);
const taskId = args[0];
const stage = args[1];
const isReset = args.includes('--reset');

if (!taskId || !stage || !SAFE_ID_RE.test(taskId) || !VALID_STAGES.has(stage)) {
  failClosed('Argumentos inválidos. Esperado: <task-id> <stage> <event-id>', 2);
}

const errorDir = path.resolve(__dirname, '..', 'erro');
const statePath = path.join(errorDir, `${taskId}-${stage}.state.json`);
const lockPath = path.join(errorDir, `${taskId}-${stage}.lock`);

function ensureDir(dir) {
  if (!fs.existsSync(dir)) {
    fs.mkdirSync(dir, { recursive: true });
  }
}

function acquireLock() {
  ensureDir(errorDir);
  try {
    if (fs.existsSync(lockPath)) {
      const stat = fs.statSync(lockPath);
      if (Date.now() - stat.mtimeMs > LOCK_STALE_MS) {
        fs.unlinkSync(lockPath);
      }
    }
    const fd = fs.openSync(lockPath, 'wx');
    fs.writeFileSync(fd, JSON.stringify({ pid: process.pid, at: new Date().toISOString() }), 'utf8');
    fs.closeSync(fd);
  } catch (err) {
    failClosed(`Falha ao adquirir lock (concorrência ou I/O): ${err.message}`);
  }
}

function releaseLock() {
  try {
    if (fs.existsSync(lockPath)) fs.unlinkSync(lockPath);
  } catch (_) {}
}

function writeAtomic(filePath, data) {
  const tmpPath = `${filePath}.tmp.${process.pid}.${Date.now()}`;
  fs.writeFileSync(tmpPath, JSON.stringify(data, null, 2), 'utf8');
  fs.renameSync(tmpPath, filePath);
}

acquireLock();
try {
  let state = {
    taskId,
    stage,
    attempts: 0,
    processedEventIds: [],
    history: []
  };

  if (fs.existsSync(statePath)) {
    try {
      state = JSON.parse(fs.readFileSync(statePath, 'utf8'));
    } catch (parseErr) {
      failClosed(`Estado corrompido em ${path.basename(statePath)}: ${parseErr.message}`);
    }
  }

  if (isReset) {
    const reasonArg = args.find(a => a.startsWith('--reason='));
    if (!reasonArg || reasonArg.length <= '--reason='.length) {
      failClosed('Reset negado: informe --reason="<motivo-humano>" para auditoria.', 2);
    }
    const reason = reasonArg.slice('--reason='.length);
    state.attempts = 0;
    state.processedEventIds = [];
    state.history.push({ at: new Date().toISOString(), action: 'RESET', reason });
    writeAtomic(statePath, state);
    console.log(JSON.stringify({
      taskId,
      stage,
      status: 'RESET',
      attempt: 0,
      maxAttempts: MAX_ATTEMPTS,
      requiresHumanIntervention: false,
      reason
    }, null, 2));
    process.exit(0);
  }

  const eventId = args[2];
  if (!eventId || !SAFE_ID_RE.test(eventId)) {
    failClosed('eventId inválido ou ausente para idempotência.', 2);
  }

  if (state.processedEventIds.includes(eventId)) {
    const blocked = state.attempts >= MAX_ATTEMPTS;
    console.log(JSON.stringify({
      taskId,
      stage,
      eventId,
      idempotentReplay: true,
      status: blocked ? 'BLOCKED' : 'RETRY_ALLOWED',
      attempt: state.attempts,
      maxAttempts: MAX_ATTEMPTS,
      blocksProgression: true,
      requiresHumanIntervention: blocked,
      action: blocked ? 'STOP_AND_ESCALATE' : 'ALLOW_ONE_MORE_ATTEMPT',
      errorMarkdownPath: `.github/erro/${taskId}-${stage}-attempt-${state.attempts}.md`
    }, null, 2));
    process.exit(blocked ? 1 : 0);
  }

  state.attempts += 1;
  state.processedEventIds.push(eventId);
  const blocked = state.attempts >= MAX_ATTEMPTS;
  const decision = {
    at: new Date().toISOString(),
    eventId,
    attempt: state.attempts,
    decision: blocked ? 'STOP_AND_ESCALATE' : 'ALLOW_ONE_MORE_ATTEMPT'
  };
  state.history.push(decision);
  writeAtomic(statePath, state);

  console.log(JSON.stringify({
    taskId,
    stage,
    eventId,
    idempotentReplay: false,
    status: blocked ? 'BLOCKED' : 'RETRY_ALLOWED',
    attempt: state.attempts,
    maxAttempts: MAX_ATTEMPTS,
    blocksProgression: true,
    requiresHumanIntervention: blocked,
    action: decision.decision,
    errorMarkdownPath: `.github/erro/${taskId}-${stage}-attempt-${state.attempts}.md`
  }, null, 2));
  process.exit(blocked ? 1 : 0);
} finally {
  releaseLock();
}
