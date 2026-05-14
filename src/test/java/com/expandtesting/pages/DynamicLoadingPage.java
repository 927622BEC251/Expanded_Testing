package com.expandtesting.pages;

import com.expandtesting.base.BasePage;
import com.expandtesting.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class DynamicLoadingPage extends BasePage {
    private final By startButton = By.xpath("//button[contains(.,'Start')]");
    private final By finish = By.cssSelector("#finish, .example #finish");
    private final By loading = By.cssSelector("#loading");

    public DynamicLoadingPage(WebDriver driver) {
        super(driver);
    }

    public DynamicLoadingPage open() {
        driver.get(ConfigReader.getBaseUrl() + "/dynamic-loading");
        waitForPageReady();
        return this;
    }

    public DynamicLoadingPage openExample(int exampleNumber) {
        driver.get(ConfigReader.getBaseUrl() + "/dynamic-loading/" + exampleNumber);
        waitForPageReady();
        return this;
    }

    public void startLoading() {
        click(startButton);
    }

    public boolean loadingIndicatorAppears() {
        return isVisible(loading);
    }

    public String waitForFinishText() {
        fluentWaitFor(finish);
        return textOf(finish);
    }

    public boolean loadingIndicatorDisappears() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(loading));
        return true;
    }
}
