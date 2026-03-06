package tests;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import base.BaseTest;
import pages.AccountCreatedPage;
import pages.AccountInfoPage;
import pages.DeleteAccountPage;
import pages.HomePage;
import pages.SignupLoginPage;

public class LoginUserWithCorrectCredentials extends BaseTest{
    @Before
    public void registerUser(){
        HomePage homePage=new HomePage(driver);
        SignupLoginPage signupLoginPage=new SignupLoginPage(driver);
        AccountInfoPage accountInfoPage=new AccountInfoPage(driver);
        AccountCreatedPage accountCreatedPage=new AccountCreatedPage(driver);

        homePage.clickSignup();
        signupLoginPage.enterDetails();
        signupLoginPage.clickSignup();
        accountInfoPage.enterDetails1();
        accountInfoPage.clickCheckBox1();
        accountInfoPage.clickCheckBox2();
        accountInfoPage.enterDetails2();
        accountInfoPage.clickCreateAccountBtn();
        accountCreatedPage.clickContinue();
        homePage.clickLogoutBtn();
        signupLoginPage.clickHomeBtn();
    }

    @Test
    public void loginUserWithCorrectCredentials(){
        HomePage homePage=new HomePage(driver);
        SignupLoginPage signupLoginPage=new SignupLoginPage(driver);
        DeleteAccountPage deleteAccountPage=new DeleteAccountPage(driver);

        // Prerequsite: User should been registered and should be logged out
        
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

        test.info("Click 'Delete Account' button");
        homePage.clickDeleteBtn();

        test.info("Verify that 'ACCOUNT DELETED!' is visible");
        Assert.assertTrue(deleteAccountPage.isAccountDeleted());
        test.pass("'ACCOUNT DELETED!' is visible");

        deleteAccountPage.clickContinue();
    }
}
