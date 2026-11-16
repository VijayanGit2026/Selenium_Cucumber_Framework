package com.saucedemo.pages;
// Objective: Define reusable Selenium operations that can be inherited by all Page Object classes.
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.saucedemo.driver.DriverFactory;
import com.saucedemo.utilities.WaitUtils;

public class BasePage {

	protected WebDriver driver;

	// Initialize WebDriver
	public BasePage() {
		this.driver = DriverFactory.getDriver();
	}

	// Click an element
	protected void clickElement(By locator) {
		WaitUtils.waitForElementClickable(locator).click();
	}

	// Enter text into an input field
	protected void enterText(By locator, String text) {
		WebElement element = WaitUtils.waitForElementVisible(locator);
		element.clear();
		element.sendKeys(text);
	}

	// Retrieve element text
	protected String getElementText(By locator) {
		return WaitUtils.waitForElementVisible(locator).getText();
	}

	// Verify whether an element is displayed
	protected boolean isElementDisplayed(By locator) {
		try {
			return WaitUtils.waitForElementVisible(locator).isDisplayed();
		} catch (Exception e) {
			return false;
		}
	}

	// Retrieve the current page title
	protected String getPageTitle() {
		return driver.getTitle();
	}

}
