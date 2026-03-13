package com.automation.stepdefinitions;

import com.automation.pages.RegisterPage;
import io.cucumber.java.Before;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class Hooks {

    private static boolean userRegistered = false;

    @Before(order = 1)
    public void registerUserOnce() {
        if (userRegistered) {
            return;
        }
        try {
            RegisterPage registerPage = new RegisterPage();
            registerPage.navigateTo();
            registerPage.fillDisplayName(TestCredentials.NAME);
            registerPage.fillEmail(TestCredentials.EMAIL);
            registerPage.fillPassword(TestCredentials.PASSWORD);
            registerPage.fillConfirmPassword(TestCredentials.PASSWORD);
            registerPage.clickSubmit();
            new WebDriverWait(registerPage.getDriver(), Duration.ofSeconds(10))
                .until(ExpectedConditions.not(
                    ExpectedConditions.urlContains("/register")));
        } catch (Exception ignored) {
        } finally {
            userRegistered = true;
        }
    }
}
