package org.mbs.ui.pages;

import org.mbs.ui.enums.WaitStrategy;
import org.openqa.selenium.By;

public class SearchResultsPage extends BasePage {

    By linkBook1 = By.cssSelector("ul.srp-results>li:nth-child(1) div[role=heading]>span," +
            "ul.srp-results>li:nth-child(1) div.s-item__info span[role=heading]");

    public String getFirstProductTitle() {
        return getText(linkBook1, WaitStrategy.CLICKABLE, "Retrieved the 1st Product Title");
    }

    public ProductDetailsPage clickFirstProductLink() {
        click(linkBook1, WaitStrategy.NONE, "Clicked the 1st Product Link");
        return new ProductDetailsPage();
    }
}
