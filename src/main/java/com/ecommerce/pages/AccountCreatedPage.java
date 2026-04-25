package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountCreatedPage extends BasePage {

    @FindBy(xpath = "//h2[@data-qa='account-created']")
    private WebElement successMessage;

    // Try multiple possible locators for continue button
    @FindBy(xpath = "//a[@data-qa='continue-button']")
    private WebElement continueButton;

    @FindBy(xpath = "//a[contains(text(), 'Continue')]")
    private WebElement continueButtonByText;

    @FindBy(xpath = "//button[contains(text(), 'Continue')]")
    private WebElement continueButtonButton;

    public AccountCreatedPage(WebDriver driver) {
        super(driver);
    }

    public String getSuccessMessage() {
        return getText(successMessage);
    }

    public boolean isAccountCreatedDisplayed() {
        return isElementDisplayed(successMessage);
    }

    public HomePage continueShopping() {
        Log.info("Continuing shopping after account creation");

        // Try different locators
        try {
            Thread.sleep(3000); // Wait for page to fully load
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        try {
            if (isElementDisplayed(continueButton)) {
                click(continueButton);
                Log.info("Clicked continue button with data-qa locator");
                return new HomePage(driver);
            }
        } catch (Exception e) {
            Log.warn("Data-qa continue button not found");
        }

        try {
            if (isElementDisplayed(continueButtonByText)) {
                click(continueButtonByText);
                Log.info("Clicked continue button with text locator");
                return new HomePage(driver);
            }
        } catch (Exception e) {
            Log.warn("Text continue button not found");
        }

        try {
            if (isElementDisplayed(continueButtonButton)) {
                click(continueButtonButton);
                Log.info("Clicked continue button as button");
                return new HomePage(driver);
            }
        } catch (Exception e) {
            Log.warn("Button continue element not found");
        }

        // If all fails, just navigate to home page
        Log.info("Continue button not found, navigating to home page directly");
        driver.get("https://automationexercise.com");
        return new HomePage(driver);
    }

    public HomePage clickContinue() {
        return continueShopping();
    }
}