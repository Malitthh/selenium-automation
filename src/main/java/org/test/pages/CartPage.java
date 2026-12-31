package org.test.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.test.browser.Ui;
import org.test.model.Product;

public final class CartPage {

    private static final By LIST = By.cssSelector("[data-test='cart-list']");
    private static final By CHECKOUT = By.id("checkout");
    private static final By CONTINUE_SHOPPING = By.id("continue-shopping");

    private final Ui ui;
    private final ProductTiles tiles;

    CartPage(Ui ui) {
        this.ui = ui;
        this.tiles = new ProductTiles(ui);
        ui.waitFor(LIST);
    }

    public ShopHeader header() {
        return new ShopHeader(ui);
    }

    public List<Product> products() {
        return tiles.read();
    }

    public CartPage remove(String product) {
        ui.click(ProductTiles.buttonOf(product, "Remove"));
        return this;
    }

    public ProductsPage continueShopping() {
        ui.click(CONTINUE_SHOPPING);
        return new ProductsPage(ui);
    }

    public boolean canCheckOut() {
        return ui.waitFor(CHECKOUT).isEnabled();
    }

    public CheckoutDetailsPage checkOut() {
        ui.click(CHECKOUT);
        return new CheckoutDetailsPage(ui);
    }
}
