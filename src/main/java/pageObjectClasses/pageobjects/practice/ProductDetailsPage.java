package pageObjectClasses.pageobjects.practice;

import org.openqa.selenium.WebDriver;
import pageObjectClasses.abstracts.PageObjectGenericMethodsImpl;

public class ProductDetailsPage extends PageObjectGenericMethodsImpl {
    public ProductDetailsPage(WebDriver driver) {
        super(driver);
    }

    public ProductDetailsPage waitUntilLoaded() {
        waitForElementToBePresent(PracticeStoreLocators.ADD_TO_CART);
        waitForElementToBePresent(PracticeStoreLocators.PRODUCT_HEADING);
        return this;
    }

    public String getProductName() {
        return fluentWaitWithExpectedConditionToReturnText(PracticeStoreLocators.PRODUCT_HEADING).trim();
    }

    public ProductDetailsPage addToCart() {
        waitForAndClick(PracticeStoreLocators.ADD_TO_CART);
        return this;
    }

    public ShoppingCartPage openCart() {
        waitForAndClick(PracticeStoreLocators.CART_LINK);
        return new ShoppingCartPage(driver).waitUntilLoaded();
    }
}
