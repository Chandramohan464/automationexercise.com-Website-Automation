package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class ContactUsPage extends BasePage{

    public ContactUsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h2[text()='Get In Touch']")
    WebElement getInTouchText;

    @FindBy(xpath = "//input[@placeholder='Name']")
    WebElement nameContactField;

    @FindBy(xpath = "//input[@placeholder='Email']")
    WebElement emailConatctField;

    @FindBy(xpath = "//input[@placeholder='Subject']")
    WebElement subjectContactField;

    @FindBy(xpath = "//textarea[@id='message']")
    WebElement messageContactField;

    @FindBy(xpath = "//input[@name='upload_file']")
    WebElement fileUploadBtn;

    @FindBy(xpath = "//input[@name='submit']")
    WebElement submitBtn;

    @FindBy(xpath = "//div[@class='status alert alert-success']")
    WebElement successMsg;

    @FindBy(xpath = "//span[text()=' Home']")
    WebElement homeBtn;

    public boolean isGetInTouchVisible(){
        waitForVisibility(getInTouchText);
        return getInTouchText.isDisplayed();
    }

    public void enterContactDetails(){
        type(nameContactField, "Admin");
        type(emailConatctField, "real.admin28@gmail.com");
        type(subjectContactField, "Automation Testing");
        type(messageContactField, "Hi, logged in as admin");
    }

    public void uploadFile(){
        fileUpload(fileUploadBtn, "\\src\\testData\\Sample.txt");
    }

    public void clickSubmit(){
        click(submitBtn);
    }

    public void clickOkButton(){
        handleOkAlert();
    }

    public boolean isSuccessMsgVisible(){
        waitForVisibility(successMsg);
        return successMsg.isDisplayed();
    }

    public void clickHomeBtn(){
        click(homeBtn);
    }
}
