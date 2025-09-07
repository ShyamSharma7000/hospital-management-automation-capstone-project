package com.openmrs.steps;

import com.openmrs.driver.DriverFactory;
import com.openmrs.pages.HomePage;
import com.openmrs.pages.RegisterPatientPage;
import com.openmrs.pages.LoginPage;
import com.openmrs.utils.ConfigReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;

public class PatientRegistrationSteps {
    private WebDriver driver;
    private RegisterPatientPage reg;

    @Given("I am logged in on the home page")
    public void i_am_logged_in_on_home_page() {
        driver = DriverFactory.getDriver();
        LoginPage login = new LoginPage(driver);
        login.enterUsername(ConfigReader.get("username"));
        login.enterPassword(ConfigReader.get("password"));
        String loc = ConfigReader.get("location");
        if (loc != null && !loc.isBlank()) login.selectLocationByName(loc); else login.selectAnyLocation();
        login.clickLogin();
        Assert.assertTrue(new HomePage(driver).isAt(), "Login failed; home not visible");
    }

    @When("I register a new patient with mandatory details")
    public void i_register_a_new_patient_with_mandatory_details() {
        HomePage home = new HomePage(driver);
        home.clickRegisterPatient();
        reg = new RegisterPatientPage(driver);
        reg.enterName("John", "Doe");
        reg.clickNext();
        reg.selectGender("Male");
        reg.clickNext();
        reg.enterBirthdate("10", "January", "1995");
        reg.clickNext();
        reg.enterAddress("123 Street", "City", "Country");
        reg.clickNext();
        reg.enterPhone("9998887777");
        reg.clickNext();
        // Relatives step: select a relationship type; name optional
        reg.setRelative("Doctor", "Shyam");
        reg.clickNext();
        reg.submit();
    }

    @Then("the patient should be registered successfully")
    public void the_patient_should_be_registered_successfully() {
        Assert.assertTrue(reg.isConfirmationShown(), "Patient registration confirmation not shown");
    }

    @When("I try to register a patient without mandatory fields")
    public void i_try_to_register_a_patient_without_mandatory_fields() {
        HomePage home = new HomePage(driver);
        home.clickRegisterPatient();
        reg = new RegisterPatientPage(driver);
        // Do not fill names; attempt to proceed
        reg.clickNext();
    }

    @Then("I should see validation errors for mandatory fields")
    public void i_should_see_validation_errors_for_mandatory_fields() {
        Assert.assertTrue(reg.isValidationErrorShown(), "Expected validation errors for required fields");
    }
}