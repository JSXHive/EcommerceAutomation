package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class CheckoutPage extends BasePage {

    @FindBy(xpath = "//a[@href='/payment']")
    private WebElement placeOrderButton;

    @FindBy(name = "message")
    private WebElement commentTextarea;

    @FindBy(xpath = "//h2[contains(text(), 'Checkout')]")
    private WebElement checkoutTitle;

    public CheckoutPage(WebDriver driver) {
        super(driver);
    }

    // ADD THIS METHOD - Proceed to payment
    public PaymentPage proceedToPayment() {
        Log.info("Proceeding to payment");
        scrollToElement(placeOrderButton);
        click(placeOrderButton);
        return new PaymentPage(driver);
    }

    // ADD THIS METHOD - Add comment to order
    public void addComment(String comment) {
        Log.info("Adding comment: " + comment);
        if (isElementDisplayed(commentTextarea)) {
            sendKeys(commentTextarea, comment);
        }
    }

    public boolean isCheckoutPageDisplayed() {
        return isElementDisplayed(checkoutTitle);
    }
    // Add this method
    public CheckoutPage addOrderComment(String comment) {
        Log.info("Adding order comment: " + comment);
        if (isElementDisplayed(commentTextarea)) {
            sendKeys(commentTextarea, comment);
        }
        return this;
    }

    // Add this method
    public PaymentPage placeOrder() {
        Log.info("Placing order");
        scrollToElement(placeOrderButton);
        click(placeOrderButton);
        return new PaymentPage(driver);
    }
}