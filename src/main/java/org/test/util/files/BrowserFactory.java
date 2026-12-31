package org.test.util.files;

import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

/**
 * Starts and stops the browser. Every test thread has its own driver, so tests can run at the same time.
 */
public final class BrowserFactory {

	private static final ThreadLocal<WebDriver> DRIVER = new ThreadLocal<>();

	private BrowserFactory() {
	}

	public static void startBrowser() {
		DRIVER.set(createDriver(ConfigDataProvider.getBrowser(), ConfigDataProvider.isHeadless()));
	}

	/** Returns this thread's driver, or null when no browser is open. */
	public static WebDriver getDriver() {
		return DRIVER.get();
	}

	public static void quitBrowser() {
		WebDriver driver = DRIVER.get();
		DRIVER.remove();
		if (driver != null) {
			driver.quit();
		}
	}

	private static WebDriver createDriver(String browser, boolean headless) {
		return switch (browser.toLowerCase()) {
			case "chrome" -> new ChromeDriver(chromiumOptions(new ChromeOptions(), headless));
			case "edge" -> new EdgeDriver(chromiumOptions(new EdgeOptions(), headless));
			case "firefox" -> new FirefoxDriver(firefoxOptions(headless));
			default -> throw new IllegalArgumentException(
					"Unknown browser '" + browser + "'. Use chrome, edge or firefox.");
		};
	}

	private static <T extends ChromiumOptions<T>> T chromiumOptions(T options, boolean headless) {
		options.addArguments("--window-size=1440,900");
		if (headless) {
			options.addArguments("--headless=new");
		}
		// The demo password is on public leak lists. Without this, the browser covers the page with a warning.
		options.setExperimentalOption("prefs", Map.of(
				"credentials_enable_service", false,
				"profile.password_manager_enabled", false,
				"profile.password_manager_leak_detection", false));
		return options;
	}

	private static FirefoxOptions firefoxOptions(boolean headless) {
		FirefoxOptions options = new FirefoxOptions();
		options.addArguments("--width=1440", "--height=900");
		if (headless) {
			options.addArguments("-headless");
		}
		return options;
	}
}
