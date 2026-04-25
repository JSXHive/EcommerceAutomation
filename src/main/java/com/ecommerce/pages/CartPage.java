package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class CartPage extends BasePage {

    @FindBy(xpath = "//table[@id='cart_info_table']/tbody/tr")
    private List<WebElement> cartItems;

    @FindBy(xpath = "//a[@class='btn btn-default check_out']")
    private WebElement checkoutButton;

    @FindBy(xpath = "//button[@class='btn btn-success']")
    private WebElement placeOrderButton;

    @FindBy(xpath = "//a[contains(@class, 'check_out')]")
    private WebElement proceedToCheckoutButton;

    // Also add this backup locator:
    @FindBy(xpath = "//a[text()='Proceed To Checkout']")
    private WebElement checkoutButtonText;

    @FindBy(xpath = "//u[text()='Register / Login']")
    private WebElement registerLoginLink;

    @FindBy(xpath = "//h2[contains(text(), 'Shopping Cart')]")
    private WebElement cartTitle;

    public CartPage(WebDriver driver) {
        super(driver);
        waitForPageLoad();
    }

    public boolean isCartPageDisplayed() {
        try {
            Thread.sleep(2000);

            // Check if we're on cart page URL
            if (driver.getCurrentUrl().contains("view_cart")) {
                Log.info("Cart page detected via URL");
                return true;
            }

            // Check for empty cart message
            WebElement emptyCartMsg = driver.findElement(By.xpath("//b[contains(text(), 'Empty Cart')]"));
            if (isElementDisplayed(emptyCartMsg)) {
                Log.info("Cart page detected (empty cart)");
                return true;
            }

            return false;
        } catch (Exception e) {
            return false;
        }
    }

    public int getCartItemCount() {
        return cartItems.size();
    }

    public CheckoutPage proceedToCheckout() {
        Log.info("Proceeding to checkout");
        try {
            waitForElementClickable(proceedToCheckoutButton);
            click(proceedToCheckoutButton);
        } catch (Exception e) {
            Log.warn("Primary checkout button not found, trying text locator");
            waitForElementClickable(checkoutButtonText);
            click(checkoutButtonText);
        }
        return new CheckoutPage(driver);
    }

    public LoginPage clickRegisterLoginLink() {
        Log.info("Clicking register/login link");
        waitForElementClickable(registerLoginLink);
        click(registerLoginLink);
        return new LoginPage(driver);
    }

    public void removeProductFromCart(int index) {
        WebElement removeButton = driver.findElement(By.xpath("//a[@class='cart_quantity_delete']"));
        click(removeButton);
        Log.info("Removed product from cart");
    }
}