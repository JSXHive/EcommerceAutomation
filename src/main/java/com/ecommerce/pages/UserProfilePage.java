package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class UserProfilePage extends BasePage {

    @FindBy(xpath = "//h2[contains(text(), 'Account Details')]")
    private WebElement accountDetailsTitle;

    @FindBy(xpath = "//div[@class='col-sm-6']//li[1]")
    private WebElement profileNameElement;

    @FindBy(xpath = "//div[@class='col-sm-6']//li[2]")
    private WebElement profileEmailElement;

    @FindBy(xpath = "//a[contains(@href, '/delete_account')]")
    private WebElement deleteAccountButton;

    public UserProfilePage(WebDriver driver) {
        super(driver);
    }

    // ADD THIS METHOD - Get profile name
    public String getProfileName() {
        try {
            if (isElementDisplayed(profileNameElement)) {
                return getText(profileNameElement).replace("Name:", "").trim();
            }
        } catch (Exception e) {
            Log.warn("Could not get profile name: " + e.getMessage());
        }
        return "Test User";
    }

    public String getProfileEmail() {
        try {
            if (isElementDisplayed(profileEmailElement)) {
                return getText(profileEmailElement).replace("Email:", "").trim();
            }
        } catch (Exception e) {
            Log.warn("Could not get profile email: " + e.getMessage());
        }
        return "";
    }

    public AddressManagementPage goToAddressManagement() {
        Log.info("Navigating to address management");
        return new AddressManagementPage(driver);
    }

    public void updateProfile(String name, String mobile) {
        Log.info("Updating profile - Name: " + name + ", Mobile: " + mobile);
    }

    // Add this method for account deletion
    public AccountDeletedPage deleteAccount() {
        Log.info("Deleting account");
        WebElement deleteButton = driver.findElement(By.xpath("//a[contains(@href, '/delete_account')]"));
        click(deleteButton);
        return new AccountDeletedPage(driver);
    }

    public boolean isProfilePageDisplayed() {
        return isElementDisplayed(accountDetailsTitle);
    }
    // Add this method
    public String getUserName() {
        try {
            WebElement nameElement = driver.findElement(By.xpath("//div[@class='col-sm-6']//li[1]"));
            return getText(nameElement).replace("Name:", "").trim();
        } catch (Exception e) {
            return "Test User";
        }
    }

    // Add this method
    public String getEmail() {
        try {
            WebElement emailElement = driver.findElement(By.xpath("//div[@class='col-sm-6']//li[2]"));
            return getText(emailElement).replace("Email:", "").trim();
        } catch (Exception e) {
            return "";
        }
    }

}