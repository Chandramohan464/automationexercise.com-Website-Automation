package tests;

import org.junit.Assert;
import org.junit.Test;

import base.BaseTest;
import pages.ContactUsPage;
import pages.HomePage;

public class ContactUsForm extends BaseTest{
    @Test
    public void contactUsForm(){
        HomePage homePage=new HomePage(driver);
        ContactUsPage contactUsPage=new ContactUsPage(driver);

        test.info("Verify that home page is visible successfully");
        Assert.assertTrue(homePage.isLoggedInVisible());
        test.pass("Home page is visible successfully");

        test.info("Click on 'Contact Us' button");
        homePage.clickContactUsBtn();

        test.info("Verify 'GET IN TOUCH' is visible");
        Assert.assertTrue(contactUsPage.isGetInTouchVisible());
        test.pass("'GET IN TOUCH' is visible");

        test.info("Enter name, email, subject and message");
        contactUsPage.enterContactDetails();

        test.info("Upload file");
        contactUsPage.uploadFile();

        test.info("Click 'Submit' button");
        contactUsPage.clickSubmit();

        test.info("Click OK button");
        contactUsPage.clickOkButton();

        test.info("Verify success message 'Success! Your details have been submitted successfully.' is visible");
        Assert.assertTrue(contactUsPage.isSuccessMsgVisible());
        test.pass("'Success! Your details have been submitted successfully.' is visible");

        test.info("Click 'Home' button and verify that landed to home page successfully");
        contactUsPage.clickHomeBtn();
        Assert.assertTrue(homePage.isLoggedInVisible());
        test.pass("Home page is visible successfully");
    }
}
