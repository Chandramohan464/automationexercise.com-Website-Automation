package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class AccountCreatedPage extends BasePage{

    public AccountCreatedPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    @FindBy(xpath = "//b[text()='Account Created!']")
    WebElement accountCreatedText;

    @FindBy(xpath = "//a[@class='btn btn-primary']")
    WebElement continueBtn;

    public boolean isAccountCreated(){
        waitForVisibility(accountCreatedText);
        return accountCreatedText.isDisplayed();
    }

    public void clickContinue(){
        click(continueBtn);
    }
}
