package ch.okoiostest.playwright.pages;

import com.microsoft.playwright.Page;

public class InventoryPage {

    private final Page page;

    public InventoryPage(Page page) {
        this.page = page;
    }

    public void addBackpackToCart() {
        page.locator("#add-to-cart-sauce-labs-backpack").click();
    }

    public void openCart() {
        page.locator(".shopping_cart_link").click();
    }
}