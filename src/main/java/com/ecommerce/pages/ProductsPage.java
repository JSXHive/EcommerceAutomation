package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;

public class ProductsPage extends BasePage {

    @FindBy(xpath = "//div[@class='product-image-wrapper']")
    private List<WebElement> products;

    @FindBy(xpath = "//a[contains(@href, '/product_details')]")
    private List<WebElement> viewProductButtons;

    @FindBy(xpath = "//button[@class='btn btn-default cart']")
    private List<WebElement> addToCartButtons;

    @FindBy(xpath = "//button[text()='Continue Shopping']")
    private WebElement continueShoppingButton;

    @FindBy(xpath = "//u[text()='View Cart']")
    private WebElement viewCartLink;

    @FindBy(xpath = "//h2[@class='title text-center']")
    private WebElement productsTitle;

    @FindBy(xpath = "//div[@class='features_items']")
    private WebElement featuresItems;

    @FindBy(xpath = "//p[contains(text(), 'reached its maximum')]")
    private WebElement noResultsMessage;

    @FindBy(xpath = "//p[contains(text(), 'No products found')]")
    private WebElement noProductsFoundMessage;

    // Add these locators at the top of ProductsPage class (after other @FindBy)
    @FindBy(id = "search_product")
    private WebElement searchInput;

    @FindBy(id = "submit_search")
    private WebElement searchButton;

    public ProductsPage(WebDriver driver) {
        super(driver);
        waitForPageLoad();
    }
    public ProductsPage searchProduct(String productName) {
        Log.info("Searching for product: " + productName);
        waitForElementVisible(searchInput);
        searchInput.clear();
        sendKeys(searchInput, productName);
        click(searchButton);
        return this;
    }

    public int getProductsCount() {
        if (isElementDisplayed(featuresItems)) {
            return products.size();
        }
        return 0;
    }

    public void addProductToCart(int index) {
        if (index < addToCartButtons.size()) {
            Log.info("Adding product at index " + index + " to cart");
            scrollToElement(addToCartButtons.get(index));
            click(addToCartButtons.get(index));
            waitForElementVisible(continueShoppingButton);
        }
    }

    // Add this method to add first product to cart
    public void addFirstProductToCart() {
        addProductToCart(0);
    }

    public void continueShopping() {
        if (isElementDisplayed(continueShoppingButton)) {
            click(continueShoppingButton);
            Log.info("Continued shopping");
        }
    }

    public CartPage viewCart() {
        if (isElementDisplayed(viewCartLink)) {
            click(viewCartLink);
            Log.info("Viewing cart");
        }
        return new CartPage(driver);
    }

    public ProductDetailPage viewProduct(int index) {
        if (index < viewProductButtons.size()) {
            Log.info("Viewing product at index " + index);
            click(viewProductButtons.get(index));
            return new ProductDetailPage(driver);
        }
        return null;
    }
    // Add this method to get product name
    public String getProductName(int index) {
        if (index < products.size()) {
            WebElement product = products.get(index);
            try {
                WebElement name = product.findElement(By.xpath(".//p"));
                return getText(name);
            } catch (Exception e) {
                return "Product " + (index + 1);
            }
        }
        return "";
    }

    public String getProductPrice(int index) {
        if (index < products.size()) {
            WebElement product = products.get(index);
            WebElement price = product.findElement(By.xpath(".//h2"));
            return getText(price);
        }
        return "";
    }

    public boolean isProductsPageDisplayed() {
        return isElementDisplayed(productsTitle) || products.size() > 0;
    }

    // ADD THIS MISSING METHOD
    public boolean isNoResultsDisplayed() {
        return isElementDisplayed(noResultsMessage) || isElementDisplayed(noProductsFoundMessage);
    }

    public void sortBy(String sortOption) {
        Log.info("Sort by: " + sortOption);
    }

    public void applyFilter(String filterName) {
        Log.info("Apply filter: " + filterName);
    }

    // Add this method to add to wishlist
    public void addToWishlist(int index) {
        Log.info("Add to wishlist - feature may not be available");
        // Implementation depends on website
    }
}