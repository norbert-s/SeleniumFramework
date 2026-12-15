package pageObjectClasses.pageobjects.practice;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import pageObjectClasses.abstracts.PageObjectGenericMethodsImpl;

import java.util.List;

public class ShoppingCartPage extends PageObjectGenericMethodsImpl {
    public ShoppingCartPage(WebDriver driver) {
        super(driver);
    }

    public ShoppingCartPage waitUntilLoaded() {
        waitForElementToBePresent(PracticeStoreLocators.CART_PRODUCT_NAMES);
        return this;
    }

    public List<String> getProductNames() {
        return driver.findElements(PracticeStoreLocators.CART_PRODUCT_NAMES).stream()
                .map(WebElement::getText)
                .map(String::trim)
                .toList();
    }

    public String getCartQuantity() {
        return fluentWaitWithExpectedConditionToReturnText(PracticeStoreLocators.CART_QUANTITY_BADGE).trim();
    }

    public String getCartTotal() {
        return fluentWaitWithExpectedConditionToReturnText(PracticeStoreLocators.CART_TOTAL).trim();
    }
}
