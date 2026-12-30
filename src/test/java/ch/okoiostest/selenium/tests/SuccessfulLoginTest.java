
package ch.okoiostest.selenium.tests;

import ch.okoiostest.selenium.base.SeleniumBaseTest;
import ch.okoiostest.selenium.pages.LoginPage;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertTrue;

class SuccessfulLoginTest extends SeleniumBaseTest {

    @RepeatedTest(3)
    void shouldLoginSuccessfully() {
        LoginPage loginPage = new LoginPage(driver);

        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        assertTrue(
                driver.getCurrentUrl().contains("inventory.html"),
                "User should be redirected to the inventory page"
        );
    }
}
