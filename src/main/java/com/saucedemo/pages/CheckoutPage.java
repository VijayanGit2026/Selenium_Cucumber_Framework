package com.saucedemo.pages;
// Objective: Manage checkout information elements, customer details entry, form submission and checkout validation.

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;

import com.saucedemo.utilities.WaitUtils;

public class CheckoutPage extends BasePage {

	// Checkout information page locators
	private final By pageTitle = By.className("title");

	private final By firstNameField = By.id("first-name");

	private final By lastNameField = By.id("last-name");

	private final By postalCodeField = By.id("postal-code");

	private final By continueButton = By.id("continue");

	private final By cancelButton = By.id("cancel");

	private final By errorMessage = By.cssSelector("[data-test='error']");

	// Verify checkout information page
	public boolean isCheckoutPageDisplayed() {
		try {
			return WaitUtils.waitForTextToBe(pageTitle, "Checkout: Your Information");
		} catch (TimeoutException e) {
			return false;
		}
	}

	// Enter first name
	public void enterFirstName(String firstName) {

		enterText(firstNameField, firstName);
	}

	// Enter last name
	public void enterLastName(String lastName) {

		enterText(lastNameField, lastName);
	}

	// Enter postal code
	public void enterPostalCode(String postalCode) {

		enterText(postalCodeField, postalCode);
	}

	// Enter complete customer information
	public void enterCustomerDetails(String firstName, String lastName, String postalCode) {

		enterFirstName(firstName);
		enterLastName(lastName);
		enterPostalCode(postalCode);
	}

	// Alternative method name for existing step definitions
	public void enterCustomerInformation(String firstName, String lastName, String postalCode) {

		enterCustomerDetails(firstName, lastName, postalCode);
	}

	// Click Continue button
	public void clickContinueButton() {

		clickElement(continueButton);
	}

	// Alternative method name
	public void clickContinue() {

		clickContinueButton();
	}

	// Click Cancel button
	public void clickCancelButton() {

		clickElement(cancelButton);
	}

	// Verify checkout validation error
	public boolean isErrorMessageDisplayed() {

		return isElementDisplayed(errorMessage);
	}

	// Retrieve checkout validation error
	public String getErrorMessage() {

		return getElementText(errorMessage);
	}
}
