package ch.okoiostest.playwright.tests;

import ch.okoiostest.playwright.base.PlaywrightBaseTest;
import ch.okoiostest.playwright.pages.LoginPage;
import ch.okoiostest.playwright.pages.InventoryPage;
import ch.okoiostest.playwright.pages.CheckoutPage;
import org.junit.jupiter.api.RepeatedTest;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CheckoutTest extends PlaywrightBaseTest {

    @RepeatedTest(3)
    void shouldCompleteCheckoutSuccessfully() {

        LoginPage loginPage = new LoginPage(page);
        InventoryPage inventoryPage = new InventoryPage(page);
        CheckoutPage checkoutPage = new CheckoutPage(page);

        loginPage.open();
        loginPage.login("standard_user", "secret_sauce");

        inventoryPage.addBackpackToCart();
        inventoryPage.openCart();

        checkoutPage.startCheckout();
        checkoutPage.enterCustomerDetails(
                "Customer",
                "Okoios",
                "8400"
        );
        checkoutPage.continueCheckout();

        assertEquals(
                "Checkout: Overview",
                page.locator(".title").textContent()
        );

        checkoutPage.finishCheckout();

        assertEquals(
                "Thank you for your order!",
                checkoutPage.getConfirmationMessage()
        );
    }
}