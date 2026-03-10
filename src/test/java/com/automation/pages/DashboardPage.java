package com.automation.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class DashboardPage extends PageObject {

    @FindBy(css = "a[href='/transactions']")
    private WebElement transactionsMenuLink;

    @FindBy(css = "a[href='/dashboard']")
    private WebElement reportsMenuLink;

    @FindBy(xpath = "//button[.//*[contains(@class,'lucide-plus')] or .//*[name()='svg' and contains(@class,'lucide-plus')]]")
    private WebElement newTransactionButton;

    @FindBy(name = "description")
    private WebElement descriptionInput;

    @FindBy(name = "amount")
    private WebElement amountInput;

    @FindBy(name = "date")
    private WebElement dateInput;

    @FindBy(xpath = "//button[@role='combobox' and .//*[contains(text(),'categoría')] or @role='combobox']")
    private WebElement categoryDropdown;

    @FindBy(css = "button[type='submit']")
    private WebElement saveTransactionButton;

    @FindBy(xpath = "//button[.//*[@data-slot='avatar-fallback'] or @data-slot='avatar-fallback']")
    private WebElement userAvatarButton;

    @FindBy(xpath = "//*[@role='menuitem'][.//*[contains(@class,'lucide-log-out')]]")
    private WebElement logoutMenuItem;

    public DashboardPage() {
        PageFactory.initElements(getDriver(), this);
    }

    public void navigateToTransactions() {
        transactionsMenuLink.click();
        waitABit(1500);
    }

    public void clickNewTransaction() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[.//*[contains(@class,'lucide-plus')] or .//*[name()='svg' and contains(@class,'lucide-plus')]]")
        ));
        btn.click();
        waitABit(800);
    }

    public void fillDescription(String description) {
        fillReactInput(descriptionInput, description);
    }

    public void fillAmount(String amount) {
        fillReactInput(amountInput, amount);
    }

    public void selectFirstCategory() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        // El segundo button[role='combobox'] es el de Categoría (el primero es Tipo)
        java.util.List<WebElement> combos = wait.until(
            ExpectedConditions.numberOfElementsToBeMoreThan(
                By.cssSelector("button[role='combobox']"), 1
            )
        );
        WebElement categoryTrigger = combos.get(1);
        categoryTrigger.click();
        waitABit(600);
        // Radix UI renderiza las opciones en un portal al nivel del body
        WebElement firstItem = wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("[data-slot='select-item']")
        ));
        firstItem.click();
        waitABit(300);
    }

    public void saveTransaction() {
        saveTransactionButton.click();
        waitABit(1500);
    }

    public void navigateToReports() {
        reportsMenuLink.click();
        waitABit(1000);
    }

    public boolean isTransactionVisible(String description) {
        waitABit(1500);
        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[contains(@class,'transaction') or contains(@class,'listado') or contains(@class,'table') or contains(@class,'row') or contains(@class,'item')][contains(text(),'" + description + "')] | //td[contains(text(),'" + description + "')] | //li[contains(text(),'" + description + "')] | //span[contains(text(),'" + description + "')]")
            ));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void logout() {
        userAvatarButton.click();
        waitABit(1000);
        logoutMenuItem.click();
    }

    public boolean isOnLoginPage() {
        String currentUrl = getDriver().getCurrentUrl();
        return currentUrl.contains("/login") ||
               currentUrl.equals("http://localhost:3000/") ||
               currentUrl.equals("http://localhost:3000");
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
