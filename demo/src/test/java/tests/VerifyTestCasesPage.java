package tests;

import org.junit.Assert;
import org.junit.Test;

import base.BaseTest;
import pages.HomePage;
import pages.TestCasesPage;

public class VerifyTestCasesPage extends BaseTest{
    @Test
    public void verifyTestCasesPage(){
        HomePage homePage=new HomePage(driver);
        TestCasesPage testCasesPage=new TestCasesPage(driver);

        test.info("Verify that home page is visible successfully");
        Assert.assertTrue(homePage.isLoggedInVisible());
        test.pass("Home page is visible successfully");

        test.info("Click on 'Test Cases' button");
        homePage.clickTestCasesBtn();

        test.info("Verify user is navigated to test cases page successfully");
        Assert.assertTrue(testCasesPage.isInTestCasesPage());
        test.pass("User is navigated to test cases page successfully");
    }
}
