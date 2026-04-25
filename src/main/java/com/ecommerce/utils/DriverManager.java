package com.ecommerce.utils;

import com.ecommerce.base.DriverFactory;
import org.openqa.selenium.WebDriver;

/**
 * DriverManager - Wrapper for DriverFactory (for backward compatibility)
 */
public class DriverManager {

    /**
     * Get WebDriver instance (with browser parameter)
     */
    public static WebDriver getDriver(String browserName) {
        return DriverFactory.initDriver(browserName);
    }

    /**
     * Get current WebDriver instance (without parameter)
     */
    public static WebDriver getDriver() {
        return DriverFactory.getDriver();
    }

    /**
     * Quit WebDriver
     */
    public static void quitDriver() {
        DriverFactory.quitDriver();
    }

    /**
     * Maximize window
     */
    public static void maximizeWindow() {
        DriverFactory.maximizeWindow();
    }

    /**
     * Delete all cookies
     */
    public static void deleteAllCookies() {
        DriverFactory.deleteAllCookies();
    }

    /**
     * Navigate to URL
     */
    public static void navigateTo(String url) {
        DriverFactory.navigateTo(url);
    }
}