package org.test.pages;

import java.util.List;
import org.openqa.selenium.By;
import org.test.browser.Ui;
import org.test.model.Product;
import org.test.model.SortOrder;

public final class ProductsPage {

    private static final By LIST = By.cssSelector("[data-test='inventory-list']");
    private static final By SORT = By.cssSelector("[data-test='product-sort-container']");
    private static final By IMAGE = By.cssSelector("img.inventory_item_img");
    private static final String ADD = "Add to cart";
    private static final String REMOVE = "Remove";

    private final Ui ui;
    private final ProductTiles tiles;

    ProductsPage(Ui ui) {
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

    public List<String> imageAddresses() {
        return ui.all(IMAGE).stream().map(image -> image.getDomAttribute("src")).toList();
    }

    public ProductsPage sortBy(SortOrder order) {
        ui.choose(SORT, order.label());
        return this;
    }

    public ProductsPage add(String... products) {
        for (String product : products) {
            ui.click(ProductTiles.buttonOf(product, ADD));
            ui.waitFor(ProductTiles.buttonOf(product, REMOVE));
        }
        return this;
    }

    public ProductsPage remove(String product) {
        ui.click(ProductTiles.buttonOf(product, REMOVE));
        ui.waitFor(ProductTiles.buttonOf(product, ADD));
        return this;
    }

    public ProductDetailsPage openDetails(String product) {
        ui.click(ProductTiles.nameOf(product));
        return new ProductDetailsPage(ui);
    }
}
