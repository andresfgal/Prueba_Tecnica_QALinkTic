package com.qalinktic.pages;

import net.serenitybdd.core.pages.PageObject;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.annotations.findby.FindBy;

import java.time.Duration;

public class LoginPage extends PageObject {

    @FindBy(name = "username")
    private WebElementFacade usernameField;

    @FindBy(name = "password")
    private WebElementFacade passwordField;

    @FindBy(xpath = "//button[@type='submit']")
    private WebElementFacade loginButton;

    @FindBy(xpath = "//h6[text()='Dashboard']")
    private WebElementFacade dashboardHeader;

    public void openOrangeHRM() {
        this.openUrl("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
    }

    public void login(String username, String password) {
        usernameField.withTimeoutOf(Duration.ofSeconds(20)).waitUntilVisible();
        typeSlowly(usernameField, username);

        typeSlowly(passwordField, password);

        loginButton.click();
        dashboardHeader.withTimeoutOf(Duration.ofSeconds(20)).waitUntilVisible();
    }

    private void typeSlowly(WebElementFacade field, String text) {
        field.click();
        for (char c : text.toCharArray()) {
            field.sendKeys(String.valueOf(c));
            try {
                Thread.sleep(150); 
                } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}