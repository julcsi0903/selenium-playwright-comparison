# Selenium vs. Playwright – Java Test Automation

## Project Overview

This project compares Selenium WebDriver and Playwright for Java by implementing the same automated test scenarios against the [SauceDemo](https://www.saucedemo.com/) demo application.

Both frameworks use Java, Maven, JUnit 5 and the Page Object Model (POM).

## Test Scenarios

The following scenarios are implemented with both frameworks:

1. **Successful Login** – Verify that a user can log in successfully.
2. **Failed Login** – Verify that an appropriate error message is displayed for invalid credentials.
3. **Successful Checkout** – Add a product to the cart and complete the checkout process.

Each test is repeated three times to check execution stability.

## Technology Stack

- Java 27
- Maven
- JUnit 5
- Selenium WebDriver 4.55.0
- Playwright for Java 1.66.1
- Chromium
- Page Object Model (POM)

## Project Structure

```text
src
└── test
    └── java
        └── ch.okoiostest
            ├── selenium
            │   ├── base
            │   │   └── SeleniumBaseTest.java
            │   ├── pages
            │   │   ├── LoginPage.java
            │   │   ├── InventoryPage.java
            │   │   └── CheckoutPage.java
            │   └── tests
            │       ├── SuccessfulLoginTest.java
            │       ├── FailedLoginTest.java
            │       └── CheckoutTest.java
            │
            └── playwright
                ├── base
                │   └── PlaywrightBaseTest.java
                ├── pages
                │   ├── LoginPage.java
                │   ├── InventoryPage.java
                │   └── CheckoutPage.java
                └── tests
                    ├── SuccessfulLoginTest.java
                    ├── FailedLoginTest.java
                    └── CheckoutTest.java
```

## Running the Tests

Run all tests using Maven:

```bash
mvn clean test
```

Alternatively, open the project in IntelliJ IDEA and run the test package or the Maven `test` lifecycle task.

Each test scenario is configured to run three times.

## Browser Configuration

- Selenium uses the locally installed Chrome browser.
- Playwright uses its bundled Chromium browser.
- Playwright runs in headless mode by default.

## Test Credentials

SauceDemo standard test account:

- Username: `standard_user`
- Password: `secret_sauce`

## Comparison

A separate one-page comparison document covers:

- Code structure and readability
- Locators and waiting mechanisms
- Page Object Model implementation
- Differences that should not be copied directly between frameworks