package testcases;
import base.BaseClass;

import org.testng.Assert;
import org.testng.annotations.Test;

public class HomePageTest extends BaseClass{
	
	@Test
	public void verifyHomePageTitle() {
		
		
		String actualTitle= driver.getTitle();
		System.out.println("Actual Page Title: " + actualTitle);
		  Assert.assertFalse(actualTitle.isEmpty());
		
		
	}
	

}
