---
name: 'Documentation'
description: 'Use when creating or updating repository documentation.'
applyTo: "docs/**/*.md, **/README.md"
---

# Documentation Rules

## Language and Accuracy

- Write technical documentation in English.
- Use repository identifiers exactly as declared in Java code.
- Describe only classes, endpoints, formulas, and layers that are implemented or clearly label them as planned.
- Keep package names and dependency directions consistent with the source tree.

## Architecture Structure

- Separate domain, application, AI, web, persistence, security, and configuration responsibilities.
- Do not present MVC classes as domain or application classes.
- Document persistence models separately from domain entities.
- Document repository implementations as adapters of domain ports.
- Treat infrastructure security as a framework boundary, not as domain policy.

## Structure

- Use headings to organize each document.
- Use tables for bounded contexts, package responsibilities, and AI stages.
- Use fenced code blocks for package trees and dependency flows.
- Add endpoint examples only after an endpoint exists.
- Do not present future features as already available.

## AI Documentation

- State the purpose and mathematical approach of an implemented model.
- Document input features and explainability factors.
- Do not describe external machine-learning libraries as part of `com.vitalcore.ai`.

## Safety

- Include the educational-only and not-a-diagnostic disclaimer in product or clinical-overview documentation.
