package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import dataproviders.TestDataProvider;
import pages.HomePage;
import pages.RegistrationPage;
import retry.RetryAnalyzer;

public class RegistrationTest extends BaseClass{

	 @Test(
		        dataProvider = "registrationData",
		        dataProviderClass = TestDataProvider.class,
		        retryAnalyzer = RetryAnalyzer.class
		    )
	 
	 public void existingEmailRegistrationTest(
		            String name,
		            String email) {
		 
		 HomePage homePage =
	                new HomePage(driver);

	        // Open Signup / Login page
	        homePage.clickSignupLogin();

	        RegistrationPage registrationPage =
	                new RegistrationPage(driver);

	        // Enter registration details from Excel
	        registrationPage.enterName(name);
	        registrationPage.enterEmail(email);

	        // Click Signup
	        registrationPage.clickSignup();

	        // Read actual error message
	        String actualError =
	                registrationPage.getExistingEmailError();

	        // Expected error message
	        String expectedError =
	                "Email Address already exist!";

	        // Validate error message
	        Assert.assertEquals(
	                actualError,
	                expectedError
	        );
		 
		 
		 
		 
		 
		 
	 }
	 
	 
	 
	
	
	
	
}
