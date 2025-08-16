package org.mbs.ui.utils;

import org.mbs.common.enums.DateTimeFormatFor;
import org.mbs.common.utils.DateUtils;
import org.mbs.common.constants.FrameworkConstants;
import org.mbs.ui.driver.DriverManager;
import org.mbs.ui.reporters.ExtentLogger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

public class LogUtils {

    public static void logStep(String message){
        ExtentLogger.logInfo(message);
    }

    public static String takeScreenshot(String screenshotName) {
        try {
            File srcFile = ((TakesScreenshot) DriverManager.getDriver()).getScreenshotAs(OutputType.FILE);

            String reportFolderPath = FrameworkConstants.getUiReportFolderPath()+DateUtils.getCurrentDate();
            String screenshotFolderPath = reportFolderPath+"/"+DateUtils.getCurrentDateTime(DateTimeFormatFor.FILE_NAME);
            Files.createDirectories(Paths.get(screenshotFolderPath));

            Path screenshotFilePath = Paths.get(screenshotFolderPath + "/" + screenshotName + "_" +
                    DateUtils.getCurrentDateTime(DateTimeFormatFor.UNIQUE_NO) + ".png");
            Files.copy(srcFile.toPath(), screenshotFilePath);

            Path screenshotFileRelativePath = Paths.get(reportFolderPath).relativize(screenshotFilePath);
            return screenshotFileRelativePath.toString();
        } catch (IOException e) {
            throw new RuntimeException("Exception occurred while taking screenshot: " + e.getMessage() + " " + e);
        }
    }
}