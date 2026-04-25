package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.Log;
import org.openqa.selenium.WebDriver;

public class OrdersPage extends BasePage {

    public OrdersPage(WebDriver driver) {
        super(driver);
    }

    public int getOrdersCount() {
        return 0;
    }

    public String getOrderStatus(int index) {
        return "";
    }

    public void viewOrderDetails(int index) {
        Log.info("Viewing order details");
    }
}