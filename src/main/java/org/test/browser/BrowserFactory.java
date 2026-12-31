package org.test.browser;

import java.util.Map;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.chromium.ChromiumOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.test.config.Config;

/** Starts a browser. Selenium finds the matching driver by itself, so no driver file is kept in the project. */
public final class BrowserFactory {

    private BrowserFactory() {}

    public static WebDriver start(Config config) {
        return switch (config.browser()) {
            case "chrome" -> new ChromeDriver(chromiumOptions(new ChromeOptions(), config.headless()));
            case "edge" -> new EdgeDriver(chromiumOptions(new EdgeOptions(), config.headless()));
            case "firefox" -> new FirefoxDriver(firefoxOptions(config.headless()));
            default ->
                throw new IllegalArgumentException(
                        "Unknown browser '" + config.browser() + "'. Use chrome, edge or firefox.");
        };
    }

    private static <T extends ChromiumOptions<T>> T chromiumOptions(T options, boolean headless) {
        options.addArguments("--window-size=1440,900");
        if (headless) {
            options.addArguments("--headless=new");
        }
        // The demo password is on public leak lists. Without this, the browser covers the page with a warning.
        options.setExperimentalOption(
                "prefs", Map.of("credentials_enable_service", false, "profile.password_manager_leak_detection", false));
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
