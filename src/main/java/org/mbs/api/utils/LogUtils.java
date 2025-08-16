package org.mbs.api.utils;

import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import org.mbs.api.reporters.ExtentLogger;

public class LogUtils {

    public static void logStep(String message){
        ExtentLogger.logInfo(message);
    }

    public static void logRequest(RequestSpecification request){
        ExtentLogger.logRequest(request);
    }

    public static void logResponse(Response response){
        ExtentLogger.logResponse(response);
    }
}