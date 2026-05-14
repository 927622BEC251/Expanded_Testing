package com.expandtesting.pages;

import com.expandtesting.base.BasePage;
import com.expandtesting.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FormValidationPage extends BasePage {
    private final By contactName = By.cssSelector("input[name='ContactName'], input[name='contactName'], #validationCustom01");
    private final By contactNumber = By.cssSelector("input[name='contactnumber'], input[name='ContactNumber'], #validationCustom05");
    private final By pickupDate = By.cssSelector("input[name='pickupdate'], input[type='date']");
    private final By paymentMethod = By.cssSelector("select[name='payment'], select");
    private final By submitButton = By.xpath("//button[@type='submit' or contains(.,'Submit')]");
    private final By invalidFeedback = By.cssSelector(".invalid-feedback, .alert, [role='alert']");
    private final By successMessage = By.cssSelector(".alert-success, .valid-feedback, #success");

    public FormValidationPage(WebDriver driver) {
        super(driver);
    }

    public FormValidationPage open() {
        driver.get(ConfigReader.getBaseUrl() + "/form-validation");
        waitForPageReady();
        return this;
    }

    public void submitEmpty() {
        click(submitButton);
    }

    public void submitValid(String name, String phone, String date, String payment) {
        type(contactName, name);
        type(contactNumber, phone);
        type(pickupDate, date);
        selectByVisibleText(paymentMethod, payment);
        click(submitButton);
    }

    public void fillName(String name) {
        type(contactName, name);
    }

    public void fillPhone(String phone) {
        type(contactNumber, phone);
    }

    public String nameValidationMessage() {
        return firstVisible(contactName).getAttribute("validationMessage");
    }

    public String phoneValidationMessage() {
        return firstVisible(contactNumber).getAttribute("validationMessage");
    }

    public String invalidFeedback() {
        return isVisible(invalidFeedback) ? textOf(invalidFeedback) : "";
    }

    public String successMessage() {
        return isVisible(successMessage) ? textOf(successMessage) : driver.getPageSource();
    }
}
