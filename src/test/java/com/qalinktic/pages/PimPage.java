package com.qalinktic.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.annotations.findby.FindBy;

import java.time.Duration;
import java.util.Random;

public class PimPage extends PageObject {

    @FindBy(xpath = "//span[text()='PIM']")
    private WebElementFacade pimMenuLink;

    @FindBy(xpath = "//button[contains(.,'Add')]")
    private WebElementFacade addButton;

    @FindBy(name = "firstName")
    private WebElementFacade firstNameField;

    @FindBy(name = "lastName")
    private WebElementFacade lastNameField;

    @FindBy(xpath = "//label[text()='Employee Id']/following::input[1]")
    private WebElementFacade employeeIdField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElementFacade saveButton;

    @FindBy(xpath = "//h6[text()='Personal Details']")
    private WebElementFacade personalDetailsHeader;

    @FindBy(xpath = "//div[contains(@class,'orangehrm-edit-employee-image') and not(contains(@class,'wrapper'))]")
    private WebElementFacade profilePictureImage;

    public void openPimModule() {
        pimMenuLink.withTimeoutOf(Duration.ofSeconds(20)).waitUntilClickable().click();
        waitSeconds(3);
    }

    public void clickAddEmployee() {
        addButton.withTimeoutOf(Duration.ofSeconds(20)).waitUntilClickable().click();
        waitSeconds(3);
    }

    public void addEmployee(String firstName, String lastName) {
        firstNameField.withTimeoutOf(Duration.ofSeconds(20)).waitUntilVisible().type(firstName);
        lastNameField.type(lastName);

        String randomEmployeeId = generateRandomEmployeeId();
        employeeIdField.withTimeoutOf(Duration.ofSeconds(10)).waitUntilVisible();
        employeeIdField.clear();
        employeeIdField.type(randomEmployeeId);

        waitSeconds(3);
    }

    public void saveEmployee() {
        saveButton.click();
        waitSeconds(3);
        personalDetailsHeader.withTimeoutOf(Duration.ofSeconds(20)).waitUntilVisible();
    }

    public void clickProfilePictureImage() {
        profilePictureImage.withTimeoutOf(Duration.ofSeconds(15)).waitUntilVisible().click();
        waitSeconds(3);
    }

    private String generateRandomEmployeeId() {
        Random random = new Random();
        int number = 100000 + random.nextInt(900000);
        return String.valueOf(number);
    }

    private void waitSeconds(int seconds) {
        try {
            Thread.sleep(seconds * 3000L);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}