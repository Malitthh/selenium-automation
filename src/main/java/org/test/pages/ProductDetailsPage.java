package org.test.pages;

import org.openqa.selenium.By;
import org.test.browser.Ui;
import org.test.model.Product;

public final class ProductDetailsPage {

    private static final By BACK = By.id("back-to-products");
    private static final By ADD = By.id("add-to-cart");

    private final Ui ui;
    private final ProductTiles tiles;

    ProductDetailsPage(Ui ui) {
        this.ui = ui;
        this.tiles = new ProductTiles(ui);
        ui.waitFor(BACK);
    }

    public ShopHeader header() {
        return new ShopHeader(ui);
    }

    public Product product() {
        return tiles.read().get(0);
    }

    public ProductDetailsPage add() {
        ui.click(ADD);
        return this;
    }
}
