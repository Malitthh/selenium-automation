package org.test.pages;

import org.openqa.selenium.By;
import org.test.browser.Ui;
import org.test.model.Customer;

/** Checkout, step 1: who the order is for. */
public final class CheckoutDetailsPage {

    private static final By FIRST_NAME = By.id("first-name");
    private static final By LAST_NAME = By.id("last-name");
    private static final By POSTAL_CODE = By.id("postal-code");
    private static final By CONTINUE = By.id("continue");
    private static final By CANCEL = By.id("cancel");
    private static final By ERROR = By.cssSelector("[data-test='error']");

    private final Ui ui;

    CheckoutDetailsPage(Ui ui) {
        this.ui = ui;
        ui.waitFor(FIRST_NAME);
    }

    public CheckoutOverviewPage continueAs(Customer customer) {
        submit(customer);
        return new CheckoutOverviewPage(ui);
    }

    /** Presses Continue and stays here, for details that must be refused. */
    public CheckoutDetailsPage submit(Customer customer) {
        fillIn(customer);
        ui.click(CONTINUE);
        return this;
    }

    public CheckoutDetailsPage fillIn(Customer customer) {
        ui.type(FIRST_NAME, customer.firstName());
        ui.type(LAST_NAME, customer.lastName());
        ui.type(POSTAL_CODE, customer.postalCode());
        return this;
    }

    /** What the form holds now, which is not always what was typed. */
    public Customer entered() {
        return new Customer(valueOf(FIRST_NAME), valueOf(LAST_NAME), valueOf(POSTAL_CODE));
    }

    public String error() {
        return ui.textOf(ERROR);
    }

    public CartPage cancel() {
        ui.click(CANCEL);
        return new CartPage(ui);
    }

    private String valueOf(By field) {
        return ui.waitFor(field).getDomProperty("value");
    }
}
