package com.ecommerce.base;

import com.ecommerce.utils.ConfigReader;
import com.ecommerce.utils.Log;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

public class DriverFactory {

    private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
    private static ConfigReader configReader = new ConfigReader();

    /**
     * Initialize WebDriver (Main method called by BaseTest)
     */
    public static WebDriver initDriver(String browser) {
        boolean headless = Boolean.parseBoolean(configReader.getProperty("headless", "false"));
        WebDriver webDriver = createDriver(browser, headless);

        // Set timeouts
        int implicitWait = configReader.getIntProperty("implicit.wait", 10);
        webDriver.manage().timeouts().implicitlyWait(Duration.ofSeconds(implicitWait));

        int pageLoadTimeout = configReader.getIntProperty("page.load.timeout", 30);
        webDriver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(pageLoadTimeout));

        driver.set(webDriver);
        Log.info("WebDriver initialized for browser: " + browser);
        return webDriver;
    }

    /**
     * Create WebDriver instance
     */
    public static WebDriver createDriver(String browser, boolean headless) {
        Log.info("Creating driver for browser: " + browser + ", headless: " + headless);

        switch (browser.toLowerCase()) {
            case "edge":
                return createEdgeDriver(headless);
            case "firefox":
                return createFirefoxDriver(headless);
            case "chrome":
            default:
                return createChromeDriver(headless);
        }
    }

    /**
     * Get current driver instance
     */
    public static WebDriver getDriver() {
        return driver.get();
    }

    /**
     * Quit driver and remove from ThreadLocal
     */
    public static void quitDriver() {
        if (driver.get() != null) {
            Log.info("Quitting WebDriver");
            driver.get().quit();
            driver.remove();
        }
    }

    /**
     * Maximize window
     */
    public static void maximizeWindow() {
        if (driver.get() != null) {
            driver.get().manage().window().maximize();
            Log.info("Window maximized");
        }
    }

    /**
     * Delete all cookies
     */
    public static void deleteAllCookies() {
        if (driver.get() != null) {
            driver.get().manage().deleteAllCookies();
            Log.info("All cookies deleted");
        }
    }

    /**
     * Navigate to URL
     */
    public static void navigateTo(String url) {
        if (driver.get() != null) {
            driver.get().get(url);
            Log.info("Navigated to: " + url);
        }
    }

    /**
     * Get current URL
     */
    public static String getCurrentUrl() {
        return driver.get() != null ? driver.get().getCurrentUrl() : "";
    }

    /**
     * Get page title
     */
    public static String getPageTitle() {
        return driver.get() != null ? driver.get().getTitle() : "";
    }

    /**
     * Refresh page
     */
    public static void refreshPage() {
        if (driver.get() != null) {
            driver.get().navigate().refresh();
            Log.info("Page refreshed");
        }
    }

    /**
     * Navigate back
     */
    public static void navigateBack() {
        if (driver.get() != null) {
            driver.get().navigate().back();
            Log.info("Navigated back");
        }
    }

    /**
     * Navigate forward
     */
    public static void navigateForward() {
        if (driver.get() != null) {
            driver.get().navigate().forward();
            Log.info("Navigated forward");
        }
    }

    // ========== Chrome Driver ==========
    private static WebDriver createChromeDriver(boolean headless) {
        try {
            WebDriverManager.chromedriver().setup();
            ChromeOptions options = new ChromeOptions();

            // Common options
            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--disable-extensions");
            options.addArguments("--disable-infobars");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");
            options.addArguments("--disable-dev-shm-usage");
            options.addArguments("--remote-allow-origins=*");

            // Performance options
            options.addArguments("--disable-features=VizDisplayCompositor");
            options.addArguments("--disable-logging");
            options.addArguments("--log-level=3");

            // Headless mode
            if (headless) {
                options.addArguments("--headless=new");
                options.addArguments("--window-size=1920,1080");
            } else {
                options.addArguments("--start-maximized");
            }

            // Disable automation flags
            options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
            options.setExperimentalOption("useAutomationExtension", false);

            // Disable password manager
            Map<String, Object> prefs = new HashMap<>();
            prefs.put("credentials_enable_service", false);
            prefs.put("profile.password_manager_enabled", false);
            options.setExperimentalOption("prefs", prefs);

            return new ChromeDriver(options);

        } catch (Exception e) {
            Log.error("Failed to create Chrome driver: " + e.getMessage());
            throw new RuntimeException("Chrome driver initialization failed", e);
        }
    }

    // ========== Edge Driver ==========
    private static WebDriver createEdgeDriver(boolean headless) {
        try {
            WebDriverManager.edgedriver().setup();
            EdgeOptions options = new EdgeOptions();

            options.addArguments("--disable-notifications");
            options.addArguments("--disable-popup-blocking");
            options.addArguments("--disable-extensions");
            options.addArguments("--disable-infobars");
            options.addArguments("--disable-features=msEdgeShowWhatsNew");
            options.addArguments("--disable-gpu");
            options.addArguments("--no-sandbox");

            if (headless) {
                options.addArguments("--headless=new");
                options.addArguments("--window-size=1920,1080");
            }

            Map<String, Object> prefs = new HashMap<>();
            prefs.put("credentials_enable_service", false);
            prefs.put("profile.password_manager_enabled", false);
            options.setExperimentalOption("prefs", prefs);

            return new EdgeDriver(options);

        } catch (Exception e) {
            Log.error("Failed to create Edge driver: " + e.getMessage());
            Log.info("Falling back to Chrome driver");
            return createChromeDriver(headless);
        }
    }

    // ========== Firefox Driver ==========
    private static WebDriver createFirefoxDriver(boolean headless) {
        try {
            WebDriverManager.firefoxdriver().setup();
            FirefoxOptions options = new FirefoxOptions();

            options.addPreference("dom.webnotifications.enabled", false);
            options.addPreference("dom.push.enabled", false);
            options.addPreference("signon.rememberSignons", false);
            options.addPreference("browser.privatebrowsing.autostart", true);

            if (headless) {
                options.addArguments("--headless");
                options.addArguments("--width=1920");
                options.addArguments("--height=1080");
            }

            return new FirefoxDriver(options);

        } catch (Exception e) {
            Log.error("Failed to create Firefox driver: " + e.getMessage());
            Log.info("Falling back to Chrome driver");
            return createChromeDriver(headless);
        }
    }
}