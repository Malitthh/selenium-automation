package org.test.tests;

import org.test.pages.PG_Login;
import org.test.pages.PG_Products;
import org.test.util.TestNGListeners;
import org.test.util.files.BrowserFactory;
import org.test.util.files.ConfigDataProvider;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

/**
 * Every test gets a new browser and closes it afterwards, so tests never affect each other.
 */
@Listeners(TestNGListeners.class)
public abstract class BaseTest {

	@BeforeMethod(alwaysRun = true)
	public void openBrowser() {
		BrowserFactory.startBrowser();
	}

	@AfterMethod(alwaysRun = true)
	public void closeBrowser() {
		BrowserFactory.quitBrowser();
	}

	protected PG_Login openLoginPage() {
		return new PG_Login(BrowserFactory.getDriver()).open();
	}

	/** Shortcut for tests that are about something other than the login. */
	protected PG_Products loginWithConfigUser() {
		return openLoginPage().login(ConfigDataProvider.getUsername(), ConfigDataProvider.getPassword());
	}
}
