package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.Log;
import org.openqa.selenium.WebDriver;

public class LogoutPage extends BasePage {

    public LogoutPage(WebDriver driver) {
        super(driver);
    }

    public LoginPage confirmLogout() {
        Log.info("Confirming logout");
        return new LoginPage(driver);
    }

    public boolean isLoggedOut() {
        return driver.getCurrentUrl().contains("login") ||
                driver.getCurrentUrl().contains("https://automationexercise.com/");
    }
}