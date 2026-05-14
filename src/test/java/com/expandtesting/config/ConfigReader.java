package com.expandtesting.config;

import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

public final class ConfigReader {
    private static final Properties PROPERTIES = new Properties();

    static {
        try (InputStream inputStream = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
            if (inputStream == null) {
                throw new IllegalStateException("config.properties was not found in src/test/resources");
            }
            PROPERTIES.load(inputStream);
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to load config.properties", exception);
        }
    }

    private ConfigReader() {
    }

    public static String get(String key) {
        return PROPERTIES.getProperty(key, "").trim();
    }

    public static String getBrowser() {
        return get("browser");
    }

    public static String getBaseUrl() {
        return get("base.url");
    }

    public static boolean isHeadless() {
        return Boolean.parseBoolean(get("headless"));
    }

    public static Duration getTimeout() {
        return Duration.ofSeconds(getInt("timeout.seconds"));
    }

    public static Duration getImplicitWait() {
        return Duration.ofSeconds(getInt("implicit.wait.seconds"));
    }

    public static int getRetryCount() {
        return getInt("retry.count");
    }

    private static int getInt(String key) {
        return Integer.parseInt(get(key));
    }
}
