package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class HomePage extends BasePage{

    public HomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[text()=' Signup / Login']")
    WebElement signupLoginBtn;

    @FindBy(xpath = "//img[@src='/static/images/home/logo.png']")
    WebElement loginPageImg;

    @FindBy(xpath = "//li[10]//a[1]")
    WebElement userNameConfirmation;

    @FindBy(xpath = "//a[text()=' Delete Account']")
    WebElement deleteAccountBtn;

    @FindBy(xpath = "//a[text()=' Logout']")
    WebElement logOutBtn;

    @FindBy(xpath = "//a[text()=' Contact us']")
    WebElement contactUsBtn;

    @FindBy(xpath = "//a[contains(text(),'Test Cases')]")
    WebElement testCasesBtn;

    @FindBy(xpath = "//a[@href='/products']")
    WebElement productsBtn;

    @FindBy(xpath = "//footer[@id='footer']")
    WebElement footer;

    @FindBy(xpath = "//h2[text()='Subscription']")
    WebElement subscriptionText;

    @FindBy(xpath = "//input[@id='susbscribe_email']")
    WebElement subscriptionEmailInput;

    @FindBy(xpath = "//i[@class='fa fa-arrow-circle-o-right']")
    WebElement subscriptionBtn;

    @FindBy(xpath = "//div[text()='You have been successfully subscribed!']")
    WebElement subscriptionMsg;

    public boolean isLoggedInVisible() {
        waitForVisibility(loginPageImg);
        return loginPageImg.isDisplayed();
    }

    public void clickSignup(){
        click(signupLoginBtn);
    }

    public boolean isLoggedIn(){
        waitForVisibility(userNameConfirmation);
        return userNameConfirmation.isDisplayed();
    }

    public void clickDeleteBtn(){
        click(deleteAccountBtn);
    }

    public void clickLogoutBtn(){
        click(logOutBtn);
    }

    public void clickContactUsBtn(){
        click(contactUsBtn);
    }

    public void clickTestCasesBtn(){
        click(testCasesBtn);
    }

    public void clickProductsBtn(){
        click(productsBtn);
    }

    public void scrollDownToFooter() {
        scrollToElement(footer);
    }

    public boolean isSubsciptionVisible(){
        waitForVisibility(subscriptionText);
        return subscriptionText.isDisplayed();
    }

    public void enterEmailForSubscription(){
        type(subscriptionEmailInput, "real.admin28@gmail.com");
        click(subscriptionBtn);
    }

    public boolean isSubscriptionDone(){
        waitForVisibility(subscriptionMsg);
        return subscriptionMsg.isDisplayed();
    }
}
