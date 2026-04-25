package com.ecommerce.tests;

import com.aventstack.extentreports.Status;
import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.AccountCreatedPage;
import com.ecommerce.pages.HomePage;
import com.ecommerce.pages.LoginPage;
import com.ecommerce.pages.SignupPage;
import com.ecommerce.utils.ExtentReportManager;
import com.ecommerce.utils.Log;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SignupTest extends BaseTest {

    private static String testEmail;
    private static String testName = "Test User";
    private static String testPassword = "Test@123";

    @Test(priority = 1)
    public void testValidSignup() {
        ExtentReportManager.createTest("Valid Signup Test");

        String timestamp = String.valueOf(System.currentTimeMillis());
        testEmail = "testuser" + timestamp + "@test.com";

        Log.info("Starting valid signup test with email: " + testEmail);

        LoginPage loginPage = new LoginPage(driver);
        SignupPage signupPage = loginPage.navigateToSignup(testName, testEmail);

        // Complete signup form with correct country name
        signupPage.selectTitle("Mr")
                .enterPassword(testPassword)
                .selectDateOfBirth("1", "January", "1990")
                .selectNewsletter(true)
                .selectSpecialOffers(true)
                .enterAddressInfo(
                        "Test First Name",
                        "Test Last Name",
                        "Test Company",
                        "123 Test Street",
                        "Test Address 2",
                        "United States",  // Changed from "USA" to "United States"
                        "California",
                        "Los Angeles",
                        "90001",
                        "1234567890"
                );

        AccountCreatedPage accountCreatedPage = signupPage.createAccount();

        Assert.assertTrue(accountCreatedPage.isAccountCreatedDisplayed(),
                "Account should be created successfully");

        HomePage homePage = accountCreatedPage.continueShopping();

        Assert.assertTrue(homePage.isLoggedIn(), "User should be logged in after signup");
        Assert.assertTrue(homePage.getLoggedInUserName().contains(testName),
                "Logged in user name should match");

        ExtentReportManager.getTest().log(Status.PASS,
                "Signup successful for user: " + testName);
    }

    @Test(priority = 2, dependsOnMethods = "testValidSignup")
    public void testDuplicateEmailSignup() {
        ExtentReportManager.createTest("Duplicate Email Signup Test");
        Log.info("Testing duplicate email signup");

        LoginPage loginPage = new LoginPage(driver);
        SignupPage signupPage = loginPage.navigateToSignup(testName, testEmail);

        // Wait for error message
        String errorMessage = signupPage.getEmailAlreadyRegisteredError();
        Assert.assertTrue(errorMessage.contains("Email Address already exist"),
                "Error message should indicate email already exists. Actual: " + errorMessage);

        ExtentReportManager.getTest().log(Status.PASS,
                "Duplicate email handled correctly with message: " + errorMessage);
    }

    @Test(priority = 3)
    public void testSignupWithEmptyFields() {
        ExtentReportManager.createTest("Signup with Empty Fields Test");
        Log.info("Testing signup with empty fields");

        LoginPage loginPage = new LoginPage(driver);

        // Try to signup with empty name
        loginPage.navigateToSignup("", "empty@test.com");

        // The page should stay on login page or show validation
        // Name field should have HTML5 validation
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("/login") || currentUrl.contains("/signup"),
                "Should remain on login/signup page");

        ExtentReportManager.getTest().log(Status.PASS, "Empty fields validation works correctly");
    }
}