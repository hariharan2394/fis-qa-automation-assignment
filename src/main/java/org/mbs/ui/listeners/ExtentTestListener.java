package org.mbs.ui.listeners;

import lombok.SneakyThrows;
import org.apache.commons.lang3.StringUtils;
import org.mbs.ui.reporters.ExtentLogger;
import org.mbs.ui.reporters.ExtentReport;
import org.testng.*;

public class ExtentTestListener implements ISuiteListener, ITestListener {
    @Override
    public void onStart(ISuite suite) {
        ExtentReport.initExtentReport(suite.getName());
    }

    @Override
    public void onFinish(ISuite suite) {
        ExtentReport.flushReport();
    }

    @Override
    public void onStart(ITestContext context) {
        ExtentReport.createTest(context.getCurrentXmlTest().getName());
    }

    @Override
    public void onTestStart(ITestResult result) {
        ExtentReport.createChildTest(StringUtils.capitalize(result.getName())
                .replaceAll("(.)([A-Z])", "$1 $2"));
    }

    @Override
    public void onTestSuccess(ITestResult result) {
        ExtentLogger.logPass("Test Passed");
        ExtentLogger.attachScreenshot("Pass_"+result.getName());
    }

    @SneakyThrows
    @Override
    public void onTestFailure(ITestResult result) {
        ExtentLogger.logFail("Test Failed with error: " + result.getThrowable().getMessage());
        ExtentLogger.attachScreenshot("Fail_"+result.getName());
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        ExtentLogger.logSkip("Skipped test: " + result.getName());
    }
}