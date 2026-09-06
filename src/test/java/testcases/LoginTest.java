package testcases;

import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.HomePage;
import pages.LoginPage;
import Listeners.TestListener;

import dataproviders.TestDataProvider;
import retry.RetryAnalyzer;
@Listeners(TestListener.class)
public class LoginTest extends BaseClass {
	
	
	
    @Test(  dataProvider = "loginData",
    	    dataProviderClass = TestDataProvider.class,
    	    retryAnalyzer = RetryAnalyzer.class)
    public void invalidLoginTest(String email, String password) {

        // Create HomePage object
        HomePage homePage = new HomePage(driver);

        // Navigate from Home page to Login page
        homePage.clickSignupLogin();

        // Create LoginPage object
        LoginPage loginPage = new LoginPage(driver);

        // Enter invalid email
        loginPage.enterEmail(email);

        // Enter invalid password
        loginPage.enterPassword(password);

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
    
    @Test(
    		dataProvider ="validLoginData",
    		dataProviderClass= TestDataProvider.class,
    		retryAnalyzer = RetryAnalyzer.class
    		
    		)
    public void validLoginTest(String email,String password) {
    	
    	HomePage homePage = new HomePage(driver);
    	
    	homePage.clickSignupLogin();
    	
    	LoginPage loginPage= new LoginPage(driver);
    	loginPage.enterEmail(email);
    	loginPage.enterPassword(password);
    	loginPage.clickLogin();
    	
    	Assert.assertTrue(homePage.isUserLoggedIn());
    	
    	
    	
    	
    }
    
    
    @Test(
    	    dataProvider = "validLoginData",
    	    dataProviderClass = TestDataProvider.class,
    	    retryAnalyzer = RetryAnalyzer.class
    	)
    	public void logoutTest(String email, String password) {

    	    HomePage homePage = new HomePage(driver);

    	    // Navigate to Login page
    	    homePage.clickSignupLogin();

    	    LoginPage loginPage = new LoginPage(driver);

    	    // Login using valid Excel data
    	    loginPage.enterEmail(email);
    	    loginPage.enterPassword(password);
    	    loginPage.clickLogin();

    	    // Confirm login succeeded
    	    Assert.assertTrue(homePage.isUserLoggedIn());

    	    // Logout
    	    homePage.clickLogout();

    	    // Confirm logout succeeded
    	    Assert.assertTrue(homePage.isSignupLoginDisplayed());
    	}
    
    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void verifyLoginPageDisplayed() {

        HomePage homePage = new HomePage(driver);

        // Navigate to Login page
        homePage.clickSignupLogin();

        LoginPage loginPage = new LoginPage(driver);

        // Verify Login page heading
        Assert.assertTrue(
                loginPage.isLoginPageDisplayed()
        );
    }
    
}