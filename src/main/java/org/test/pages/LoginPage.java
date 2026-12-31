package org.test.pages;

import org.openqa.selenium.By;
import org.test.browser.Ui;

public final class LoginPage {

    private static final By USERNAME = By.id("user-name");
    private static final By PASSWORD = By.id("password");
    private static final By LOGIN = By.id("login-button");
    private static final By ERROR = By.cssSelector("[data-test='error']");

    private final Ui ui;

    LoginPage(Ui ui) {
        this.ui = ui;
        ui.waitFor(LOGIN);
    }

    public ProductsPage login(String username, String password) {
        submit(username, password);
        return new ProductsPage(ui);
    }

    /** Presses Login and stays here, for a login that must be refused. */
    public LoginPage submit(String username, String password) {
        ui.type(USERNAME, username);
        ui.type(PASSWORD, password);
        ui.click(LOGIN);
        return this;
    }

    public String error() {
        return ui.textOf(ERROR);
    }
}
