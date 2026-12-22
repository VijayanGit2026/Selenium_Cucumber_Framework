package com.saucedemo.pages;
// Objective: Manage checkout order summary, product verification, pricing details and final order submission.
import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

import com.saucedemo.utilities.WaitUtils;

public class CheckoutOverviewPage extends BasePage {

	// Checkout overview page locators
	private final By pageTitle = By.className("title");

	private final By cartItem = By.className("cart_item");

	private final By productName = By.className("inventory_item_name");

	private final By paymentInformation = By.className("summary_value_label");

	private final By itemTotal = By.className("summary_subtotal_label");

	private final By taxAmount = By.className("summary_tax_label");

	private final By totalAmount = By.className("summary_total_label");

	private final By finishButton = By.id("finish");

	private final By cancelButton = By.id("cancel");

	// Verify checkout overview page
	public boolean isOverviewPageDisplayed() {
		try {
			return WaitUtils.waitForTextToBe(pageTitle, "Checkout: Overview");
		} catch (TimeoutException e) {
			return false;
		}
	}

	// Verify product visibility
	public boolean isProductDisplayed() {
		return isElementDisplayed(cartItem);
	}

	// Retrieve product name
	public String getProductName() {
		return getElementText(productName);
	}

	// Retrieve payment information
	public String getPaymentInformation() {
		return getElementText(paymentInformation);
	}

	// Retrieve item total
	public String getItemTotal() {
		return getElementText(itemTotal);
	}

	// Retrieve tax amount
	public String getTaxAmount() {
		return getElementText(taxAmount);
	}

	// Retrieve final order total
	public String getTotalAmount() {
		return getElementText(totalAmount);
	}

	// Finish order
	public void clickFinish() {
		clickElement(finishButton);
	}

	// Cancel order
	public void clickCancel() {
		clickElement(cancelButton);
	}

}
