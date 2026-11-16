package com.saucedemo.pages;
// Objective: Manage login page elements, locators and user authentication interactions.
import org.openqa.selenium.By;

public class LoginPage extends BasePage {

	// Login page locators
	private final By usernameField = By.id("user-name");

	private final By passwordField = By.id("password");

	private final By loginButton = By.id("login-button");

	private final By errorMessage = By.cssSelector("[data-test='error']");

	// Enter username
	public void enterUsername(String username) {
		enterText(usernameField, username);
	}

	// Enter password
	public void enterPassword(String password) {
		enterText(passwordField, password);
	}

	// Click login button
	public void clickLoginButton() {
		clickElement(loginButton);
	}

	// Perform login
	public void login(String username, String password) {
		enterUsername(username);
		enterPassword(password);
		clickLoginButton();
	}

	// Verify login error message
	public boolean isErrorMessageDisplayed() {
		return isElementDisplayed(errorMessage);
	}

	// Retrieve login error message
	public String getErrorMessage() {
		return getElementText(errorMessage);
	}

}
