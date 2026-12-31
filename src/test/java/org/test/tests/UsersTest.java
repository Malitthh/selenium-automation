package org.test.tests;

import static org.assertj.core.api.Assertions.assertThat;
import static org.test.data.Customers.NIMAL;
import static org.test.data.Products.BACKPACK;

import java.time.Duration;
import java.time.Instant;
import org.test.data.Risk;
import org.test.report.KnownIssue;
import org.testng.annotations.Test;

/**
 * The shop has users with faults on purpose. A real shop has them too: an old account, a new design that only some
 * people see. One test per user shows the fault that hurts that customer most.
 */
public class UsersTest extends BaseTest {

    private static final Duration PATIENCE = Duration.ofSeconds(4);

    @KnownIssue("KI-4")
    @Test(groups = Risk.USERS, description = "problem_user sees the right picture for every product")
    public void problemUserSeesTheRightPictures() {
        var pictures = shop().enterAs("problem_user").imageAddresses();

        assertThat(pictures).doesNotHaveDuplicates();
    }

    @KnownIssue("KI-5")
    @Test(groups = Risk.USERS, description = "error_user can fill in the last name at the checkout")
    public void errorUserCanFillInTheCheckout() {
        var details = shop().enterAs("error_user")
                .add(BACKPACK.name())
                .header()
                .openCart()
                .checkOut();

        assertThat(details.fillIn(NIMAL).entered()).isEqualTo(NIMAL);
    }

    @KnownIssue("KI-6")
    @Test(groups = Risk.USERS, description = "visual_user sees the same prices as everybody else")
    public void visualUserSeesTheRightPrices() {
        var products = shop().enterAs("visual_user").products();

        assertThat(products).contains(BACKPACK);
    }

    @KnownIssue("KI-7")
    @Test(groups = Risk.USERS, description = "performance_glitch_user sees the products before losing patience")
    public void slowUserSeesTheProductsInTime() {
        var start = Instant.now();

        shop().enterAs("performance_glitch_user");

        assertThat(Duration.between(start, Instant.now())).isLessThan(PATIENCE);
    }
}
