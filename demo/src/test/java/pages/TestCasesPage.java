package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class TestCasesPage extends BasePage{

    public TestCasesPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//b[text()='Test Cases']")
    WebElement testCasesText;

    public boolean isInTestCasesPage(){
        waitForVisibility(testCasesText);
        return testCasesText.isDisplayed();
    }
}
