package tests;

import org.junit.Assert;
import org.junit.Test;

import base.BaseTest;
import pages.HomePage;
import pages.SignupLoginPage;

public class LogoutUser extends BaseTest{
    @Test
    public void logoutUser(){
        HomePage homePage=new HomePage(driver);
        SignupLoginPage signupLoginPage=new SignupLoginPage(driver);

        // Prerequsite: User should been registered

        test.info("Verify that home page is visible successfully");
        Assert.assertTrue(homePage.isLoggedInVisible());
        test.pass("Home page is visible successfully");

        test.info("Click on 'Signup / Login' button");
        homePage.clickSignup();

        test.info("Verify 'Login to your account' is visible");
        Assert.assertTrue(signupLoginPage.isLoginVisible());
        test.pass("'Login to your account' is visible");

        test.info("Enter correct email address and password");
        signupLoginPage.enterLoginDetails();

        test.info("Click 'login' button");
        signupLoginPage.clickLogin();

        test.info("Verify that 'Logged in as username' is visible");
        Assert.assertTrue(homePage.isLoggedIn());
        test.pass("'Logged in as username' is visible");

        test.info("Click 'Logout' button");
        homePage.clickLogoutBtn();

        test.info("Verify that user is navigated to login page");
        Assert.assertTrue(homePage.isLoggedInVisible());
        test.pass("Successfully navigated to Login page");
    }
}
