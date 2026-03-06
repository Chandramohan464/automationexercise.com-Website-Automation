package base;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
    WebDriver driver;
    WebDriverWait wait;

    public BasePage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public void waitForVisibility(WebElement element) {
        wait.until(ExpectedConditions.visibilityOf(element));
    }

    public void click(WebElement element) {

        wait.until(ExpectedConditions.visibilityOf(element));

        ((JavascriptExecutor) driver)
                .executeScript("arguments[0].scrollIntoView({block:'center'});", element);

        try {
            wait.until(ExpectedConditions.elementToBeClickable(element));
            element.click();
        } catch (Exception e) {

            ((JavascriptExecutor) driver)
                    .executeScript("arguments[0].click();", element);
        }
    }

    public void type(WebElement element, String text) {
        waitForVisibility(element);
        element.sendKeys(text);
    }

    public void selectDropDown(WebElement element, String value){
        waitForVisibility(element);
        Select select=new Select(element);
        select.selectByVisibleText(value);
    }

    public void fileUpload(WebElement element, String path){
        waitForVisibility(element);

        String projectPath = System.getProperty("user.dir");

        String filePath = projectPath + path;

        element.sendKeys(filePath);
    }

    public void handleOkAlert(){
        Alert alert=driver.switchTo().alert();

        alert.accept();
    }

    public void hoverToElement(WebElement ele){
        waitForVisibility(ele);

        Actions actions=new Actions(driver);

        actions.moveToElement(ele).perform();
    }

    public void scrollToElement(WebElement element) {
        ((JavascriptExecutor) driver)
            .executeScript("arguments[0].scrollIntoView(true);", element);
    }
}
