package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.utils.ExtentReportManager;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SanityTest extends BaseTest {

    @Test
    public void verifyPageTitle() {
        ExtentReportManager.createTest("Verify Page Title");

        String title = driver.getTitle();
        ExtentReportManager.getTest().log(Status.INFO, "Page Title: " + title);

        Assert.assertNotNull(title, "Page title should not be null");
        ExtentReportManager.getTest().log(Status.PASS, "Page title verified: " + title);
    }

    @Test
    public void verifyCurrentUrl() {
        ExtentReportManager.createTest("Verify Current URL");

        String currentUrl = driver.getCurrentUrl();
        ExtentReportManager.getTest().log(Status.INFO, "Current URL: " + currentUrl);

        Assert.assertTrue(currentUrl.contains("automationexercise"),
                "URL should contain automationexercise");
        ExtentReportManager.getTest().log(Status.PASS, "URL verified successfully");
    }

    @Test
    public void verifyNavigation() {
        ExtentReportManager.createTest("Verify Navigation");

        // Navigate to products page
        driver.get("https://www.demoblaze.com/products");
        String productsUrl = driver.getCurrentUrl();

        Assert.assertTrue(productsUrl.contains("products"),
                "Should be on products page");
        ExtentReportManager.getTest().log(Status.PASS, "Navigation to products page successful");

        // Navigate back
        driver.navigate().back();
        Assert.assertTrue(driver.getCurrentUrl().contains("automationexercise"),
                "Should be back on home page");
        ExtentReportManager.getTest().log(Status.PASS, "Navigation back successful");
    }
}