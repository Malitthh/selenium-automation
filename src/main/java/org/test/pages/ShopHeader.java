package org.test.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.test.browser.Ui;

/** The bar on top of every page behind the login: the menu and the cart icon. */
public final class ShopHeader {

    private static final By MENU = By.id("react-burger-menu-btn");
    private static final By LOGOUT = By.cssSelector("[data-test='logout-sidebar-link']");
    private static final By CART = By.cssSelector("[data-test='shopping-cart-link']");
    private static final By CART_COUNT = By.cssSelector("[data-test='shopping-cart-badge']");

    private final Ui ui;

    ShopHeader(Ui ui) {
        this.ui = ui;
        ui.waitFor(CART);
    }

    /** The number on the cart icon. The shop shows no number for an empty cart, so that counts as 0. */
    public int cartCount() {
        List<WebElement> count = ui.all(CART_COUNT);
        return count.isEmpty() ? 0 : Integer.parseInt(count.get(0).getText());
    }

    public CartPage openCart() {
        ui.click(CART);
        return new CartPage(ui);
    }

    public LoginPage logout() {
        ui.click(MENU);
        ui.click(LOGOUT);
        return new LoginPage(ui);
    }
}
