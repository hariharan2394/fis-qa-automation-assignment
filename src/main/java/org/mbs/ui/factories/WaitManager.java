package org.mbs.ui.factories;

import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import java.time.Duration;

public final class WaitManager {

    private static final ThreadLocal<Wait<WebDriver>> wait = new ThreadLocal<>();

    private WaitManager() {}

    public static void setWait(WebDriver driver, Duration timeout) {
        wait.set(new FluentWait<>(driver)
                .withTimeout(timeout)
                .ignoring(NoSuchElementException.class)
                .ignoring(StaleElementReferenceException.class)
                .ignoring(ElementClickInterceptedException.class));
    }

    public static Wait<WebDriver> getWait() {
        return wait.get();
    }

    public static void unload() {
        wait.remove();
    }
}
