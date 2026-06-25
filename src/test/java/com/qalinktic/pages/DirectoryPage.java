package com.qalinktic.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.annotations.findby.FindBy;

import java.time.Duration;
import java.util.List;

public class DirectoryPage extends PageObject {

    @FindBy(xpath = "//span[text()='Directory']")
    private WebElementFacade directoryMenuLink;

    @FindBy(xpath = "//label[text()='Employee Name']/following::input[1]")
    private WebElementFacade employeeNameFilter;

    @FindBy(xpath = "//div[@role='listbox']//span")
    private List<WebElementFacade> autocompleteSuggestions;

    @FindBy(xpath = "//button[contains(.,'Search')]")
    private WebElementFacade searchButton;

    @FindBy(xpath = "//div[contains(@class,'orangehrm-directory-card')]")
    private List<WebElementFacade> resultCards;

    @FindBy(xpath = "//p[contains(@class,'orangehrm-directory-card-header')][2]")
    private WebElementFacade detailPanelEmployeeName;

    public void openDirectoryModule() {
        directoryMenuLink.withTimeoutOf(Duration.ofSeconds(20)).waitUntilClickable().click();
        waitSeconds(4);
    }

    public void searchByEmployeeFirstName(String firstName) {
        employeeNameFilter.withTimeoutOf(Duration.ofSeconds(20)).waitUntilVisible().type(firstName);
        waitSeconds(4);
        autocompleteSuggestions.get(0).withTimeoutOf(Duration.ofSeconds(10)).waitUntilVisible().click();
        waitSeconds(4);
        searchButton.click();
        waitSeconds(4);
    }

    public void openFirstResultDetail() {
        resultCards.get(0).withTimeoutOf(Duration.ofSeconds(15)).waitUntilVisible().click();
        waitSeconds(4);
    }

    public boolean detailMatchesEmployee(String firstName, String lastName) {
        boolean matches = false;
        try {
            detailPanelEmployeeName.withTimeoutOf(Duration.ofSeconds(15)).waitUntilVisible();
            String expected = (firstName + " " + lastName).trim().replaceAll("\\s+", " ");
            String actual = detailPanelEmployeeName.getText().trim().replaceAll("\\s+", " ");
            matches = actual.equalsIgnoreCase(expected);
        } catch (Exception e) {
            matches = false;
        }
        waitSeconds(4);
        return matches;
    }

    private void waitSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 1000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}