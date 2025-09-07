package com.openmrs.steps;

import com.openmrs.driver.DriverFactory;
import com.openmrs.pages.HomePage;
import com.openmrs.pages.LoginPage;
import com.openmrs.utils.ConfigReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class LoginSteps {
    private WebDriver driver;
    private LoginPage login;

    @Given("I am on the OpenMRS login page")
    public void i_am_on_login_page() {
        driver = DriverFactory.getDriver();
        login = new LoginPage(driver);
    }

    @When("I login with valid credentials and location")
    public void i_login_with_valid_credentials_and_location() {
        login.enterUsername(ConfigReader.get("username"));
        login.enterPassword(ConfigReader.get("password"));
        String loc = ConfigReader.get("location");
        if (loc != null && !loc.isBlank()) login.selectLocationByName(loc); else login.selectAnyLocation();
        login.clickLogin();
    }

    @Then("I should land on the dashboard")
    public void i_should_land_on_dashboard() {
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isAt(), "Home dashboard should be visible after login");
    }

    @When("I login with username {string} and password {string} without selecting location")
    public void i_login_with_invalid_credentials(String user, String pass) {
        login.enterUsername(user);
        login.enterPassword(pass);
        login.clickLogin();
    }

    @When("I login with username {string} and password {string} and select any location")
    public void i_login_with_invalid_credentials_selecting_location(String user, String pass) {
        login.enterUsername(user);
        login.enterPassword(pass);
        login.selectAnyLocation();
        login.clickLogin();
    }

    @Then("I should see an error message containing {string}")
    public void i_should_see_error_message(String expected) {
        String actual = login.getAlertTextIfAny();
        Assert.assertTrue(actual.toLowerCase().contains(expected.toLowerCase()),
                "Expected error to contain: " + expected + " but was: " + actual);
    }
}
