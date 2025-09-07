package com.openmrs.pages;

import com.openmrs.utils.ElementUtil;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class FindPatientPage {
    private final ElementUtil el;

    private final By searchInput = By.id("patient-search");
    private final By resultRow = By.cssSelector("#patient-search-results-table tbody tr");
    private final By noResults = By.xpath("//*[contains(text(),'No matching records found') or contains(text(),'No results')] ");

    public FindPatientPage(WebDriver driver) {
        this.el = new ElementUtil(driver);
    }

    public void search(String query) {
        el.type(searchInput, query);
    }

    public boolean hasResults() {
        return el.isPresent(resultRow);
    }

    public boolean isNoResultsShown() {
        return el.isPresent(noResults);
    }
}

