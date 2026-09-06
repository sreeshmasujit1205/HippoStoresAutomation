package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.WaitUtils;

public class LoginPage {

	
	WebDriver driver;
	
	By emailaddress= By.xpath("//form[@action='/login']//input[@placeholder='Email Address']");
	By password =By.xpath("//form[@action='/login']//input[@placeholder='Password']");
	 By loginButton =
	            By.xpath("//form[@action='/login']//button[text()='Login']");
	 By errorMessage =
	            By.xpath("//form[@action='/login']//p");
	 By loginPageHeading =
		        By.xpath("//h2[text()='Login to your account']");
	 
	 
	 
	 
	// Constructor receives driver from test class
	    public LoginPage(WebDriver driver) {

	        // Assign test driver to page driver
	        this.driver = driver;
	    }

	    // Enter email
	    public void enterEmail(String email) {
	    	WaitUtils.waitForVisibility(driver, emailaddress)
	         .sendKeys(email);}

	    // Enter password
	    public void enterPassword(String pwd) {

	    	WaitUtils.waitForVisibility(driver, password)
	         .sendKeys(pwd);
	    }

	    // Click login
	    public void clickLogin() {

	    	WaitUtils.waitForClickable(driver, loginButton)
	         .click();
	    }
	    public String getErrorMessage() {
	        return driver.findElement(errorMessage).getText();
	    }
	    
	    public boolean isLoginPageDisplayed() {

	        return WaitUtils
	                .waitForVisibility(driver, loginPageHeading)
	                .isDisplayed();
	    }

}
