package org.test.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.test.browser.Ui;
import org.test.model.Money;
import org.test.model.OrderTotals;
import org.test.model.Product;

/** Checkout, step 2: what the customer is about to pay. */
public final class CheckoutOverviewPage {

    private static final By ITEMS = By.cssSelector("[data-test='subtotal-label']");
    private static final By TAX = By.cssSelector("[data-test='tax-label']");
    private static final By TOTAL = By.cssSelector("[data-test='total-label']");
    private static final By FINISH = By.id("finish");
    private static final By CANCEL = By.id("cancel");

    private final Ui ui;
    private final ProductTiles tiles;

    CheckoutOverviewPage(Ui ui) {
        this.ui = ui;
        this.tiles = new ProductTiles(ui);
        ui.waitFor(FINISH);
    }

    public List<Product> products() {
        return tiles.read();
    }

    public OrderTotals totals() {
        return new OrderTotals(
                Money.parse(ui.textOf(ITEMS)), Money.parse(ui.textOf(TAX)), Money.parse(ui.textOf(TOTAL)));
    }

    public OrderCompletePage finish() {
        ui.click(FINISH);
        return new OrderCompletePage(ui);
    }

    public ProductsPage cancel() {
        ui.click(CANCEL);
        return new ProductsPage(ui);
    }
}
