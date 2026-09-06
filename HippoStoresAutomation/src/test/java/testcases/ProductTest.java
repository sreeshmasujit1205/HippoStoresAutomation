package testcases;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import pages.HomePage;
import pages.ProductsPage;
import retry.RetryAnalyzer;
import utilities.WaitUtils;
import pages.CartPage;

import org.openqa.selenium.By;

public class ProductTest extends BaseClass {

    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void searchProductTest() {

        HomePage homePage =
                new HomePage(driver);
    

        
        // Open Products page
        homePage.clickProducts();
        
        // Close advertisement if it appears
        homePage.openProductsPage();

        ProductsPage productsPage =
                new ProductsPage(driver);

        String productName = "Blue Top";

        // Search for the product
        productsPage.enterProductName(productName);
        productsPage.clickSearch();

        // Verify the product is displayed
        Assert.assertTrue(
                productsPage.isProductDisplayed(productName)
        );
    }
    
  
    @Test(retryAnalyzer = RetryAnalyzer.class)
    public void addProductToCartTest() {

        HomePage homePage =
                new HomePage(driver);

        homePage.openProductsPage();

        ProductsPage productsPage =
                new ProductsPage(driver);

        // Product name is created inside the test
        String productName = "Blue Top";

        productsPage.enterProductName(productName);
        productsPage.clickSearch();

        productsPage.addProductToCart(productName);
        productsPage.clickViewCart();

        CartPage cartPage =
                new CartPage(driver);

        Assert.assertTrue(
                cartPage.isProductPresent(productName)
        );
    }
}