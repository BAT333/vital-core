---
name: vital-feature
description: >-
  Starts the Vital-Core feature development workflow.
  Use when the user requests a new feature, endpoint implementation,
  service, or architectural change.
argument-hint: "[describe the desired feature]"
disable-model-invocation: true
---

# Vital Feature Workflow

## Objective

Start the Vital-Core development workflow
using the Vital-Core Review & Architecture Orchestrator.

## Responsibility

This Skill serves as the entry point for requests
involving new features.

It does not replace the Orchestrator and does not execute
development directly.

## Procedure

1. Identify the request provided after the command.
2. Use the Orchestrator as the coordinator.
3. Route the request to the Planner.
4. Respect the pipeline defined by the Orchestrator.
5. Consult the Architect when the planning requires
   architectural evaluation.
6. Route the implementation to the Java Developer.
7. Request evaluation from the Test Case Reviewer.
8. Request evaluation from the Code Reviewer.
9. Return the consolidated result to the user.

## Rules

- Do not bypass the Planner.
- Do not allow the Developer to start before
  the plan is approved.
- Respect individual agent permissions.
- Respect the two-attempt limit.
- Do not skip reviewer validation.
- Do not modify the project's architecture rules.

## Mandatory Context

Consider the following reference sources:

- docs/CONTEXT-MAP.md
- docs/ARCHITECTURE.md
- docs/PRODUCT.md

The Orchestrator must follow its instructions
and the output contracts already defined in the project.

## Expected Output

Present:

1. Task identification.
2. Completed planning.
3. Executed steps.
4. Performed tests.
5. Review results.
6. Pending items or need for human intervention.
