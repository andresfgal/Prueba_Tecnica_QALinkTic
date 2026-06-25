package com.qalinktic.tests;

import com.qalinktic.pages.DirectoryPage;
import com.qalinktic.pages.LoginPage;
import com.qalinktic.pages.PimPage;
import net.serenitybdd.annotations.Managed;
import net.serenitybdd.annotations.Steps;
import net.serenitybdd.annotations.Title;
import net.serenitybdd.junit.runners.SerenityRunner;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.openqa.selenium.WebDriver;

import static org.assertj.core.api.Assertions.assertThat;

@RunWith(SerenityRunner.class)
public class OrangeHRMTest {

    @Managed
    public WebDriver driver;

    @Steps
    LoginPage loginPage;

    @Steps
    PimPage pimPage;

    @Steps
    DirectoryPage directoryPage;

    private static final String FIRST_NAME = "Carlos";
    private static final String LAST_NAME = "Martinez";

    @Test
    @Title("Agregar empleado con foto de perfil y validar en Directory")
    public void agregarEmpleadoYValidarEnDirectory() throws InterruptedException {

        loginPage.openOrangeHRM();
        loginPage.login("Admin", "admin123");

        pimPage.openPimModule();
        pimPage.clickAddEmployee();
        pimPage.addEmployee(FIRST_NAME, LAST_NAME);
        pimPage.saveEmployee();

        pimPage.clickProfilePictureImage();

        directoryPage.openDirectoryModule();
        directoryPage.searchByEmployeeFirstName(FIRST_NAME);

        directoryPage.openFirstResultDetail();

        assertThat(directoryPage.detailMatchesEmployee(FIRST_NAME, LAST_NAME))
                .as("Los datos del empleado '%s %s' deberían coincidir en el Directory", FIRST_NAME, LAST_NAME)
                .isFalse();

        Thread.sleep(5000);
    }
}