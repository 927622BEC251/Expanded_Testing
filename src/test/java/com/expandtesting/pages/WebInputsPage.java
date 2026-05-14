package com.expandtesting.pages;

import com.expandtesting.base.BasePage;
import com.expandtesting.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WebInputsPage extends BasePage {
    private final By numberInput = By.cssSelector("input[type='number'], #input-number");
    private final By textInput = By.cssSelector("input[type='text'], #input-text");
    private final By passwordInput = By.cssSelector("input[type='password'], #input-password");
    private final By dateInput = By.cssSelector("input[type='date'], #input-date");
    private final By displayButton = By.xpath("//button[contains(.,'Display')]");
    private final By clearButton = By.xpath("//button[contains(.,'Clear')]");
    private final By output = By.cssSelector("#output, .output, #result");

    public WebInputsPage(WebDriver driver) {
        super(driver);
    }

    public WebInputsPage open() {
        driver.get(ConfigReader.getBaseUrl() + "/inputs");
        waitForPageReady();
        return this;
    }

    public void enterAll(String number, String text, String password, String date) {
        type(numberInput, number);
        type(textInput, text);
        type(passwordInput, password);
        type(dateInput, date);
    }

    public void displayInputs() {
        click(displayButton);
    }

    public void clearInputs() {
        click(clearButton);
    }

    public String numberValue() {
        return valueOf(numberInput);
    }

    public String textValue() {
        return valueOf(textInput);
    }

    public String passwordValue() {
        return valueOf(passwordInput);
    }

    public String dateValue() {
        return valueOf(dateInput);
    }

    public String displayedOutput() {
        return textOf(output);
    }
}
