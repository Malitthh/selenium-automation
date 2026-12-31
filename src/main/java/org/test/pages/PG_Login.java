package org.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.test.util.files.CommonActions;
import org.test.util.files.ConfigDataProvider;

public class PG_Login extends CommonActions {

	private static final By USERNAME = By.id("user-name");
	private static final By PASSWORD = By.id("password");
	private static final By LOGIN_BUTTON = By.id("login-button");
	private static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");

	public PG_Login(WebDriver driver) {
		super(driver);
	}

	public PG_Login open() {
		driver.get(ConfigDataProvider.getUrl());
		waitUntilVisible(LOGIN_BUTTON);
		return this;
	}

	/** Fills in the form and presses Login. Use this when the login should fail. */
	public PG_Login submit(String username, String password) {
		enterText(USERNAME, username);
		enterText(PASSWORD, password);
		click(LOGIN_BUTTON);
		return this;
	}

	/** Logs in and waits for the products page. */
	public PG_Products login(String username, String password) {
		submit(username, password);
		return new PG_Products(driver);
	}

	public String getErrorMessage() {
		return getText(ERROR_MESSAGE);
	}
}
