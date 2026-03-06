package tests;

import org.junit.Assert;
import org.junit.Test;

import base.BaseTest;
import pages.HomePage;

public class VerifySubscriptionInHomePage extends BaseTest{
    @Test
    public void verifySubscriptionInHomePage(){
        HomePage homePage=new HomePage(driver);

        test.info("Verify that home page is visible successfully");
        Assert.assertTrue(homePage.isLoggedInVisible());
        test.pass("Home page is visible successfully");

        test.info("Scroll down to footer");
        homePage.scrollDownToFooter();

        test.info("Verify text 'SUBSCRIPTION'");
        Assert.assertTrue(homePage.isSubsciptionVisible());
        test.pass("'SUBSCRIPTION' is visible");

        test.info("Enter email address in input and click arrow button");
        homePage.enterEmailForSubscription();

        test.info("Verify success message 'You have been successfully subscribed!' is visible");
        Assert.assertTrue(homePage.isSubscriptionDone());
        test.pass("Success message 'You have been successfully subscribed!' is visible");
    }
}
