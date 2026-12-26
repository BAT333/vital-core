#!/usr/bin/env bash
set -euo pipefail

TARGET_DIR="${1:-.}"

if [[ ! -d "$TARGET_DIR" ]]; then
  echo "ERROR: Target directory not found: $TARGET_DIR" >&2
  exit 1
fi

# Resolve the target so that build commands can safely run from its root.
TARGET_DIR="$(cd "$TARGET_DIR" && pwd)"

echo "==> Validating Java tests in: $TARGET_DIR"

mapfile -t TEST_FILES < <(
  find "$TARGET_DIR" \
    -type d \( -name .git -o -name .gradle -o -name target -o -name build \) -prune -o \
    -type f \( -name "*Test.java" -o -name "*Tests.java" -o -name "*IT.java" \) -print |
    sort
)

if [[ ${#TEST_FILES[@]} -eq 0 ]]; then
  echo "WARNING: No test files (*Test.java, *Tests.java, or *IT.java) found in $TARGET_DIR."
  exit 0
fi

echo "Found ${#TEST_FILES[@]} test file(s)."

WARNINGS=0
for file in "${TEST_FILES[@]}"; do
  if ! grep -qE '@Test\b|@ParameterizedTest\b|@RepeatedTest\b|@TestFactory\b' "$file"; then
    echo "WARNING [$file]: No recognized JUnit test annotation found."
    WARNINGS=$((WARNINGS + 1))
  fi

  if grep -q 'Thread\.sleep[[:space:]]*(' "$file"; then
    echo "WARNING [$file]: Thread.sleep detected (possible test flakiness)."
    WARNINGS=$((WARNINGS + 1))
  fi

  if grep -q '@Disabled\b' "$file"; then
    echo "WARNING [$file]: @Disabled detected; check for a documented reason or tracking issue."
    WARNINGS=$((WARNINGS + 1))
  fi

  if grep -qE 'System\.out\.println|printStackTrace[[:space:]]*\(' "$file"; then
    echo "WARNING [$file]: Direct console output or stack-trace printing detected."
    WARNINGS=$((WARNINGS + 1))
  fi
done

echo "==> Static checks completed with $WARNINGS warning(s)."

if [[ -f "$TARGET_DIR/pom.xml" ]] && command -v mvn >/dev/null 2>&1; then
  echo "==> Running tests with Maven..."
  (cd "$TARGET_DIR" && mvn test)
  echo "Maven tests completed successfully."
elif [[ -x "$TARGET_DIR/gradlew" ]]; then
  echo "==> Running tests with the Gradle Wrapper..."
  (cd "$TARGET_DIR" && ./gradlew test)
  echo "Gradle tests completed successfully."
elif [[ ( -f "$TARGET_DIR/build.gradle" || -f "$TARGET_DIR/build.gradle.kts" ) ]] && command -v gradle >/dev/null 2>&1; then
  echo "==> Running tests with Gradle..."
  (cd "$TARGET_DIR" && gradle test)
  echo "Gradle tests completed successfully."
else
  echo "INFO: No usable Maven or Gradle build tool detected. Only static checks were performed."
fi
