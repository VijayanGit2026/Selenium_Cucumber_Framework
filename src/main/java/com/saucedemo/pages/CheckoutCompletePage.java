package com.saucedemo.pages;
// Objective: Manage order completion confirmation, success message verification and navigation back to the products page.
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

import com.saucedemo.utilities.WaitUtils;

public class CheckoutCompletePage extends BasePage {

	// Checkout complete page locators
	private final By pageTitle = By.className("title");

	private final By completeHeader = By.className("complete-header");

	private final By completeMessage = By.className("complete-text");

	private final By backHomeButton = By.id("back-to-products");

	// Verify checkout complete page
	public boolean isCheckoutCompletePageDisplayed() {
		try {
			return WaitUtils.waitForTextToBe(pageTitle, "Checkout: Complete!");
		} catch (TimeoutException e) {
			return false;
		}
	}

	// Retrieve order confirmation header
	public String getConfirmationHeader() {
		return getElementText(completeHeader);
	}

	// Retrieve order confirmation message
	public String getConfirmationMessage() {
		return getElementText(completeMessage);
	}

	// Verify successful order confirmation
	public boolean isOrderSuccessful() {
		return getElementText(completeHeader).equals("Thank you for your order!");
	}

	// Navigate back to products page
	public void clickBackHome() {
		clickElement(backHomeButton);
	}

}
