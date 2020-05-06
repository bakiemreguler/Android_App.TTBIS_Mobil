package com.ttbis.ttbis_mobil_uygulama.Helper;

import java.util.Date;

public class DateHelper {
    public static String GetISODateForJson(Date dateInput){
        return "2020-05-04T13:35:02.075Z";
        //return  "/Date("+dateInput.getTime()+")/";
    }
}
