package com.automation.stepdefinitions;

import com.automation.pages.RegisterPage;
import io.cucumber.java.Before;

public class Hooks {

    private static boolean userRegistered = false;

    private static final String TEST_EMAIL = System.getProperty("test.email", "");
    private static final String TEST_PASSWORD = System.getProperty("test.password", "");
    private static final String TEST_NAME = "Test User";

    @Before(order = 1)
    public void registerUserOnce() {
        if (userRegistered) {
            return;
        }
        try {
            RegisterPage registerPage = new RegisterPage();
            registerPage.navigateTo();
            registerPage.fillDisplayName(TEST_NAME);
            registerPage.fillEmail(TEST_EMAIL);
            registerPage.fillPassword(TEST_PASSWORD);
            registerPage.fillConfirmPassword(TEST_PASSWORD);
            registerPage.clickSubmit();
            userRegistered = true;
        } catch (Exception ignored) {
            userRegistered = true;
        }
    }
}
