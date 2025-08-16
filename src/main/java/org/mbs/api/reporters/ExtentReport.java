package org.mbs.api.reporters;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import org.mbs.common.constants.FrameworkConstants;
import org.mbs.common.enums.DateTimeFormatFor;
import org.mbs.common.utils.DateUtils;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public final class ExtentReport {
    private ExtentReport(){}
    private static ExtentReports extent;
    private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();
    private static ThreadLocal<ExtentTest> childTest = new ThreadLocal<>();

    public static void initExtentReport(String suiteName){
        try {
            extent = new ExtentReports();
            String reportFolder = DateUtils.getCurrentDate();
            Files.createDirectories(Path.of(FrameworkConstants.getApiReportFolderPath()+reportFolder));
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(FrameworkConstants.getApiReportFolderPath()
                    +reportFolder+"/"+suiteName+"_"
                    +DateUtils.getCurrentDateTime(DateTimeFormatFor.FILE_NAME)+".html");
            sparkReporter.loadXMLConfig(FrameworkConstants.getApiReportConfigFilePath());
            extent.attachReporter(sparkReporter);
        } catch(IOException e){
            System.out.println("Exception occurred while Creating Extent Report Folder: "+e.getMessage());
        } catch(Exception e){
            System.out.println("Exception occurred while initializing Extent Report: "+e.getMessage());
        }
    }

    public static synchronized void createTest(String testName){
        test.set(extent.createTest(testName));
    }

    public static ExtentTest getTest(){
        return test.get();
    }

    public static void createChildTest(String childTestName){
        childTest.set(getTest().createNode(childTestName));
    }

    public static ExtentTest getChildTest(){
        return childTest.get();
    }

    public static void flushReport(){
        extent.flush();
    }

}