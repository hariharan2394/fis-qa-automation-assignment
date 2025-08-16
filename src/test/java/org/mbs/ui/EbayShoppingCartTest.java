package org.mbs.ui;

import org.assertj.core.api.SoftAssertions;
import org.mbs.ui.driver.DriverManager;
import org.mbs.ui.factories.WaitFactory;
import org.mbs.ui.pages.HomePage;
import org.mbs.ui.pages.ProductDetailsPage;
import org.mbs.ui.pages.SearchResultsPage;
import org.mbs.ui.utils.LogUtils;
import org.testng.annotations.Test;
import java.util.Map;

public class EbayShoppingCartTest extends BaseTest {
    @Test
    public void ebayMiniShoppingCartTestForBook(){
        HomePage homePage = new HomePage();

        // Search Book
        SearchResultsPage searchResultsPage = homePage.enterProductToSearch("Book")
                .clickSearch();

        // Get current Browser tab to later compare against the newly Opened tab and switch to it
        String currentWindow = DriverManager.getDriver().getWindowHandle();

        // Storing the First Book Title from the Search Results and Qty as 1
        String expectedFirstProductTitle = searchResultsPage.getFirstProductTitle();
        String expectedQty = "1";

        // Click the First Book link and wait for new Browser tab to open
        ProductDetailsPage productDetailsPage = searchResultsPage.clickFirstProductLink();
        WaitFactory.performWaitForNoOfWindows(2);

        // Switch to new Browser tab
        for(String w: DriverManager.getDriver().getWindowHandles()){
            if(!w.equals(currentWindow)){
                DriverManager.getDriver().switchTo().window(w);
                break;
            }
        }
        LogUtils.logStep("Switched to newly opened Browser tab");

        // Select the Book details, add to cart and get the Item Count in the Mini Shopping Cart for verifying later
        String miniShoppingCartItemCount = productDetailsPage.selectProductTitleIfAvailable()
                .clickAddToCart()
                .closeAddToCartPopup()
                .getMiniShoppingCartItemCount();

        // Verify the Mini Shopping Cart has only 1 Item in total
        SoftAssertions softAssert = new SoftAssertions();
        softAssert.assertThat(miniShoppingCartItemCount)
                .as("Mini Shopping Cart Items Count is Incorrect").isEqualTo(expectedQty);

        // Verify the only Item details - Product Title and Qty to match with Expected
        Map<String, String> item1Details = productDetailsPage.hoverMiniShoppingCartAndGetItem1Details();
        softAssert.assertThat(item1Details.get("title"))
                .as("Item 1 Title is Incorrect").isEqualToIgnoringCase(expectedFirstProductTitle);
        softAssert.assertThat(item1Details.get("qty"))
                .as("Item 1 Qty is Incorrect").isEqualTo(expectedQty);
        softAssert.assertAll();
        LogUtils.logStep("Verified the Mini Shopping Cart Item Count and the 1st Item details");
    }
}