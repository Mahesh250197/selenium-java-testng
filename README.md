# Selenium Java + TestNG Automation Framework

![Java](https://img.shields.io/badge/Java-17%2B-ED8B00?style=flat-square&logo=openjdk) ![Selenium](https://img.shields.io/badge/Selenium-WebDriver-43B02A?style=flat-square&logo=selenium&logoColor=white) ![TestNG](https://img.shields.io/badge/TestNG-7-DC2626?style=flat-square) ![Maven](https://img.shields.io/badge/Maven-Build-C71A36?style=flat-square&logo=apachemaven)

A self-contained **QA portfolio demo** of a maintainable Selenium automation framework using Java, TestNG, Maven, Page Object Model and data-driven tests. The target is a fictional local login page, not an employer's application.

## Coverage

| Scenario | Type | Expected result |
| --- | --- | --- |
| Valid login | Smoke | Dashboard is visible |
| Wrong username / password | Negative | Invalid credentials |
| Blank username / password | Validation | Required-fields message |
| Logout | Regression | Login form returns |

Six test invocations including the four data-provider cases.

## Architecture

```text
src/test/java/portfolio/
├── base/BaseTest.java      # Thread-local driver lifecycle
├── pages/LoginPage.java    # Locators, explicit waits and UI actions
└── tests/LoginTest.java    # Assertions and TestNG data provider
src/test/resources/demo/login.html
.github/workflows/ci.yml
pom.xml
testng.xml
```

The fixture runs locally from the test classpath, so the application itself needs no network access. Each invocation gets its own browser via ThreadLocal; TestNG's suite runs methods with two threads.

## Run locally

Prerequisites: Java 17+, Maven 3.9+, Google Chrome/Chromium and a compatible ChromeDriver. Selenium Manager can obtain the driver when needed; initial dependency/driver installation may require internet access.

```bash
mvn test
mvn test -Dheadless=false
# If Chromium uses a non-default path:
mvn test -Dchrome.binary=/path/to/chromium
```

TestNG/Surefire reports are generated under `target/surefire-reports/`. The GitHub Actions workflow runs the suite and uploads reports.

## Engineering choices

- Page objects hide locators and browser interactions from assertions.
- Explicit waits replace fixed sleeps.
- Data providers make positive and negative coverage straightforward to extend.
- Parallel execution uses isolated browser instances and assured teardown.

> Portfolio demonstration. The fixture's credentials are deliberately fictional. No employer code or production credentials are included. Check the Actions tab for actual CI outcomes.

Maintainer: [Mahesh Harne](https://github.com/Mahesh250197).
