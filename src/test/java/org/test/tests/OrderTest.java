package org.test.tests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.test.data.Customers.NIMAL;
import static org.test.data.Products.BACKPACK;
import static org.test.data.Products.ONESIE;

import org.test.data.Risk;
import org.test.model.Customer;
import org.test.report.KnownIssue;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class OrderTest extends BaseTest {

    @DataProvider(parallel = true)
    public Object[][] incompleteCustomers() {
        return new Object[][] {
            {new Customer("", "Perera", "10250"), "Error: First Name is required"},
            {new Customer("Nimal", "", "10250"), "Error: Last Name is required"},
            {new Customer("Nimal", "Perera", ""), "Error: Postal Code is required"}
        };
    }

    @Test(
            groups = {Risk.ORDER, "smoke"},
            description = "A customer goes from the login to a placed order, and the cart is empty afterwards")
    public void customerPlacesAnOrder() {
        var products = shop().openLogin().login(config().username(), config().password());
        var details =
                products.add(BACKPACK.name(), ONESIE.name()).header().openCart().checkOut();

        var complete = details.continueAs(NIMAL).finish();

        assertThat(complete.message()).isEqualTo("Thank you for your order!");
        assertThat(complete.header().cartCount()).isZero();
    }

    @Test(
            groups = Risk.ORDER,
            dataProvider = "incompleteCustomers",
            description = "The checkout names the detail that is missing")
    public void missingDetailStopsTheCheckout(Customer customer, String expectedError) {
        var details = shop().enter().add(BACKPACK.name()).header().openCart().checkOut();

        details.submit(customer);

        assertThat(details.error()).isEqualTo(expectedError);
    }

    @Test(groups = Risk.ORDER, description = "Cancel in both checkout steps keeps the products in the cart")
    public void cancelKeepsTheCart() {
        var cart = shop().enter().add(BACKPACK.name()).header().openCart();

        var cartAfterFirstCancel = cart.checkOut().cancel();
        var productsAfterSecondCancel =
                cartAfterFirstCancel.checkOut().continueAs(NIMAL).cancel();

        assertThat(productsAfterSecondCancel.header().openCart().products()).containsExactly(BACKPACK);
    }

    @KnownIssue("KI-3")
    @Test(groups = Risk.ORDER, description = "An empty cart can't be checked out")
    public void emptyCartCannotBeCheckedOut() {
        var cart = shop().enter().header().openCart();

        assertThat(cart.canCheckOut()).isFalse();
    }
}
