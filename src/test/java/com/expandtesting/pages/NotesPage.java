package com.expandtesting.pages;

import com.expandtesting.base.BasePage;
import com.expandtesting.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class NotesPage extends BasePage {
    private final By addNoteButton = By.xpath("//button[contains(.,'Add') or contains(.,'Create') or contains(.,'New')]");
    private final By titleInput = By.cssSelector("input[name='title'], #title, input[placeholder*='title' i]");
    private final By descriptionInput = By.cssSelector("textarea[name='description'], #description, textarea[placeholder*='description' i]");
    private final By categorySelect = By.cssSelector("select[name='category'], #category");
    private final By submitButton = By.xpath("//button[normalize-space()='Create' or normalize-space()='Save' or normalize-space()='Submit' or @type='submit']");
    private final By noteCards = By.cssSelector(".card, [data-testid*='note'], .note");
    private final By searchInput = By.cssSelector("input[type='search'], input[placeholder*='search' i]");
    private final By logoutButton = By.xpath("//button[contains(.,'Logout') or contains(.,'Log out')]");

    public NotesPage(WebDriver driver) {
        super(driver);
    }

    public NotesPage open() {
        driver.get(ConfigReader.getBaseUrl() + "/notes/app");
        waitForPageReady();
        return this;
    }

    public boolean isLoaded() {
        return isVisible(addNoteButton) || driver.getCurrentUrl().contains("/notes/app");
    }

    public void createNote(String title, String description, String category) {
        click(addNoteButton);
        type(titleInput, title);
        type(descriptionInput, description);
        chooseCategory(category);
        click(submitButton);
        waitForText(By.tagName("body"), title);
    }

    public void submitNoteWithoutTitle(String description, String category) {
        click(addNoteButton);
        type(descriptionInput, description);
        chooseCategory(category);
        click(submitButton);
    }

    public String titleValidationMessage() {
        return firstVisible(titleInput).getAttribute("validationMessage");
    }

    public void editNote(String currentTitle, String newTitle, String newDescription) {
        openNoteAction(currentTitle, "Edit");
        type(titleInput, newTitle);
        type(descriptionInput, newDescription);
        click(submitButton);
        waitForText(By.tagName("body"), newTitle);
    }

    public void deleteNote(String title) {
        openNoteAction(title, "Delete");
        clickAny(By.xpath("//button[normalize-space()='Delete' or normalize-space()='Yes' or normalize-space()='Confirm']"),
                By.xpath("//button[contains(.,'OK')]"));
        wait.until(driver -> !driver.getPageSource().contains(title));
    }

    public void filterByCategory(String category) {
        clickAny(By.xpath("//button[contains(.,'" + category + "')]"),
                By.xpath("//a[contains(.,'" + category + "')]"),
                By.cssSelector("select[name='category']"));
        if (driver.findElements(categorySelect).size() > 0) {
            selectByVisibleText(categorySelect, category);
        }
    }

    public void search(String text) {
        type(searchInput, text);
    }

    public boolean noteIsVisible(String title) {
        return isVisible(By.xpath("//*[contains(normalize-space(),'" + title + "')]"));
    }

    public int visibleNoteCount() {
        return waitForElements(noteCards).size();
    }

    public boolean visibleNotesContainCategory(String category) {
        List<WebElement> cards = driver.findElements(noteCards);
        return cards.stream().filter(WebElement::isDisplayed).allMatch(card -> card.getText().contains(category));
    }

    public LoginPage logout() {
        click(logoutButton);
        return new LoginPage(driver);
    }

    private void chooseCategory(String category) {
        if (driver.findElements(categorySelect).size() > 0) {
            selectByVisibleText(categorySelect, category);
            return;
        }
        clickAny(By.xpath("//button[contains(.,'" + category + "')]"),
                By.xpath("//label[contains(.,'" + category + "')]/input"));
    }

    private void openNoteAction(String title, String action) {
        By scopedAction = By.xpath("//*[contains(normalize-space(),'" + title + "')]/ancestor::*[self::div or self::article][1]//button[contains(.,'" + action + "')]");
        clickAny(scopedAction, By.xpath("//button[contains(.,'" + action + "')]"));
    }
}
