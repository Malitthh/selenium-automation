package org.test.tests;

import static org.assertj.core.api.Assertions.assertThat;

import org.test.pages.PG_Products;
import org.testng.annotations.Test;

public class TC_Cart extends BaseTest {

	private static final String BACKPACK = "Sauce Labs Backpack";
	private static final String BIKE_LIGHT = "Sauce Labs Bike Light";

	@Test(description = "Added products are in the cart")
	public void addedProductsAreInTheCart() {
		PG_Products products = loginWithConfigUser()
				.addToCart(BACKPACK)
				.addToCart(BIKE_LIGHT);

		assertThat(products.getCartCount()).as("number on the cart icon").isEqualTo(2);
		assertThat(products.openCart().getItemNames()).containsExactlyInAnyOrder(BACKPACK, BIKE_LIGHT);
	}

	@Test(description = "A removed product is not in the cart")
	public void removedProductIsNotInTheCart() {
		PG_Products products = loginWithConfigUser()
				.addToCart(BACKPACK)
				.addToCart(BIKE_LIGHT)
				.removeFromCart(BACKPACK);

		assertThat(products.getCartCount()).as("number on the cart icon").isEqualTo(1);
		assertThat(products.openCart().getItemNames()).containsExactly(BIKE_LIGHT);
	}
}
