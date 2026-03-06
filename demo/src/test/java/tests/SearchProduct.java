package tests;

import org.junit.Assert;
import org.junit.Test;

import base.BaseTest;
import pages.HomePage;
import pages.ProductsPage;
import pages.SearchedProductsPage;

public class SearchProduct extends BaseTest{
    @Test
    public void searchProduct(){
        HomePage homePage=new HomePage(driver);
        ProductsPage productsPage=new ProductsPage(driver);
        SearchedProductsPage searchedProductsPage=new SearchedProductsPage(driver);

        test.info("Verify that home page is visible successfully");
        Assert.assertTrue(homePage.isLoggedInVisible());
        test.pass("Home page is visible successfully");

        test.info("Click on 'Products' button");
        homePage.clickProductsBtn();

        test.info("Verify user is navigated to ALL PRODUCTS page successfully");
        Assert.assertTrue(productsPage.isAllProductsVisble());
        test.pass("User is navigated to ALL PRODUCTS page successfully");

        test.info("Enter product name in search input and click search button");
        productsPage.enterProductInSearch();

        test.info("Verify 'SEARCHED PRODUCTS' is visible");
        Assert.assertTrue(searchedProductsPage.isSearchedProductsTextVisible());
        test.pass("'SEARCHED PRODUCTS' is visible");

        test.pass("Verify all the products related to search are visible");
        Assert.assertTrue(searchedProductsPage.verifySearchedProductsVisible("Blue"));
        test.pass("All the products related to search are visible");
    }
}
