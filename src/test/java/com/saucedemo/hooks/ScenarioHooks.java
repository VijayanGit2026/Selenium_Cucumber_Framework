package com.saucedemo.hooks;
// Objective: Manage Cucumber scenario lifecycle, WebDriver initialization, failure screenshot capture and browser teardown.
import org.openqa.selenium.WebDriver;

import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;

import com.saucedemo.driver.DriverFactory;
import com.saucedemo.utilities.ConfigReader;
import com.saucedemo.utilities.ScreenshotUtils;

public class ScenarioHooks {

	// Initialize browser before each scenario
	@Before
	public void setUp() {

		WebDriver driver = DriverFactory.initializeDriver();

		driver.get(ConfigReader.getProperty("baseUrl"));
	}

	// Capture screenshot on scenario failure and close browser
	@After
	public void tearDown(Scenario scenario) {

		try {

			if (scenario.isFailed()) {

				ScreenshotUtils.attachScreenshot(scenario.getName());
			}

		} finally {

			DriverFactory.quitDriver();
		}
	}
}
