package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class AccountInfoPage extends BasePage{

    public AccountInfoPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//b[text()='Enter Account Information']")
    WebElement infoText;

    @FindBy(xpath = "//input[@id='id_gender1']")
    WebElement gender1Btn;

    @FindBy(xpath = "//input[@id='password']")
    WebElement passField;

    @FindBy(xpath = "//select[@id='days']")
    WebElement dayDropDown;

    @FindBy(xpath = "//select[@id='months']")
    WebElement monthDropDown;

    @FindBy(xpath = "//select[@id='years']")
    WebElement yearDropDown;

    @FindBy(xpath = "//label[text()='Sign up for our newsletter!']")
    WebElement newsCheck;

    @FindBy(xpath = "//label[text()='Receive special offers from our partners!']")
    WebElement offersCheck;

    @FindBy(xpath = "//input[@id='first_name']")
    WebElement firstName;

    @FindBy(xpath = "//input[@id='last_name']")
    WebElement lastName;

    @FindBy(xpath = "//input[@id='company']")
    WebElement company;

    @FindBy(xpath = "//input[@id='address1']")
    WebElement address1;

    @FindBy(xpath = "//input[@id='address2']")
    WebElement address2;

    @FindBy(xpath = "//select[@id='country']")
    WebElement countryDropDown;

    @FindBy(xpath = "//input[@id='state']")
    WebElement state;

    @FindBy(xpath = "//input[@id='city']")
    WebElement city;

    @FindBy(xpath = "//input[@id='zipcode']")
    WebElement zipCode;

    @FindBy(xpath = "//input[@id='mobile_number']")
    WebElement mobileNum;

    @FindBy(xpath = "//button[text()='Create Account']")
    WebElement createAccountBtn;

    public boolean isAccountInfoPageVisible(){
        waitForVisibility(infoText);
        return infoText.isDisplayed();
    }

    public void enterDetails1(){
        click(gender1Btn);
        type(passField, "admin123");
        selectDropDown(dayDropDown, "31");
        selectDropDown(monthDropDown, "October");
        selectDropDown(yearDropDown, "2001");
    }

    public void clickCheckBox1(){
        click(newsCheck);
    }

    public void clickCheckBox2(){
        click(offersCheck);
    }

    public void enterDetails2(){
        type(firstName, "Admin");
        type(lastName, "Admin");
        type(company, "Extreme-X");
        type(address1, "Bengaluru");
        type(address2, "Dharwad");
        selectDropDown(countryDropDown, "India");
        type(state, "Karnataka");
        type(city, "Bengaluru");
        type(zipCode, "580065");
        type(mobileNum, "9999999999");
    }

    public void clickCreateAccountBtn(){
        click(createAccountBtn);
    }
}
