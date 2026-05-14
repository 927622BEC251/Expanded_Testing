package com.expandtesting.pages;

import com.expandtesting.base.BasePage;
import com.expandtesting.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {
    private final By nameInput = By.cssSelector("input[name='name'], input[placeholder*='name' i], #name");
    private final By emailInput = By.cssSelector("input[type='email'], input[name='email'], #email");
    private final By passwordInput = By.cssSelector("input[type='password'][name='password'], #password");
    private final By confirmPasswordInput = By.cssSelector("input[name='confirmPassword'], input[name='confirm_password'], #confirmPassword");
    private final By submitButton = By.xpath("//button[normalize-space()='Register' or normalize-space()='Sign up' or @type='submit']");
    private final By alertMessage = By.cssSelector(".alert, [role='alert'], .Toastify__toast-body, .invalid-feedback");

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public RegisterPage open() {
        driver.get(ConfigReader.getBaseUrl() + "/notes/app/register");
        waitForPageReady();
        return this;
    }

    public LoginPage register(String name, String email, String password) {
        type(nameInput, name);
        type(emailInput, email);
        type(passwordInput, password);
        if (driver.findElements(confirmPasswordInput).size() > 0) {
            type(confirmPasswordInput, password);
        }
        click(submitButton);
        return new LoginPage(driver);
    }

    public void submitInvalidPassword(String name, String email, String password) {
        type(nameInput, name);
        type(emailInput, email);
        type(passwordInput, password);
        if (driver.findElements(confirmPasswordInput).size() > 0) {
            type(confirmPasswordInput, password);
        }
        click(submitButton);
    }

    public String alertMessage() {
        return textOf(alertMessage);
    }

    public String passwordValidationMessage() {
        return firstVisible(passwordInput).getAttribute("validationMessage");
    }
}
