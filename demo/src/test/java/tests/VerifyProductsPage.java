package tests;

import org.junit.Assert;
import org.junit.Test;

import base.BaseTest;
import pages.HomePage;
import pages.ProductsDetailPage;
import pages.ProductsPage;

public class VerifyProductsPage extends BaseTest{
    @Test
    public void verifyProductsPage(){
        HomePage homePage=new HomePage(driver);
        ProductsPage productsPage=new ProductsPage(driver);
        ProductsDetailPage productsDetailPage=new ProductsDetailPage(driver);

        test.info("Verify that home page is visible successfully");
        Assert.assertTrue(homePage.isLoggedInVisible());
        test.pass("Home page is visible successfully");

        test.info("Click on 'Products' button");
        homePage.clickProductsBtn();

        test.info("Verify user is navigated to ALL PRODUCTS page successfully");
        Assert.assertTrue(productsPage.isAllProductsVisble());
        test.pass("User is navigated to ALL PRODUCTS page successfully");

        test.info("Click on 'View Product' of first product");
        productsPage.clickOnFirstProduct();

        test.info("User is landed to product detail page");
        Assert.assertTrue(productsDetailPage.isInProductDetailPage());
        test.pass("User is landed to product detail page successfully");

        test.info("Verify that detail detail is visible: product name, category, price, availability, condition, brand");
        Assert.assertTrue(productsDetailPage.isProductNameVisible() && 
                          productsDetailPage.isCategoryVisible() &&
                          productsDetailPage.isPriceVisible() &&
                          productsDetailPage.isAvailabilityVisible() &&
                          productsDetailPage.isConditionVisible() &&
                          productsDetailPage.isBrandVisible());
        test.info("All product details are visible");                    
    }
}
