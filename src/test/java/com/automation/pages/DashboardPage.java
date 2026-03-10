package com.automation.pages;

import net.serenitybdd.core.pages.PageObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage extends PageObject {

    @FindBy(css = "a[href='/transactions']")
    private WebElement transactionsMenuLink;

    @FindBy(css = "a[href='/dashboard']")
    private WebElement reportsMenuLink;

    @FindBy(css = "button:has(svg.lucide-plus)")
    private WebElement newTransactionButton;

    @FindBy(name = "description")
    private WebElement descriptionInput;

    @FindBy(name = "amount")
    private WebElement amountInput;

    @FindBy(name = "date")
    private WebElement dateInput;

    @FindBy(css = "button[type='submit']")
    private WebElement saveTransactionButton;

    @FindBy(css = "span[data-slot='avatar-fallback']")
    private WebElement userAvatarButton;

    @FindBy(css = "div[role='menuitem']:has(svg.lucide-log-out)")
    private WebElement logoutMenuItem;

    public DashboardPage() {
        PageFactory.initElements(getDriver(), this);
    }

    public void navigateToTransactions() {
        transactionsMenuLink.click();
    }

    public void clickNewTransaction() {
        newTransactionButton.click();
    }

    public void fillDescription(String description) {
        descriptionInput.clear();
        descriptionInput.sendKeys(description);
    }

    public void fillAmount(String amount) {
        amountInput.clear();
        amountInput.sendKeys(amount);
    }

    public void saveTransaction() {
        saveTransactionButton.click();
    }

    public void navigateToReports() {
        reportsMenuLink.click();
    }

    public boolean isTransactionVisible(String description) {
        return getDriver().getPageSource().contains(description);
    }

    public void logout() {
        userAvatarButton.click();
        logoutMenuItem.click();
    }

    public boolean isOnLoginPage() {
        String currentUrl = getDriver().getCurrentUrl();
        return currentUrl.contains("/login") ||
               currentUrl.equals("http://localhost:3000/") ||
               currentUrl.equals("http://localhost:3000");
    }
}
