package org.mbs.ui.pages;

import org.mbs.ui.enums.WaitStrategy;
import org.openqa.selenium.By;

public final class HomePage extends BasePage {

    By txtBxSearchBy = By.id("gh-ac");
    By btnSearchBy = By.id("gh-search-btn");

    public HomePage enterProductToSearch(String productName){
        sendKeys(txtBxSearchBy, productName, WaitStrategy.CLICKABLE, "Entered Product Name in Search Box");
        return this;
    }

    public SearchResultsPage clickSearch(){
        click(btnSearchBy, WaitStrategy.NONE, "Clicked Search");
        return new SearchResultsPage();
    }
}