package org.test.pages;

import java.math.BigDecimal;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.test.util.files.CommonActions;

/**
 * The three checkout steps: your details, the overview and the confirmation.
 */
public class PG_Checkout extends CommonActions {

	private static final By FIRST_NAME = By.id("first-name");
	private static final By LAST_NAME = By.id("last-name");
	private static final By POSTAL_CODE = By.id("postal-code");
	private static final By CONTINUE = By.id("continue");
	private static final By ERROR_MESSAGE = By.cssSelector("[data-test='error']");
	private static final By ITEM_NAMES = By.cssSelector("[data-test='inventory-item-name']");
	private static final By ITEM_TOTAL = By.cssSelector("[data-test='subtotal-label']");
	private static final By TAX = By.cssSelector("[data-test='tax-label']");
	private static final By TOTAL = By.cssSelector("[data-test='total-label']");
	private static final By FINISH = By.id("finish");
	private static final By CONFIRMATION = By.cssSelector("[data-test='complete-header']");

	public PG_Checkout(WebDriver driver) {
		super(driver);
		waitUntilVisible(FIRST_NAME);
	}

	public PG_Checkout submitDetails(String firstName, String lastName, String postalCode) {
		enterText(FIRST_NAME, firstName);
		enterText(LAST_NAME, lastName);
		enterText(POSTAL_CODE, postalCode);
		click(CONTINUE);
		return this;
	}

	public String getErrorMessage() {
		return getText(ERROR_MESSAGE);
	}

	public BigDecimal getItemTotal() {
		return amount(ITEM_TOTAL);
	}

	public BigDecimal getTax() {
		return amount(TAX);
	}

	public BigDecimal getTotal() {
		return amount(TOTAL);
	}

	public List<String> getItemNames() {
		waitUntilVisible(FINISH);
		return getTexts(ITEM_NAMES);
	}

	public PG_Checkout finish() {
		click(FINISH);
		return this;
	}

	public String getConfirmation() {
		return getText(CONFIRMATION);
	}

	private BigDecimal amount(By locator) {
		String text = getText(locator);
		return new BigDecimal(text.substring(text.indexOf('$') + 1));
	}
}
