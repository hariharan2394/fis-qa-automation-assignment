package org.mbs.ui.pages;

import org.mbs.ui.driver.DriverManager;
import org.mbs.ui.enums.WaitStrategy;
import org.mbs.ui.factories.WaitFactory;
import org.mbs.ui.utils.LogUtils;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;

public class BasePage {
	
	protected BasePage() {}

    protected void wait(By by, WaitStrategy waitStrategy) {
        WaitFactory.performWait(by, waitStrategy);
    }

	protected void click(By by, WaitStrategy waitStrategy, String logMessage) {
		WaitFactory.performWait(by, waitStrategy).click();
        LogUtils.logStep(logMessage);
	}
	
	protected void sendKeys(By by, String value, WaitStrategy waitStrategy, String logMessage) {
		WebElement txtBx = WaitFactory.performWait(by, waitStrategy);
        txtBx.clear();
        txtBx.sendKeys(value);
        LogUtils.logStep(logMessage+": "+value);
	}

    protected String getText(By by, WaitStrategy waitStrategy, String logMessage) {
        String text = WaitFactory.performWait(by, waitStrategy).getText().trim();
        LogUtils.logStep(logMessage+": "+text);
        return text;
    }

    protected String getTextFromSubElement(By parentBy, By childBy, WaitStrategy waitStrategy, String logMessage) {
        WebElement parentElement = WaitFactory.performWait(parentBy, waitStrategy);
        String text = WaitFactory.performWaitForNestedElement(parentElement, childBy, waitStrategy).getText().trim();
        LogUtils.logStep(logMessage+": "+text);
        return text;
    }

    protected void hover(By by, WaitStrategy waitStrategy, String logMessage) {
        WebElement element = WaitFactory.performWait(by, waitStrategy);
        Actions action = new Actions(DriverManager.getDriver());
        action.moveToElement(element).build().perform();
        LogUtils.logStep(logMessage);
    }

    protected boolean isDisplayed(By by){
        try{
            WebElement element = DriverManager.getDriver().findElement(by);
            return element.isDisplayed()?true:false;
        } catch(NoSuchElementException e){
            return false;
        }
    }

    protected void scrollToTopOfPage(){
        JavascriptExecutor js = (JavascriptExecutor) DriverManager.getDriver();
        js.executeScript("window.scrollTo(0,0);");
    }
}