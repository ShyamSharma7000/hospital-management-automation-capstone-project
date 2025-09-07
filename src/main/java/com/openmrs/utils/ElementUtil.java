package com.openmrs.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ElementUtil {
    private final WebDriver driver;
    private final WebDriverWait wait;

    public ElementUtil(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public WebElement waitVisible(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    public WebElement waitClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void click(By locator) {
        try {
            waitClickable(locator).click();
        } catch (ElementClickInterceptedException | TimeoutException | StaleElementReferenceException e) {
            try {
                WebElement el = waitVisible(locator);
                scrollIntoView(el);
                el.click();
            } catch (Exception ignored) {
                try {
                    WebElement el = driver.findElement(locator);
                    jsClick(el);
                } catch (Exception finalIgnored) { throw e; }
            }
        }
    }

    public void type(By locator, String text) {
        WebElement el = waitVisible(locator);
        try {
            String tag = el.getTagName();
            if ("select".equalsIgnoreCase(tag)) {
                new org.openqa.selenium.support.ui.Select(el).selectByVisibleText(text);
                return;
            }
        } catch (Exception ignored) { }
        el.clear();
        el.sendKeys(text);
    }

    public boolean isPresent(By locator) {
        try {
            driver.findElement(locator);
            return true;
        } catch (NoSuchElementException ex) {
            return false;
        }
    }

    private void jsClick(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
    }

    private void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
    }

    public WebElement waitPresent(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    public void jsClick(By locator) {
        WebElement el = waitPresent(locator);
        scrollIntoView(el);
        jsClick(el);
    }

    public void clickFirstPresent(By... locators) {
        RuntimeException last = null;
        for (By by : locators) {
            try {
                WebElement el = waitPresent(by);
                scrollIntoView(el);
                try { el.click(); return; } catch (Exception ignored) { jsClick(el); return; }
            } catch (RuntimeException e) { last = e; }
        }
        if (last != null) throw last;
    }
}