package org.mbs.ui.reporters;

import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import org.mbs.common.enums.DateTimeFormatFor;
import org.mbs.common.utils.DateUtils;
import org.mbs.ui.utils.LogUtils;

public final class ExtentLogger {
    private ExtentLogger() {};

    public static void logInfo(String message){
        ExtentReport.getChildTest().info(message);
        System.out.println(DateUtils.getCurrentDateTime(DateTimeFormatFor.LOGGING)+" INFO: "+message);
    }

    public static void logPass(String message){
        ExtentReport.getChildTest().pass(MarkupHelper.createLabel(message,ExtentColor.GREEN));
        System.out.println(DateUtils.getCurrentDateTime(DateTimeFormatFor.LOGGING)+" PASS: "+message);
    }

    public static void logFail(String message){
        ExtentReport.getChildTest().fail(MarkupHelper.createLabel(message, ExtentColor.RED));
        System.out.println(DateUtils.getCurrentDateTime(DateTimeFormatFor.LOGGING)+" FAIL: "+message);
    }

    public static void logSkip(String message) {
        ExtentReport.getChildTest().skip(MarkupHelper.createLabel(message, ExtentColor.AMBER));
        System.out.println(DateUtils.getCurrentDateTime(DateTimeFormatFor.LOGGING) + " SKIP: " + message);
    }

    public static void attachScreenshot(String screenshotName){
        ExtentReport.getChildTest().addMedia(MediaEntityBuilder.createScreenCaptureFromPath(LogUtils.takeScreenshot(screenshotName)).build());
    }
}