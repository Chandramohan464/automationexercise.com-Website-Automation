package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class ProductsPage extends BasePage{

    public ProductsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h2[@class='title text-center']")
    WebElement allProductsText;

    @FindBy(xpath = "//a[@href='/product_details/1']")
    WebElement firstProduct;

    @FindBy(xpath = "//input[@id='search_product']")
    WebElement search;

    @FindBy(xpath = "//i[@class='fa fa-search']")
    WebElement searchBtn;

    public boolean isAllProductsVisble(){
        waitForVisibility(allProductsText);
        return allProductsText.isDisplayed();
    }

    public void clickOnFirstProduct(){
        hoverToElement(firstProduct);
        click(firstProduct);
    }

    public void enterProductInSearch(){
        type(search, "Blue");
        click(searchBtn);
    }
}
