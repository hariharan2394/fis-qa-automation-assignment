package org.mbs.ui.driver;

import java.util.EnumMap;
import java.util.Map;
import java.util.Objects;
import java.util.function.Supplier;
import org.mbs.ui.enums.BrowserType;
import org.mbs.common.enums.ConfigProperties;
import org.mbs.common.utils.PropertyUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public final class Driver {
	
	private Driver() {}
	
	private static final Supplier<WebDriver> CHROME = ChromeDriver::new;
	private static final Supplier<WebDriver> FIREFOX = FirefoxDriver::new;
	private static final Supplier<WebDriver> EDGE = EdgeDriver::new;
	private static final Map<BrowserType, Supplier<WebDriver>> MAP = new EnumMap<>(BrowserType.class);
	
	static {
		MAP.put(BrowserType.CHROME, CHROME);
		MAP.put(BrowserType.FIREFOX, FIREFOX);
		MAP.put(BrowserType.EDGE, EDGE);
	}
	
	public static void initDriver(BrowserType browser) throws Exception {
		if(Objects.isNull(DriverManager.getDriver())) {
			DriverManager.setDriver(MAP.get(browser).get());
			DriverManager.getDriver().get(PropertyUtils.getProperty(ConfigProperties.URL));
		}
	}
	
	public static void quitDriver() {
		if(Objects.nonNull(DriverManager.getDriver())) {
			DriverManager.getDriver().quit();
			DriverManager.unload();
		}
	}
}