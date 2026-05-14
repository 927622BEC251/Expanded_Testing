package com.expandtesting.pages;

import com.expandtesting.base.BasePage;
import com.expandtesting.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    private final By emailInput = By.cssSelector("input[type='email'], input[name='email'], #email");
    private final By passwordInput = By.cssSelector("input[type='password'], input[name='password'], #password");
    private final By submitButton = By.xpath("//button[normalize-space()='Login' or normalize-space()='Sign in' or @type='submit']");
    private final By alertMessage = By.cssSelector(".alert, [role='alert'], .Toastify__toast-body, .invalid-feedback");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage open() {
        driver.get(ConfigReader.getBaseUrl() + "/notes/app/login");
        waitForPageReady();
        return this;
    }

    public NotesPage login(String email, String password) {
        type(emailInput, email);
        type(passwordInput, password);
        click(submitButton);
        return new NotesPage(driver);
    }

    public void submitCredentials(String email, String password) {
        type(emailInput, email);
        type(passwordInput, password);
        click(submitButton);
    }

    public void submitEmptyLoginForm() {
        click(submitButton);
    }

    public String validationOrAlertMessage() {
        return textOf(alertMessage);
    }

    public boolean isLoaded() {
        return isVisible(emailInput) && isVisible(passwordInput);
    }

    public String emailValidationMessage() {
        return firstVisible(emailInput).getAttribute("validationMessage");
    }

    public String passwordValidationMessage() {
        return firstVisible(passwordInput).getAttribute("validationMessage");
    }
}
