
# Tomato Automation Project

This is an automated test framework for a **Point of Sale (POS) web application**, developed using **Selenium WebDriver**, **Cucumber (BDD)**, **TestNG**, and **Maven**.

The framework supports scenarios like **Login**, **Dine-In Sale**, **Sale Order workflows**, with modularized **Page Object Model (POM)** architecture.

---

## Project Folder Structure

```
Tomato/
├── src/
│   ├── main/
│   │   ├── java/
│   │   └── resources/
│   └── test/
│       ├── java/
│       │   ├── cucumberOption/
│       │   │   ├── LoginRunner.java
│       │   │   ├── SaleDineInRunner.java
│       │   │   └── SaleOrderRunner.java
│       │   ├── pageObjects/
│       │   │   ├── PageObjectManager.java
│       │   │   └── PageObjectSaleOrder.java
│       │   ├── stepDefinitions/
│       │   │   ├── Hooks.java
│       │   │   ├── LoginSteps.java
│       │   │   ├── SaleDineInSteps.java
│       │   │   └── SaleOrderSteps.java
│       │   ├── test_resource/
│       │   │   └── PropertyTest.java
│       │   └── utility/
│       │       ├── TestBase.java
│       │       ├── TestContextSetup.java
│       │       └── Chrome-Profile/
│       └── resources/
├── or.properties
├── pom.xml
├── target/
├── test-output/
└── .gitignore
```

---

## Core Components

### Runner Classes (cucumberOption/)
- **LoginRunner.java**: Executes login-related scenarios.
- **SaleDineInRunner.java**: Runs Dine-In sale workflows.
- **SaleOrderRunner.java**: Executes Sale Order workflows.

### Step Definitions (stepDefinitions/)
- Hooks for browser management.
- Login scenario steps.
- Dine-In workflow automation.
- Sale Order automation steps.

### Page Objects (pageObjects/)
- Encapsulates UI element interactions.
- **PageObjectSaleOrder.java** contains Sale Order page operations.
- **PageObjectManager.java** initializes page objects.

### Utilities (utility/)
- **TestBase.java**: Browser driver management.
- **TestContextSetup.java**: Dependency injection context for sharing data between steps.
- **Chrome-Profile/**: Folder for Chrome browser profiles or configurations.

### Test Resources (test_resource/)
- **PropertyTest.java**: Reads locators from `or.properties`.

---

## Automated Scenarios
1. **Login Workflow**: Launch URL → Configure connection → Authenticate.
2. **Dine-In Sale Workflow**: Table selection → Item addition → Customer selection → Billing.
3. **Sale Order Workflow**: Add items to cart → Add customer → Place order.

---

## Tech Stack
- Java 11+
- Selenium WebDriver
- Cucumber BDD
- TestNG
- Maven
- Page Object Model (POM)

---

## How to Run Tests
1. Clone Repository:
   ```
   git clone https://github.com/arjtban/Tomato.git
   cd Tomato
   ```

2. Build Project:
   ```
   mvn clean install
   ```

3. Run Test Scenarios:
   ```
   mvn test
   ```

---

## .gitignore Highlights
```gitignore
.settings/
.classpath
.project
test-output/
target/classes/
target/generated-sources/
```
---

## Future Scope
- Extent/Allure Reports Integration.
- Cross-browser test execution.
- Data-driven testing.
- CI/CD integration with Jenkins/GitHub Actions.
