package com.automation.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage extends PageObject {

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
        getDriver().get("http://localhost:3000/register");
    }

    public void fillDisplayName(String name) {
        displayNameInput.clear();
        displayNameInput.sendKeys(name);
    }

    public void fillEmail(String email) {
        emailInput.clear();
        emailInput.sendKeys(email);
    }

    public void fillPassword(String password) {
        passwordInput.clear();
        passwordInput.sendKeys(password);
    }

    public void fillConfirmPassword(String password) {
        confirmPasswordInput.clear();
        confirmPasswordInput.sendKeys(password);
    }

    public void clickSubmit() {
        submitButton.click();
    }

    public boolean isOnLoginPage() {
        return getDriver().getCurrentUrl().contains("/login") ||
               getDriver().getCurrentUrl().equals("http://localhost:3000/") ||
               getDriver().getCurrentUrl().equals("http://localhost:3000");
    }
}
