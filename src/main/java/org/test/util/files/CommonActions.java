package org.test.util.files;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * The actions that every page needs. Each one waits for the element first, so no test needs a sleep.
 */
public abstract class CommonActions {

	protected final WebDriver driver;
	private final WebDriverWait wait;

	protected CommonActions(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, ConfigDataProvider.getTimeout());
	}

	protected WebElement waitUntilVisible(By locator) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	protected void click(By locator) {
		wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
	}

	protected void enterText(By locator, String text) {
		WebElement field = waitUntilVisible(locator);
		field.clear();
		field.sendKeys(text);
	}

	protected void selectByText(By locator, String text) {
		new Select(waitUntilVisible(locator)).selectByVisibleText(text);
	}

	protected String getText(By locator) {
		return waitUntilVisible(locator).getText();
	}

	/** Returns the texts straight away. The list is empty when nothing matches. */
	protected List<String> getTexts(By locator) {
		return driver.findElements(locator).stream().map(WebElement::getText).toList();
	}
}
