package com.expandtesting.utils;

import com.expandtesting.pages.LoginPage;
import com.expandtesting.pages.NotesPage;
import com.expandtesting.pages.RegisterPage;
import org.openqa.selenium.WebDriver;

public final class UserJourney {
    private UserJourney() {
    }

    public static UserAccount newAccount() {
        return new UserAccount(TestDataFactory.configuredName(), TestDataFactory.uniqueEmail(), TestDataFactory.configuredPassword());
    }

    public static NotesPage registerAndLogin(WebDriver driver, UserAccount account) {
        new RegisterPage(driver).open().register(account.name(), account.email(), account.password());
        return new LoginPage(driver).open().login(account.email(), account.password());
    }
}
