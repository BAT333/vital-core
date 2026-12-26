# Java Testing Quality Standards

## 1. Structure and Readability

- Follow the **Arrange-Act-Assert (AAA)** pattern (or **Given-When-Then**) with a clear separation between setup, execution, and verification.
- Name test methods after the behavior and condition being verified, for example: `shouldThrowExceptionWhenAmountIsNegative`.
- Use `@DisplayName` only when it adds clarity instead of merely repeating an already descriptive method name.
- Keep each test focused on one primary rule or behavior. Avoid large tests that combine unrelated responsibilities.

## 2. Isolation and Determinism

- Each test must run independently and in any order. JUnit 5 creates a new test-class instance for each `@Test` method by default.
- Avoid mutable static state shared across tests. Use `@BeforeEach` and `@AfterEach` when setup or cleanup is required.
- Do not depend directly on the system clock. Inject a `Clock` when time affects the behavior under test.
- Avoid uncontrolled external network dependencies and `Thread.sleep(...)`. Prefer controlled test doubles, deterministic clocks, and synchronization mechanisms designed for the behavior being tested.

## 3. Mocks and Assertions

- Prefer direct, meaningful assertions, such as AssertJ's `assertThat(...)` or JUnit Jupiter assertions, over generic checks such as an isolated `assertNotNull(result)`.
- Mock external boundaries or slow/unstable dependencies. Avoid mocking simple domain objects or verifying excessive internal interactions that couple tests to implementation details.
- Verify important interactions with `verify(...)` when the interaction is part of the behavior's contract.
- Use `verifyNoMoreInteractions(...)` selectively. Do not add it mechanically when it makes tests brittle without protecting a meaningful contract.
- When testing exceptions, assert the exception type and, when relevant, a meaningful part of its message.

## 4. Common Anti-Patterns to Avoid

- Tests with no meaningful assertions.
- Tests that only catch an exception without asserting its type or expected details.
- Forgotten `@Disabled` tests without a documented reason or tracking issue.
- Dependencies on test execution order, including avoidable use of `@TestMethodOrder`.
- Shared or leftover data in databases, files, or other external resources.
- Tests that rely on real time, uncontrolled network calls, or arbitrary sleeps.
