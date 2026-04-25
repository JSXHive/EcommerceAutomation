package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.ConfigReader;
import com.ecommerce.utils.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {

    @FindBy(xpath = "//input[@data-qa='login-email']")
    private WebElement loginEmailInput;

    @FindBy(xpath = "//input[@data-qa='login-password']")
    private WebElement loginPasswordInput;

    @FindBy(xpath = "//button[@data-qa='login-button']")
    private WebElement loginButton;

    @FindBy(xpath = "//input[@data-qa='signup-name']")
    private WebElement signupNameInput;

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    private WebElement signupEmailInput;

    @FindBy(xpath = "//button[@data-qa='signup-button']")
    private WebElement signupButton;

    @FindBy(xpath = "//p[contains(@style, 'color: red')]")
    private WebElement errorMessage;

    @FindBy(xpath = "//div[@class='login-form']//p")
    private WebElement loginErrorMessage;

    @FindBy(xpath = "//a[contains(text(), 'Signup / Login')]")
    private WebElement signupLoginLink;

    private ConfigReader configReader;

    public LoginPage(WebDriver driver) {
        super(driver);
        this.configReader = new ConfigReader();

        // If not on login page, navigate to it
        if (!driver.getCurrentUrl().contains("/login")) {
            Log.info("Not on login page. Current URL: " + driver.getCurrentUrl());
            Log.info("Navigating to login page");
            driver.get(configReader.getProperty("app.url") + "/login");
            waitForPageLoad();
        }

        Log.info("LoginPage initialized. Current URL: " + driver.getCurrentUrl());
    }

    public HomePage login(String email, String password) {
        Log.info("Logging in with email: " + email);

        waitForElementVisible(loginEmailInput);
        waitForElementVisible(loginPasswordInput);
        waitForElementClickable(loginButton);

        loginEmailInput.clear();
        sendKeys(loginEmailInput, email);
        loginPasswordInput.clear();
        sendKeys(loginPasswordInput, password);

        click(loginButton);
        Log.info("Clicked login button");

        return new HomePage(driver);
    }

    public SignupPage navigateToSignup(String name, String email) {
        Log.info("Navigating to signup with name: " + name + ", email: " + email);

        // Wait for signup form elements
        waitForElementVisible(signupNameInput);
        waitForElementVisible(signupEmailInput);
        waitForElementClickable(signupButton);

        signupNameInput.clear();
        sendKeys(signupNameInput, name);
        signupEmailInput.clear();
        sendKeys(signupEmailInput, email);
        click(signupButton);

        return new SignupPage(driver);
    }

    // Helper method to click Signup/Login link from homepage
    public void clickSignupLoginLink() {
        Log.info("Clicking Signup/Login link");
        waitForElementClickable(signupLoginLink);
        click(signupLoginLink);
    }

    public String getErrorMessage() {
        if (isElementDisplayed(errorMessage)) {
            return getText(errorMessage);
        }
        if (isElementDisplayed(loginErrorMessage)) {
            return getText(loginErrorMessage);
        }
        return "";
    }

    public boolean isLoginButtonDisplayed() {
        return isElementDisplayed(loginButton);
    }

    public boolean isLoginErrorDisplayed() {
        return isElementDisplayed(errorMessage) || isElementDisplayed(loginErrorMessage);
    }

    public boolean isOnLoginPage() {
        return driver.getCurrentUrl().contains("/login");
    }
}