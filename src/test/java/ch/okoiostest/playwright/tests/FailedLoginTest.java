package ch.okoiostest.playwright.tests;

import ch.okoiostest.playwright.base.PlaywrightBaseTest;
import ch.okoiostest.playwright.pages.LoginPage;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

public class FailedLoginTest extends PlaywrightBaseTest {

    @RepeatedTest(3)
    void shouldDisplayErrorForInvalidCredentials() {

        LoginPage loginPage = new LoginPage(page);

        loginPage.open();
        loginPage.login("invalid_user", "wrong_password");

        assertTrue(
                loginPage.getErrorMessage().contains(
                        "Username and password do not match"
                )
        );
    }
}