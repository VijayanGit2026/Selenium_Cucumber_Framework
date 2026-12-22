package com.saucedemo.pages;
// Objective: Manage shopping cart elements, product verification, item removal and checkout navigation.
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

import com.saucedemo.utilities.WaitUtils;

public class CartPage extends BasePage {

	// Shopping cart page locators
	private final By pageTitle = By.className("title");

	private final By cartItem = By.className("cart_item");

	private final By productName = By.className("inventory_item_name");

	private final By removeBackpackButton = By.id("remove-sauce-labs-backpack");

	private final By continueShoppingButton = By.id("continue-shopping");

	private final By checkoutButton = By.id("checkout");

	// Verify shopping cart page
	public boolean isCartPageDisplayed() {
		try {
			return WaitUtils.waitForTextToBe(pageTitle, "Your Cart");
		} catch (TimeoutException e) {
			return false;
		}
	}

	// Verify cart item visibility
	public boolean isCartItemDisplayed() {
		return isElementDisplayed(cartItem);
	}

	// Retrieve product name
	public String getProductName() {
		return getElementText(productName);
	}

	// Remove Sauce Labs Backpack from cart
	public void removeBackpackFromCart() {
		clickElement(removeBackpackButton);
	}

	// Continue shopping
	public void clickContinueShopping() {
		clickElement(continueShoppingButton);
	}

	// Proceed to checkout
	public void clickCheckout() {
		clickElement(checkoutButton);
	}

}
