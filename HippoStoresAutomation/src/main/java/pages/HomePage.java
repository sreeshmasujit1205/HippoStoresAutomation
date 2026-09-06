package pages;

import org.openqa.selenium.By;

import utilities.ConfigReader;
import utilities.WaitUtils;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    // Locator for Signup / Login link
    By signupLoginLink =
            By.xpath("//a[contains(text(),'Signup / Login')]");
    private By loggedInUser =
            By.xpath("//a[text()=' Logged in as ']");
    
    By logoutLink =
            By.xpath("//a[@href='/logout']");
    By productsLink =
            By.xpath("//a[@href='/products']");
 // Advertisement Close button
    By advertisementCloseButton =
            By.xpath("//*[normalize-space(text())='Close']");

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Click Signup / Login
    public void clickSignupLogin() {
        driver.findElement(signupLoginLink).click();
    }
    
    public boolean isUserLoggedIn() {

        return driver.findElement(loggedInUser).isDisplayed();
    }
    
    public void clickLogout() {

        driver.findElement(logoutLink).click();
    }

    // Verify Signup / Login is displayed after logout
    public boolean isSignupLoginDisplayed() {

        return driver.findElement(signupLoginLink).isDisplayed();
    }
    
 // Navigate to Products page
    public void clickProducts() {

        WaitUtils.waitForClickable(driver, productsLink)
                 .click();
    }
    
 // Close advertisement if it appears
    public void closeAdvertisement() {

        try {

            driver.findElement(advertisementCloseButton)
                  .click();

            System.out.println("Advertisement closed");

        } catch (Exception e) {

            System.out.println("Advertisement not displayed");
        }
    }
    
    public void openProductsPage() {

        driver.get(
                ConfigReader.getProperty("productsUrl")
        );
    }
    
    
    
    
}









