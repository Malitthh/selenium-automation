package org.test.tests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.test.data.Products.BACKPACK;
import static org.test.data.Products.BIKE_LIGHT;
import static org.test.data.Products.ONESIE;

import org.test.data.Risk;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    @Test(
            groups = {Risk.CART, "smoke"},
            description = "The cart holds the chosen products with the prices from the list")
    public void cartHoldsTheChosenProducts() {
        var header = shop().enter().add(BACKPACK.name(), BIKE_LIGHT.name()).header();

        assertThat(header.cartCount()).isEqualTo(2);
        assertThat(header.openCart().products()).containsExactly(BACKPACK, BIKE_LIGHT);
    }

    @Test(groups = Risk.CART, description = "A product added on its own page is in the cart")
    public void productCanBeAddedOnItsOwnPage() {
        var header = shop().enter().openDetails(ONESIE.name()).add().header();

        assertThat(header.openCart().products()).containsExactly(ONESIE);
    }

    @Test(groups = Risk.CART, description = "Removing one product in the list leaves the others in the cart")
    public void removingInTheListKeepsTheOthers() {
        var products = shop().enter().add(BACKPACK.name(), BIKE_LIGHT.name());

        var header = products.remove(BACKPACK.name()).header();

        assertThat(header.openCart().products()).containsExactly(BIKE_LIGHT);
    }

    @Test(groups = Risk.CART, description = "Removing the last product empties the cart and its icon")
    public void removingTheLastProductEmptiesTheCart() {
        var cart = shop().enter().add(BACKPACK.name()).header().openCart();

        cart.remove(BACKPACK.name());

        assertThat(cart.products()).isEmpty();
        assertThat(cart.header().cartCount()).isZero();
    }

    @Test(groups = Risk.CART, description = "The cart survives a reload of the page and a walk through the shop")
    public void cartSurvivesReloadAndNavigation() {
        shop().enter().add(BACKPACK.name());

        var cart = shop().reloadProducts()
                .header()
                .openCart()
                .continueShopping()
                .header()
                .openCart();

        assertThat(cart.products()).containsExactly(BACKPACK);
    }
}
