#!/usr/bin/env node
/**
 * Validador leve de contratos JSON dos agentes (sem dependências externas).
 * Uso: node .github/scripts/validate-agent-output.js <plan|result|error> <arquivo.json>
 */
const fs = require('fs');
const path = require('path');

const [type, jsonFile] = process.argv.slice(2);
const schemaMap = {
  plan: 'plan-output.schema.json',
  result: 'agent-result.schema.json',
  error: 'error-report.schema.json'
};

if (!type || !schemaMap[type] || !jsonFile) {
  console.error('Uso: node .github/scripts/validate-agent-output.js <plan|result|error> <arquivo.json>');
  process.exit(2);
}

const schemaPath = path.resolve(__dirname, '..', 'schemas', schemaMap[type]);
const schema = JSON.parse(fs.readFileSync(schemaPath, 'utf8'));
const data = JSON.parse(fs.readFileSync(path.resolve(jsonFile), 'utf8'));

const errors = [];

if (typeof data !== 'object' || data === null || Array.isArray(data)) {
  errors.push('Payload deve ser um objeto JSON.');
} else {
  for (const key of schema.required || []) {
    if (!(key in data)) errors.push(`Campo obrigatório ausente: ${key}`);
  }
  if (schema.additionalProperties === false) {
    for (const key of Object.keys(data)) {
      if (!(key in (schema.properties || {}))) {
        errors.push(`Propriedade não permitida: ${key}`);
      }
    }
  }
  if (type === 'plan') {
    if (data.requiresArchitectureReview === true && data.nextAgent !== 'Java & Spring Boot Architect Agent') {
      errors.push('Inconsistência: requiresArchitectureReview=true exige nextAgent="Java & Spring Boot Architect Agent".');
    }
    if (Array.isArray(data.steps)) {
      const allowedStepKeys = new Set(['order', 'action', 'ownerAgent', 'filesOrPackages']);
      data.steps.forEach((step, idx) => {
        for (const k of Object.keys(step || {})) {
          if (!allowedStepKeys.has(k)) errors.push(`Propriedade não permitida em steps[${idx}]: ${k}`);
        }
      });
    }
  }
}

if (errors.length > 0) {
  console.log(JSON.stringify({ valid: false, type, errors }, null, 2));
  process.exit(1);
}

console.log(JSON.stringify({ valid: true, type, schema: schemaMap[type] }, null, 2));
process.exit(0);
