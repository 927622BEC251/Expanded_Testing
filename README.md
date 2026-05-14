# ExpandTesting Selenium Java Framework

This is a reusable Selenium-Java TestNG framework for `https://practice.expandtesting.com`.
It follows Page Object Model, central configuration, WebDriverManager setup, explicit waits,
automatic screenshots on failure, retry handling, and an advanced ExtentReports dashboard.

## Run

```bash
mvn test
```

Configuration lives in:

```text
src/test/resources/config.properties
```

Important values:

- `browser=chrome` or `firefox`
- `headless=false` so execution is visible during demo
- `timeout.seconds=30` for slower live-site actions
- `notes.user.email` can be left blank to generate a unique account per run

## Coverage

The suite contains 70 real runtime test cases:

- Authentication: registration, valid login, invalid login, logout, empty fields, invalid email, short password
- Notes: create, edit, delete, category filtering, search, boundary content checks
- Forms: inputs, dropdowns, checkboxes, radio buttons
- Alerts: JS alert, confirm, prompt accept/dismiss flows
- Dynamic and validation: dynamic loading, dynamic controls, notes validation, form validation

## Framework Structure

```text
src/test/java/com/expandtesting/base       BasePage and BaseTest
src/test/java/com/expandtesting/config     ConfigReader
src/test/java/com/expandtesting/driver     DriverFactory and DriverManager
src/test/java/com/expandtesting/listeners  Extent listener and retry wiring
src/test/java/com/expandtesting/pages      Page Object Model classes
src/test/java/com/expandtesting/tests      TestNG test classes
src/test/java/com/expandtesting/utils      Screenshots, data, reports, user journey helpers
```

## Evidence

- HTML report: `reports/expandtesting-advanced-report.html`
- Failure screenshots: `screenshots/*.png`

There is no `Thread.sleep()` usage. Test classes do not use locators or direct element actions;
all browser interaction is encapsulated in page objects and shared framework utilities.
