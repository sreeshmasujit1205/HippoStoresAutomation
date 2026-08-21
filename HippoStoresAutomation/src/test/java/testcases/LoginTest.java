package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.HomePage;
import pages.LoginPage;

public class LoginTest extends BaseClass {

    @Test
    public void invalidLoginTest() {

        // Create HomePage object
        HomePage homePage = new HomePage(driver);

        // Navigate from Home page to Login page
        homePage.clickSignupLogin();

        // Create LoginPage object
        LoginPage loginPage = new LoginPage(driver);

        // Enter invalid email
        loginPage.enterEmail("testuser@example.com");

        // Enter invalid password
        loginPage.enterPassword("wrongpassword");

        // Click Login
        loginPage.clickLogin();

        // Get actual error message
        String actualError = loginPage.getErrorMessage();

        // Expected error message
        String expectedError =
                "Your email or password is incorrect!";

        // Validate error message
        Assert.assertEquals(actualError, expectedError);
    }
}