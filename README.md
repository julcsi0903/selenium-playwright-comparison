# Selenium vs. Playwright – Java Test Automation

## Project Overview

This project compares Selenium WebDriver and Playwright for Java by implementing the same automated test scenarios against the [SauceDemo](https://www.saucedemo.com/) demo application.

Both frameworks will use Java, JUnit 5 and the Page Object Model (POM).

## Test Scenarios

The Selenium implementation covers the following scenarios:

1. **Successful Login** – Verify that a user can log in successfully.
2. **Failed Login** – Verify that an appropriate error message is displayed for invalid credentials.
3. **Successful Checkout** – Add a product to the cart and complete the checkout process.

## Technology Stack

- Java
- Maven
- JUnit 5
- Selenium WebDriver
- Chrome browser
- Page Object Model (POM)

## Project Structure

```text
src
└── test
    └── java
        └── ch.okoiostest
            └── selenium
                ├── base
                │   └── SeleniumBaseTest.java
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

Run the tests using Maven:

```bash
mvn clean test
```

Alternatively, open the project in IntelliJ IDEA and execute the Maven `test` lifecycle task.

The tests use explicit waits instead of fixed waiting times to improve execution stability.

## Test Credentials

SauceDemo standard test account:

- Username: `standard_user`
- Password: `secret_sauce`

## Selenium and Playwright Comparison

A separate comparison document will describe the differences between the two frameworks, focusing on:

- Code structure and readability
- Locators and waiting mechanisms
- Page Object Model implementation
- Differences that should not be copied directly between frameworks