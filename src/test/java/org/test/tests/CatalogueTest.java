package org.test.tests;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Comparator;
import org.test.data.Products;
import org.test.data.Risk;
import org.test.model.Product;
import org.test.model.SortOrder;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CatalogueTest extends BaseTest {

    @DataProvider(parallel = true)
    public Object[][] sortOrders() {
        return new Object[][] {
            {SortOrder.NAME_A_TO_Z, Comparator.comparing(Product::name)},
            {SortOrder.NAME_Z_TO_A, Comparator.comparing(Product::name).reversed()},
            {SortOrder.PRICE_LOW_TO_HIGH, Comparator.comparing(Product::price)},
            {SortOrder.PRICE_HIGH_TO_LOW, Comparator.comparing(Product::price).reversed()}
        };
    }

    @Test(groups = Risk.CATALOGUE, description = "The list shows every product with the right price")
    public void listShowsTheRightPrices() {
        var products = shop().enter().products();

        assertThat(products)
                .containsExactlyInAnyOrder(
                        Products.BACKPACK,
                        Products.BIKE_LIGHT,
                        Products.BOLT_T_SHIRT,
                        Products.FLEECE_JACKET,
                        Products.ONESIE,
                        Products.RED_T_SHIRT);
    }

    @Test(groups = Risk.CATALOGUE, dataProvider = "sortOrders", description = "The list follows the chosen order")
    public void productsAreSorted(SortOrder order, Comparator<Product> expected) {
        var page = shop().enter();
        var before = page.products();

        var after = page.sortBy(order).products();

        assertThat(after).isSortedAccordingTo(expected).containsExactlyInAnyOrderElementsOf(before);
    }

    @Test(groups = Risk.CATALOGUE, description = "The page of a product shows the same name and price as the list")
    public void detailsMatchTheList() {
        var details = shop().enter().openDetails(Products.FLEECE_JACKET.name());

        assertThat(details.product()).isEqualTo(Products.FLEECE_JACKET);
    }

    @Test(groups = Risk.CATALOGUE, description = "Every product has its own picture")
    public void everyProductHasItsOwnPicture() {
        var pictures = shop().enter().imageAddresses();

        assertThat(pictures).isNotEmpty().doesNotHaveDuplicates();
    }
}
