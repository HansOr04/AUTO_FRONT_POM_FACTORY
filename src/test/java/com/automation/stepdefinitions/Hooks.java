package com.automation.stepdefinitions;

import com.automation.pages.RegisterPage;
import io.cucumber.java.Before;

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
            Thread.sleep(1500);
        } catch (Exception ignored) {
        } finally {
            userRegistered = true;
        }
    }
}
