package org.test.tests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.test.data.Products.BACKPACK;
import static org.test.data.Products.BIKE_LIGHT;
import static org.test.data.Products.BOLT_T_SHIRT;
import static org.test.data.Products.FLEECE_JACKET;
import static org.test.data.Products.ONESIE;
import static org.test.data.Products.RED_T_SHIRT;

import java.math.BigDecimal;
import java.util.List;
import org.test.data.Customers;
import org.test.data.PriceRules;
import org.test.data.Risk;
import org.test.model.Product;
import org.test.pages.CheckoutOverviewPage;
import org.test.report.KnownIssue;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class PriceTest extends BaseTest {

    @DataProvider(parallel = true)
    public Object[] carts() {
        return new Object[] {
            List.of(ONESIE), List.of(FLEECE_JACKET, BACKPACK), List.of(BOLT_T_SHIRT, RED_T_SHIRT, BIKE_LIGHT)
        };
    }

    @Test(
            groups = Risk.PRICE,
            dataProvider = "carts",
            description = "The customer pays the prices of the products plus 8% tax, exact to the cent")
    public void totalIsRight(List<Product> cart) {
        var overview = goToOverview(cart);

        assertThat(overview.products()).containsExactlyElementsOf(cart);
        assertThat(overview.totals()).isEqualTo(PriceRules.totalsFor(cart));
    }

    @KnownIssue("KI-2")
    @Test(groups = Risk.PRICE, description = "The item total is a price with 2 decimals for every mix of products")
    public void itemTotalIsAPrice() {
        var overview = goToOverview(List.of(BIKE_LIGHT, FLEECE_JACKET));

        assertThat(overview.totals().items()).isEqualTo(new BigDecimal("59.98"));
    }

    private CheckoutOverviewPage goToOverview(List<Product> cart) {
        String[] names = cart.stream().map(Product::name).toArray(String[]::new);
        return shop().enter().add(names).header().openCart().checkOut().continueAs(Customers.NIMAL);
    }
}
