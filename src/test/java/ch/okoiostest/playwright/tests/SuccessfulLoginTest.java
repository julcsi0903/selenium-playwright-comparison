package ch.okoiostest.playwright.tests;

import ch.okoiostest.playwright.base.PlaywrightBaseTest;
import ch.okoiostest.playwright.pages.LoginPage;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class SuccessfulLoginTest extends PlaywrightBaseTest {

    @RepeatedTest(3)
    void shouldLoginSuccessfully() {

        LoginPage loginPage = new LoginPage(page);

        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        assertTrue(
                page.url().contains("inventory.html")
        );
    }
}