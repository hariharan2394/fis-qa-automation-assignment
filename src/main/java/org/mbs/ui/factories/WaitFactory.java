package org.mbs.ui.factories;

import org.mbs.ui.driver.DriverManager;
import org.mbs.ui.enums.WaitStrategy;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Wait;

public final class WaitFactory {

	private WaitFactory() {}

	public static WebElement performWait(By by, WaitStrategy waitStrategy) {
		WebElement element = null;
        Wait<WebDriver> wait = WaitManager.getWait();

		switch (waitStrategy) {
		case VISIBLE:
			element = wait.until(ExpectedConditions.visibilityOfElementLocated(by));
			break;
		case CLICKABLE:
			element = wait.until(ExpectedConditions.elementToBeClickable(by));
			break;
		case NONE:
			element = DriverManager.getDriver().findElement(by);
		}
		return element;
	}

    public static WebElement performWaitForNestedElement(WebElement parent, By childBy, WaitStrategy waitStrategy) {
        WebElement element = null;
        Wait<WebDriver> wait = WaitManager.getWait();

        switch (waitStrategy) {
            case VISIBLE:
                element = wait.until(ExpectedConditions.visibilityOfNestedElementsLocatedBy(parent, childBy)).get(0);
                break;
            case NONE:
                element = parent.findElement(childBy);
        }
        return element;
    }

    public static void performWaitForNoOfWindows(int count) {
        Wait<WebDriver> wait = WaitManager.getWait();
        wait.until(dr-> dr.getWindowHandles().size()==count);
    }

}