package com.ecommerce.tests;

import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.HomePage;
import com.ecommerce.pages.ProductDetailPage;
import com.ecommerce.pages.ProductsPage;
import com.ecommerce.utils.ExtentReportManager;
import com.aventstack.extentreports.Status;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WorkingTest extends BaseTest {

    @Test
    public void testWebsiteAccess() {
        ExtentReportManager.createTest("Test Website Access");

        String title = driver.getTitle();
        ExtentReportManager.getTest().log(Status.INFO, "Page Title: " + title);

        Assert.assertTrue(title.contains("Automation Exercise"),
                "Website should be Automation Exercise");
        ExtentReportManager.getTest().log(Status.PASS, "Website accessed successfully");
    }

    @Test
    public void testViewProducts() {
        ExtentReportManager.createTest("Test View Products");

        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = homePage.goToProducts();

        int productCount = productsPage.getProductsCount();
        ExtentReportManager.getTest().log(Status.INFO, "Products found: " + productCount);

        Assert.assertTrue(productCount > 0, "Products should be displayed");
        ExtentReportManager.getTest().log(Status.PASS, "Products page loaded with " + productCount + " products");
    }

    @Test
    public void testViewProductDetail() {
        ExtentReportManager.createTest("Test View Product Detail");

        HomePage homePage = new HomePage(driver);
        ProductsPage productsPage = homePage.goToProducts();

        int productCount = productsPage.getProductsCount();
        ExtentReportManager.getTest().log(Status.INFO, "Products found: " + productCount);

        if (productCount > 0) {
            ProductDetailPage detailPage = productsPage.viewProduct(0);
            Assert.assertNotNull(detailPage, "Product detail page should load");
            ExtentReportManager.getTest().log(Status.PASS, "Product detail page loaded successfully");
        } else {
            ExtentReportManager.getTest().log(Status.WARNING, "No products found to view details");
        }
    }
}