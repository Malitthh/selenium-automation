package org.test.pages;

import org.openqa.selenium.By;
import org.test.browser.Ui;

/** Checkout, the last step: the shop has the order. */
public final class OrderCompletePage {

    private static final By MESSAGE = By.cssSelector("[data-test='complete-header']");

    private final Ui ui;

    OrderCompletePage(Ui ui) {
        this.ui = ui;
        ui.waitFor(MESSAGE);
    }

    public ShopHeader header() {
        return new ShopHeader(ui);
    }

    public String message() {
        return ui.textOf(MESSAGE);
    }
}
