package com.openmrs.steps;

import com.openmrs.driver.DriverFactory;
import com.openmrs.pages.FindPatientPage;
import com.openmrs.pages.HomePage;
import com.openmrs.pages.LoginPage;
import com.openmrs.utils.ConfigReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class PatientSearchSteps {
    private WebDriver driver;
    private FindPatientPage find;

    @Given("I am logged in and on Find Patient page")
    public void i_am_logged_in_and_on_find_patient_page() {
        driver = DriverFactory.getDriver();
        LoginPage login = new LoginPage(driver);
        login.enterUsername(ConfigReader.get("username"));
        login.enterPassword(ConfigReader.get("password"));
        String loc = ConfigReader.get("location");
        if (loc != null && !loc.isBlank()) login.selectLocationByName(loc); else login.selectAnyLocation();
        login.clickLogin();
        HomePage home = new HomePage(driver);
        Assert.assertTrue(home.isAt(), "Not on home after login");
        home.clickFindPatientRecord();
        find = new FindPatientPage(driver);
    }

    @When("I search for existing patient {string}")
    public void i_search_for_existing_patient(String name) {
        find.search(name);
    }

    @Then("I should see patient records in results")
    public void i_should_see_patient_records_in_results() {
        Assert.assertTrue(find.hasResults(), "Expected search results to be present");
    }

    @When("I search for non-existent patient {string}")
    public void i_search_for_non_existent_patient(String name) {
        find.search(name);
    }

    @Then("I should see no results message")
    public void i_should_see_no_results_message() {
        Assert.assertTrue(find.isNoResultsShown(), "Expected 'no results' message");
    }
}

