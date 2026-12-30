
package ch.okoiostest.selenium.tests;

import ch.okoiostest.selenium.base.SeleniumBaseTest;
import ch.okoiostest.selenium.pages.LoginPage;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class FailedLoginTest extends SeleniumBaseTest {

    @RepeatedTest(3)
    void shouldDisplayErrorForInvalidCredentials() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.open();
        loginPage.login("invalid_user", "wrong_password");

        assertTrue(
                loginPage.getErrorMessage()
                        .contains("Username and password do not match"),
                "An appropriate error message should be displayed"
        );
    }
}
