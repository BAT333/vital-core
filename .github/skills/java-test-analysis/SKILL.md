---
name: java-test-analysis
description: Analyze Java and Spring Boot tests, identify missing scenarios and suggest improvements. Use when reviewing test quality, coverage or test architecture.
user-invocable: true
license: MIT
metadata:
  author: "Rafael Alves"
  maintainer: "Rafael Alves"
  version: "1.0.0"
  repository: "https://github.com"
  last-updated: "2026-12-19"
---

# Java Test Analysis

## Purpose

Analyze Java tests and identify opportunities for improvement.

## When to use

Use when the user requests:
- Test quality analysis.
- Identification of missing scenarios.
- JUnit test review.
- Mockito test review.
- Spring Boot testing analysis.

## Prerequisites

- Access to the Java project.
- Access to source code and test files.
- Understanding of the requested analysis scope.

## Workflow

1. Identify the target Java class.
2. Locate its corresponding test classes.
3. Analyze existing test scenarios.
4. Consult references/test-analysis-checklist.md.
5. Identify missing scenarios.
6. Present findings and recommendations.

## Execution restrictions

- Do not modify project files.
- Do not execute tests unless explicitly requested.
- Do not assume test coverage without evidence.
- Clearly distinguish verified findings from suggestions.

## Definition of Done

- Target class identified.
- Existing tests analyzed.
- Missing scenarios documented.
- Recommendations presented.
- No unauthorized modifications performed.