package org.mbs.common.utils;

import org.mbs.common.enums.DateTimeFormatFor;
import java.text.SimpleDateFormat;
import java.util.Date;

public final class DateUtils {
    private DateUtils(){}

    public static String getCurrentDateTime(DateTimeFormatFor format){
        return switch(format) {
            case UNIQUE_NO -> new SimpleDateFormat("MMddyyyyHHmmssS").format(new Date());
            case FILE_NAME -> new SimpleDateFormat("MM-dd-yyyy_HH.mm.ss").format(new Date());
            case LOGGING -> new SimpleDateFormat("MM-dd-yyyy HH:mm:ssS").format(new Date());
        };
    }

    public static String getCurrentDate(){
        return new SimpleDateFormat("MM-dd-yyyy").format(new Date());
    }
}
