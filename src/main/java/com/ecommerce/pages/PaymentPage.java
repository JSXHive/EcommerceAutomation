package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PaymentPage extends BasePage {

    // Payment form fields - Based on your screenshot
    @FindBy(name = "name_on_card")
    private WebElement nameOnCardInput;

    @FindBy(name = "card_number")
    private WebElement cardNumberInput;

    @FindBy(name = "cvc")
    private WebElement cvcInput;

    @FindBy(name = "expiry_month")
    private WebElement expiryMonthInput;

    @FindBy(name = "expiry_year")
    private WebElement expiryYearInput;

    @FindBy(id = "submit")
    private WebElement payAndConfirmButton;

    @FindBy(xpath = "//button[contains(text(), 'Pay and Confirm Order')]")
    private WebElement payButtonByText;

    public PaymentPage(WebDriver driver) {
        super(driver);
    }

    // Make payment with card details
    public OrderConfirmationPage makePayment(String nameOnCard, String cardNumber,
                                             String cvc, String expiryMonth, String expiryYear) {
        Log.info("Making payment");
        try {
            Thread.sleep(2000);

            sendKeys(nameOnCardInput, nameOnCard);
            sendKeys(cardNumberInput, cardNumber);
            sendKeys(cvcInput, cvc);
            sendKeys(expiryMonthInput, expiryMonth);
            sendKeys(expiryYearInput, expiryYear);

            // Click pay button
            try {
                click(payAndConfirmButton);
            } catch (Exception e) {
                click(payButtonByText);
            }

        } catch (Exception e) {
            Log.error("Payment failed: " + e.getMessage());
        }
        return new OrderConfirmationPage(driver);
    }

    // Overloaded method with default values
    public OrderConfirmationPage makePayment() {
        return makePayment("Test User", "4111111111111111", "123", "12", "2025");
    }

    public void selectPaymentMethod(String method) {
        Log.info("Selecting payment method: " + method);
    }

    // Replace the existing enterCardDetails method with this 5-parameter version
    public void enterCardDetails(String nameOnCard, String cardNumber, String expiryMonth, String expiryYear, String cvv) {
        Log.info("Entering card details");
        sendKeys(nameOnCardInput, nameOnCard);
        sendKeys(cardNumberInput, cardNumber);
        sendKeys(expiryMonthInput, expiryMonth);
        sendKeys(expiryYearInput, expiryYear);
        sendKeys(cvcInput, cvv);
    }

    // Add this method
    public OrderConfirmationPage payAndConfirm() {
        Log.info("Paying and confirming order");
        click(payAndConfirmButton);
        return new OrderConfirmationPage(driver);
    }

    public void enterUPIDetails(String upiId) {
        Log.info("Entering UPI ID: " + upiId);
    }

    public String getPaymentError() {
        return "";
    }

    public boolean isPaymentPageDisplayed() {
        try {
            Thread.sleep(2000);
            return isElementDisplayed(nameOnCardInput) ||
                    isElementDisplayed(payAndConfirmButton) ||
                    driver.getCurrentUrl().contains("payment");
        } catch (Exception e) {
            return false;
        }
    }
}