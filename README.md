# Veeva SDET Capstone — Multi-Module Hybrid Automation Framework

A multi-module Maven automation framework developed using **Java 17, Selenium WebDriver, REST Assured, Cucumber BDD, TestNG, and Jenkins**.

The framework demonstrates reusable automation infrastructure, REST API CRUD and JSON Schema contract validation, Selenium UI automation, behavior-driven testing, parallel scenario execution, and CI/CD integration.

The current implementation includes:

- **Framework Core:** Reusable configuration, browser management, data utilities, JSON utilities, custom exceptions, and screenshot handling.
- **API Automation:** REST API CRUD testing, Bearer token request configuration, and JSON Schema validation against a sample REST API.
- **UI Automation:** Selenium Page Object Model implementation with positive and negative login scenarios on the OrangeHRM demo application.
- **BDD & Test Execution:** Cucumber feature files, TestNG integration, scenario tagging, assertions, and parallel execution.
- **CI/CD:** Jenkins pipeline for build, API test execution, and UI smoke testing.

The project follows enterprise-oriented automation engineering practices and demonstrates concepts relevant to Veeva and life-sciences quality engineering.

## Project Architecture

```text
veeva-sdet-capstone-framework/
├── pom.xml                  # Parent POM (versions, profiles, plugins)
├── Jenkinsfile              # CI/CD pipeline (Build -> API -> UI Smoke)
│
├── framework-core/          # Module 1: Reusable engine (zero test cases)
│   ├── config/              # ConfigurationManager (Singleton), TestConfig (Builder)
│   ├── driver/              # DriverFactory (ThreadLocal WebDriver)
│   ├── exceptions/          # FrameworkException (Custom RuntimeException)
│   └── utils/               # CsvDataUtil (Streams), JsonUtil, ScreenshotUtil
│
├── api-tests/               # Module 2: Independent REST API suite
│   ├── client/              # ApiClient (CRUD & Bearer token auth)
│   └── tests/               # DocumentApiCrudTest + JSON Schema validation
│
└── ui-bdd-tests/            # Module 3: Selenium UI + Cucumber BDD suite
    ├── pages/               # BasePage, LoginPage, DashboardPage
    ├── hooks/               # Setup, teardown & failure screenshots
    ├── steps/               # Gherkin step definitions + assertions
    └── features/            # DocumentApproval.feature (@REQ-101)
```

---

## Key Design Decisions

* **Multi-Module Separation:** `api-tests` runs in seconds without loading Selenium dependencies, while `framework-core` stays reusable across projects.
* **Thread-Safe Execution:** `ConfigurationManager` uses a **Double-Checked Locking Singleton**, `TestConfig` uses the **Builder Pattern**, and `DriverFactory` isolates browsers with `ThreadLocal<WebDriver>`.
* **Clean Data & Error Handling:** `CsvDataUtil` filters active test data using **Java 8 Streams & Lambdas**, and `FrameworkException` provides clear runtime error context.
* **Requirement Traceability:** Feature files use Jira-style tags (`@REQ-101`, `@Smoke`, `@Regression`) mapped to Maven execution profiles.

---

## How to Run

### 1. Clone & Build Core Module
```bash
git clone <YOUR_GITHUB_REPOSITORY_URL>
cd veeva-sdet-capstone-framework
mvn clean install -DskipTests
```

### 2. Run API Suite
```bash
mvn test -pl api-tests
```

### 3. Run UI BDD Suites
```bash
# Run Smoke tests
mvn test -pl ui-bdd-tests -Psmoke

# Run full Regression suite in headless mode
mvn test -pl ui-bdd-tests -Pregression -Dheadless=true
```

---

## CI/CD Pipeline (`Jenkinsfile`)

The root `Jenkinsfile` automates three stages on every commit:
1. **Build & Compile:** Runs `mvn clean test-compile` across all modules.
2. **API Suite:** Runs `mvn test -pl api-tests` as a fast backend quality gate.
3. **UI Smoke Suite:** Runs `mvn test -pl ui-bdd-tests -Psmoke -Dheadless=true` and archives Cucumber HTML/JSON reports.
