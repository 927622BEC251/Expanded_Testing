package com.expandtesting.base;

import com.expandtesting.config.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.NoSuchElementException;

public abstract class BasePage {
    protected final WebDriver driver;
    protected final WebDriverWait wait;

    protected BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, ConfigReader.getTimeout());
    }

    protected WebElement waitForElement(By locator) {
        dismissNonAutOverlays();
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected WebElement firstVisible(By... locators) {
        RuntimeException lastException = null;
        for (By locator : locators) {
            try {
                return waitForElement(locator);
            } catch (RuntimeException exception) {
                lastException = exception;
            }
        }
        throw lastException == null ? new NoSuchElementException("No locator candidates were provided") : lastException;
    }

    protected WebElement firstClickable(By... locators) {
        RuntimeException lastException = null;
        for (By locator : locators) {
            try {
                return waitForClickable(locator);
            } catch (RuntimeException exception) {
                lastException = exception;
            }
        }
        throw lastException == null ? new NoSuchElementException("No locator candidates were provided") : lastException;
    }

    protected WebElement waitForClickable(By locator) {
        dismissNonAutOverlays();
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    protected List<WebElement> waitForElements(By locator) {
        return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(locator));
    }

    protected boolean isVisible(By locator) {
        try {
            return waitForElement(locator).isDisplayed();
        } catch (RuntimeException exception) {
            return false;
        }
    }

    protected String textOf(By locator) {
        return waitForElement(locator).getText().trim();
    }

    protected String valueOf(By locator) {
        return waitForElement(locator).getAttribute("value");
    }

    protected void click(By locator) {
        WebElement element = waitForClickable(locator);
        scrollIntoView(element);
        clickElement(element);
    }

    protected void clickAny(By... locators) {
        WebElement element = firstClickable(locators);
        scrollIntoView(element);
        clickElement(element);
    }

    protected void type(By locator, String value) {
        WebElement element = waitForElement(locator);
        scrollIntoView(element);
        element.clear();
        setValue(element, value);
    }

    protected void typeAny(String value, By... locators) {
        WebElement element = firstVisible(locators);
        scrollIntoView(element);
        element.clear();
        setValue(element, value);
    }

    protected void selectByVisibleText(By locator, String visibleText) {
        new Select(waitForElement(locator)).selectByVisibleText(visibleText);
    }

    protected String selectedText(By locator) {
        return new Select(waitForElement(locator)).getFirstSelectedOption().getText().trim();
    }

    protected void waitForUrlContains(String partialUrl) {
        wait.until(ExpectedConditions.urlContains(partialUrl));
    }

    protected void waitForText(By locator, String text) {
        wait.until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }

    protected void waitForPageReady() {
        wait.until((ExpectedCondition<Boolean>) webDriver ->
                "complete".equals(((JavascriptExecutor) webDriver).executeScript("return document.readyState")));
        dismissNonAutOverlays();
    }

    public boolean currentUrlContains(String text) {
        return driver.getCurrentUrl().contains(text);
    }

    public boolean pageSourceContains(String text) {
        return driver.getPageSource().contains(text);
    }

    protected WebElement fluentWaitFor(By locator) {
        return new FluentWait<>(driver)
                .withTimeout(ConfigReader.getTimeout().plus(Duration.ofSeconds(10)))
                .pollingEvery(Duration.ofMillis(500))
                .ignoring(NoSuchElementException.class)
                .until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    protected void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", element);
    }

    private void clickElement(WebElement element) {
        try {
            element.click();
        } catch (ElementClickInterceptedException exception) {
            dismissNonAutOverlays();
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
        }
    }

    private void setValue(WebElement element, String value) {
        if ("date".equalsIgnoreCase(element.getAttribute("type"))) {
            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].value=arguments[1]; arguments[0].dispatchEvent(new Event('input', {bubbles:true})); arguments[0].dispatchEvent(new Event('change', {bubbles:true}));",
                    element,
                    value);
            return;
        }
        element.sendKeys(value);
    }

    private void dismissNonAutOverlays() {
        try {
            ((JavascriptExecutor) driver).executeScript("""
                    const selectors = [
                      'iframe[src*="google"]',
                      'iframe[id*="google"]',
                      'ins.adsbygoogle',
                      '.google-auto-placed',
                      '[id^="google_ads"]',
                      '[id*="aswift"]',
                      '[aria-label="Advertisement"]'
                    ];
                    selectors.forEach(selector => document.querySelectorAll(selector).forEach(node => node.style.display = 'none'));
                    document.querySelectorAll('div').forEach(node => {
                      const style = window.getComputedStyle(node);
                      if ((style.position === 'fixed' || style.position === 'sticky') && Number(style.zIndex || 0) > 100) {
                        const text = (node.innerText || '').toLowerCase();
                        if (text.includes('learn more') || text.includes('adobe') || text.includes('advertisement')) {
                          node.style.display = 'none';
                        }
                      }
                    });
                    """);
        } catch (RuntimeException ignored) {
        }
    }
}
