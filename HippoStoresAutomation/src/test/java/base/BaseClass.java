package base;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	
	public WebDriver driver;
	
	@BeforeClass
	public void setup() {
		
		System.out.println("++++++++++++++++++++++BeforeMethod++++++++++++++++++++++");
		
		System.out.println("Browser Launch Started");
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.indiamart.com/hippohomes/");
		System.out.println("URL Opened");
		
}
	
	@AfterClass
	public void tearDown() {
		System.out.println("AfterMethod");
		if (driver != null) {
            driver.quit();
        }
		
		
		
	}
	
	
	

}
