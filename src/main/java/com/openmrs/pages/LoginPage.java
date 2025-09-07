package com.openmrs.pages;

import com.openmrs.utils.ElementUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

import java.util.List;

public class LoginPage {
    private final WebDriver driver;
    private final ElementUtil el;

    private final By username = By.id("username");
    private final By password = By.id("password");
    private final By loginButton = By.id("loginButton");
    private final By locations = By.cssSelector("#sessionLocation li");
    private final By alert = By.cssSelector(".alert, .error, .text-error, .alert-danger, .alert-warning");
    private final By locationError = By.id("sessionLocationError");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.el = new ElementUtil(driver);
    }

    public void enterUsername(String user) {
        el.type(username, user);
    }

    public void enterPassword(String pass) {
        el.type(password, pass);
    }

    public void selectAnyLocation() {
        List<WebElement> locs = driver.findElements(locations);
        if (!locs.isEmpty()) {
            locs.get(0).click();
        }
    }

    public void selectLocationByName(String name) {
        List<WebElement> locs = driver.findElements(locations);
        for (WebElement li : locs) {
            if (li.getText().trim().equalsIgnoreCase(name)) {
                li.click();
                return;
            }
        }
        // fallback to first available
        selectAnyLocation();
    }

    public void clickLogin() {
        el.click(loginButton);
    }

    public String getAlertTextIfAny() {
        // Try to wait briefly for any error/alert to appear after clicking login
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.presenceOfElementLocated(alert),
                    ExpectedConditions.presenceOfElementLocated(locationError)
            ));
        } catch (Exception ignored) { }

        StringBuilder sb = new StringBuilder();
        if (el.isPresent(alert)) {
            try { sb.append(driver.findElement(alert).getText().trim()); } catch (Exception ignored) { }
        }
        if (el.isPresent(locationError)) {
            try {
                String t = driver.findElement(locationError).getText().trim();
                if (!t.isEmpty()) {
                    if (sb.length() > 0) sb.append(" | ");
                    sb.append(t);
                }
            } catch (Exception ignored) { }
        }
        return sb.toString();
    }
}
