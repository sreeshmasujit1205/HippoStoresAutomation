package testcases;

import org.testng.annotations.Test;

import base.BaseClass;

public class ProductPageTest extends BaseClass{
	
	@Test
	public void verifyProductPageURL() {
		
		String currentURL=driver.getCurrentUrl();
		System.out.println("ProductPageTest -URL Test: "+currentURL);
		
	}
	
	@Test
	public void verifyProductPageTitle() {
		
		String title=driver.getTitle();
		System.out.println("ProductPageTest -Title Test:"+title);
	}

}
