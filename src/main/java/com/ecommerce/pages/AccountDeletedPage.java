package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountDeletedPage extends BasePage {

    @FindBy(xpath = "//h2[@data-qa='account-deleted']")
    private WebElement deletedMessage;

    @FindBy(xpath = "//a[@data-qa='continue-button']")
    private WebElement continueButton;

    public AccountDeletedPage(WebDriver driver) {
        super(driver);
    }

    public String getDeletedMessage() {
        return getText(deletedMessage);
    }

    public HomePage clickContinue() {
        Log.info("Clicking continue button after account deletion");
        click(continueButton);
        return new HomePage(driver);
    }
    // ADD THIS METHOD - Check if account deleted page is displayed
    public boolean isAccountDeleted() {
        return isElementDisplayed(deletedMessage);
    }

    // ADD THIS METHOD - Continue after deletion
    public HomePage continueShopping() {
        Log.info("Continuing after account deletion");
        click(continueButton);
        return new HomePage(driver);
    }
}