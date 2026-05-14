package com.expandtesting.pages;

import com.expandtesting.base.BasePage;
import com.expandtesting.config.ConfigReader;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AlertPage extends BasePage {
    private final By jsAlertButton = By.xpath("//button[contains(.,'Alert')]");
    private final By jsConfirmButton = By.xpath("//button[contains(.,'Confirm')]");
    private final By jsPromptButton = By.xpath("//button[contains(.,'Prompt')]");
    private final By result = By.cssSelector("#dialog-response, #result");

    public AlertPage(WebDriver driver) {
        super(driver);
    }

    public AlertPage open() {
        driver.get(ConfigReader.getBaseUrl() + "/js-dialogs");
        waitForPageReady();
        return this;
    }

    public String acceptAlert() {
        click(jsAlertButton);
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String text = alert.getText();
        alert.accept();
        return text;
    }

    public String acceptConfirm() {
        click(jsConfirmButton);
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String text = alert.getText();
        alert.accept();
        return text;
    }

    public String dismissConfirm() {
        click(jsConfirmButton);
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String text = alert.getText();
        alert.dismiss();
        return text;
    }

    public String submitPrompt(String message) {
        click(jsPromptButton);
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        String text = alert.getText();
        alert.sendKeys(message);
        alert.accept();
        return text;
    }

    public String dismissPrompt() {
        click(jsPromptButton);
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.dismiss();
        return resultText();
    }

    public String resultText() {
        return textOf(result);
    }
}
