package org.test.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.test.browser.Ui;
import org.test.model.Money;
import org.test.model.Product;

/** The product boxes. The shop draws them the same way in the list, in the cart and in the overview. */
final class ProductTiles {

    private static final By TILE = By.cssSelector("[data-test='inventory-item']");
    private static final By NAME = By.cssSelector("[data-test='inventory-item-name']");
    private static final By PRICE = By.cssSelector("[data-test='inventory-item-price']");

    private final Ui ui;

    ProductTiles(Ui ui) {
        this.ui = ui;
    }

    List<Product> read() {
        return ui.all(TILE).stream()
                .map(tile -> new Product(
                        tile.findElement(NAME).getText(),
                        Money.parse(tile.findElement(PRICE).getText())))
                .toList();
    }

    static By nameOf(String product) {
        return By.xpath("//*[@data-test='inventory-item-name'][text()='" + product + "']");
    }

    static By buttonOf(String product, String button) {
        return By.xpath("//*[@data-test='inventory-item'][.//*[@data-test='inventory-item-name'][text()='" + product
                + "']]//button[text()='" + button + "']");
    }
}
