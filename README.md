# Planner5D iOS Test Automation

iOS mobile test automation framework.

## Stack

- **Kotlin** / **JDK 21**
- **Appium** + XCUITest driver
- **JUnit 5** — test runner
- **AssertJ** — assertions
- **Allure** — test reporting
- **SmallRye Config** — YAML-based configuration

## Prerequisites

1. **Java 21** JDK installed
2. **Xcode** and iOS Simulator configured (platform version =< 26.1)
3. **Appium** server installed (`npm i -g appium`) with XCUITest driver (`appium driver install xcuitest`)

## Configuration

Device and server settings live in `src/test/resources/application.yml`:

```yaml
appium-server-url: http://127.0.0.1:4723
app-path: src/test/resources/you-are-awesome.app
device-name: iPhone 17 Pro
platform-version: 26.1
```

Adjust `device-name` and `platform-version` to match your simulator.
Also, all these properties can be set via environment variables or system variables.

## Running Tests

Start Appium server first:

```bash
appium
```

Then run tests with Gradle:

```bash
# Run all tests
./gradlew test

# Run with debug logging
./gradlew test -Dlog.level=debug
```

## Reporting

```bash
# Generate Allure report
./gradlew allureReport

# Open report in browser
./gradlew allureServe
```

Screenshots are captured automatically after each test, imported into screenshots folder and attached to the Allure report.
