package com.expandtesting.pages;

import com.expandtesting.base.BasePage;
import com.expandtesting.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class RadioButtonsPage extends BasePage {
    private final By radioButtons = By.cssSelector("input[type='radio']");
    private final By selectedResult = By.cssSelector("#result, .result, #selected-value");

    public RadioButtonsPage(WebDriver driver) {
        super(driver);
    }

    public RadioButtonsPage open() {
        driver.get(ConfigReader.getBaseUrl() + "/radio-buttons");
        waitForPageReady();
        return this;
    }

    public void selectByValue(String value) {
        click(By.cssSelector("input[type='radio'][value='" + value + "']"));
    }

    public void selectByIndex(int index) {
        waitForElements(radioButtons).get(index).click();
    }

    public boolean isSelectedByValue(String value) {
        return waitForElement(By.cssSelector("input[type='radio'][value='" + value + "']")).isSelected();
    }

    public int selectedCount() {
        List<WebElement> radios = waitForElements(radioButtons);
        return (int) radios.stream().filter(WebElement::isSelected).count();
    }

    public int radioCount() {
        return waitForElements(radioButtons).size();
    }

    public String selectedValue() {
        return waitForElements(radioButtons).stream()
                .filter(WebElement::isSelected)
                .findFirst()
                .map(radio -> radio.getAttribute("value"))
                .orElse("");
    }

    public String resultText() {
        return isVisible(selectedResult) ? textOf(selectedResult) : "";
    }
}
