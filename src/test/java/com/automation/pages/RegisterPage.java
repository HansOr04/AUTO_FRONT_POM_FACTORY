package com.automation.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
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
        fillReactInput(displayNameInput, name);
    }

    public void fillEmail(String email) {
        fillReactInput(emailInput, email);
    }

    public void fillPassword(String password) {
        fillReactInput(passwordInput, password);
    }

    public void fillConfirmPassword(String password) {
        fillReactInput(confirmPasswordInput, password);
    }

    public void clickSubmit() {
        submitButton.click();
    }

    public boolean isOnLoginPage() {
        return getDriver().getCurrentUrl().contains("/login") ||
               getDriver().getCurrentUrl().equals("http://localhost:3000/") ||
               getDriver().getCurrentUrl().equals("http://localhost:3000");
    }

    private void fillReactInput(WebElement element, String value) {
        element.click();
        element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        element.sendKeys(Keys.DELETE);
        JavascriptExecutor js = (JavascriptExecutor) getDriver();
        js.executeScript(
            "var nativeInputValueSetter = Object.getOwnPropertyDescriptor(window.HTMLInputElement.prototype, 'value').set;" +
            "nativeInputValueSetter.call(arguments[0], arguments[1]);" +
            "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));",
            element, value
        );
    }
}
