package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class SignupLoginPage extends BasePage{

    public SignupLoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h2[text()='New User Signup!']")
    WebElement signupText;

    @FindBy(xpath = "//input[contains(@name,'name')]")
    WebElement nameField;

    @FindBy(xpath = "//input[@data-qa='signup-email']")
    WebElement emailField;

    @FindBy(xpath = "//button[text()='Signup']")
    WebElement signupBtn;

    @FindBy(xpath = "//h2[text()='Login to your account']")
    WebElement loginText;

    @FindBy(xpath = "//input[@data-qa='login-email']")
    WebElement emailLoginField;

    @FindBy(xpath = "//input[@placeholder='Password']")
    WebElement passLoginField;

    @FindBy(xpath = "//button[text()='Login']")
    WebElement loginBtn;

    @FindBy(xpath = "//p[text()='Your email or password is incorrect!']")
    WebElement incorrectCredMsg;

    @FindBy(xpath = "//p[text()='Email Address already exist!']")
    WebElement emailAlreadyMsg;

    @FindBy(xpath = "//i[@class='fa fa-home']")
    WebElement homeBtn;

    public boolean isSignupVisible(){
        waitForVisibility(signupText);
        return signupText.isDisplayed();
    }

    public void enterDetails(){
        type(nameField, "Admin");
        type(emailField, "real.admin28@gmail.com");
    }

    public void clickSignup(){
        click(signupBtn);
    }

    public boolean isLoginVisible(){
        waitForVisibility(loginText);
        return loginText.isDisplayed();
    }

    public void enterLoginDetails(){
        type(emailLoginField, "real.admin28@gmail.com");
        type(passLoginField, "admin123");
    }

    public void clickLogin(){
        click(loginBtn);
    }

    public void enterIncorrectLoginDetails(){
        type(emailLoginField, "fake.admin28@gmail.com");
        type(passLoginField, "admin123");
    }

    public boolean isIncorrectCredMsgVisble(){
        waitForVisibility(incorrectCredMsg);
        return incorrectCredMsg.isDisplayed();
    }

    public boolean isEmailAlreadyExists(){
        waitForVisibility(emailAlreadyMsg);
        return emailAlreadyMsg.isDisplayed();
    } 

    public void clickHomeBtn(){
        click(homeBtn);
    }
}
