package pageObjectClasses.testclasses.practice;

import org.openqa.selenium.WebDriver;
import pageObjectClasses.pageobjects.practice.CatalogPage;
import pageObjectClasses.pageobjects.practice.ProductDetailsPage;
import utilityClasses.mapkeys.Maps;

import java.util.Objects;

public class ShoppingWorkflow {
    private final WebDriver driver;
    private final String baseUrl;

    public ShoppingWorkflow(WebDriver driver) {
        this(driver, Maps.getPracticeStoreBaseUrl());
    }

    public ShoppingWorkflow(WebDriver driver, String baseUrl) {
        this.driver = Objects.requireNonNull(driver, "WebDriver must not be null");
        this.baseUrl = Objects.requireNonNull(baseUrl, "Base URL must not be null");
        if (baseUrl.isBlank()) {
            throw new IllegalArgumentException("Base URL must not be blank");
        }
    }

    public CatalogPage search(String query) {
        return new CatalogPage(driver).open(baseUrl).search(query);
    }

    public ProductDetailsPage openFirstSearchResult(String query) {
        return search(query).openFirstProduct();
    }

}
