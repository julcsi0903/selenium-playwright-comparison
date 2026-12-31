package ch.okoiostest.playwright.pages;

import com.microsoft.playwright.Page;

public class CheckoutPage {

    private final Page page;

    public CheckoutPage(Page page) {
        this.page = page;
    }

    public void startCheckout() {
        page.locator("#checkout").click();
    }

    public void enterCustomerDetails(
            String first,
            String last,
            String postal
    ) {
        page.locator("#first-name").fill(first);
        page.locator("#last-name").fill(last);
        page.locator("#postal-code").fill(postal);
    }

    public void continueCheckout() {
        page.locator("#continue").click();

        page.locator(".title").filter(
                new com.microsoft.playwright.Locator.FilterOptions()
                        .setHasText("Checkout: Overview")
        ).waitFor();
    }

    public void finishCheckout() {
        page.locator("#finish").click();
    }

    public String getConfirmationMessage() {
        return page.locator(".complete-header").textContent();
    }
}