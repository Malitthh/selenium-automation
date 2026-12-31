package org.test.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.test.util.files.CommonActions;

public class PG_Cart extends CommonActions {

	private static final By CART = By.id("cart_contents_container");
	private static final By ITEM_NAMES = By.cssSelector("[data-test='inventory-item-name']");
	private static final By CHECKOUT = By.id("checkout");

	public PG_Cart(WebDriver driver) {
		super(driver);
		waitUntilVisible(CART);
	}

	public List<String> getItemNames() {
		return getTexts(ITEM_NAMES);
	}

	public PG_Checkout checkout() {
		click(CHECKOUT);
		return new PG_Checkout(driver);
	}
}
