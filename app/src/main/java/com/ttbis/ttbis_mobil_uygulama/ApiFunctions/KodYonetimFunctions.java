package com.ttbis.ttbis_mobil_uygulama.ApiFunctions;

import android.content.Context;

import com.google.gson.JsonArray;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodKategori;
import com.ttbis.ttbis_mobil_uygulama.Entity.SinifPuanIliski;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class KodYonetimFunctions {

    /**
     * Json Objesini İşleyerek Kod Kategori Listesi Döndüren Metottur.
     */
    public static List<KodKategori> GetKodKategoriListFromJson(Context context, JSONObject jsonObject){

        List<KodKategori> kodKategoriList = new ArrayList<>();

        try{
            if(jsonObject.getBoolean("isSuccess")){
                JSONArray jsonArrayData = jsonObject.getJSONObject("sonuc").getJSONArray("data");

                for (int i=0; i<jsonArrayData.length(); i++){

                    JSONObject jsonKodKategori = jsonArrayData.getJSONObject(i);

                    KodKategori kodKategori = new KodKategori();

                    kodKategori.setKodKategoriId(jsonKodKategori.getInt("kategori"));
                    kodKategori.setKodKategoriAd(jsonKodKategori.getString("kategoriIsmi"));
                    kodKategori.setKodKategoriAciklama("");
                    kodKategoriList.add(kodKategori);

                }

                return kodKategoriList;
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

    /**
     * Json Objesini İşleyerek Kod Alanları Listesi Döndüren Metottur.
     */
    public static List<KodAlanlari> GetKodAlanlariListFromJson(Context context, JSONObject jsonObject){

        List<KodAlanlari> kodAlanlariList = new ArrayList<>();

        try{
            if(jsonObject.getBoolean("isSuccess")){
                JSONArray jsonArrayData = jsonObject.getJSONObject("sonuc").getJSONArray("data");

                for (int i=0; i<jsonArrayData.length(); i++){

                    JSONObject jsonKodAlanlari = jsonArrayData.getJSONObject(i);

                    KodAlanlari kodAlanlari = new KodAlanlari();

                    kodAlanlari.setKodAlanlariId(jsonKodAlanlari.getInt("kodluDeger"));
                    kodAlanlari.setKodAlanlariParentId(jsonKodAlanlari.getInt("kodluDegerParent"));
                    kodAlanlari.setKodAlanlariAd(jsonKodAlanlari.getString("kodluDegerAdi"));
                    kodAlanlari.setKodKategoriId(jsonKodAlanlari.getInt("kategori"));
                    kodAlanlari.setEkKod(jsonKodAlanlari.getString("ekKod"));
                    kodAlanlari.setEkKodAciklama(jsonKodAlanlari.getString("ekKodAciklama"));
                    kodAlanlari.setKodAlanlariOrderBy(0);

                    if(!jsonKodAlanlari.isNull("kodluDegerSira"))
                        kodAlanlari.setKodAlanlariOrderBy(jsonKodAlanlari.getInt("kodluDegerSira"));

                    kodAlanlariList.add(kodAlanlari);

                }

                return kodAlanlariList;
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

    public static String GetMobilGuncelVersiyonFromJson(Context context, JSONObject jsonObject){

        try{
            if(jsonObject.getBoolean("isSuccess")){
                JSONObject jsonObjectKodAlani = jsonObject.getJSONObject("sonuc").getJSONObject("data");

                String guncelVersiyon = jsonObjectKodAlani.getString("kodluDegerAdi");
                return guncelVersiyon;
            }
            else{
                return "";
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return "";
        }

    }

    public static List<SinifPuanIliski> GetSinifPuanIliskiListFromJson(Context context, JSONObject jsonObject){

        List<SinifPuanIliski> sinifPuanIliskiList = new ArrayList<>();

        try{
            if(jsonObject.getBoolean("isSuccess")){
                JSONArray jsonArrayData = jsonObject.getJSONObject("sonuc").getJSONArray("data");

                for (int i=0; i<jsonArrayData.length(); i++){

                    JSONObject jsonKodAlanlari = jsonArrayData.getJSONObject(i);

                    SinifPuanIliski sinifPuanIliski = new SinifPuanIliski();

                    sinifPuanIliski.setAltTurId(jsonKodAlanlari.getInt("otelAltTuru"));
                    sinifPuanIliski.setMinPuan(jsonKodAlanlari.getInt("minDeger"));
                    sinifPuanIliski.setSinifId(jsonKodAlanlari.getInt("otelSinifi"));
                    sinifPuanIliski.setTurId(jsonKodAlanlari.getInt("otelTuru"));

                    sinifPuanIliskiList.add(sinifPuanIliski);

                }

                return sinifPuanIliskiList;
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
