package com.automation.pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class ReactInputHelper {

    private ReactInputHelper() {}

    public static void fill(WebDriver driver, WebElement element, String value) {
        element.click();
        element.sendKeys(Keys.chord(Keys.CONTROL, "a"));
        element.sendKeys(Keys.DELETE);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript(
            "var nativeInputValueSetter = Object.getOwnPropertyDescriptor("
          + "window.HTMLInputElement.prototype, 'value').set;"
          + "nativeInputValueSetter.call(arguments[0], arguments[1]);"
          + "arguments[0].dispatchEvent(new Event('input', { bubbles: true }));",
            element, value
        );
    }
}
