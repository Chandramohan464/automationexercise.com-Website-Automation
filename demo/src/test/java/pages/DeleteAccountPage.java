package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class DeleteAccountPage extends BasePage{

    public DeleteAccountPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//b[text()='Account Deleted!']")
    WebElement accountDeletedConfirmation;

    @FindBy(xpath = "//a[@class='btn btn-primary']")
    WebElement continueBtn;

    public boolean isAccountDeleted(){
        waitForVisibility(accountDeletedConfirmation);
        return accountDeletedConfirmation.isDisplayed();
    }

    public void clickContinue(){
        click(continueBtn);
    }
}
