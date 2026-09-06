package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.WaitUtils;

public class RegistrationPage {

    WebDriver driver;

    // Name field under New User Signup
    By nameField =
            By.xpath("//form[@action='/signup']//input[@placeholder='Name']");

    // Email field under New User Signup
    By emailField =
            By.xpath("//form[@action='/signup']//input[@placeholder='Email Address']");

    // Signup button
    By signupButton =
            By.xpath("//form[@action='/signup']//button[text()='Signup']");

    // Existing-email error message
    By existingEmailError =
            By.xpath("//form[@action='/signup']//p");

    // Constructor
    public RegistrationPage(WebDriver driver) {

        this.driver = driver;
    }

    // Enter name
    public void enterName(String name) {

        WaitUtils.waitForVisibility(driver, nameField)
                 .sendKeys(name);
    }

    // Enter email
    public void enterEmail(String email) {

        WaitUtils.waitForVisibility(driver, emailField)
                 .sendKeys(email);
    }

    // Click Signup
    public void clickSignup() {

        WaitUtils.waitForClickable(driver, signupButton)
                 .click();
    }

    // Get existing-email error message
    public String getExistingEmailError() {

        return WaitUtils
                .waitForVisibility(driver, existingEmailError)
                .getText();
    }
}