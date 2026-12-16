package pageObjectClasses.pageobjects.practice;

import org.openqa.selenium.By;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebElement;
import pageObjectClasses.abstracts.PageObjectGenericMethodsImpl;
import org.openqa.selenium.WebDriver;

import java.util.Locale;
import java.util.regex.Pattern;

public class CatalogPage extends PageObjectGenericMethodsImpl {
    private static final By SEARCH_RESULTS = PracticeStoreLocators.SEARCH_RESULTS;
    private static final Pattern RESULT_SUMMARY_PATTERN = Pattern.compile(
            "(?i)^(\\d+)\\s+products? found.*");

    public CatalogPage(WebDriver driver) {
        super(driver);
    }

    public CatalogPage open(String baseUrl) {
        driver.get(baseUrl);
        waitForPageToLoadCompletely();
        waitForElementToBePresent(PracticeStoreLocators.SEARCH_QUERY);
        returnWait().until(currentDriver -> !currentDriver.findElements(SEARCH_RESULTS).isEmpty());
        return this;
    }

    public CatalogPage search(String query) {
        if (query == null || query.isBlank()) {
            throw new IllegalArgumentException("Search query must not be blank");
        }
        WebElement searchField = driver.findElement(PracticeStoreLocators.SEARCH_QUERY);
        searchField.clear();
        searchField.sendKeys(query);
        waitForAndClick(PracticeStoreLocators.SEARCH_SUBMIT);
        returnWait().until(currentDriver -> {
            try {
                String summary = currentDriver.findElement(PracticeStoreLocators.SEARCH_RESULT_SUMMARY)
                        .getText().trim();
                String displayedQuery = currentDriver.findElement(PracticeStoreLocators.SEARCH_TERM)
                        .getText().trim();
                if (!RESULT_SUMMARY_PATTERN.matcher(summary).matches()
                        || !displayedQuery.equalsIgnoreCase(query)
                        || !summary.toLowerCase(Locale.ROOT).contains(query.toLowerCase(Locale.ROOT))) {
                    return false;
                }
                int currentResultCount = getResultCount(summary);
                boolean emptyStateVisible = currentDriver.findElements(PracticeStoreLocators.SEARCH_EMPTY_STATE)
                        .stream().anyMatch(WebElement::isDisplayed);
                int currentCardCount = currentDriver.findElements(SEARCH_RESULTS).size();
                return (currentResultCount == 0 && emptyStateVisible)
                        || (currentResultCount > 0 && currentCardCount > 0);
            } catch (StaleElementReferenceException e) {
                return false;
            }
        });
        return this;
    }

    public boolean hasResults() {
        return getResultCount() > 0;
    }

    public boolean hasNoResults() {
        return getResultCount() == 0;
    }

    public String getSearchResultSummary() {
        return fluentWaitWithExpectedConditionToReturnText(PracticeStoreLocators.SEARCH_RESULT_SUMMARY).trim();
    }

    private int getResultCount() {
        return getResultCount(getSearchResultSummary());
    }

    private int getResultCount(String summary) {
        if (!RESULT_SUMMARY_PATTERN.matcher(summary).matches()) {
            throw new IllegalStateException("Unexpected search result summary: " + summary);
        }
        return Integer.parseInt(RESULT_SUMMARY_PATTERN.matcher(summary).replaceFirst("$1"));
    }

    public ProductDetailsPage openFirstProduct() {
        returnWait().until(currentDriver -> {
            try {
                WebElement firstProduct = currentDriver.findElement(SEARCH_RESULTS);
                if (!firstProduct.isDisplayed()) {
                    return false;
                }
                firstProduct.click();
                return true;
            } catch (StaleElementReferenceException e) {
                return false;
            }
        });
        return new ProductDetailsPage(driver).waitUntilLoaded();
    }
}
