package tests;

import org.junit.Assert;
import org.junit.Test;

import base.BaseTest;
import pages.HomePage;
import pages.SignupLoginPage;

public class LoginUserWithInCorrectCredentials extends BaseTest{
    @Test
    public void loginUserWithInCorrectCredentials(){
        HomePage homePage=new HomePage(driver);
        SignupLoginPage signupLoginPage=new SignupLoginPage(driver);

        test.info("Verify that home page is visible successfully");
        Assert.assertTrue(homePage.isLoggedInVisible());
        test.pass("Home page is visible successfully");

        test.info("Click on 'Signup / Login' button");
        homePage.clickSignup();

        test.info("Verify 'Login to your account' is visible");
        Assert.assertTrue(signupLoginPage.isLoginVisible());
        test.pass("'Login to your account' is visible");

        test.info("Enter correct email address and password");
        signupLoginPage.enterIncorrectLoginDetails();

        test.info("Click 'login' button");
        signupLoginPage.clickLogin();
        
        test.info("Verify error 'Your email or password is incorrect!' is visible");
        Assert.assertTrue(signupLoginPage.isIncorrectCredMsgVisble());
        test.pass("'Your email or password is incorrect!' is visible");
    }
}
