package com.openmrs.pages;

import com.openmrs.utils.ElementUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {
    private final ElementUtil el;

    private final By homeContainer = By.id("apps");
    // Use resilient locators to handle minor id changes
    private final By registerPatientApp = By.cssSelector("a[id*='registerPatient'][id*='homepageLink']");
    private final By findPatientApp = By.cssSelector("a[id*='findPatientRecord'][id*='homepageLink']");
    private final By registerPatientByText = By.xpath("//div[@id='apps']//a[.//span[normalize-space()='Register a patient']]");
    private final By findPatientByText = By.xpath("//div[@id='apps']//a[.//span[normalize-space()='Find Patient Record']]");
    private final By registerPatientAlt = By.xpath("//div[@id='apps']//a[contains(@href,'registerPatient')]");
    private final By findPatientAlt = By.xpath("//div[@id='apps']//a[contains(@href,'findpatient') or contains(@href,'findPatientRecord') or contains(@id,'findPatientRecord')]");

    public HomePage(WebDriver driver) {
        this.el = new ElementUtil(driver);
    }

    public boolean isAt() {
        return el.isPresent(homeContainer);
    }

    public void clickRegisterPatient() {
        // Ensure home loaded before interacting
        el.waitVisible(homeContainer);
        el.clickFirstPresent(registerPatientApp, registerPatientByText, registerPatientAlt);
    }

    public void clickFindPatientRecord() {
        el.waitVisible(homeContainer);
        el.clickFirstPresent(findPatientApp, findPatientByText, findPatientAlt);
    }
}