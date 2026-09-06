package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.WaitUtils;

public class CartPage {

    WebDriver driver;

    // Constructor
    public CartPage(WebDriver driver) {

        this.driver = driver;
    }

    // Verify product is present in cart
    public boolean isProductPresent(String productName) {

        By cartProduct =
                By.xpath(
                    "//td[@class='cart_description']" +
                    "//a[text()='" + productName + "']"
                );

        return WaitUtils
                .waitForVisibility(driver, cartProduct)
                .isDisplayed();
    }
}