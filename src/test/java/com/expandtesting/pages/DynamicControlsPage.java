package com.expandtesting.pages;

import com.expandtesting.base.BasePage;
import com.expandtesting.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DynamicControlsPage extends BasePage {
    private final By checkbox = By.cssSelector("#checkbox input[type='checkbox'], input[type='checkbox']");
    private final By removeAddButton = By.xpath("//button[contains(.,'Remove') or contains(.,'Add')]");
    private final By enableDisableButton = By.xpath("//button[contains(.,'Enable') or contains(.,'Disable')]");
    private final By textInput = By.cssSelector("#input-example input[type='text'], input[type='text']");
    private final By message = By.cssSelector("#message");

    public DynamicControlsPage(WebDriver driver) {
        super(driver);
    }

    public DynamicControlsPage open() {
        driver.get(ConfigReader.getBaseUrl() + "/dynamic-controls");
        waitForPageReady();
        return this;
    }

    public void removeCheckbox() {
        click(removeAddButton);
        wait.until(ExpectedConditions.invisibilityOfElementLocated(checkbox));
    }

    public void addCheckbox() {
        click(removeAddButton);
        waitForElement(checkbox);
    }

    public boolean checkboxVisible() {
        return isVisible(checkbox);
    }

    public void enableInput() {
        click(enableDisableButton);
        wait.until(ExpectedConditions.elementToBeClickable(textInput));
    }

    public void disableInput() {
        click(enableDisableButton);
        wait.until(ExpectedConditions.not(ExpectedConditions.elementToBeClickable(textInput)));
    }

    public boolean inputEnabled() {
        return waitForElement(textInput).isEnabled();
    }

    public String messageText() {
        return textOf(message);
    }
}
