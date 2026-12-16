package pageObjectClasses.pageobjects.practice;

import org.openqa.selenium.By;

public final class PracticeStoreLocators {
    public static final By SEARCH_QUERY = By.cssSelector("[data-test='search-query']");
    public static final By SEARCH_SUBMIT = By.cssSelector("[data-test='search-submit']");
    public static final By SEARCH_TERM = By.cssSelector("[data-test='search-term']");
    public static final By SEARCH_RESULT_SUMMARY = By.cssSelector("[data-test='search-result-count']");
    public static final By SEARCH_RESULTS = By.cssSelector("a.card");
    public static final By SEARCH_EMPTY_STATE = By.cssSelector("[data-test='no-results']");
    public static final By PRODUCT_HEADING = By.cssSelector("h1");
    public static final By ADD_TO_CART = By.cssSelector("[data-test='add-to-cart']");
    public static final By CART_LINK = By.cssSelector("[data-test='nav-cart']");
    public static final By CART_QUANTITY_BADGE = By.cssSelector("[data-test='cart-quantity']");
    public static final By CART_PRODUCT_NAMES = By.cssSelector("[data-test='product-title']");
    public static final By CART_TOTAL = By.cssSelector("[data-test='cart-total']");

    private PracticeStoreLocators() {
    }
}
