package com.saucedemo.constants;
// Objective: Centralize framework-wide constants to ensure consistent configuration and maintainable test automation code.
public final class FrameworkConstants {

	// Prevent object creation
	private FrameworkConstants() {
	}

	// Application URL
	public static final String BASE_URL = "https://www.saucedemo.com/";

	// Browser configuration
	public static final String DEFAULT_BROWSER = "chrome";

	// Wait configuration
	public static final int DEFAULT_TIMEOUT = 15;

	public static final int SHORT_TIMEOUT = 5;

	// Configuration file path
	public static final String CONFIG_FILE_PATH = "config/config.properties";

	// Allure report attachment type
	public static final String SCREENSHOT_FORMAT = "image/png";

}
