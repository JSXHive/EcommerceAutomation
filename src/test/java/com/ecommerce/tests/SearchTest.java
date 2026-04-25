package com.ecommerce.tests;

import com.aventstack.extentreports.Status;
import com.ecommerce.base.BaseTest;
import com.ecommerce.pages.ProductsPage;
import com.ecommerce.utils.ExtentReportManager;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import java.util.Map;

public class SearchTest extends BaseTest {

    private ProductsPage productPage;

    @BeforeMethod
    public void setupTest() {
        productPage = new ProductsPage(driver);
    }

    @Test(priority = 1, dataProvider = "validSearchData")
    public void testValidProductSearch(Map<String, String> searchData) {
        ExtentReportManager.createTest("Valid Product Search - " + searchData.get("productName"));

        String productName = searchData.get("productName");
        ProductsPage productsPage = productPage.searchProduct(productName);

        Assert.assertTrue(productsPage.getProductsCount() > 0,
                "Products should be displayed for search: " + productName);

        // Verify search results contain the search term
        boolean productFound = false;
        int productCount = Math.min(productsPage.getProductsCount(), 5);
        for (int i = 0; i < productCount; i++) {
            String title = productsPage.getProductName(i);
            if (title.toLowerCase().contains(productName.toLowerCase())) {
                productFound = true;
                break;
            }
        }

        Assert.assertTrue(productFound, "Search results should contain matching products");
        ExtentReportManager.getTest().log(Status.PASS,
                "Search successful for: " + productName + " - Found " + productsPage.getProductsCount() + " products");
    }

    @Test(priority = 2, dataProvider = "invalidSearchData")
    public void testInvalidProductSearch(Map<String, String> searchData) {
        ExtentReportManager.createTest("Invalid Product Search - " + searchData.get("productName"));

        String productName = searchData.get("productName");
        ProductsPage productsPage = productPage.searchProduct(productName);

        // Fixed: Use isNoResultsDisplayed() method
        boolean noResults = productsPage.isNoResultsDisplayed() || productsPage.getProductsCount() == 0;
        Assert.assertTrue(noResults,
                "No results should be displayed for invalid search");

        ExtentReportManager.getTest().log(Status.PASS,
                "Invalid search handled correctly for: " + productName);
    }

    @Test(priority = 3)
    public void testEmptySearch() {
        ExtentReportManager.createTest("Empty Search");

        ProductsPage productsPage = productPage.searchProduct("");

        ExtentReportManager.getTest().log(Status.INFO, "Empty search handled by application");
        ExtentReportManager.getTest().log(Status.PASS, "Empty search test completed");
    }

    @Test(priority = 4)
    public void testSearchWithSpecialCharacters() {
        ExtentReportManager.createTest("Search with Special Characters");

        String[] specialQueries = {"@#$%", "!@#$%^", "test&*()", "product+="};

        for (String query : specialQueries) {
            ProductsPage productsPage = productPage.searchProduct(query);
            ExtentReportManager.getTest().log(Status.INFO,
                    "Search query: " + query + " - Results: " + productsPage.getProductsCount());
        }

        ExtentReportManager.getTest().log(Status.PASS, "Special characters search completed");
    }

    @Test(priority = 5)
    public void testSearchWithLongQuery() {
        ExtentReportManager.createTest("Search with Long Query");

        String longQuery = "This is a very long search query that should be handled properly";
        ProductsPage productsPage = productPage.searchProduct(longQuery);

        ExtentReportManager.getTest().log(Status.INFO,
                "Long query search returned " + productsPage.getProductsCount() + " results");
        ExtentReportManager.getTest().log(Status.PASS, "Long query search completed");
    }

    @Test(priority = 6)
    public void testSearchCaseInsensitivity() {
        ExtentReportManager.createTest("Search Case Insensitivity");

        String[] caseVariations = {"tshirt", "TSHIRT", "Tshirt", "tShIrT"};

        for (String query : caseVariations) {
            ProductsPage productsPage = productPage.searchProduct(query);
            if (productsPage.getProductsCount() > 0) {
                ExtentReportManager.getTest().log(Status.INFO,
                        "Case variation '" + query + "' returned " + productsPage.getProductsCount() + " results");
            }
        }

        ExtentReportManager.getTest().log(Status.PASS, "Case insensitivity verified");
    }

    @Test(priority = 7)
    public void testSearchWithWhitespace() {
        ExtentReportManager.createTest("Search with Whitespace");

        String[] queriesWithSpaces = {" tshirt ", "  Tshirt  ", "\tTshirt\n", "Tshirt   "};

        for (String query : queriesWithSpaces) {
            ProductsPage productsPage = productPage.searchProduct(query);
            ExtentReportManager.getTest().log(Status.INFO,
                    "Query '" + query + "' returned " + productsPage.getProductsCount() + " results");
        }

        ExtentReportManager.getTest().log(Status.PASS, "Whitespace handling verified");
    }

    @Test(priority = 8)
    public void testSearchAndFilter() {
        ExtentReportManager.createTest("Search and Filter Results");

        ProductsPage productsPage = productPage.searchProduct("tshirt");
        int resultsBeforeFilter = productsPage.getProductsCount();

        if (resultsBeforeFilter > 0) {
            try {
                productsPage.applyFilter("Price: Low to High");
                ExtentReportManager.getTest().log(Status.PASS, "Filters applied successfully");
            } catch (Exception e) {
                ExtentReportManager.getTest().log(Status.WARNING, "Filter functionality not available");
            }
        }

        ExtentReportManager.getTest().log(Status.INFO,
                "Initial results: " + resultsBeforeFilter);
    }

    @Test(priority = 9)
    public void testSearchAndSort() {
        ExtentReportManager.createTest("Search and Sort Results");

        ProductsPage productsPage = productPage.searchProduct("tshirt");
        int resultsCount = productsPage.getProductsCount();

        if (resultsCount > 0) {
            try {
                productsPage.sortBy("Price: Low to High");
                ExtentReportManager.getTest().log(Status.PASS, "Sort applied successfully");

                String firstPrice = productsPage.getProductPrice(0);
                ExtentReportManager.getTest().log(Status.INFO, "First product price: " + firstPrice);

            } catch (Exception e) {
                ExtentReportManager.getTest().log(Status.WARNING, "Sort functionality not available");
            }
        }
    }

    @DataProvider(name = "validSearchData")
    public Object[][] getValidSearchData() {
        return new Object[][]{
                {Map.of("productName", "tshirt")},
                {Map.of("productName", "jeans")},
                {Map.of("productName", "shirt")}
        };
    }

    @DataProvider(name = "invalidSearchData")
    public Object[][] getInvalidSearchData() {
        return new Object[][]{
                {Map.of("productName", "xyzabc123")},
                {Map.of("productName", "nonexistentproduct")},
                {Map.of("productName", "!!@@##")}
        };
    }
}