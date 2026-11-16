package com.saucedemo.utilities;
// Objective: Capture browser screenshots during test execution and attach them to Allure reports for test evidence and failure analysis.
import java.io.ByteArrayInputStream;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.saucedemo.driver.DriverFactory;

import io.qameta.allure.Allure;
import io.qameta.allure.AttachmentOptions;

public class ScreenshotUtils {

	// Capture screenshot and attach to Allure report
	public static void attachScreenshot(String screenshotName) {

		byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver()).getScreenshotAs(OutputType.BYTES);

		Allure.attachment(screenshotName, "image/png", new ByteArrayInputStream(screenshot),
				AttachmentOptions.withFileExtension(".png"));
	}

}
