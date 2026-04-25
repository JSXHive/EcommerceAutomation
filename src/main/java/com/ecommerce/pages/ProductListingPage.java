package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class ProductListingPage extends BasePage {

    @FindBy(xpath = "//div[@class='product-image-wrapper']")
    private List<WebElement> productItems;

    @FindBy(xpath = "//button[@class='btn btn-default cart']")
    private List<WebElement> addToCartButtons;

    @FindBy(xpath = "//a[contains(@href, '/product_details')]")
    private List<WebElement> viewProductButtons;

    @FindBy(className = "product-title")
    private List<WebElement> productTitles;

    @FindBy(className = "product-price")
    private List<WebElement> productPrices;

    @FindBy(xpath = "//p[contains(text(), 'reached its maximum')]")
    private WebElement noResultsMessage;

    public ProductListingPage(WebDriver driver) {
        super(driver);
    }

    public int getProductCount() {
        return productItems.size();
    }

    public ProductDetailPage selectProduct(int index) {
        if (index < viewProductButtons.size()) {
            Log.info("Selecting product at index: " + index);
            click(viewProductButtons.get(index));
            return new ProductDetailPage(driver);
        }
        return null;
    }

    public void addProductToCart(int index) {
        if (index < addToCartButtons.size()) {
            Log.info("Adding product at index " + index + " to cart");
            scrollToElement(addToCartButtons.get(index));
            click(addToCartButtons.get(index));
        }
    }

    public void addProductToWishlist(int index) {
        Log.info("Add to wishlist - feature not available on this site");
        // Wishlist not available on automationexercise.com
    }

    public String getProductTitle(int index) {
        if (index < productItems.size()) {
            WebElement product = productItems.get(index);
            WebElement title = product.findElement(By.xpath(".//p"));
            return getText(title);
        }
        return "";
    }

    public String getProductPrice(int index) {
        if (index < productItems.size()) {
            WebElement product = productItems.get(index);
            WebElement price = product.findElement(By.xpath(".//h2"));
            return getText(price);
        }
        return "";
    }

    public boolean isNoResultsDisplayed() {
        return isElementDisplayed(noResultsMessage);
    }

    public CartPage goToCart() {
        WebElement cartLink = driver.findElement(By.xpath("//a[contains(@href, '/view_cart')]"));
        click(cartLink);
        return new CartPage(driver);
    }

    public WishlistPage goToWishlist() {
        return new WishlistPage(driver);
    }

    public void applyFilter(String filterName) {
        Log.info("Applying filter: " + filterName);
    }

    public void sortBy(String sortOption) {
        Log.info("Sorting by: " + sortOption);
    }
}