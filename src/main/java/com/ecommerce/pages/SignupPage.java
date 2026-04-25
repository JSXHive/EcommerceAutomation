package com.ecommerce.pages;

import com.ecommerce.base.BasePage;
import com.ecommerce.utils.Log;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class SignupPage extends BasePage {

    // Account Information form
    @FindBy(id = "id_gender1")
    private WebElement titleMr;

    @FindBy(id = "id_gender2")
    private WebElement titleMrs;

    @FindBy(id = "password")
    private WebElement passwordInput;

    @FindBy(id = "days")
    private WebElement daysDropdown;

    @FindBy(id = "months")
    private WebElement monthsDropdown;

    @FindBy(id = "years")
    private WebElement yearsDropdown;

    @FindBy(id = "newsletter")
    private WebElement newsletterCheckbox;

    @FindBy(id = "optin")
    private WebElement specialOffersCheckbox;

    // Address Information
    @FindBy(id = "first_name")
    private WebElement firstNameInput;

    @FindBy(id = "last_name")
    private WebElement lastNameInput;

    @FindBy(id = "company")
    private WebElement companyInput;

    @FindBy(id = "address1")
    private WebElement address1Input;

    @FindBy(id = "address2")
    private WebElement address2Input;

    @FindBy(id = "country")
    private WebElement countryDropdown;

    @FindBy(id = "state")
    private WebElement stateInput;

    @FindBy(id = "city")
    private WebElement cityInput;

    @FindBy(id = "zipcode")
    private WebElement zipcodeInput;

    @FindBy(id = "mobile_number")
    private WebElement mobileNumberInput;

    @FindBy(xpath = "//button[@data-qa='create-account']")
    private WebElement createAccountButton;

    // Success message and continue button
    @FindBy(xpath = "//h2[@data-qa='account-created']")
    private WebElement successMessage;

    @FindBy(xpath = "//a[@data-qa='continue-button']")
    private WebElement continueButton;

    // Builder pattern state variables
    private String selectedTitle;
    private String enteredName;
    private String enteredEmail;
    private String enteredPassword;
    private String enteredFirstName;
    private String enteredLastName;
    private String enteredCompany;
    private String enteredAddress1;
    private String enteredAddress2;
    private String enteredCountry;
    private String enteredState;
    private String enteredCity;
    private String enteredZipcode;
    private String enteredMobile;
    private boolean newsletterSelected;
    private boolean specialOffersSelected;

    public SignupPage(WebDriver driver) {
        super(driver);
    }

    // ========== SIMPLE METHOD (Original working version) ==========
    public HomePage signup(String fullName, String email, String mobile, String password) {
        Log.info("Completing signup for email: " + email);

        // Split full name
        String[] names = fullName.split(" ", 2);
        String firstName = names[0];
        String lastName = names.length > 1 ? names[1] : "";

        // Select title
        click(titleMr);

        // Enter password
        sendKeys(passwordInput, password);

        // Select date of birth
        selectByVisibleText(daysDropdown, "15");
        selectByVisibleText(monthsDropdown, "January");
        selectByVisibleText(yearsDropdown, "1990");

        // Checkboxes
        click(newsletterCheckbox);
        click(specialOffersCheckbox);

        // Address Information
        sendKeys(firstNameInput, firstName);
        sendKeys(lastNameInput, lastName);
        sendKeys(companyInput, "Test Company");
        sendKeys(address1Input, "123 Test Street");
        sendKeys(address2Input, "Apt 4B");
        selectByVisibleText(countryDropdown, "United States");
        sendKeys(stateInput, "California");
        sendKeys(cityInput, "Los Angeles");
        sendKeys(zipcodeInput, "90210");
        sendKeys(mobileNumberInput, mobile);

        // Create account
        click(createAccountButton);

        // Click continue
        waitForElementVisible(continueButton);
        click(continueButton);

        return new HomePage(driver);
    }

    // ========== BUILDER PATTERN METHODS (For your fluent interface) ==========

    public SignupPage selectTitle(String title) {
        this.selectedTitle = title;
        if (title.equalsIgnoreCase("Mr")) {
            click(titleMr);
        } else if (title.equalsIgnoreCase("Mrs")) {
            click(titleMrs);
        }
        return this;
    }

    public SignupPage enterName(String name) {
        this.enteredName = name;
        String[] names = name.split(" ", 2);
        this.enteredFirstName = names[0];
        this.enteredLastName = names.length > 1 ? names[1] : "";
        return this;
    }

    public SignupPage enterEmail(String email) {
        this.enteredEmail = email;
        return this;
    }

    public SignupPage enterPassword(String password) {
        this.enteredPassword = password;
        sendKeys(passwordInput, password);
        return this;
    }

    public SignupPage selectDateOfBirthDefault() {
        selectByVisibleText(daysDropdown, "15");
        selectByVisibleText(monthsDropdown, "January");
        selectByVisibleText(yearsDropdown, "1990");
        return this;
    }

    public SignupPage selectNewsletter(boolean subscribe) {
        this.newsletterSelected = subscribe;
        if (subscribe) {
            try {
                click(newsletterCheckbox);
            } catch (Exception e) {
                clickWithJS(newsletterCheckbox);
            }
        }
        return this;
    }

    public SignupPage selectSpecialOffers(boolean subscribe) {
        this.specialOffersSelected = subscribe;
        if (subscribe) {
            try {
                click(specialOffersCheckbox);
            } catch (Exception e) {
                clickWithJS(specialOffersCheckbox);
            }
        }
        return this;
    }

    public SignupPage enterAddressInfo(String firstName, String lastName, String company,
                                       String address1, String address2, String country,
                                       String state, String city, String zipcode, String mobile) {
        this.enteredFirstName = firstName;
        this.enteredLastName = lastName;
        this.enteredCompany = company;
        this.enteredAddress1 = address1;
        this.enteredAddress2 = address2;
        this.enteredCountry = country;
        this.enteredState = state;
        this.enteredCity = city;
        this.enteredZipcode = zipcode;
        this.enteredMobile = mobile;

        sendKeys(firstNameInput, firstName);
        sendKeys(lastNameInput, lastName);
        sendKeys(companyInput, company);
        sendKeys(address1Input, address1);
        sendKeys(address2Input, address2);
        selectByVisibleText(countryDropdown, country);
        sendKeys(stateInput, state);
        sendKeys(cityInput, city);
        sendKeys(zipcodeInput, zipcode);
        sendKeys(mobileNumberInput, mobile);

        return this;
    }

    // This method should return AccountCreatedPage, not SignupPage
    public AccountCreatedPage createAccount() {
        Log.info("Creating account");
        click(createAccountButton);
        return new AccountCreatedPage(driver);
    }

    // ADD THIS METHOD - clickContinue
    public HomePage clickContinue() {
        Log.info("Clicking continue button");
        waitForElementVisible(continueButton);
        click(continueButton);
        return new HomePage(driver);
    }

    // Alternative method with different name
    public HomePage clickContinueButton() {
        Log.info("Clicking continue button");
        waitForElementVisible(continueButton);
        click(continueButton);
        return new HomePage(driver);
    }

    public String getSuccessMessage() {
        if (isElementDisplayed(successMessage)) {
            return getText(successMessage);
        }
        return "";
    }

    public String getErrorMessage() {
        LoginPage loginPage = new LoginPage(driver);
        return loginPage.getErrorMessage();
    }

    public boolean isSignupButtonEnabled() {
        return isElementEnabled(createAccountButton);
    }
    // Add this method for date of birth selection
    public SignupPage selectDateOfBirth(String day, String month, String year) {
        Log.info("Selecting date of birth: " + day + "/" + month + "/" + year);
        selectByVisibleText(daysDropdown, day);
        selectByVisibleText(monthsDropdown, month);
        selectByVisibleText(yearsDropdown, year);
        return this;
    }

    // Add this method to get email already registered error
    public String getEmailAlreadyRegisteredError() {
        try {
            WebElement error = driver.findElement(By.xpath("//p[contains(text(), 'Email Address already exist')]"));
            return getText(error);
        } catch (Exception e) {
            return "";
        }
    }

}