package org.mbs.ui;

import org.mbs.common.enums.ConfigProperties;
import org.mbs.common.constants.FrameworkConstants;
import org.mbs.ui.driver.Driver;
import org.mbs.ui.driver.DriverManager;
import org.mbs.ui.enums.BrowserType;
import org.mbs.ui.factories.WaitManager;
import org.mbs.common.utils.PropertyUtils;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

public class BaseTest {

    @BeforeMethod
    protected void setup() throws Exception {
        Driver.initDriver(BrowserType.CHROME);
        DriverManager.getDriver().manage().window().maximize();
        WaitManager.setWait(DriverManager.getDriver(), FrameworkConstants.getWaitTime());
        DriverManager.getDriver().get(PropertyUtils.getProperty(ConfigProperties.URL));
    }

    @AfterMethod
    protected void teardown(){
        DriverManager.getDriver().quit();
        DriverManager.unload();
    }

}