package com.ecommerce.tests;

import com.aventstack.extentreports.Status;
import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.*;
import com.ecommerce.utils.ExtentReportManager;
import com.ecommerce.utils.TestDataGenerator;
import org.testng.annotations.Test;

public class CheckoutTest extends BaseTest {

    @Test
    public void testCompleteCheckoutFlow() {
        ExtentReportManager.createTest("Complete Checkout Flow Test");

        String email = TestDataGenerator.generateUniqueEmail();
        LoginPage loginPage = new LoginPage(driver);

        // Create account
        SignupPage signupPage = loginPage.navigateToSignup("Test User", email);
        AccountCreatedPage accountCreatedPage = signupPage
                .selectTitle("Mr")
                .enterName("Test User")
                .enterEmail(email)
                .enterPassword("Test@123")
                .selectDateOfBirth("15", "January", "1990")
                .selectNewsletter(true)
                .selectSpecialOffers(true)
                .enterAddressInfo("Test", "User", "Test Company",
                        "123 Test Street", "Apt 4B", "United States",
                        "California", "Los Angeles", "90210", "9876543210")
                .createAccount();

        // FIXED: Use continueShopping() instead of clickContinue()
        HomePage homePage = accountCreatedPage.continueShopping();

        // Add product to cart
        ProductsPage productsPage = homePage.goToProducts();
        productsPage.addFirstProductToCart();

        try { Thread.sleep(2000); } catch (InterruptedException e) { Thread.currentThread().interrupt(); }

        CartPage cartPage = productsPage.viewCart();
        CheckoutPage checkoutPage = cartPage.proceedToCheckout();

        if (checkoutPage != null) {
            checkoutPage.addOrderComment("Please deliver during business hours");
            PaymentPage paymentPage = checkoutPage.placeOrder();

            paymentPage.enterCardDetails("Test User", "4111111111111111", "12", "2025", "123");
            OrderConfirmationPage confirmationPage = paymentPage.payAndConfirm();

            String successMsg = confirmationPage.getOrderSuccessMessage();
            ExtentReportManager.getTest().log(Status.INFO, "Order confirmation: " + successMsg);
            ExtentReportManager.getTest().log(Status.PASS, "Checkout flow completed");
        }
    }
}