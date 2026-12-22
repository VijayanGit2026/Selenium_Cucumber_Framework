# Selenium Cucumber Framework

Behavior-Driven Development (BDD) UI test automation framework for **SauceDemo** (`https://www.saucedemo.com/`) built with **Java 25**, **Selenium WebDriver**, **Cucumber**, **TestNG**, and **Allure**.

## Overview & Purpose

This framework automates end-to-end SauceDemo browser workflows using the Page Object Model (POM) pattern, Cucumber Gherkin feature files, TestNG execution, and Allure test reporting.

## Technology Stack

| Component | Version |
| --- | --- |
| Java | 25 (maven.compiler.release = 25) |
| Build Tool | Maven |
| Selenium WebDriver | 4.52.0 |
| Cucumber (cucumber-java, cucumber-testng) | 7.34.9 |
| TestNG | 7.12.0 |
| Allure (allure-cucumber7-jvm) | 3.1.1 |
| Maven Compiler Plugin | 3.14.1 (release = 25) |
| Maven Surefire Plugin | 3.5.4 |

## Prerequisites

- **JDK 25** (Eclipse Temurin JDK 25 recommended)
- **Google Chrome**
- **Maven** (embedded in Eclipse m2e or standalone CLI)
- **Allure CLI** (optional, required only to generate and open HTML reports)

## Architecture & Directory Structure

```text
Selenium_Cucumber_Framework/
├── pom.xml
├── .gitignore
└── src/
    ├── main/java/com/saucedemo/
    │   ├── constants/
    │   │   └── FrameworkConstants.java      # Shared URL, browser, timeout, config path, and attachment type constants
    │   ├── driver/
    │   │   └── DriverFactory.java           # Creates, retrieves, and quits the WebDriver instance
    │   ├── pages/
    │   │   ├── BasePage.java                # Shared page base class
    │   │   ├── LoginPage.java               # SauceDemo login page actions
    │   │   ├── ProductsPage.java            # Inventory / products page actions
    │   │   ├── CartPage.java                # Shopping cart page actions
    │   │   ├── CheckoutPage.java            # Customer info checkout step
    │   │   ├── CheckoutOverviewPage.java    # Order overview step
    │   │   └── CheckoutCompletePage.java    # Order confirmation page
    │   └── utilities/
    │       ├── ConfigReader.java            # Reads src/test/resources/config/config.properties
    │       └── WaitUtils.java               # Shared explicit wait helper
    └── test/
        ├── java/com/saucedemo/
        │   ├── hooks/
        │   │   └── ScenarioHooks.java       # @Before setup, @After failure screenshot & teardown
        │   ├── runners/
        │   │   └── TestRunner.java          # TestNG + Cucumber runner with Allure plugin
        │   ├── stepdefinitions/
        │   │   └── CheckoutSteps.java       # Step definitions for checkout.feature
        │   └── utilities/
        │       └── ScreenshotUtils.java     # Captures PNG bytes and attaches them to Allure
        └── resources/
            ├── config/
            │   └── config.properties        # Runtime environment configuration
            └── features/
                └── checkout.feature         # SauceDemo shopping and checkout scenario
```

## Configuration & Test Data

Runtime settings live in `src/test/resources/config/config.properties` and are loaded via `ConfigReader` from the relative path `src/test/resources/config/config.properties`:

```properties
baseUrl=https://www.saucedemo.com/
browser=chrome
implicitWait=0
explicitWait=15
headless=false
```

- Set `headless=true` to launch Chrome with `--headless=new`.
- Run commands from the project root so `ConfigReader` can resolve the relative `config.properties` path.
- **Test data:** Login credentials (`standard_user` / `secret_sauce`) and checkout customer details (`John`, `Smith`, `600001`) are currently defined directly inside `CheckoutSteps.java`.

## Browser & WebDriver Setup

- `DriverFactory.initializeDriver()` launches `ChromeDriver` via Selenium WebDriver `4.52.0` (uses Selenium Manager automatically when no driver path is specified) with `--start-maximized` and optional `--headless=new`.
- `ScenarioHooks` calls `DriverFactory.initializeDriver()` and navigates to `baseUrl` in `@Before`, attaches a PNG screenshot to Allure on failure in `@After`, and quits the browser in a `finally` block.

## Running Tests

### From Eclipse
1. Import the project via **File → Import → Maven → Existing Maven Projects**.
2. Open `src/test/java/com/saucedemo/runners/TestRunner.java`.
3. Right-click → **Run As → TestNG Test**.

### From Maven CLI
From the project root:

```powershell
mvn clean test
```

## Allure Reporting

`TestRunner` configures the Allure plugin (`io.qameta.allure.cucumber7jvm.AllureCucumber7Jvm`) along with `pretty` console output and `publish = false`. Failure screenshots are attached automatically by `ScenarioHooks` and `ScreenshotUtils`.

After execution, generate and open the HTML report (with Allure CLI installed):

```powershell
allure.cmd generate allure-results -o allure-report --clean
allure.cmd open allure-report
```

## Current Capabilities

- End-to-end SauceDemo checkout scenario (`checkout.feature`, tagged `@Regression @Checkout @Smoke @Positive`): login, add **Sauce Labs Backpack**, verify cart, complete checkout, and assert order confirmation.
- Page Object Model separation across all SauceDemo screens.
- Automatic failure screenshot attachment to Allure reports.
- Configurable base URL, timeouts, and headless Chrome execution via `config.properties`.
- Verified compilation and live test execution on **Java 25** (Eclipse Temurin `25.0.5.1+2-LTS`).

## Current Limitations

- **Single browser support:** `DriverFactory` currently supports `chrome` only (other browser names throw `IllegalArgumentException`).
- **Sequential execution:** `DriverFactory` stores a single `static WebDriver` instance and `TestRunner` sets `@DataProvider(parallel = false)`.
- **Inline test data:** Credentials and customer details are currently hardcoded in `CheckoutSteps.java` rather than external data files or feature examples.
- **No SLF4J binding in `pom.xml`:** Runtime logs a non-blocking `SLF4J(W): No SLF4J providers were found.` warning.
- **CDP version notice:** With Chrome 159 and Selenium `4.52.0`, Selenium logs a non-blocking fallback warning to CDP 156.

*This README is an initial baseline and can be expanded as new features, browsers, test data sources, and CI workflows are added.*
