package com.ttbis.ttbis_mobil_uygulama.Helper;

import android.content.Context;
import android.util.Base64;

import com.google.gson.Gson;

import org.json.JSONObject;

import java.io.UnsupportedEncodingException;

public class JsonHelper {

    /**
     * Tokenı Çözüp Json String Olarak Dönen Metottur.
     * @param jwtToken
     * @return
     * @throws Exception
     */
    public static String GetJwtContent(String jwtToken, Context context) {
        try {
            String[] split = jwtToken.split("\\.");
            byte[] decodedBytes = Base64.decode(split[1], Base64.URL_SAFE);
            return new String(decodedBytes, "UTF-8");
        } catch (Exception ex) {
            LogHelper.WriteLog_Exception(context, ex);
            return "";
        }
    }

    /**
     Gelen objeyi Json String Haline Getiren Metottur.
     */
    public static String GetJsonStringFromModel(Object object){

        try{
            Gson g = new Gson();
            String str = g.toJson(object);
            return str;
        }
        catch (Exception ex){
            int a = 0;
        }

        return "";

    }
}
