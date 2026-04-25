package com.ecommerce.utils;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;
import java.util.function.Function;

public class WaitUtils {

    private WebDriver driver;
    private WebDriverWait wait;
    private int explicitWaitTimeout;

    public WaitUtils(WebDriver driver) {
        this.driver = driver;
        ConfigReader config = new ConfigReader();
        this.explicitWaitTimeout = Integer.parseInt(config.getProperty("explicit.wait", "20"));
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWaitTimeout));
    }

    /**
     * Wait for element to be visible
     */
    public WebElement waitForVisibility(WebElement element) {
        return wait.until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Wait for element to be visible by locator
     */
    public WebElement waitForVisibility(By locator) {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
    }

    /**
     * Wait for element to be clickable
     */
    public WebElement waitForClickable(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Wait for element to be clickable by locator
     */
    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    /**
     * Wait for element to be present
     */
    public WebElement waitForPresence(By locator) {
        return wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    /**
     * Wait for element to be invisible
     */
    public boolean waitForInvisibility(WebElement element) {
        return wait.until(ExpectedConditions.invisibilityOf(element));
    }

    /**
     * Wait for element to be invisible by locator
     */
    public boolean waitForInvisibility(By locator) {
        return wait.until(ExpectedConditions.invisibilityOfElementLocated(locator));
    }

    /**
     * Wait for element to disappear (stale)
     */
    public boolean waitForStaleness(WebElement element) {
        return wait.until(ExpectedConditions.stalenessOf(element));
    }

    /**
     * Wait for text to be present in element
     */
    public boolean waitForTextToBePresent(WebElement element, String text) {
        return wait.until(ExpectedConditions.textToBePresentInElement(element, text));
    }

    /**
     * Wait for attribute value
     */
    public boolean waitForAttributeValue(WebElement element, String attribute, String value) {
        return wait.until(ExpectedConditions.attributeToBe(element, attribute, value));
    }

    /**
     * Wait for number of elements to be more than given count
     */
    public List<WebElement> waitForNumberOfElementsToBeMoreThan(By locator, int count) {
        return wait.until(ExpectedConditions.numberOfElementsToBeMoreThan(locator, count));
    }

    /**
     * Wait for alert to be present
     */
    public Alert waitForAlert() {
        return wait.until(ExpectedConditions.alertIsPresent());
    }

    /**
     * Wait for frame to be available
     */
    public WebDriver waitForFrame(By locator) {
        return wait.until(ExpectedConditions.frameToBeAvailableAndSwitchToIt(locator));
    }

    /**
     * Wait for page to load completely
     */
    public void waitForPageLoad() {
        wait.until(new ExpectedCondition<Boolean>() {
            public Boolean apply(WebDriver driver) {
                return ((JavascriptExecutor) driver).executeScript("return document.readyState").equals("complete");
            }
        });
    }

    /**
     * Wait for jQuery to finish (if jQuery is present)
     */
    public void waitForJQueryToLoad() {
        wait.until(new ExpectedCondition<Boolean>() {
            public Boolean apply(WebDriver driver) {
                try {
                    return (Boolean) ((JavascriptExecutor) driver)
                            .executeScript("return jQuery.active === 0");
                } catch (Exception e) {
                    return true;
                }
            }
        });
    }

    /**
     * Wait for angular to load (if AngularJS is present)
     */
    public void waitForAngularToLoad() {
        String angularCheck = "typeof angular !== 'undefined' && angular.element(document).injector()";
        wait.until(new ExpectedCondition<Boolean>() {
            public Boolean apply(WebDriver driver) {
                try {
                    return Boolean.valueOf(((JavascriptExecutor) driver)
                            .executeScript("return " + angularCheck).toString());
                } catch (Exception e) {
                    return true;
                }
            }
        });
    }

    /**
     * Custom wait with condition
     */
    public <V> V waitForCondition(Function<? super WebDriver, V> condition) {
        return wait.until(condition);
    }

    /**
     * Wait with custom timeout
     */
    public WebElement waitForVisibilityWithTimeout(WebElement element, int timeoutInSeconds) {
        WebDriverWait customWait = new WebDriverWait(driver, Duration.ofSeconds(timeoutInSeconds));
        return customWait.until(ExpectedConditions.visibilityOf(element));
    }

    /**
     * Thread sleep (use sparingly)
     */
    public void hardWait(long milliseconds) {
        try {
            Thread.sleep(milliseconds);
            Log.info("Hard wait for " + milliseconds + " ms");
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            Log.error("Hard wait interrupted: " + e.getMessage());
        }
    }

    /**
     * Wait for element to have specific CSS property value
     */
    public boolean waitForCssProperty(WebElement element, String property, String value) {
        return wait.until(driver -> {
            String actualValue = element.getCssValue(property);
            return actualValue.equals(value);
        });
    }

    /**
     * Wait for element to have specific class
     */
    public boolean waitForClass(WebElement element, String className) {
        return wait.until(driver -> {
            String classes = element.getAttribute("class");
            return classes != null && classes.contains(className);
        });
    }

    /**
     * Wait for element to be enabled
     */
    public WebElement waitForEnabled(WebElement element) {
        return wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    /**
     * Wait for element to be disabled
     */
    public boolean waitForDisabled(WebElement element) {
        return wait.until(driver -> !element.isEnabled());
    }

    /**
     * Wait for text to be present in element value attribute
     */
    public boolean waitForValueToBe(WebElement element, String value) {
        return wait.until(ExpectedConditions.textToBePresentInElementValue(element, value));
    }
}