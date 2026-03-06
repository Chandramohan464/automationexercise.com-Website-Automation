package tests;

import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import base.BaseTest;
import pages.AccountCreatedPage;
import pages.AccountInfoPage;
import pages.HomePage;
import pages.SignupLoginPage;

public class RegisterUserWithExistingEmail extends BaseTest{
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
    public void registerUserWithExistingEmail(){
        HomePage homePage=new HomePage(driver);
        SignupLoginPage signupLoginPage=new SignupLoginPage(driver);

        // Prerequsite: User should been registered

        test.info("Verify that home page is visible successfully");
        Assert.assertTrue(homePage.isLoggedInVisible());
        test.pass("Home page is visible successfully");

        test.info("Click on 'Signup / Login' button");
        homePage.clickSignup();

        test.info("Verify 'New User Signup!' is visible");
        Assert.assertTrue(signupLoginPage.isSignupVisible());
        test.pass("'New User Signup!' is visible");

        test.info("Enter name and email address");
        signupLoginPage.enterDetails();

        test.info("Click 'Signup' button");
        signupLoginPage.clickSignup();

        test.info("Verify error 'Email Address already exist!' is visible");
        Assert.assertTrue(signupLoginPage.isEmailAlreadyExists());
        test.pass("'Email Address already exist!' is visible");
    }
}
