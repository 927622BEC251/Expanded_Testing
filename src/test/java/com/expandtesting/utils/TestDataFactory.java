package com.expandtesting.utils;

import com.expandtesting.config.ConfigReader;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.UUID;

public final class TestDataFactory {
    private TestDataFactory() {
    }

    public static String uniqueEmail() {
        String configuredEmail = ConfigReader.get("notes.user.email");
        if (!configuredEmail.isBlank()) {
            return configuredEmail;
        }
        return "expand_" + UUID.randomUUID().toString().substring(0, 8) + "@mailinator.com";
    }

    public static String configuredPassword() {
        return ConfigReader.get("notes.user.password");
    }

    public static String configuredName() {
        return ConfigReader.get("notes.user.name");
    }

    public static String uniqueTitle(String prefix) {
        return prefix + " " + UUID.randomUUID().toString().substring(0, 6);
    }

    public static String today() {
        return LocalDate.now().format(DateTimeFormatter.ISO_DATE);
    }
}
