package org.test.tests;

import static org.assertj.core.api.Assertions.assertThat;

import org.test.data.Products;
import org.test.data.Risk;
import org.test.report.KnownIssue;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class PrivacyTest extends BaseTest {

    @DataProvider(parallel = true)
    public Object[] pagesBehindTheLogin() {
        return new Object[] {
            "/inventory.html",
            "/inventory-item.html",
            "/cart.html",
            "/checkout-step-one.html",
            "/checkout-step-two.html",
            "/checkout-complete.html"
        };
    }

    @Test(
            groups = Risk.PRIVACY,
            dataProvider = "pagesBehindTheLogin",
            description = "A page of the shop can't be opened by its address without a login")
    public void pageNeedsALogin(String path) {
        var loginPage = shop().openWithoutLogin(path);

        assertThat(loginPage.error())
                .isEqualTo("Epic sadface: You can only access '" + path + "' when you are logged in.");
    }

    @Test(groups = Risk.PRIVACY, description = "After a logout the shop is closed again")
    public void logoutClosesTheShop() {
        shop().enter().header().logout();

        var loginPage = shop().openWithoutLogin("/inventory.html");

        assertThat(loginPage.error()).contains("when you are logged in");
    }

    @KnownIssue("KI-1")
    @Test(groups = Risk.PRIVACY, description = "The next customer on the same computer starts with an empty cart")
    public void nextCustomerDoesNotSeeTheCart() {
        shop().enter().add(Products.BACKPACK.name()).header().logout();

        var nextCustomer = shop().openLogin().login("visual_user", config().password());

        assertThat(nextCustomer.header().cartCount()).isZero();
    }
}
