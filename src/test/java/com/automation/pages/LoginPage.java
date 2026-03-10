package com.automation.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage extends PageObject {

    private WebElement emailInput() {
        return waitFor(By.id("email"));
    }

    private WebElement passwordInput() {
        return waitFor(By.id("password"));
    }

    private WebElement loginButton() {
        return waitFor(By.cssSelector("button[type='submit']"));
    }

    private WebElement waitFor(By locator) {
        return new WebDriverWait(getDriver(), Duration.ofSeconds(10))
            .until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void navigateTo() {
        getDriver().get("http://localhost:3000");
        // Limpiar sesión activa para forzar pantalla de login
        getDriver().manage().deleteAllCookies();
        ((JavascriptExecutor) getDriver()).executeScript("window.localStorage.clear(); window.sessionStorage.clear();");
        getDriver().get("http://localhost:3000/login");
        new WebDriverWait(getDriver(), Duration.ofSeconds(10))
            .until(ExpectedConditions.presenceOfElementLocated(By.id("email")));
    }

    public void enterEmail(String email) {
        fillReactInput(emailInput(), email);
    }

    public void enterPassword(String password) {
        fillReactInput(passwordInput(), password);
    }

    public void clickLoginButton() {
        loginButton().click();
        new WebDriverWait(getDriver(), Duration.ofSeconds(10))
            .until(driver -> !driver.getCurrentUrl().contains("/login"));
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
