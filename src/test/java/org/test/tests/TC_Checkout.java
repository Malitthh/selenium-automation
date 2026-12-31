package org.test.tests;

import static org.assertj.core.api.Assertions.assertThat;

import org.test.pages.PG_Checkout;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class TC_Checkout extends BaseTest {

	private static final String BACKPACK = "Sauce Labs Backpack";
	private static final String ONESIE = "Sauce Labs Onesie";

	@Test(description = "A customer can buy two products, from login to confirmation")
	public void customerCanBuyTwoProducts() {
		PG_Checkout checkout = loginWithConfigUser()
				.addToCart(BACKPACK)
				.addToCart(ONESIE)
				.openCart()
				.checkout()
				.submitDetails("Nimal", "Perera", "00100");

		assertThat(checkout.getItemNames()).containsExactlyInAnyOrder(BACKPACK, ONESIE);
		assertThat(checkout.getItemTotal()).as("29.99 + 7.99").isEqualByComparingTo("37.98");
		assertThat(checkout.getTotal()).as("item total + tax")
				.isEqualByComparingTo(checkout.getItemTotal().add(checkout.getTax()));

		assertThat(checkout.finish().getConfirmation()).isEqualTo("Thank you for your order!");
	}

	@DataProvider(name = "missingDetails", parallel = true)
	public Object[][] missingDetails() {
		return new Object[][] {
				{ "", "Perera", "00100", "Error: First Name is required" },
				{ "Nimal", "", "00100", "Error: Last Name is required" },
				{ "Nimal", "Perera", "", "Error: Postal Code is required" },
		};
	}

	@Test(dataProvider = "missingDetails", description = "Every checkout field is required")
	public void everyCheckoutFieldIsRequired(String firstName, String lastName, String postalCode, String error) {
		PG_Checkout checkout = loginWithConfigUser()
				.addToCart(BACKPACK)
				.openCart()
				.checkout()
				.submitDetails(firstName, lastName, postalCode);

		assertThat(checkout.getErrorMessage()).isEqualTo(error);
	}
}
