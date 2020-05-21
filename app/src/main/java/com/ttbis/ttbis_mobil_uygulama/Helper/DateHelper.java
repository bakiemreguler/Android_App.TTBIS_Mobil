package com.ttbis.ttbis_mobil_uygulama.Helper;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class DateHelper {

    public static String GetISODateForJson(Date dateInput){
        SimpleDateFormat output = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'");
        String formattedTime = output.format(dateInput);
        return formattedTime;
    }

    public static String ConvertDateToString(Date dateInput){
        SimpleDateFormat formatter = new SimpleDateFormat("dd.MM.yyyy");
        String strDate= formatter.format(dateInput);
        return strDate;
    }

    public static Date ConvertStringToDate(String strInput){
        SimpleDateFormat inputFormat = new SimpleDateFormat("dd.MM.yyyy");
        Date date = null;
        try {
            date = inputFormat.parse(strInput);
        } catch (ParseException e) {
            e.printStackTrace();
        }
        return date;
    }

}
