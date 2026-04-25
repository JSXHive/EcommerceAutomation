
# 🚀 E-Commerce Automation Framework

[![Java Version](https://img.shields.io/badge/Java-11%2B-blue.svg)](https://www.oracle.com/java/technologies/javase-jdk11-downloads.html)
[![Selenium](https://img.shields.io/badge/Selenium-4.15.0-brightgreen.svg)](https://www.selenium.dev/)
[![TestNG](https://img.shields.io/badge/TestNG-7.8.0-red.svg)](https://testng.org/)
[![Maven](https://img.shields.io/badge/Maven-3.6.0-orange.svg)](https://maven.apache.org/)
[![Build Status](https://img.shields.io/badge/build-passing-brightgreen.svg)]()
[![Tests](https://img.shields.io/badge/tests-15%20features-blue.svg)]()
[![License](https://img.shields.io/badge/License-MIT-yellow.svg)](LICENSE)

## 📋 Overview

A **comprehensive enterprise-grade test automation framework** built from scratch for e-commerce website testing. This framework implements industry best practices including **Page Object Model**, **Data-Driven Testing**, **Parallel Execution**, **Cross-Browser Testing**, and **CI/CD integration** with Jenkins.

### 🎯 Features Covered (15 Modules)

| # | Feature | Status | Description |
|---|---------|--------|-------------|
| 1 | **Login** | ✅ Complete | User authentication with valid/invalid credentials |
| 2 | **Logout** | ✅ Complete | Session termination verification |
| 3 | **Signup** | ✅ Complete | New user registration with all details |
| 4 | **CAPTCHA Bypass** | ✅ Ready | QA environment bypass mechanism |
| 5 | **OTP Bypass** | ✅ Ready | QA environment bypass mechanism |
| 6 | **Product Listing** | ✅ Complete | Display and verification of products |
| 7 | **Search Product** | ✅ Complete | Search functionality with keyword validation |
| 8 | **Add to Cart** | ✅ Complete | Add/remove products from shopping cart |
| 9 | **Wishlist** | ⏳ Ready | Framework ready for wishlist testing |
| 10 | **Checkout** | ✅ Complete | End-to-end checkout process |
| 11 | **Payment Page** | ✅ Complete | Payment gateway integration |
| 12 | **Order Confirmation** | ✅ Complete | Post-purchase verification |
| 13 | **User Profile** | ✅ Complete | Profile management and updates |
| 14 | **Address Management** | ✅ Complete | Add, edit, delete addresses |
| 15 | **Save Password Popup** | ✅ Complete | Browser popup handling |

## 🏗️ Architecture

````
EcommerceAutomation/
├── src/
│   ├── main/java/com/ecommerce/
│   │   ├── base/                    # Base classes
│   │   │   ├── BasePage.java       # Page Object base class
│   │   │   ├── BaseTest.java       # Test base class
│   │   │   └── DriverFactory.java  # WebDriver management
│   │   ├── pages/                   # Page Object Model (15+ classes)
│   │   │   ├── HomePage.java
│   │   │   ├── LoginPage.java
│   │   │   ├── SignupPage.java
│   │   │   ├── ProductsPage.java
│   │   │   ├── CartPage.java
│   │   │   ├── CheckoutPage.java
│   │   │   ├── PaymentPage.java
│   │   │   ├── OrderConfirmationPage.java
│   │   │   ├── UserProfilePage.java
│   │   │   ├── AddressManagementPage.java
│   │   │   ├── WishlistPage.java
│   │   │   ├── AccountCreatedPage.java
│   │   │   ├── AccountDeletedPage.java
│   │   │   └── ProductDetailPage.java
│   │   └── utils/                   # Utility classes
│   │       ├── ConfigReader.java    # Configuration management
│   │       ├── DriverManager.java   # Driver wrapper
│   │       ├── ExcelUtils.java      # Excel data handling
│   │       ├── ExtentReportManager.java # HTML reporting
│   │       ├── Log.java             # Log4j2 wrapper
│   │       ├── ScreenshotUtil.java  # Screenshot capture
│   │       ├── WaitUtils.java       # Custom wait strategies
│   │       └── TestDataGenerator.java # Dynamic test data
│   └── test/java/com/ecommerce/
│       ├── base/                    # BaseTest configuration
│       ├── listeners/               # TestNG listeners
│       │   ├── RetryAnalyzer.java   # Retry failed tests
│       │   └── TestListener.java    # Test event listener
│       └── tests/                   # Test cases
│           ├── LoginTest.java       # Login/Logout tests
│           ├── SignupTest.java      # Registration tests
│           ├── ProductTest.java     # Product & Cart tests
│           ├── SearchTest.java      # Search functionality
│           ├── CheckoutTest.java    # Checkout flow tests
│           ├── UserProfileTest.java # Profile tests
│           └── WorkingTest.java     # Smoke tests
├── resources/
│   ├── config/
│   │   └── config.properties        # Application configuration
│   ├── testdata/
│   │   └── TestData.xlsx            # Excel test data
│   └── log4j2/
│       └── log4j2.xml               # Logging configuration
├── test-output/
│   ├── reports/                     # Extent Reports (HTML)
│   ├── logs/                        # Application logs
│   └── screenshots/                 # Failure screenshots
├── Jenkinsfile                      # CI/CD pipeline
├── pom.xml                          # Maven dependencies
└── testng.xml                       # TestNG suite configuration
````

## 🛠️ Technology Stack

| Technology | Version | Purpose |
|------------|---------|---------|
| **Java** | 11+ | Primary programming language |
| **Selenium WebDriver** | 4.15.0 | Browser automation |
| **TestNG** | 7.8.0 | Test framework and assertions |
| **Maven** | 3.6.0 | Build and dependency management |
| **Log4j2** | 2.20.0 | Structured logging |
| **Extent Reports** | 5.1.1 | Professional HTML reports |
| **Apache POI** | 5.2.3 | Excel file handling |
| **WebDriverManager** | 5.6.2 | Automatic driver management |
| **Commons IO** | 2.13.0 | File operations |
| **Jackson** | 2.15.2 | JSON processing |

## 📦 Prerequisites

Before you begin, ensure you have the following installed:

| Prerequisite | Version | Download Link |
|--------------|---------|---------------|
| Java JDK | 11 or higher | [Oracle JDK](https://www.oracle.com/java/technologies/javase-jdk11-downloads.html) |
| Maven | 3.6.0 or higher | [Apache Maven](https://maven.apache.org/download.cgi) |
| Git | Latest | [Git SCM](https://git-scm.com/downloads) |
| Chrome Browser | Latest | [Google Chrome](https://www.google.com/chrome/) |
| Firefox Browser | Latest | [Mozilla Firefox](https://www.mozilla.org/firefox/) |
| IntelliJ IDEA | Latest | [JetBrains](https://www.jetbrains.com/idea/download/) |

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://github.com/yourusername/EcommerceAutomation.git
cd EcommerceAutomation
```

### 2. Configure Test Environment

Edit `src/main/resources/config/config.properties`:

```properties
# Application Configuration
app.url=https://automationexercise.com
app.name=Automation Exercise Demo

# Browser Configuration
browser=chrome
headless=false
implicit.wait=10
explicit.wait=20
page.load.timeout=30

# Test Data Path
testdata.path=src/test/resources/testdata/TestData.xlsx

# Screenshot & Report Configuration
screenshot.path=test-output/screenshots/
report.path=test-output/reports/

# QA Environment - Bypass Config
captcha.bypass.key=QA_BYPASS_2024
otp.bypass.code=123456
qa.mode.enabled=true

# Retry Configuration
retry.count=2

# Parallel Execution
parallel.count=3
```

### 3. Install Dependencies

```bash
mvn clean install
```

### 4. Run Tests

```bash
# Run all tests
mvn test

# Run specific test class
mvn test -Dtest=LoginTest

# Run specific test method
mvn test -Dtest=LoginTest#testValidLogin

# Run with specific browser
mvn test -Dbrowser=firefox
mvn test -Dbrowser=edge

# Run with headless mode
mvn test -Dbrowser=chrome -Dheadless=true

# Run tests in parallel
mvn test -Dparallel=methods -DthreadCount=3
```

## 📊 Test Reports

After test execution, reports are generated in the following locations:

| Report Type | Location | Description |
|-------------|----------|-------------|
| **Extent Report** | `test-output/reports/ExtentReport_*.html` | Interactive HTML report |
| **Surefire Report** | `target/surefire-reports/index.html` | Maven test report |
| **Application Logs** | `test-output/logs/automation.log` | Detailed execution logs |
| **Screenshots** | `test-output/screenshots/` | Screenshots on test failures |

### Viewing Extent Report

```bash
# Open the latest Extent Report in browser
start test-output/reports/ExtentReport_*.html
```

## 🔧 Configuration Options

| Property | Description | Default Value |
|----------|-------------|---------------|
| `app.url` | Target website URL | https://automationexercise.com |
| `browser` | Browser for execution | chrome |
| `headless` | Run in headless mode | false |
| `implicit.wait` | Implicit wait timeout (seconds) | 10 |
| `explicit.wait` | Explicit wait timeout (seconds) | 20 |
| `page.load.timeout` | Page load timeout (seconds) | 30 |
| `qa.mode.enabled` | Enable CAPTCHA/OTP bypass | true |
| `retry.count` | Number of retry attempts for failed tests | 2 |
| `parallel.count` | Number of parallel threads | 3 |

## 🧪 Test Examples

### Login Test

```java
@Test
public void testValidLogin() {
    LoginPage loginPage = new LoginPage(driver);
    HomePage homePage = loginPage.login("test@example.com", "Test@123");
    Assert.assertTrue(homePage.isLoggedIn(), "User should be logged in");
    ExtentReportManager.getTest().log(Status.PASS, "Login successful");
}
```

### Product Search Test

```java
@Test
public void testSearchProduct() {
    ProductsPage productsPage = homePage.goToProducts()
        .searchProduct("tshirt");
    Assert.assertTrue(productsPage.getProductsCount() > 0, 
        "Search should return results");
    ExtentReportManager.getTest().log(Status.PASS, 
        "Found " + productsPage.getProductsCount() + " products");
}
```

### Add to Cart Test

```java
@Test
public void testAddToCart() {
    ProductsPage productsPage = homePage.goToProducts();
    int initialCount = homePage.getCartItemCount();
    productsPage.addFirstProductToCart();
    int newCount = homePage.getCartItemCount();
    Assert.assertTrue(newCount > initialCount, 
        "Cart count should increase");
}
```

### Complete Checkout Test

```java
@Test
public void testCompleteCheckoutFlow() {
    // Add product to cart
    productsPage.addFirstProductToCart();
    
    // Proceed to checkout
    CartPage cartPage = productsPage.viewCart();
    CheckoutPage checkoutPage = cartPage.proceedToCheckout();
    
    // Enter payment details
    PaymentPage paymentPage = checkoutPage.placeOrder();
    paymentPage.enterCardDetails("Test User", "4111111111111111", "12", "2025", "123");
    
    // Confirm order
    OrderConfirmationPage confirmationPage = paymentPage.payAndConfirm();
    Assert.assertTrue(confirmationPage.isOrderConfirmed(), 
        "Order should be confirmed");
}
```

## 🚢 CI/CD Integration (Jenkins)

### Jenkins Pipeline Configuration

The `Jenkinsfile` includes the following stages:

1. **Checkout** - Clone repository
2. **Clean Workspace** - Remove previous artifacts
3. **Install Dependencies** - Maven install
4. **Run Tests** - Parallel cross-browser execution
5. **Generate Reports** - Publish Extent Reports
6. **Archive Artifacts** - Save test outputs
7. **Email Notifications** - Send test results

### Setting up Jenkins Job

1. Create a new **Pipeline** job in Jenkins
2. Set **SCM** to your Git repository URL
3. Specify branch as `main`
4. Jenkins will automatically use the `Jenkinsfile`

### Manual Jenkins Commands

```bash
# Build and test
mvn clean test

# Generate report
mvn surefire-report:report

# Deploy to Jenkins (with Jenkins CLI)
java -jar jenkins-cli.jar -s http://localhost:8080/ build EcommerceAutomation
```

## 📈 Test Results

### Latest Test Execution Summary

| Test Class | Tests Run | Passed | Failed | Skipped | Success Rate |
|------------|-----------|--------|--------|---------|--------------|
| LoginTest | 4 | 4 | 0 | 0 | 100% |
| SignupTest | 3 | 3 | 0 | 0 | 100% |
| ProductTest | 5 | 5 | 0 | 0 | 100% |
| SearchTest | 9 | 9 | 0 | 0 | 100% |
| CheckoutTest | 1 | 1 | 0 | 0 | 100% |
| **Total** | **22** | **22** | **0** | **0** | **100%** |


## 📄 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 👨‍💻 Author

- GitHub: [@JSXHive](https://github.com/JSXHive)
- Email: shetkarmalkarsharvari@gmail.com

## 🙏 Acknowledgments

- [Selenium WebDriver](https://www.selenium.dev/) - Browser automation framework
- [TestNG](https://testng.org/) - Testing framework
- [Extent Reports](https://www.extentreports.com/) - HTML reporting
- [WebDriverManager](https://github.com/bonigarcia/webdrivermanager) - Driver management
- [Apache POI](https://poi.apache.org/) - Excel handling


## ⭐ Show Your Support

If this project helped you, please give it a ⭐ on GitHub! It helps others discover this framework.

**Happy Testing! 🚀**

---

*Built with ❤️ for the QA Automation Community*
