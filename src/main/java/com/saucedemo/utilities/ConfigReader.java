package com.saucedemo.utilities;
// Objective: Load and manage framework configuration properties to provide centralized access to application and execution settings.
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	private static Properties properties;

	// Load configuration properties
	public static void loadProperties() {

		properties = new Properties();

		String configPath = "src/test/resources/config/config.properties";

		try (FileInputStream file = new FileInputStream(configPath)) {

			properties.load(file);

		} catch (IOException e) {

			throw new RuntimeException("Failed to load configuration properties.", e);
		}
	}

	// Retrieve configuration property
	public static String getProperty(String key) {

		if (properties == null) {
			loadProperties();
		}

		String value = properties.getProperty(key);

		if (value == null) {
			throw new IllegalArgumentException("Configuration property not found: " + key);
		}

		return value.trim();
	}

	// Retrieve integer configuration property
	public static int getIntProperty(String key) {
		return Integer.parseInt(getProperty(key));
	}

	// Retrieve boolean configuration property
	public static boolean getBooleanProperty(String key) {
		return Boolean.parseBoolean(getProperty(key));
	}
}
