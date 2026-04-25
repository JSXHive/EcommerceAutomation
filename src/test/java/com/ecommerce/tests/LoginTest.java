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

public class LoginTest extends BaseTest {

    @Test(priority = 1)
    public void testValidLogin() {
        ExtentReportManager.createTest("Valid Login Test");
        Log.info("Starting valid login test");

        String timestamp = String.valueOf(System.currentTimeMillis());
        String email = "testuser" + timestamp + "@test.com";
        String password = "Test@123";
        String name = "Test User";

        // First create a new account
        LoginPage loginPage = new LoginPage(driver);
        SignupPage signupPage = loginPage.navigateToSignup(name, email);

        // Complete signup form
        signupPage.selectTitle("Mr")
                .enterPassword(password)
                .selectDateOfBirth("1", "January", "1990")
                .selectNewsletter(true)
                .selectSpecialOffers(true)
                .enterAddressInfo(
                        "Test", "User", "Test Co",
                        "123 Test St", "Apt 4", "United States",
                        "California", "Los Angeles", "90001", "1234567890"
                );

        // Create account
        AccountCreatedPage accountCreatedPage = signupPage.createAccount();
        Assert.assertTrue(accountCreatedPage.isAccountCreatedDisplayed(),
                "Account should be created successfully");

        // Continue to homepage (already logged in)
        HomePage homePage = accountCreatedPage.continueShopping();

        // Verify user is already logged in after signup
        Assert.assertTrue(homePage.isLoggedIn(), "User should be logged in after signup");
        Assert.assertTrue(homePage.getLoggedInUserName().contains(name),
                "Logged in user name should match");

        ExtentReportManager.getTest().log(Status.PASS,
                "Login/Signup successful with user: " + email);

        // Logout
        homePage.clickLogout();
    }

    @Test(priority = 2)
    public void testInvalidLogin() {
        ExtentReportManager.createTest("Invalid Login Test");
        Log.info("Starting invalid login test");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("wrong@email.com", "wrongpassword");

        String errorMsg = loginPage.getErrorMessage();
        Assert.assertTrue(errorMsg.contains("incorrect") || errorMsg.contains("invalid") || errorMsg.contains("Please enter"),
                "Error message should indicate invalid credentials");

        ExtentReportManager.getTest().log(Status.PASS, "Invalid login handled correctly");
    }

    @Test(priority = 3)
    public void testEmptyLoginCredentials() {
        ExtentReportManager.createTest("Empty Login Credentials Test");
        Log.info("Testing empty login credentials");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("", "");

        Assert.assertTrue(loginPage.isLoginButtonDisplayed(),
                "Login button should still be displayed for empty credentials");
        ExtentReportManager.getTest().log(Status.PASS, "Empty credentials handled correctly");
    }
}