package com.ecommerce.tests;

import com.aventstack.extentreports.Status;
import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.*;
import com.ecommerce.utils.ExtentReportManager;
import com.ecommerce.utils.Log;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class UserProfileTest extends BaseTest {

    private HomePage homePage;
    private LoginPage loginPage;
    private static String testEmail;
    private static String testPassword = "Test@123";

    @BeforeMethod
    public void setup() {
        homePage = new HomePage(driver);
        loginPage = new LoginPage(driver);

        if (testEmail == null) {
            testEmail = "testuser" + System.currentTimeMillis() + "@test.com";
            SignupPage signupPage = loginPage.navigateToSignup("Test User", testEmail);
            signupPage.selectTitle("Mr")
                    .enterPassword(testPassword)
                    .selectDateOfBirth("1", "January", "1990")
                    .selectNewsletter(true)
                    .selectSpecialOffers(true)
                    .enterAddressInfo("Test", "User", "Test Co", "123 Test St", "Apt 4",
                            "United States", "California", "Los Angeles", "90001", "1234567890");
            AccountCreatedPage accountPage = signupPage.createAccount();
            homePage = accountPage.continueShopping();
        }
    }

    @Test(priority = 1)
    public void testViewUserProfile() {
        ExtentReportManager.createTest("View User Profile Test");
        Log.info("Testing user profile viewing");

        // Ensure logged in
        HomePage loggedInHome = loginPage.login(testEmail, testPassword);

        UserProfilePage profilePage = loggedInHome.goToUserProfile();

        Assert.assertTrue(profilePage.isProfilePageDisplayed(), "Profile page should be displayed");
        Assert.assertTrue(profilePage.getUserName().contains("Test User"), "User name should match");

        ExtentReportManager.getTest().log(Status.PASS, "User profile loaded successfully");
        System.out.println("User Name: " + profilePage.getUserName());
        System.out.println("User Email: " + profilePage.getEmail());
    }

    @Test(priority = 2)
    public void testDeleteAccount() {
        ExtentReportManager.createTest("Delete Account Test");
        Log.info("Testing account deletion");

        // Ensure logged in
        HomePage loggedInHome = loginPage.login(testEmail, testPassword);

        UserProfilePage profilePage = loggedInHome.goToUserProfile();
        AccountDeletedPage deletedPage = profilePage.deleteAccount();

        Assert.assertTrue(deletedPage.isAccountDeleted(), "Account should be deleted successfully");

        deletedPage.continueShopping();

        ExtentReportManager.getTest().log(Status.PASS, "Account deleted successfully");
    }
}