package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class ProductDetailPage extends BasePage {

    @FindBy(xpath = "//div[@class='product-information']")
    private WebElement productInfo;

    @FindBy(xpath = "//h2[contains(text(), 'Blue Top')]")
    private WebElement productName;

    @FindBy(xpath = "//span[contains(text(), 'Rs.')]")
    private WebElement productPrice;

    @FindBy(xpath = "//button[@class='btn btn-default cart']")
    private WebElement addToCartButton;

    @FindBy(xpath = "//button[text()='Continue Shopping']")
    private WebElement continueShoppingButton;

    @FindBy(xpath = "//u[text()='View Cart']")
    private WebElement viewCartLink;

    @FindBy(id = "quantity")
    private WebElement quantityInput;

    public ProductDetailPage(WebDriver driver) {
        super(driver);
    }

    public void addToCart() {
        Log.info("Adding product to cart from detail page");
        click(addToCartButton);
    }

    public void setQuantity(int quantity) {
        Log.info("Setting quantity to: " + quantity);
        quantityInput.clear();
        sendKeys(quantityInput, String.valueOf(quantity));
    }

    public void addToCartWithQuantity(int quantity) {
        setQuantity(quantity);
        addToCart();
    }

    public void continueShopping() {
        click(continueShoppingButton);
        Log.info("Continuing shopping");
    }

    public CartPage viewCart() {
        click(viewCartLink);
        Log.info("Viewing cart");
        return new CartPage(driver);
    }

    public String getProductName() {
        return getText(productName);
    }

    public String getProductPrice() {
        return getText(productPrice);
    }
}