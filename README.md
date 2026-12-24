# Enterprise E-Commerce Hybrid Automation Framework

![Selenium Cucumber Docker CI](https://github.com)

End-to-end **UI + API + Database + Mobile** test automation framework built with **Java 21, Selenium WebDriver 4, Cucumber BDD, TestNG, RestAssured, Jackson ObjectMapper, Apache POI, JDBC SQL, Extent Reports, and Appium**, containerized with **Docker** on **GitHub Actions**.

## Tech Stack & Architecture
* **UI Automation:** Selenium WebDriver 4 (`PageFactory` with `@FindBy`, `@FindBys`, `@FindAll`, `ThreadLocal<WebDriver>`)
* **BDD & Test Runner:** Cucumber JVM 7 (`Feature`, `Background`, `Scenario Outline`, `@After` screenshot hooks) + TestNG (`DataProvider`, `IAnnotationTransformer`, `IRetryAnalyzer`)
* **API Automation:** RestAssured (`RequestSpecification`, `JsonPath`) + Jackson `ObjectMapper` POJO Serialization
* **Data & DB:** Apache POI (`XSSFWorkbook` Excel reader) + JDBC MySQL verification (`DBUtils`)
* **Reporting & CI/CD:** Extent Reports (`ExtentSparkReporter`), Cucumber HTML/JSON/XML reports, Docker (`selenium/standalone-chrome`), GitHub Actions

## Run Locally
```bash
mvn clean test
```