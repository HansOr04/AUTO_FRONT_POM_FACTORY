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

    private static final String BASE_URL = PageConstants.BASE_URL;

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
        getDriver().get(BASE_URL);
        getDriver().manage().deleteAllCookies();
        ((JavascriptExecutor) getDriver()).executeScript(
            "window.localStorage.clear(); window.sessionStorage.clear();");
        getDriver().get(BASE_URL + "/login");
        new WebDriverWait(getDriver(), Duration.ofSeconds(10))
            .until(ExpectedConditions.presenceOfElementLocated(By.id("email")));
    }

    public void enterEmail(String email) {
        ReactInputHelper.fill(getDriver(), emailInput(), email);
    }

    public void enterPassword(String password) {
        ReactInputHelper.fill(getDriver(), passwordInput(), password);
    }

    public void clickLoginButton() {
        loginButton().click();
        new WebDriverWait(getDriver(), Duration.ofSeconds(10))
            .until(driver -> !driver.getCurrentUrl().contains("/login"));
    }
}
