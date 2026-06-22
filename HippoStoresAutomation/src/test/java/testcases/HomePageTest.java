package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;

public class HomePageTest extends BaseClass {
	
	@Test
	public void verifyHomePageTitle() {
		
		String actualTitle=driver.getTitle();
		System.out.println("Retrieve Title"+actualTitle);
		
		//System.out.println("Page title is: "+ actualTitle);
		
		//Assert.assertTrue(actualTitle.contains("Hippo"));
		}
	@Test
	public void verifyCurrentURL() {
		String actualURL=driver.getCurrentUrl();
		System.out.println("Test URL" +actualURL);
			
	}
	@Test
	public void verifyPageContainsHippo() {

	    System.out.println("Hippo Test");
	}
	
	
	

}
