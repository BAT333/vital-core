---
name: java-test-validation
description: Validate, audit, and run automated Java tests using JUnit 5, Mockito, AssertJ, Maven, and Gradle. Use when the user asks to review Java test quality, identify testing anti-patterns, run test checks, or improve a Java test suite.
disable-model-invocation: true
---

# Java Test Validation

## Mission

Validate automated tests in Java projects in a reproducible and objective way. Combine automated checks from `scripts/validate-tests.sh`, quality standards from `references/testing-standards.md`, and reference examples from `examples/test-example.java`.

## When to Activate

- **Activate when:** The user asks to validate Java tests, audit or improve a test suite, review JUnit 5 / Mockito / AssertJ practices, identify testing anti-patterns, or run test checks in a Java repository.
- **Do not activate when:** The request is only about production code with no testing context, generic CI/CD configuration unrelated to Java tests, or a general question about basic Java syntax that does not involve test validation.

## Inputs and Prerequisites

- **Target path:** A Java repository or module directory. If omitted, use the current working directory (`.`).
- **Environment:** `bash` is required. Maven (`mvn`) or Gradle (`./gradlew` or `gradle`) is optional. If no build tool is available, run only the static checks and clearly report that compilation and test execution were not performed.
- **Project layout:** The target should be the repository or module root so the script can detect `pom.xml`, `build.gradle`, or `build.gradle.kts`.

## Workflow

1. **Identify the scope and build tool.**
   - Confirm that the target directory exists.
   - Identify whether the project uses Maven (`pom.xml`) or Gradle (`build.gradle`, `build.gradle.kts`, or `gradlew`).
   - If the target does not exist, report the error and ask for a valid path. Do not silently switch to another directory.

2. **Run the automated validation script.**
   - Run `bash <skill-directory>/scripts/validate-tests.sh [project-directory]`.
   - In a repository where the Skill is installed at `.github/skills/java-test-validation`, the command is:
     `bash .github/skills/java-test-validation/scripts/validate-tests.sh [project-directory]`
   - Review the exit code, discovered test files, static warnings, and whether the build tool actually ran the tests.

3. **Review standards and examples when needed.**
   - Read `references/testing-standards.md` when evaluating test naming, Arrange-Act-Assert structure, isolation, mocks, assertions, and determinism.
   - Read `examples/test-example.java` when proposing new tests or refactoring existing ones, to keep the suggested style consistent.

4. **Report findings and propose fixes.**
   - Separate **blocking failures** (such as compilation failures or failing tests) from **quality findings** (such as weak assertions, excessive mocking, vague names, or time/network dependencies).
   - Include file paths and line numbers when available.
   - Suggest concrete, verifiable changes. Do not modify production code, delete tests, or disable tests unless the user explicitly authorizes those changes.

## Exceptions and Boundaries

- **No Maven or Gradle available:** Run the static checks and explicitly state that compilation and test execution were not performed.
- **No test files found:** Report that no `*Test.java`, `*Tests.java`, or `*IT.java` files were found in the target. Suggest checking whether the path points to the correct module or repository root.
- **Disabled tests:** Flag `@Disabled` and ask for a clear reason or tracking issue. Never remove or enable/disable tests automatically.
- **Destructive changes:** Never delete, bulk-overwrite, or disable tests without explicit user confirmation.
- **Static-analysis limitations:** The shell script performs simple text-based checks. Its warnings are indicators for manual review, not proof that a test is incorrect or that a quality rule has been violated.

## Completion Criteria and Output

A validation is complete when the report includes:

1. The analyzed project/module and the command that was executed.
2. The script result, including discovered test files, warnings, and whether Maven/Gradle test execution was performed.
3. Findings grouped by severity (critical/high, medium, low), with file and line references where applicable.
4. Practical next steps to address the findings.

Never claim that tests passed unless the build tool completed successfully with a successful exit code.
