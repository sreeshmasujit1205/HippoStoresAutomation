package base;

import org.openqa.selenium.WebDriver;
import utilities.ConfigReader;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseClass {

    // Driver can be accessed by child test classes
    protected WebDriver driver;

    @BeforeMethod
    public void setup() {

    	// Load config file
        ConfigReader.loadConfig();

        // Read browser from config.properties
        String browser = ConfigReader.getProperty("browser");

        // Launch Chrome
        if (browser.equalsIgnoreCase("chrome")) {

            driver = new ChromeDriver();}
        
        
        driver.manage().window().maximize();

        // Read URL from config.properties
        driver.get(ConfigReader.getProperty("baseUrl"));
    }
    
    public WebDriver getDriver() {
    	
    	return driver;
    	
    }
        
        

    @AfterMethod
    public void tearDown() {

        // Close browser after test execution
        if (driver != null) {
            driver.quit();
        }
    }
}