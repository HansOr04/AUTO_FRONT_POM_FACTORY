package com.automation.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DashboardPage extends PageObject {

    private static final String BASE_URL = PageConstants.BASE_URL;

    @FindBy(css = "a[href='/transactions']")
    private WebElement transactionsMenuLink;

    @FindBy(css = "a[href='/dashboard']")
    private WebElement reportsMenuLink;

    @FindBy(name = "description")
    private WebElement descriptionInput;

    @FindBy(name = "amount")
    private WebElement amountInput;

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
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(transactionsMenuLink)).click();
        wait.until(ExpectedConditions.urlContains("/transactions"));
    }

    public void clickNewTransaction() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(
            By.xpath("//button[.//*[contains(@class,'lucide-plus')] or .//*[name()='svg' and contains(@class,'lucide-plus')]]")
        ));
        btn.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("description")));
    }

    public void fillDescription(String description) {
        ReactInputHelper.fill(getDriver(), descriptionInput, description);
    }

    public void fillAmount(String amount) {
        ReactInputHelper.fill(getDriver(), amountInput, amount);
    }

    public void selectFirstCategory() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        java.util.List<WebElement> combos = wait.until(
            ExpectedConditions.numberOfElementsToBeMoreThan(
                By.cssSelector("button[role='combobox']"), 1
            )
        );
        WebElement categoryTrigger = combos.get(1);
        categoryTrigger.click();
        WebElement firstItem = wait.until(ExpectedConditions.elementToBeClickable(
            By.cssSelector("[data-slot='select-item']")
        ));
        firstItem.click();
    }

    public void saveTransaction() {
        saveTransactionButton.click();
        new WebDriverWait(getDriver(), Duration.ofSeconds(10))
            .until(ExpectedConditions.invisibilityOfElementLocated(
                By.cssSelector("[role='dialog']")));
    }

    public void navigateToReports() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(reportsMenuLink)).click();
        wait.until(ExpectedConditions.urlContains("/dashboard"));
    }

    public boolean isTransactionVisible(String description) {
        try {
            WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
            wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//*[contains(normalize-space(.), '" + description
                       + "') and not(self::html) and not(self::body)]")
            ));
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void logout() {
        WebDriverWait wait = new WebDriverWait(getDriver(), Duration.ofSeconds(10));
        wait.until(ExpectedConditions.elementToBeClickable(userAvatarButton)).click();
        wait.until(ExpectedConditions.elementToBeClickable(logoutMenuItem)).click();
    }

    public boolean isOnLoginPage() {
        String currentUrl = getDriver().getCurrentUrl();
        return currentUrl.contains("/login") ||
               currentUrl.equals(BASE_URL + "/") ||
               currentUrl.equals(BASE_URL);
    }
}
