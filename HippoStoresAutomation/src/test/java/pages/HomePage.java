package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    WebDriver driver;

    // Locator for Signup / Login link
    By signupLoginLink =
            By.xpath("//a[contains(text(),'Signup / Login')]");

    // Constructor
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Click Signup / Login
    public void clickSignupLogin() {
        driver.findElement(signupLoginLink).click();
    }
}