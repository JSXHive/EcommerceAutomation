package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class HomePage extends BasePage {

    // Navigation elements
    @FindBy(xpath = "//a[contains(@href, '/products')]")
    private WebElement productsLink;

    @FindBy(xpath = "//a[contains(@href, '/view_cart')]")
    private WebElement cartLink;

    @FindBy(xpath = "//a[contains(@href, '/logout')]")
    private WebElement logoutLink;

    @FindBy(xpath = "//a[contains(@href, '/delete_account')]")
    private WebElement deleteAccountLink;

    @FindBy(xpath = "//a[contains(text(), 'Logged in as')]")
    private WebElement loggedInUser;

    @FindBy(xpath = "//a[contains(text(), 'Signup / Login')]")
    private WebElement signupLoginLink;

//    // Search elements
//    @FindBy(id = "search_product")
//    private WebElement searchInput;
//
//    @FindBy(id = "submit_search")
//    private WebElement searchButton;

    // Product elements
    @FindBy(xpath = "//div[@class='product-image-wrapper']")
    private List<WebElement> productCards;

    @FindBy(xpath = "//a[contains(@class, 'btn btn-default') and contains(@href, '/product_details')]")
    private List<WebElement> viewProductButtons;

    @FindBy(xpath = "//button[text()='Not Now']")
    private WebElement notNowButton;

    public HomePage(WebDriver driver) {
        super(driver);
    }

    public void handleSavePasswordPopup() {
        try {
            if (isElementDisplayed(notNowButton)) {
                click(notNowButton);
                Log.info("Closed save password popup");
            }
        } catch (Exception e) {
            // Popup not present, continue
        }
    }

    public ProductsPage goToProducts() {
        Log.info("Navigating to Products page");
        try {
            click(productsLink);
        } catch (Exception e) {
            Log.warn("Normal click failed, trying JavaScript click");
            clickWithJS(productsLink);
        }
        return new ProductsPage(driver);
    }

    public CartPage goToCart() {
        Log.info("Navigating to Cart page");
        click(cartLink);
        return new CartPage(driver);
    }

    public LoginPage clickLogout() {
        Log.info("Clicking logout");
        waitForElementClickable(logoutLink);
        click(logoutLink);
        return new LoginPage(driver);
    }

    public LoginPage clickSignupLoginLink() {
        Log.info("Clicking Signup/Login link");
        waitForElementClickable(signupLoginLink);
        click(signupLoginLink);
        return new LoginPage(driver);
    }

    public String getLoggedInUserName() {
        if (isElementDisplayed(loggedInUser)) {
            return getText(loggedInUser);
        }
        return "";
    }

    public boolean isLoggedIn() {
        return isElementDisplayed(loggedInUser);
    }

    public int getCartItemCount() {
        String cartText = getText(cartLink);
        if (cartText.contains("(")) {
            String count = cartText.substring(cartText.indexOf("(") + 1, cartText.indexOf(")"));
            return Integer.parseInt(count);
        }
        return 0;
    }

    public int getWishlistItemCount() {
        return 0;
    }

    // Add these methods to existing HomePage.java

//    public ProductsPage searchProduct(String productName) {
//        Log.info("Searching for product: " + productName);
//        waitForElementVisible(searchInput);
//        searchInput.clear();
//        sendKeys(searchInput, productName);
//        click(searchButton);
//        Log.info("Search completed for: " + productName);
//        return new ProductsPage(driver);
//    }

    // Add this to HomePage.java
    public UserProfilePage goToUserProfile() {
        Log.info("Navigating to user profile");
        // Click on the logged in user name
        waitForElementClickable(loggedInUser);
        click(loggedInUser);
        return new UserProfilePage(driver);
    }
    // Add this method to create account navigation
    public LoginPage navigateToLogin() {
        Log.info("Navigating to login page");
        driver.get("https://automationexercise.com/login");
        return new LoginPage(driver);
    }
}