package com.ttbis.ttbis_mobil_uygulama.ApiFunctions;

import android.content.Context;

import com.ttbis.ttbis_mobil_uygulama.Dto.EvrakDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Evrak;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class EvrakFunctions {

    /**
     * Json Objesini İşleyerek Evrak Listesi Döndüren Metottur.
     */
    public static List<Evrak> GetEvrakListFromJson(Context context, JSONObject jsonObject){

        List<Evrak> evrakList = new ArrayList<>();

        try{
            if(jsonObject.getBoolean("isSuccess")){
                JSONArray jsonArrayData = jsonObject.getJSONObject("sonuc").getJSONArray("data");

                for (int i=0; i<jsonArrayData.length(); i++){

                    JSONObject jsonEvrak = jsonArrayData.getJSONObject(i);

                    Evrak evrak = new Evrak();

                    if(jsonEvrak.has("icerik")){
                        evrak.setDosyaYolu(jsonEvrak.getString("icerik"));
                    }

                    evrak.setEvrakId(jsonEvrak.getInt("varakaId"));
                    evrak.setEvrakSayi(jsonEvrak.getString("numara"));
                    evrak.setEvrakTarihi(jsonEvrak.getString("tarih"));
                    evrak.setEvrakTipiId(jsonEvrak.getInt("evrakCesidi"));
                    evrak.setTesisId(jsonEvrak.getInt("otelId"));

                    evrakList.add(evrak);

                }

                return evrakList;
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
