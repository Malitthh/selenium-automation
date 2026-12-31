package org.test.config;

import java.io.IOException;
import java.io.InputStream;
import java.io.UncheckedIOException;
import java.time.Duration;
import java.util.Properties;

/** The settings of one test run: config.properties, where a -D option on the command line wins. */
public record Config(String browser, boolean headless, String url, Duration timeout, String username, String password) {

    private static final String FILE = "/config/config.properties";

    public static Config load() {
        Properties file = readFile();
        return new Config(
                setting(file, "browser"),
                bool(setting(file, "headless")),
                setting(file, "url"),
                Duration.ofSeconds(Long.parseLong(setting(file, "timeout.seconds"))),
                setting(file, "username"),
                setting(file, "password"));
    }

    private static String setting(Properties file, String key) {
        String value = System.getProperty(key, file.getProperty(key));
        if (value == null || value.isBlank()) {
            throw new IllegalStateException("Setting '" + key + "' is missing in " + FILE);
        }
        return value.trim();
    }

    // Boolean.parseBoolean reads a typing mistake as false, so "-Dheadless=ture" would open windows without a word.
    private static boolean bool(String value) {
        return switch (value) {
            case "true" -> true;
            case "false" -> false;
            default -> throw new IllegalArgumentException("Use true or false for headless, not '" + value + "'");
        };
    }

    private static Properties readFile() {
        Properties properties = new Properties();
        try (InputStream file = Config.class.getResourceAsStream(FILE)) {
            properties.load(file);
        } catch (IOException e) {
            throw new UncheckedIOException("Could not read " + FILE, e);
        }
        return properties;
    }
}
