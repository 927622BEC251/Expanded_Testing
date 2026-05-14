package com.expandtesting.pages;

import com.expandtesting.base.BasePage;
import com.expandtesting.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CheckboxPage extends BasePage {
    private final By checkboxes = By.cssSelector("input[type='checkbox']");

    public CheckboxPage(WebDriver driver) {
        super(driver);
    }

    public CheckboxPage open() {
        driver.get(ConfigReader.getBaseUrl() + "/checkboxes");
        waitForPageReady();
        return this;
    }

    public void setCheckbox(int index, boolean checked) {
        if (checkbox(index).isSelected() != checked) {
            checkbox(index).click();
        }
    }

    public boolean isChecked(int index) {
        return checkbox(index).isSelected();
    }

    public int checkboxCount() {
        return waitForElements(checkboxes).size();
    }

    private WebElement checkbox(int index) {
        List<WebElement> elements = waitForElements(checkboxes);
        return elements.get(index);
    }
}
