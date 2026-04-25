package com.ecommerce.tests;

import com.aventstack.extentreports.Status;
import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.*;
import com.ecommerce.utils.ExtentReportManager;
import com.ecommerce.utils.Log;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

    private HomePage homePage;
    private ProductsPage productPage;
    private LoginPage loginPage;
    private static String testEmail;
    private static String testPassword = "Test@123";

    @BeforeMethod
    public void setup() {
        homePage = new HomePage(driver);
        productPage = new ProductsPage(driver);
        loginPage = new LoginPage(driver);

        // Create a test account if needed
        if (testEmail == null) {
            testEmail = "testuser" + System.currentTimeMillis() + "@test.com";
            SignupPage signupPage = loginPage.navigateToSignup("Test User", testEmail);
            signupPage.selectTitle("Mr")
                    .enterPassword(testPassword)
                    .selectDateOfBirth("1", "January", "1990")
                    .selectNewsletter(true)
                    .selectSpecialOffers(true)
                    .enterAddressInfo("Test", "User", "Test Co", "123 Test St", "Apt 4",
                            "United States", "California", "Los Angeles", "90001", "1234567890");
            AccountCreatedPage accountPage = signupPage.createAccount();
            homePage = accountPage.continueShopping();
        }
    }

    @Test(priority = 1)
    public void testProductListing() {
        ExtentReportManager.createTest("Product Listing Test");
        Log.info("Testing product listing page");

        ProductsPage productsPage = homePage.goToProducts();

        Assert.assertTrue(productsPage.isProductsPageDisplayed(), "Products page should be displayed");
        Assert.assertTrue(productsPage.getProductsCount() > 0, "Should have at least one product");

        ExtentReportManager.getTest().log(Status.PASS, "Products page loaded with " +
                productsPage.getProductsCount() + " products");
    }

    @Test(priority = 2)
    public void testSearchProduct() {
        ExtentReportManager.createTest("Search Product Test");
        Log.info("Testing product search");

        String searchTerm = "tshirt";
        // FIXED: goToProducts() first, then search
        ProductsPage productsPage = homePage.goToProducts().searchProduct(searchTerm);

        Assert.assertTrue(productsPage.getProductsCount() > 0, "Search should return results");

        ExtentReportManager.getTest().log(Status.PASS, "Search for '" + searchTerm +
                "' returned " + productsPage.getProductsCount() + " results");
    }

    @Test(priority = 3)
    public void testAddToCart() {
        ExtentReportManager.createTest("Add to Cart Test");
        Log.info("Testing add to cart functionality");

        // First login
        homePage.clickLogout();
        HomePage loggedInHome = loginPage.login(testEmail, testPassword);

        // FIXED: goToProducts() first, then search
        ProductsPage productsPage = loggedInHome.goToProducts().searchProduct("tshirt");
        int initialCount = loggedInHome.getCartItemCount();

        productsPage.addFirstProductToCart();
        productsPage.continueShopping();

        int newCount = loggedInHome.getCartItemCount();
        Assert.assertTrue(newCount > initialCount, "Cart count should increase");

        ExtentReportManager.getTest().log(Status.PASS, "Product added to cart successfully");
    }

    @Test(priority = 4)
    public void testViewCart() {
        ExtentReportManager.createTest("View Cart Test");
        Log.info("Testing cart page");

        CartPage cartPage = homePage.goToCart();

        Assert.assertTrue(cartPage.isCartPageDisplayed(), "Cart page should be displayed");

        ExtentReportManager.getTest().log(Status.PASS, "Cart page loaded successfully");
    }

    @Test(priority = 5)
    public void testCheckoutProcess() {
        ExtentReportManager.createTest("Checkout Process Test");
        Log.info("Testing checkout process");

        // Ensure logged in
        HomePage loggedInHome = loginPage.login(testEmail, testPassword);

        // FIXED: goToProducts() first, then search, then add to cart
        ProductsPage productsPage = loggedInHome.goToProducts().searchProduct("tshirt");
        productsPage.addFirstProductToCart();
        productsPage.viewCart();

        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = cartPage.proceedToCheckout();

        Assert.assertTrue(checkoutPage.isCheckoutPageDisplayed(), "Checkout page should be displayed");

        ExtentReportManager.getTest().log(Status.PASS, "Checkout process initiated");
    }
}