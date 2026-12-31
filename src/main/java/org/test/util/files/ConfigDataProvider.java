package org.test.util.files;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.time.Duration;
import java.util.Properties;

/**
 * Reads config/config.properties. A -D option on the command line wins over the file.
 */
public final class ConfigDataProvider {

	private static final String CONFIG_FILE = "/config/config.properties";
	private static final Properties PROPERTIES = load();

	private ConfigDataProvider() {
	}

	public static String getBrowser() {
		return get("browser");
	}

	public static boolean isHeadless() {
		return switch (get("headless").toLowerCase()) {
			case "true" -> true;
			case "false" -> false;
			default -> throw new IllegalArgumentException("headless must be true or false, but was: " + get("headless"));
		};
	}

	public static String getUrl() {
		return get("url");
	}

	public static Duration getTimeout() {
		return Duration.ofSeconds(Long.parseLong(get("timeout.seconds")));
	}

	public static String getUsername() {
		return get("username");
	}

	public static String getPassword() {
		return get("password");
	}

	private static String get(String key) {
		String value = System.getProperty(key, PROPERTIES.getProperty(key));
		if (value == null || value.isBlank()) {
			throw new IllegalStateException("Missing setting '" + key + "' in " + CONFIG_FILE);
		}
		return value.trim();
	}

	private static Properties load() {
		Properties properties = new Properties();
		try (InputStream file = ConfigDataProvider.class.getResourceAsStream(CONFIG_FILE)) {
			if (file == null) {
				throw new IllegalStateException("Config file not found: " + CONFIG_FILE);
			}
			properties.load(file);
		} catch (IOException e) {
			throw new UncheckedIOException("Could not read " + CONFIG_FILE, e);
		}
		return properties;
	}
}
