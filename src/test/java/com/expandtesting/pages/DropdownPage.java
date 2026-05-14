package com.expandtesting.pages;

import com.expandtesting.base.BasePage;
import com.expandtesting.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class DropdownPage extends BasePage {
    private final By dropdown = By.cssSelector("select#dropdown, select");

    public DropdownPage(WebDriver driver) {
        super(driver);
    }

    public DropdownPage open() {
        driver.get(ConfigReader.getBaseUrl() + "/dropdown");
        waitForPageReady();
        return this;
    }

    public void selectOption(String option) {
        selectByVisibleText(dropdown, option);
    }

    public String selectedOption() {
        return selectedText(dropdown);
    }

    public void selectByIndex(int index) {
        new Select(waitForElement(dropdown)).selectByIndex(index);
    }

    public int optionCount() {
        return new Select(waitForElement(dropdown)).getOptions().size();
    }
}
