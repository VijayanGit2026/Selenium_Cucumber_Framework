package com.saucedemo.utilities;
//Objective: Provide reusable explicit wait methods to synchronize Selenium interactions with web elements.
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.saucedemo.driver.DriverFactory;

public class WaitUtils {

	private static final int DEFAULT_TIMEOUT = 15;

	private static WebDriverWait getWait() {

		return new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(DEFAULT_TIMEOUT));
	}

	public static WebElement waitForElementVisible(By locator) {

		return getWait().until(ExpectedConditions.visibilityOfElementLocated(locator));
	}

	public static WebElement waitForElementClickable(By locator) {

		return getWait().until(ExpectedConditions.elementToBeClickable(locator));
	}

	public static boolean waitForElementInvisible(By locator) {

		return getWait().until(ExpectedConditions.invisibilityOfElementLocated(locator));
	}

	public static boolean waitForTextToBe(By locator, String expectedText) {

		return getWait().until(ExpectedConditions.textToBe(locator, expectedText));
	}
}
