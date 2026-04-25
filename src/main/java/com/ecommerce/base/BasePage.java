package com.ecommerce.base;
import org.openqa.selenium.By;
import com.ecommerce.utils.Log;
import com.ecommerce.utils.ScreenshotUtil;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Set;

public class BasePage {

    protected WebDriver driver;
    protected WebDriverWait wait;
    protected Actions actions;
    protected JavascriptExecutor jsExecutor;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        this.actions = new Actions(driver);
        this.jsExecutor = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }

    // Wait Methods
    protected void waitForElementVisible(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    protected void waitForElementClickable(WebElement element) {
        wait.until(ExpectedConditions.elementToBeClickable(element));
    }

    protected void waitForElementPresent(By locator) {
        wait.until(ExpectedConditions.presenceOfElementLocated(locator));
    }

    // Click Methods
    protected void click(WebElement element) {
        try {
            waitForElementClickable(element);
            element.click();
            Log.info("Clicked on element: " + element);
        } catch (Exception e) {
            Log.warn("Normal click failed, trying JavaScript click: " + e.getMessage());
            clickWithJS(element);
        }
    }

    protected void clickWithJS(WebElement element) {
        jsExecutor.executeScript("arguments[0].click();", element);
        Log.info("Clicked with JavaScript on element");
    }

    // Send Keys Methods
    protected void sendKeys(WebElement element, String text) {
        try {
            waitForElementVisible(element);
            element.clear();
            element.sendKeys(text);
            Log.info("Entered text: " + text + " into element");
        } catch (Exception e) {
            Log.error("Failed to enter text: " + e.getMessage());
            throw e;
        }
    }

    // Get Text Methods
    protected String getText(WebElement element) {
        waitForElementVisible(element);
        return element.getText();
    }

    // Verification Methods
    protected boolean isElementDisplayed(WebElement element) {
        try {
            return element.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }

    protected boolean isElementEnabled(WebElement element) {
        return element.isEnabled();
    }

    // Dropdown Methods
    protected void selectByVisibleText(WebElement element, String text) {
        Select select = new Select(element);
        select.selectByVisibleText(text);
    }

    protected void selectByValue(WebElement element, String value) {
        Select select = new Select(element);
        select.selectByValue(value);
    }

    // Alert Methods
    protected void acceptAlert() {
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().accept();
    }

    protected void dismissAlert() {
        wait.until(ExpectedConditions.alertIsPresent());
        driver.switchTo().alert().dismiss();
    }

    protected String getAlertText() {
        wait.until(ExpectedConditions.alertIsPresent());
        return driver.switchTo().alert().getText();
    }

    // Window Handlers
    protected void switchToNewWindow() {
        String mainWindow = driver.getWindowHandle();
        Set<String> windows = driver.getWindowHandles();
        for (String window : windows) {
            if (!window.equals(mainWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
    }

    protected void switchToMainWindow() {
        driver.switchTo().defaultContent();
    }

    // Scroll Methods
    protected void scrollToElement(WebElement element) {
        jsExecutor.executeScript("arguments[0].scrollIntoView(true);", element);
    }

    protected void scrollBy(int x, int y) {
        jsExecutor.executeScript("window.scrollBy(" + x + "," + y + ");");
    }

    protected void scrollToTop() {
        jsExecutor.executeScript("window.scrollTo(0, 0);");
    }

    protected void scrollToBottom() {
        jsExecutor.executeScript("window.scrollTo(0, document.body.scrollHeight);");
    }

    // Frame Methods
    protected void switchToFrame(WebElement frameElement) {
        driver.switchTo().frame(frameElement);
    }

    protected void switchToFrame(int index) {
        driver.switchTo().frame(index);
    }

    protected void switchToFrame(String nameOrId) {
        driver.switchTo().frame(nameOrId);
    }

    protected void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }

    // Take Screenshot
    protected void takeScreenshot(String name) {
        ScreenshotUtil.takeScreenshot(driver, name);
    }

    // Navigation Methods
    protected void refreshPage() {
        driver.navigate().refresh();
        Log.info("Page refreshed");
    }

    protected void goBack() {
        driver.navigate().back();
        Log.info("Navigated back");
    }

    protected void goForward() {
        driver.navigate().forward();
        Log.info("Navigated forward");
    }

    // Get Current URL and Title
    protected String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    protected String getPageTitle() {
        return driver.getTitle();
    }

    // Custom Waits
    protected void waitForPageLoad() {
        wait.until(driver -> ((JavascriptExecutor) driver)
                .executeScript("return document.readyState").equals("complete"));
    }

    protected void waitForElementToDisappear(WebElement element) {
        wait.until(ExpectedConditions.invisibilityOf(element));
    }
}