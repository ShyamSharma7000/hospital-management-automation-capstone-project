//package com.openmrs.pages;
//
//import com.openmrs.utils.ElementUtil;
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebDriver;
//
//public class RegisterPatientPage {
//    private final ElementUtil el;
//
//    // Step 1: Name
//    private final By givenName = By.name("givenName");
//    private final By familyName = By.name("familyName");
//
//    // Step 2: Gender
//    private final By gender = By.id("gender-field");
//
//    // Step 3: Birthdate
//    private final By birthDay = By.id("birthdateDay-field");
//    private final By birthMonth = By.id("birthdateMonth-field");
//    private final By birthYear = By.id("birthdateYear-field");
//
//    // Step 4: Address
//    private final By address1 = By.id("address1");
//    private final By city = By.id("cityVillage");
//    private final By country = By.id("country");
//
//    // Step 5: Phone
//    private final By phone = By.name("phoneNumber");
//
//    private final By nextBtn = By.id("next-button");
//    private final By submitBtn = By.id("submit");
//    private final By requiredError = By.xpath("//*[contains(@class,'error') or contains(text(),'Required')] ");
//    private final By confirmation = By.cssSelector("#content .patient-header");
//
//    public RegisterPatientPage(WebDriver driver) {
//        this.el = new ElementUtil(driver);
//    }
//
//    public void enterName(String given, String family) {
//        el.type(givenName, given);
//        el.type(familyName, family);
//    }
//
//    public void clickNext() {
//        el.click(nextBtn);
//    }
//
//    public void selectGender(String value) {
//        org.openqa.selenium.WebElement dropdown = el.waitVisible(gender);
//        org.openqa.selenium.support.ui.Select select = new org.openqa.selenium.support.ui.Select(dropdown);
//        select.selectByVisibleText(value);
//    }
//
//    public void enterBirthdate(String day, String month, String year) {
//        el.type(birthDay, day);
//        el.type(birthMonth, month);
//        el.type(birthYear, year);
//    }
//
//    public void enterAddress(String addr1, String cityVal, String countryVal) {
//        el.type(address1, addr1);
//        el.type(city, cityVal);
//        el.type(country, countryVal);
//    }
//
//    public void enterPhone(String phoneVal) {
//        el.type(phone, phoneVal);
//    }
//
//    public void submit() {
//        el.click(submitBtn);
//    }
//
//    public boolean isConfirmationShown() {
//        return el.isPresent(confirmation);
//    }
//
//    public boolean isValidationErrorShown() {
//        return el.isPresent(requiredError);
//    }
//}

package com.openmrs.pages;

import com.openmrs.utils.ElementUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class RegisterPatientPage {
    private final ElementUtil el;
    private final WebDriver driver;

    // Step 1: Name
    private final By givenName = By.name("givenName");
    private final By familyName = By.name("familyName");

    // Step 2: Gender
    private final By gender = By.id("gender-field");

    // Step 3: Birthdate
    private final By birthDay = By.id("birthdateDay-field");
    private final By birthMonth = By.id("birthdateMonth-field");
    private final By birthYear = By.id("birthdateYear-field");

    // Step 4: Address
    private final By address1 = By.id("address1");
    private final By city = By.id("cityVillage");
    private final By country = By.id("country");

    // Step 5: Phone
    private final By phone = By.name("phoneNumber");

    // Step 6: Relatives (optional in some deployments)
    private final By relativeType = By.cssSelector("select[id*='relationship'], select[id='relationship_type'], select[placeholder*='Relationship']");
    private final By relativePerson = By.cssSelector("input[placeholder*='Person Name'], input[id*='person'][type='text']");

    private final By nextBtn = By.id("next-button");
    private final By submitBtn = By.id("submit");
    private final By requiredError = By.xpath("//*[contains(@class,'error') or contains(text(),'Required')] ");
    private final By confirmation = By.cssSelector("#content .patient-header, .patient-header, #patient-header");

    public RegisterPatientPage(WebDriver driver) {
        this.driver = driver;
        this.el = new ElementUtil(driver);
    }

    public void enterName(String given, String family) {
        el.type(givenName, given);
        el.type(familyName, family);
    }

    public void clickNext() {
        if (el.isPresent(nextBtn)) {
            el.click(nextBtn);
        }
    }

    public void selectGender(String value) {
        org.openqa.selenium.WebElement dropdown = el.waitVisible(gender);
        org.openqa.selenium.support.ui.Select select = new org.openqa.selenium.support.ui.Select(dropdown);
        select.selectByVisibleText(value);
    }

    public void enterBirthdate(String day, String month, String year) {
        el.type(birthDay, day);
        el.type(birthMonth, month);
        el.type(birthYear, year);
    }

    public void enterAddress(String addr1, String cityVal, String countryVal) {
        el.type(address1, addr1);
        el.type(city, cityVal);
        el.type(country, countryVal);
    }

    public void enterPhone(String phoneVal) {
        el.type(phone, phoneVal);
    }

    public void setRelative(String type, String personName) {
        try {
            if (type != null && !type.isBlank() && el.isPresent(relativeType)) {
                org.openqa.selenium.support.ui.Select select =
                        new org.openqa.selenium.support.ui.Select(el.waitVisible(relativeType));
                select.selectByVisibleText(type);
            }
            if (personName != null && !personName.isBlank() && el.isPresent(relativePerson)) {
                el.type(relativePerson, personName);
                try {
                    // Hit ENTER to accept top suggestion if a typeahead is present
                    org.openqa.selenium.WebElement input = el.waitVisible(relativePerson);
                    input.sendKeys(org.openqa.selenium.Keys.ENTER);
                } catch (Exception ignored) { }
            }
        } catch (Exception ignored) { /* relatives are optional; continue */ }
    }

    public void submit() {
        el.click(submitBtn);
        // After clicking Confirm, wait until we land on the patient dashboard page
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        try {
            wait.until(ExpectedConditions.or(
                    ExpectedConditions.presenceOfElementLocated(confirmation),
                    d -> driver.getCurrentUrl().contains("/patient.page") || driver.getCurrentUrl().contains("/patient/")
            ));
        } catch (Exception ignored) { }
    }

    public boolean isConfirmationShown() {
        if (el.isPresent(confirmation)) return true;
        String url = driver.getCurrentUrl();
        return url.contains("/patient.page") || url.matches(".*?/patient/.*");
    }

    public boolean isValidationErrorShown() {
        return el.isPresent(requiredError);
    }
}