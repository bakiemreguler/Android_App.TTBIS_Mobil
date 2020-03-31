package com.ttbis.ttbis_mobil_uygulama.ApiFunctions;

import android.content.Context;

import com.ttbis.ttbis_mobil_uygulama.Entity.Kullanici;
import com.ttbis.ttbis_mobil_uygulama.Helper.JsonHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import org.json.JSONObject;

public class UserFunctions {

    /**
     * Json Objesini İşleyerek Kullanici Objesi Döndüren Metottur.
     */
    public static Kullanici GetKullaniciFromJson(Context context, JSONObject jsonObject){

        try{
            if(jsonObject.getBoolean("isSuccess")){
                JSONObject jsonObjectData = jsonObject.getJSONObject("sonuc").getJSONObject("data");
                if(jsonObjectData.getInt("user") > 0){

                    Kullanici kullanici = new Kullanici();

                    kullanici.setKullaniciId(jsonObjectData.getInt("user"));
                    kullanici.setAd(jsonObjectData.getString("isim"));
                    kullanici.setSoyad(jsonObjectData.getString("soyisim"));
                    kullanici.setKullaniciAd("");
                    kullanici.setMailAdres(jsonObjectData.getString("eposta"));
                    kullanici.setKadroId(jsonObjectData.getInt("kadro"));
                    kullanici.setUnvanId(jsonObjectData.getInt("unvan"));
                    kullanici.setKidemSirasi(jsonObjectData.getInt("kidem"));
                    kullanici.setSifre("");

                    return kullanici;

                }
                else{
                    return null;
                }
            }
            else{
                return null;
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

}
