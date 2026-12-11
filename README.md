# Veeva SDET Capstone — Multi-Module Hybrid Automation Framework

An enterprise-grade **Multi-Module Maven Automation Framework** built with **Java 17, Selenium WebDriver, REST Assured, Cucumber BDD, TestNG, and Jenkins**.

It validates end-to-end **Document Management & Role-Based Approval Workflows** by combining fast REST API checks with Selenium UI verification, Jira requirement traceability (`@REQ-101`), and parallel execution.

---

## Tech Stack

* **Core & Build:** Java 17, Maven (Multi-Module, Profiles, Surefire)
* **UI Automation:** Selenium WebDriver 4, Page Object Model, Explicit Waits
* **API Automation:** REST Assured 5, JSON Schema Validator, Jackson
* **BDD & Test Runner:** Cucumber 7 (Gherkin), TestNG 7 (Parallel Execution)
* **CI/CD & Version Control:** Jenkins (`Jenkinsfile`), Git & GitHub

---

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
