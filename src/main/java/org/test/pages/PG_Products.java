package org.test.pages;

import java.math.BigDecimal;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.test.util.files.CommonActions;

public class PG_Products extends CommonActions {

	private static final By INVENTORY = By.id("inventory_container");
	private static final By TITLE = By.cssSelector("[data-test='title']");
	private static final By SORT = By.cssSelector("[data-test='product-sort-container']");
	private static final By NAMES = By.cssSelector("[data-test='inventory-item-name']");
	private static final By PRICES = By.cssSelector("[data-test='inventory-item-price']");
	private static final By CART_LINK = By.cssSelector("[data-test='shopping-cart-link']");
	private static final By CART_BADGE = By.cssSelector("[data-test='shopping-cart-badge']");

	public PG_Products(WebDriver driver) {
		super(driver);
		waitUntilVisible(INVENTORY);
	}

	public String getTitle() {
		return getText(TITLE);
	}

	public PG_Products sortBy(String optionText) {
		selectByText(SORT, optionText);
		return this;
	}

	public List<String> getProductNames() {
		return getTexts(NAMES);
	}

	public List<BigDecimal> getProductPrices() {
		return getTexts(PRICES).stream().map(price -> new BigDecimal(price.replace("$", ""))).toList();
	}

	public PG_Products addToCart(String productName) {
		click(productButton(productName, "Add to cart"));
		waitUntilVisible(productButton(productName, "Remove"));
		return this;
	}

	public PG_Products removeFromCart(String productName) {
		click(productButton(productName, "Remove"));
		waitUntilVisible(productButton(productName, "Add to cart"));
		return this;
	}

	/** The number on the cart icon. The site shows no number for an empty cart, which is returned as 0. */
	public int getCartCount() {
		List<String> badge = getTexts(CART_BADGE);
		return badge.isEmpty() ? 0 : Integer.parseInt(badge.get(0));
	}

	public PG_Cart openCart() {
		click(CART_LINK);
		return new PG_Cart(driver);
	}

	private static By productButton(String productName, String buttonText) {
		return By.xpath("//div[@data-test='inventory-item'][.//div[@data-test='inventory-item-name'][text()='"
				+ productName + "']]//button[text()='" + buttonText + "']");
	}
}
