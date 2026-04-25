package com.ecommerce.listeners;

import com.ecommerce.base.BaseTest;
import com.ecommerce.utils.ExtentReportManager;
import com.ecommerce.utils.Log;
import com.ecommerce.utils.ScreenshotUtil;
import com.aventstack.extentreports.Status;
import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class TestListener implements ITestListener {

    @Override
    public void onTestStart(ITestResult result) {
        Log.info("Test Started: " + result.getName());
        ExtentReportManager.createTest(result.getName());
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        Log.info("Test Passed: " + result.getName());
        ExtentReportManager.getTest().log(Status.PASS, "Test Passed: " + result.getName());
    }

    @Override
    public void onTestFailure(ITestResult result) {
        Log.error("Test Failed: " + result.getName());
        Log.error("Failure Reason: " + result.getThrowable().getMessage());

        // FIXED: Get driver through the test instance
        Object testClass = result.getInstance();
        if (testClass instanceof BaseTest) {
            BaseTest baseTest = (BaseTest) testClass;
            // Use reflection to access protected field
            java.lang.reflect.Field driverField;
            try {
                driverField = BaseTest.class.getDeclaredField("driver");
                driverField.setAccessible(true);
                WebDriver driver = (WebDriver) driverField.get(baseTest);

                // Capture screenshot
                String screenshotPath = ScreenshotUtil.takeScreenshot(driver, result.getName());

                ExtentReportManager.getTest().log(Status.FAIL, "Test Failed: " + result.getName());
                ExtentReportManager.getTest().log(Status.FAIL, result.getThrowable());

                if (screenshotPath != null) {
                    ExtentReportManager.getTest().addScreenCaptureFromPath(screenshotPath);
                }
            } catch (Exception e) {
                Log.error("Failed to access driver for screenshot: " + e.getMessage());
                ExtentReportManager.getTest().log(Status.FAIL, "Test Failed: " + result.getName());
                ExtentReportManager.getTest().log(Status.FAIL, result.getThrowable());
            }
        } else {
            ExtentReportManager.getTest().log(Status.FAIL, "Test Failed: " + result.getName());
            ExtentReportManager.getTest().log(Status.FAIL, result.getThrowable());
        }
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        Log.warn("Test Skipped: " + result.getName());
        ExtentReportManager.getTest().log(Status.SKIP, "Test Skipped: " + result.getName());
    }

    @Override
    public void onStart(ITestContext context) {
        Log.info("Test Suite Started: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        Log.info("Test Suite Finished: " + context.getName());
    }
}