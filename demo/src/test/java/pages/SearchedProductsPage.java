package pages;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import base.BasePage;

public class SearchedProductsPage extends BasePage{

    public SearchedProductsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h2[@class='title text-center']")
    WebElement searchedText;

    @FindBy(xpath = "//div[@class='productinfo text-center']/p")
    List<WebElement> searchedProducts;

    public boolean isSearchedProductsTextVisible(){
        waitForVisibility(searchedText);
        return searchedText.isDisplayed();
    }

    public boolean verifySearchedProductsVisible(String expectedText) {

        if (searchedProducts.size() == 0) {
            return false;
        }

        for (WebElement product : searchedProducts) {
            if (!product.getText().toLowerCase()
                    .contains(expectedText.toLowerCase())) {
                return false;
            }
        }

        return true;
    }
}
