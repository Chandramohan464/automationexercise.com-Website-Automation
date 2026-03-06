package tests;

import org.junit.Test;

import base.BaseTest;
import pages.AccountCreatedPage;
import pages.AccountInfoPage;
import pages.DeleteAccountPage;
import pages.HomePage;
import pages.SignupLoginPage;
import org.junit.Assert;

public class RegisterUser extends BaseTest{
    @Test
    public void registerUser(){
        HomePage homePage=new HomePage(driver);
        SignupLoginPage signupLoginPage=new SignupLoginPage(driver);
        AccountInfoPage accountInfoPage=new AccountInfoPage(driver);
        AccountCreatedPage accountCreatedPage=new AccountCreatedPage(driver);
        DeleteAccountPage deleteAccountPage=new DeleteAccountPage(driver);

        // Prerequsite: User should not been registered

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

        test.info("Verify that 'ENTER ACCOUNT INFORMATION' is visible");
        Assert.assertTrue(accountInfoPage.isAccountInfoPageVisible());
        test.pass("'ENTER ACCOUNT INFORMATION' is visible");

        test.info("Fill details: Title, Name, Email, Password, Date of birth");
        accountInfoPage.enterDetails1();

        test.info("Select checkbox 'Sign up for our newsletter!'");
        accountInfoPage.clickCheckBox1();

        test.info("Select checkbox 'Receive special offers from our partners!'");
        accountInfoPage.clickCheckBox2();

        test.info("Fill details: First name, Last name, Company, Address, Address2, Country, State, City, Zipcode, Mobile Number");
        accountInfoPage.enterDetails2();

        test.info("Click 'Create Account button'");
        accountInfoPage.clickCreateAccountBtn();

        test.info("Verify that 'ACCOUNT CREATED!' is visible");
        Assert.assertTrue(accountCreatedPage.isAccountCreated());
        test.pass("'ACCOUNT CREATED!' is visible");

        test.info("Click 'Continue' button");
        accountCreatedPage.clickContinue();

        test.info("Verify that 'Logged in as username' is visible");
        Assert.assertTrue(homePage.isLoggedIn());
        test.pass("'Logged in as username' is visible");

        test.info("Click 'Delete Account' button");
        homePage.clickDeleteBtn();

        test.info("Verify that 'ACCOUNT DELETED!' is visible and click 'Continue' button");
        Assert.assertTrue(deleteAccountPage.isAccountDeleted());
        test.pass("'ACCOUNT DELETED!' is visible and click 'Continue' button");
        deleteAccountPage.clickContinue();
    }
}
