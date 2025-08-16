package org.mbs.ui.pages;

import org.mbs.ui.enums.WaitStrategy;
import org.openqa.selenium.By;
import java.util.Map;

public class ProductDetailsPage extends BasePage {

    By ddlTitleSelection = By.cssSelector("div#mainContent button.listbox-button__control");
    By ddlOption1TitleSelection = By.xpath("(//div[@id='mainContent']//div[@role='option' and not(@aria-disabled)])[2]/span[@class='listbox__value']");
    By btnAddToCart = By.id("atcBtn_btn_1");
    By addToCartPopup_btnSeeInCart = By.xpath("//div[@data-testid='ux-overlay']//span[text()='See in cart']");
    By addToCartPopup_btnClose = By.cssSelector("button[aria-label='Close overlay']");

    // Mini Shopping Cart
    By badgeMiniShoppingCartItemCount = By.cssSelector("span.gh-cart__icon>span");
    By miniShoppingCart_item1 = By.cssSelector("div.gh-item__card:nth-child(1)");
    By miniShoppingCart_itemTitle = By.cssSelector("div.gh-info__title>span");
    By miniShoppingCart_itemQty = By.cssSelector("div.gh-info__row--quantity>span:nth-child(3)");

    public ProductDetailsPage selectProductTitleIfAvailable(){
        wait(btnAddToCart, WaitStrategy.CLICKABLE);
        if(isDisplayed(ddlTitleSelection)){
            click(ddlTitleSelection, WaitStrategy.CLICKABLE, "Clicked Title Selection drop-down");
            click(ddlOption1TitleSelection, WaitStrategy.CLICKABLE, "Title Selection - Clicked 1st enabled option");
        }
        return this;
    }

    public ProductDetailsPage clickAddToCart() {
        click(btnAddToCart, WaitStrategy.NONE, "Clicked 'Add to Cart'");
        return this;
    }

    public ProductDetailsPage closeAddToCartPopup() {
        wait(addToCartPopup_btnSeeInCart, WaitStrategy.CLICKABLE);
        click(addToCartPopup_btnClose, WaitStrategy.CLICKABLE, "Clicked X in Add to Cart Pop-up");
        return this;
    }

    public String getMiniShoppingCartItemCount() {
        scrollToTopOfPage();
        return getText(badgeMiniShoppingCartItemCount, WaitStrategy.CLICKABLE, "Retrieved Items Count in Mini Cart");
    }

    public Map<String, String> hoverMiniShoppingCartAndGetItem1Details() {
        hover(badgeMiniShoppingCartItemCount, WaitStrategy.CLICKABLE, "Hovered the Mini Cart icon");
        String productTitle = getTextFromSubElement(miniShoppingCart_item1, miniShoppingCart_itemTitle, WaitStrategy.VISIBLE, "Mini Cart - Retrieved the 1st Item Title");
        String productQty = getTextFromSubElement(miniShoppingCart_item1, miniShoppingCart_itemQty, WaitStrategy.VISIBLE, "Mini Cart - Retrieved the 1st Item Qty");
        return Map.of("title", productTitle, "qty", productQty);
    }

}