package org.test.tests;

import org.openqa.selenium.WebDriver;
import org.test.browser.BrowserFactory;
import org.test.config.Config;
import org.test.pages.Shop;
import org.test.report.KnownIssueListener;
import org.test.report.ReportListener;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

/** Gives every test its own browser and closes it afterwards, so no test can see what another one did. */
@Listeners({KnownIssueListener.class, ReportListener.class})
public abstract class BaseTest {

    private Config config;

    // Tests run at the same time in one object of the class. A plain field would mix up their browsers.
    private final ThreadLocal<WebDriver> driver = new ThreadLocal<>();

    @BeforeClass(alwaysRun = true)
    public void readSettings() {
        config = Config.load();
    }

    @BeforeMethod(alwaysRun = true)
    public void openBrowser() {
        driver.set(BrowserFactory.start(config));
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        if (driver.get() != null) {
            driver.get().quit();
            driver.remove();
        }
    }

    /** The browser of the test on this thread. Tests use shop(), the report uses this for its screenshots. */
    public WebDriver driver() {
        return driver.get();
    }

    protected Config config() {
        return config;
    }

    protected Shop shop() {
        return new Shop(driver(), config);
    }
}
