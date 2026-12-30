
package ch.okoiostest.selenium.tests;

import ch.okoiostest.selenium.base.SeleniumBaseTest;
import ch.okoiostest.selenium.pages.CheckoutPage;
import ch.okoiostest.selenium.pages.InventoryPage;
import ch.okoiostest.selenium.pages.LoginPage;
import org.junit.jupiter.api.RepeatedTest;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.support.ui.ExpectedConditions;

import static org.junit.jupiter.api.Assertions.assertEquals;

class CheckoutTest extends SeleniumBaseTest {

    @RepeatedTest(3)
    void shouldCompleteCheckoutSuccessfully() {

        LoginPage loginPage = new LoginPage(driver);
        InventoryPage inventoryPage = new InventoryPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);

        // Login
        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");
        wait.until(ExpectedConditions.urlContains("inventory.html"));

        // Add product to cart
        inventoryPage.addBackpackToCart();
        inventoryPage.openCart();

        // Checkout
        checkoutPage.startCheckout();
        checkoutPage.enterCustomerDetails(
                "Customer",
                "Okoios",
                "8400"
        );

        checkoutPage.continueCheckout();
        checkoutPage.waitForOverviewPage();
        checkoutPage.finishCheckout();

        assertEquals(
                "Thank you for your order!",
                checkoutPage.getConfirmationMessage()
        );
    }
}
