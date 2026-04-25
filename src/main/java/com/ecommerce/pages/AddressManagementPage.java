package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.Log;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import java.util.List;

public class AddressManagementPage extends BasePage {

    @FindBy(xpath = "//h2[contains(text(), 'Address')]")
    private WebElement addressTitle;

    @FindBy(xpath = "//a[contains(@href, '/address')]")
    private List<WebElement> addressList;

    public AddressManagementPage(WebDriver driver) {
        super(driver);
    }

    // ADD THIS METHOD - Add new address
    public void addNewAddress(String line1, String line2, String city, String state, String zip, String country) {
        Log.info("Adding new address: " + line1 + ", " + city + ", " + state);
        // Implementation depends on website
    }

    public int getAddressCount() {
        return addressList.size();
    }

    public void deleteAddress(int index) {
        Log.info("Deleting address at index: " + index);
        // Implementation depends on website
    }

    public void setDefaultAddress(int index) {
        Log.info("Setting address at index " + index + " as default");
        // Implementation depends on website
    }

    public boolean isAddressPageDisplayed() {
        return isElementDisplayed(addressTitle);
    }
}