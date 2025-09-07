package com.openmrs.hooks;

import com.openmrs.driver.DriverFactory;
import com.openmrs.utils.ConfigReader;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Hooks {

    @Before
    public void setUp() {
        String browser = ConfigReader.get("browser");
        DriverFactory.initDriver(browser);
        WebDriver driver = DriverFactory.getDriver();
        driver.get(ConfigReader.get("baseUrl"));
    }

    @After
    public void tearDown(Scenario scenario) {
        try {
            WebDriver driver = DriverFactory.getDriver();
            if (driver != null) {
                byte[] screenshot = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
                scenario.attach(screenshot, "image/png", scenario.getName());

                // Also persist screenshot for Extent report view
                try {
                    String baseDir = System.getProperty("screenshot.dir", "target/extent-report/screenshots/");
                    String relBase = System.getProperty("screenshot.rel.path", "./screenshots/");
                    Files.createDirectories(Paths.get(baseDir));
                    String ts = DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss_SSS").format(LocalDateTime.now());
                    String safe = scenario.getName().replaceAll("[^a-zA-Z0-9_-]", "_");
                    String fileName = safe + "_" + ts + ".png";
                    Path out = Paths.get(baseDir, fileName);
                    Files.write(out, screenshot);
                    ExtentCucumberAdapter.addTestStepScreenCaptureFromPath(relBase + fileName);
                } catch (Exception ignored) { }
            }
        } catch (Exception ignored) { }
        finally {
            DriverFactory.quitDriver();
        }
    }
}