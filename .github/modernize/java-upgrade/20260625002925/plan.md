# Upgrade Plan: QALinkTic (20260625002925)

- **Generated**: 2026-06-24 19:20:00
- **HEAD Branch**: N/A
- **HEAD Commit ID**: N/A

## Available Tools

**JDKs**
- JDK 17: C:\Program Files\openjdk-17_windows-x64_bin\jdk-17\bin (current project JDK)
- JDK 21: **<TO_BE_INSTALLED>** (required by steps 3, 5)

**Build Tools**
- Maven 3.9.16: C:\Program Files\apache-maven-3.9.16\bin
- Maven Wrapper: not present in repository

## Guidelines

> Note: You can add any specific guidelines or constraints for the upgrade process here if needed, bullet points are preferred.

## Options

- Working branch: appmod/java-upgrade-20260625002925
- Run tests before and after the upgrade: true

## Upgrade Goals

- Upgrade Java runtime target from 17 to 21

## Technology Stack

| Technology/Dependency | Current | Min Compatible | Why Incompatible |
| --------------------- | ------- | -------------- | ---------------- |
| Java | 17 | 21 | User requested target runtime upgrade |
| Maven | 3.9.16 | 3.9.0 | Compatible; no build tool upgrade required |
| maven-compiler-plugin | 3.15.0 | 3.11.0 | Already compatible with Java 21 |
| maven-surefire-plugin | 3.5.4 | 3.0.0 | Already compatible with Java 21 |
| Serenity Core | 4.0.12 | 4.0.12 | No JDK 21 compatibility issue identified in plan scope |
| Selenium Java | 4.21.0 | 4.21.0 | No JDK 21 compatibility issue identified in plan scope |
| JUnit 4 | 4.13.2 | 4.13.2 | Compatible with Java 21 when run under modern Surefire |

## Derived Upgrades

- Increase Maven compilation target from Java 17 to Java 21 because the requested runtime target is Java 21.
- No additional framework or dependency major-version upgrade is required for this repository based on current artifact versions.

## Impact Analysis

### Dependency Changes

| File | Dependency | Current | Action | Target | Reason |
|------|------------|---------|--------|--------|--------|
| pom.xml | maven-compiler-plugin `<source>` | 17 | upgrade | 21 | Required to compile for Java 21 |
| pom.xml | maven-compiler-plugin `<target>` | 17 | upgrade | 21 | Required to compile for Java 21 |

### Source Code Changes

No source code changes are required for the Java runtime upgrade itself.

### Configuration Changes

No application configuration files require changes for a runtime-only JDK upgrade.

### CI/CD Changes

No CI/CD files were identified in the repository for this upgrade plan.

### Risks & Warnings

- **Missing JDK 21 locally**: Java 21 is not installed in the currently detected environment. Step 1 must resolve this by installing or configuring JDK 21 before compilation and test validation.
- **Runtime-only compatibility issues**: Code may compile under Java 21 but still fail at runtime due to internal API usage, reflection, or library incompatibilities. **Mitigation**: run full `mvn clean test` under Java 21 and fix any failures.

## Upgrade Steps

- Step 1: Setup Environment for Java 21
  - **Rationale**: The current system only has JDK 17 installed; Java 21 is required before any compile or test verification can complete.
  - **Changes to Make**: Install or configure JDK 21 and ensure Maven 3.9.16 is available.
  - **Verification**: `java -version` and `mvn -version` with JDK 21 available; expected result is Java 21 runtime present and Maven command usable.

- Step 2: Baseline Verification on Java 17
  - **Rationale**: Capture current build baseline and verify existing tests before changing the runtime target.
  - **Changes to Make**: None in source; run baseline build and test commands under current JDK 17.
  - **Verification**: `mvn clean test-compile -q && mvn clean test -q`; expected result is current compilation and tests pass or documented baseline status.

- Step 3: Upgrade Maven compiler target to Java 21
  - **Rationale**: Update project compilation settings to the requested runtime target in the build configuration.
  - **Changes to Make**: Update `<source>` and `<target>` values in `pom.xml` from 17 to 21.
  - **Verification**: `mvn clean test-compile -q` using JDK 21; expected result is compilation success.

- Step 4: CVE Validation & Fix
  - **Rationale**: Ensure the upgraded runtime and direct dependencies do not carry known Java dependency vulnerabilities.
  - **Changes to Make**: Scan direct dependencies and fix any reported CVEs by upgrading patch versions or BOM-managed versions as needed.
  - **Verification**: `mvn clean test-compile -q` after fixes and re-run CVE scan; expected result is no open CVEs for direct dependencies.

- Step 5: Final Validation on Java 21
  - **Rationale**: Confirm the upgrade completes successfully with full test coverage on the target runtime.
  - **Changes to Make**: Address any test failures or JDK 21 compatibility issues discovered after the upgrade.
  - **Verification**: `mvn clean test -q` using JDK 21; expected result is 100% test pass rate.
