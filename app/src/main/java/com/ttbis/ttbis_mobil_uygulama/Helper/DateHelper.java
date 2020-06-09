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

    public static String FormatIsoDate(String dateInput){
        try{
            String datePart = dateInput.split("T")[0];
            String timePart = (dateInput.split("T")[1]).split("\\.")[0];

            String day = datePart.split("-")[2];
            String month = datePart.split("-")[1];
            String year = datePart.split("-")[0];

            return day + "." + month + "." + year + "," + timePart;
        }
        catch (Exception ex){
            return "";
        }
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
