package tests;

import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import pageObjectClasses.pageobjects.practice.CatalogPage;
import pageObjectClasses.pageobjects.practice.ProductDetailsPage;
import pageObjectClasses.pageobjects.practice.ShoppingCartPage;
import pageObjectClasses.testclasses.practice.ShoppingWorkflow;
import testdata.PracticeSearchCase;
import testdata.PracticeStoreDataProvider;
import testSetup.deviceSetup.base.DriverBaseClass;
import testSetup.deviceSetup.listeners.TestListener;
import utilityClasses.mapkeys.Maps;

import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

@Listeners(TestListener.class)
public class PracticeStoreTest extends DriverBaseClass {
    @Test(groups = {"smoke"}, dataProvider = "practiceSearchCases", dataProviderClass = PracticeStoreDataProvider.class)
    public void catalogSearchShowsConfiguredResults(PracticeSearchCase testCase) {
        CatalogPage catalog = new ShoppingWorkflow(getDriver()).search(testCase.query());

        assertEquals(catalog.hasResults(), testCase.resultsExpected(),
                "Unexpected catalog search result for dataset " + testCase.datasetId()
                        + ", actual summary: " + catalog.getSearchResultSummary());
    }

    @Test(groups = {"smoke"})
    public void productDetailsShowTheSelectedProductName() {
        ProductDetailsPage product = new ShoppingWorkflow(getDriver())
                .openFirstSearchResult(Maps.getPracticePurchaseSearchTerm());

        assertFalse(product.getProductName().isBlank(), "Expected product details to have a name");
    }

    @Test(groups = {"smoke"})
    public void addingProductToCartShowsTheSelectedProductAndTotal() {
        ProductDetailsPage product = new ShoppingWorkflow(getDriver())
                .openFirstSearchResult(Maps.getPracticePurchaseSearchTerm());
        String productName = product.getProductName();
        ShoppingCartPage cart = product.addToCart().openCart();

        assertTrue(cart.getProductNames().contains(productName),
                "Expected the cart to contain the selected product: " + productName);
        assertFalse(cart.getCartQuantity().isBlank(), "Expected the cart quantity badge to be populated");
        assertFalse(cart.getCartTotal().isBlank(), "Expected the cart total to be displayed");
    }
}
