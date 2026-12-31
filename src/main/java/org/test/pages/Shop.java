package org.test.pages;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.test.browser.Ui;
import org.test.config.Config;

/** The front door of the shop. Every test starts here. */
public final class Shop {

    private static final String SESSION_COOKIE = "session-username";
    private static final String PRODUCTS_PATH = "/inventory.html";

    private final WebDriver driver;
    private final Config config;
    private final Ui ui;

    public Shop(WebDriver driver, Config config) {
        this.driver = driver;
        this.config = config;
        this.ui = new Ui(driver, config.timeout());
    }

    public LoginPage openLogin() {
        return openWithoutLogin("/");
    }

    /** Opens any address of the shop as a visitor who isn't logged in. The shop must answer with the login page. */
    public LoginPage openWithoutLogin(String path) {
        driver.get(config.url() + path);
        return new LoginPage(ui);
    }

    public ProductsPage enter() {
        return enterAs(config.username());
    }

    /**
     * Skips the login form by setting the cookie that a login sets. The login has its own tests, so the other tests
     * don't have to repeat it. This makes them faster, and a broken login form doesn't fail them all.
     */
    public ProductsPage enterAs(String username) {
        driver.get(config.url());
        driver.manage().addCookie(new Cookie(SESSION_COOKIE, username));
        driver.get(config.url() + PRODUCTS_PATH);
        return new ProductsPage(ui);
    }

    public ProductsPage reloadProducts() {
        driver.navigate().refresh();
        return new ProductsPage(ui);
    }
}
