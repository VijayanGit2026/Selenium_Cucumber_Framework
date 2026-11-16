package com.saucedemo.pages;
// Objective: Manage product listing, product selection, product details and shopping cart interactions.
import org.openqa.selenium.By;

public class ProductsPage extends BasePage {

	// Products page locators
	private final By pageTitle = By.className("title");

	private final By backpackAddButton = By.id("add-to-cart-sauce-labs-backpack");

	private final By cartIcon = By.className("shopping_cart_link");

	private final By cartBadge = By.className("shopping_cart_badge");

	// Verify products page
	public boolean isProductsPageDisplayed() {
		return getElementText(pageTitle).equals("Products");
	}

	// Add Sauce Labs Backpack to cart
	public void addBackpackToCart() {
		clickElement(backpackAddButton);
	}

	// Navigate to shopping cart
	public void clickCartIcon() {
		clickElement(cartIcon);
	}

	// Get cart item count
	public String getCartItemCount() {
		return getElementText(cartBadge);
	}

	// Verify cart badge visibility
	public boolean isCartBadgeDisplayed() {
		return isElementDisplayed(cartBadge);
	}

}
