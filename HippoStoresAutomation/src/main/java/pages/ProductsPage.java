package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.WaitUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
public class ProductsPage {

    WebDriver driver;

    // Product search box
    By searchBox =
            By.id("search_product");

    // Search button
    By searchButton =
            By.id("submit_search");

 // View Cart link shown after adding a product
    By viewCartLink =
            By.xpath("//u[text()='View Cart']");
    // Constructor
    public ProductsPage(WebDriver driver) {

        this.driver = driver;
    }

    // Enter product name
    public void enterProductName(String productName) {

        WaitUtils.waitForVisibility(driver, searchBox)
                 .sendKeys(productName);
    }

    // Click Search button
    public void clickSearch() {

        WaitUtils.waitForClickable(driver, searchButton)
                 .click();
    }

    // Verify searched product is displayed
    public boolean isProductDisplayed(String productName) {

        By product =
                By.xpath("//p[text()='" + productName + "']");

        return WaitUtils
                .waitForVisibility(driver, product)
                .isDisplayed();
    }
    
 // Add the searched product to cart
    public void addProductToCart(String productName) {

        By addToCartButton =
                By.xpath(
                    "//p[text()='" + productName +
                    "']/following-sibling::a"
                );

        WebElement button =
                WaitUtils.waitForVisibility(
                        driver,
                        addToCartButton
                );

        JavascriptExecutor js =
                (JavascriptExecutor) driver;

        js.executeScript(
                "arguments[0].click();",
                button
        );}
    
 // Open Cart from confirmation popup
    public void clickViewCart() {

        WaitUtils.waitForClickable(driver, viewCartLink)
                 .click();
    }
}