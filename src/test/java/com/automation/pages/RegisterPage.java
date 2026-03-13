package com.automation.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage extends PageObject {

    private static final String BASE_URL = PageConstants.BASE_URL;

    @FindBy(id = "displayName")
    private WebElement displayNameInput;

    @FindBy(id = "email")
    private WebElement emailInput;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "confirmPassword")
    private WebElement confirmPasswordInput;

    @FindBy(css = "button[type='submit']")
    private WebElement submitButton;

    public RegisterPage() {
        PageFactory.initElements(getDriver(), this);
    }

    public void navigateTo() {
        getDriver().get(BASE_URL + "/register");
    }

    public void fillDisplayName(String name) {
        ReactInputHelper.fill(getDriver(), displayNameInput, name);
    }

    public void fillEmail(String email) {
        ReactInputHelper.fill(getDriver(), emailInput, email);
    }

    public void fillPassword(String password) {
        ReactInputHelper.fill(getDriver(), passwordInput, password);
    }

    public void fillConfirmPassword(String password) {
        ReactInputHelper.fill(getDriver(), confirmPasswordInput, password);
    }

    public void clickSubmit() {
        submitButton.click();
    }

    public boolean isOnLoginPage() {
        String currentUrl = getDriver().getCurrentUrl();
        return currentUrl.contains("/login") ||
               currentUrl.equals(BASE_URL + "/") ||
               currentUrl.equals(BASE_URL);
    }
}
