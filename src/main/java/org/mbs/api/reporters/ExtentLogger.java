package org.mbs.api.reporters;

import com.aventstack.extentreports.markuputils.CodeLanguage;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import io.restassured.specification.QueryableRequestSpecification;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.SpecificationQuerier;
import io.restassured.response.Response;
import org.mbs.common.constants.FrameworkConstants;
import org.mbs.common.enums.DateTimeFormatFor;
import org.mbs.common.utils.DateUtils;

import java.util.HashMap;

public final class ExtentLogger {
    private ExtentLogger() {};
    private static ThreadLocal<HashMap<String,String>> requestHeaders = ThreadLocal.withInitial(HashMap::new);
    private static ThreadLocal<HashMap<String,String>> responseHeaders = ThreadLocal.withInitial(HashMap::new);

    public static void logInfo(String message){
        ExtentReport.getChildTest().info(message);
        System.out.println(DateUtils.getCurrentDateTime(DateTimeFormatFor.LOGGING)+" INFO: "+message);
    }

    public static void logRequest(RequestSpecification requestSpecification) {
        requestHeaders.remove();
        QueryableRequestSpecification query = SpecificationQuerier.query(requestSpecification);
        String httpMethod = query.getMethod();
        String requestUrl = query.getURI();

        ExtentReport.getChildTest().info(httpMethod+" - Request URL: " + requestUrl);
        System.out.println(DateUtils.getCurrentDateTime(DateTimeFormatFor.LOGGING)+" INFO: "+httpMethod+" - Request URL: " + requestUrl);

        query.getHeaders().asList().forEach(header -> {
            boolean isBlackListed = false;
            for (String blHeader : FrameworkConstants.getApiBlackListedHeaders()) {
                if (header.getName().equalsIgnoreCase(blHeader)) {
                    requestHeaders.get().put(header.getName(), " [ Hidden ] ");
                    isBlackListed = true;
                    break;
                }
            }
            if(isBlackListed == false){
                requestHeaders.get().put(header.getName(), header.getValue());
            }
        });

        ExtentReport.getChildTest().info("Request Headers: ").info(MarkupHelper.createUnorderedList(requestHeaders.get()));
        System.out.println(DateUtils.getCurrentDateTime(DateTimeFormatFor.LOGGING)+" INFO: Request Headers:");
        requestHeaders.get().forEach((key,value) -> System.out.println("    "+key+": "+value));
    }

    public static void logResponse(Response response){
        responseHeaders.remove();
        response.getHeaders().asList().forEach(header -> responseHeaders.get().put(header.getName(), header.getValue()));

        ExtentReport.getChildTest().info("Response Header: ").info(MarkupHelper.createUnorderedList(responseHeaders.get()));
        System.out.println(DateUtils.getCurrentDateTime(DateTimeFormatFor.LOGGING)+" INFO: Response Headers:");
        responseHeaders.get().forEach((key,value) -> System.out.println("    "+key+": "+value));

        String responseBody = response.asPrettyString();
        ExtentReport.getChildTest().info("Response Body: ").info(MarkupHelper.createCodeBlock(responseBody, CodeLanguage.JSON));
        System.out.println(DateUtils.getCurrentDateTime(DateTimeFormatFor.LOGGING)+" INFO: Response Body:\n"+responseBody);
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
}