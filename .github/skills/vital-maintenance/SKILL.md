---
name: vital-maintenance
description: >-
  Starts the Vital-Core maintenance workflow.
  Use when the user requests a bug fix, refactoring,
  behavior adjustment, dependency update, or regression resolution.
argument-hint: "[describe the required maintenance, bug, or refactoring]"
disable-model-invocation: true
---

# Vital Maintenance Workflow

## Objective

Start the Vital-Core maintenance workflow
using the Vital-Core Review & Architecture Orchestrator.

## Responsibility

This Skill serves as the entry point for corrective,
minor evolutionary, or technical maintenance requests.

It does not replace the Orchestrator and does not execute
changes directly.

## Procedure

1. Identify the maintenance task, symptom, or regression provided after the command.
2. Use the Orchestrator as the coordinator.
3. Route the request to the Planner for diagnosis and change scoping.
4. Respect the pipeline defined by the Orchestrator.
5. Consult the Architect when the fix or refactoring impacts
   module boundaries, contracts, data, or architecture.
6. Route the fix or refactoring to the Java Developer.
7. Request evaluation from the Test Case Reviewer, requiring regression coverage.
8. Request evaluation from the Code Reviewer.
9. Return the consolidated result to the user.

## Rules

- Do not bypass the Planner.
- Do not allow the Developer to start before
  the diagnosis and maintenance plan are approved.
- Preserve expected behavior outside the maintenance scope.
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

1. Maintenance identification and root cause.
2. Approved planning and scope.
3. Executed steps.
4. Regression and validation tests performed.
5. Review results.
6. Pending items, side effects, or need for human intervention.
