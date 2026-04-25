package com.ecommerce.base;

import com.ecommerce.utils.ConfigReader;
import com.ecommerce.utils.ExtentReportManager;
import com.ecommerce.utils.Log;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.*;

public class BaseTest {

    protected WebDriver driver;
    protected ConfigReader configReader;

    @BeforeSuite
    public void beforeSuite() {
        Log.info("========== Test Suite Started ==========");
        ExtentReportManager.initReports();
        configReader = new ConfigReader();
    }

    @BeforeMethod
    @Parameters("browser")
    public void setUp(@Optional("chrome") String browser) {
        if (configReader == null) {
            configReader = new ConfigReader();
        }

        String browserName = browser != null ? browser : configReader.getProperty("browser", "chrome");
        Log.info("Initializing WebDriver for browser: " + browserName);

        driver = DriverFactory.initDriver(browserName);
        DriverFactory.maximizeWindow();
        DriverFactory.deleteAllCookies();

        // IMPORTANT FIX: Navigate to LOGIN page, not homepage
        String baseUrl = configReader.getProperty("app.url");
        DriverFactory.navigateTo(baseUrl + "/login");
        Log.info("Application launched: " + baseUrl + "/login");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            Log.info("Closing WebDriver");
            DriverFactory.quitDriver();
        }
    }

    @AfterSuite
    public void afterSuite() {
        Log.info("========== Test Suite Completed ==========");
        ExtentReportManager.flushReports();
    }

    public WebDriver getDriver() {
        return driver;
    }
}