package com.saucedemo.driver;
// Objective: Create and manage WebDriver instances for browser initialization and termination.
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import com.saucedemo.utilities.ConfigReader;

public class DriverFactory {

	private static WebDriver driver;

	// Initialize browser based on configuration
	public static WebDriver initializeDriver() {

		String browser = ConfigReader.getProperty("browser");

		if (browser.equalsIgnoreCase("chrome")) {

			ChromeOptions options = new ChromeOptions();

			options.addArguments("--start-maximized");

			boolean headless = ConfigReader.getBooleanProperty("headless");

			if (headless) {
				options.addArguments("--headless=new");
			}

			driver = new ChromeDriver(options);

		} else {

			throw new IllegalArgumentException("Unsupported browser: " + browser);
		}

		return driver;
	}

	// Retrieve active WebDriver instance
	public static WebDriver getDriver() {

		if (driver == null) {
			throw new IllegalStateException("WebDriver is not initialized. Call initializeDriver() first.");
		}

		return driver;
	}

	// Terminate browser session
	public static void quitDriver() {

		if (driver != null) {
			driver.quit();
			driver = null;
		}
	}
}
