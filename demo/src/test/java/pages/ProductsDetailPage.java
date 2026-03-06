package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class ProductsDetailPage extends BasePage{

    public ProductsDetailPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h2[text()='Blue Top']")
    WebElement productName;

    @FindBy(xpath = "//p[text()='Category: Women > Tops']")
    WebElement category;

    @FindBy(xpath = "//span[text()='Rs. 500']")
    WebElement price;

    @FindBy(xpath = "//b[text()='Availability:']")
    WebElement availability;

    @FindBy(xpath = "//b[text()='Condition:']")
    WebElement condition;

    @FindBy(xpath = "//b[text()='Brand:']")
    WebElement brand;

    public boolean isInProductDetailPage(){
        waitForVisibility(productName);
        return productName.isDisplayed();
    }

    public boolean isProductNameVisible(){
        waitForVisibility(productName);
        return productName.isDisplayed();
    }
    public boolean isCategoryVisible(){
        waitForVisibility(category);
        return category.isDisplayed();
    }

    public boolean isPriceVisible(){
        waitForVisibility(price);
        return price.isDisplayed();
    }

    public boolean isAvailabilityVisible(){
        waitForVisibility(availability);
        return availability.isDisplayed();
    }

    public boolean isConditionVisible(){
        waitForVisibility(condition);
        return condition.isDisplayed();
    }

    public boolean isBrandVisible(){
        waitForVisibility(brand);
        return brand.isDisplayed();
    }
}
