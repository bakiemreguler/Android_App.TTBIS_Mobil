package com.ttbis.ttbis_mobil_uygulama.ApiFunctions;

import android.content.Context;

import com.google.gson.Gson;
import com.ttbis.ttbis_mobil_uygulama.Database.FormDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.CevapTaslakDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormKategoriIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Entity.SoruKapasite;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelSoruBilgileri;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FormFunctions {

    /**
     * Json Objesini İşleyerek Dictionary Döndüren Metottur.
     */
    public static List<Map<Integer, Integer>> GetFormVersiyonlariFromJson(Context context, JSONObject jsonObject){

        try{
            if(jsonObject.getBoolean("isSuccess")){
                JSONObject jsonObjectData = jsonObject.getJSONObject("sonuc").getJSONObject("data");

                List<Map<Integer, Integer>> liste = new ArrayList<>();
                KodAlanlariDatabase kodAlanlariDatabase = new KodAlanlariDatabase(context);
                List<KodAlanlari> tesisTurleri = kodAlanlariDatabase.GetKodAlanlariByKategoriId(Enums.KOD_KATEGORI_OZELLIK_ALT_TURLERI);

                for(KodAlanlari tesisTuru:tesisTurleri){
                    if(jsonObjectData.has(String.valueOf(tesisTuru.getKodAlanlariId())))
                    {
                        Map<Integer, Integer> dict = new HashMap<Integer, Integer>();
                        dict.put(tesisTuru.getKodAlanlariId(), Integer.parseInt(jsonObjectData.getString(String.valueOf(tesisTuru.getKodAlanlariId()))));
                        liste.add(dict);
                    }
                }

                return liste;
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

    public static FormBilgileri GetFormBilgileriFromJson(Context context, JSONObject jsonObject){

        try{
            if(jsonObject.getBoolean("isSuccess")){
                JSONArray jsonArray = jsonObject.getJSONObject("sonuc").getJSONArray("data");

                if(jsonArray.length() > 0){
                    JSONObject jsonObjectData = jsonArray.getJSONObject(0);

                    FormBilgileri formBilgileri = new FormBilgileri();

                    formBilgileri.setFormBilgileriId(jsonObjectData.getInt("form"));
                    formBilgileri.setFormAciklama(jsonObjectData.getString("aciklama"));
                    formBilgileri.setFormAdi(jsonObjectData.getString("formIsmi"));
                    formBilgileri.setFormSoruTaslakId(0);
                    formBilgileri.setMaxFotografSayisi(jsonObjectData.getInt("maxResim"));
                    formBilgileri.setTesisTurId(jsonObjectData.getInt("otelTuru"));

                    return formBilgileri;
                }

                return null;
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

    public static List<FormKategoriIliski> GetFormKategoriBilgileriFromJson(Context context, JSONObject jsonObject){

        try{
            if(jsonObject.getBoolean("isSuccess")){
                JSONArray jsonArray = jsonObject.getJSONObject("sonuc").getJSONArray("data");
                List<FormKategoriIliski> liste = new ArrayList<>();
                for(int i=0; i<jsonArray.length(); i++){
                    JSONObject jsonObjectData = jsonArray.getJSONObject(i);

                    FormKategoriIliski formKategoriIliski = new FormKategoriIliski();
                    formKategoriIliski.setFormKategoriIliskiId(jsonObjectData.getInt("formKategori"));
                    formKategoriIliski.setFormBilgileriId(jsonObjectData.getInt("form"));
                    formKategoriIliski.setKodAlanlariId(jsonObjectData.getInt("kodluDeger"));

                    liste.add(formKategoriIliski);
                }

                return liste;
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

    public static ModelSoruBilgileri GetSorularFromJson(Context context, JSONObject jsonObject, List<FormKategoriIliski> kategoriIliskiListesi){

        try{
            if(jsonObject.getBoolean("isSuccess")){
                JSONArray jsonArray = jsonObject.getJSONObject("sonuc").getJSONArray("data");
                List<Soru> liste = new ArrayList<>();
                List<SoruKapasite> listeKapasite = new ArrayList<>();
                for(int i=0; i<jsonArray.length(); i++){
                    JSONObject jsonObjectData = jsonArray.getJSONObject(i);

                    Soru soru = new Soru();
                    soru.setSoruId(jsonObjectData.getInt("soru"));
                    soru.setFormKategoriId(jsonObjectData.getInt("kategori"));
                    soru.setSoruAdi(jsonObjectData.getString("soruIsmi"));
                    soru.setSoruTipiId(jsonObjectData.getInt("soruTipi"));
                    soru.setAciklama(jsonObjectData.getString("aciklama"));
                    soru.setMinDeger(jsonObjectData.getInt("minPuan"));
                    soru.setMaxDeger(jsonObjectData.getInt("maxPuan"));
                    soru.setArtisMiktari(jsonObjectData.getInt("artisMiktari"));
                    soru.setSira(jsonObjectData.getInt("sira"));
                    soru.setTebligNo(jsonObjectData.getString("tebligNo"));

                    int formBilgileriId = jsonObjectData.getInt("form");
                    int kategoriId = jsonObjectData.getInt("kategori");
                    int formKategoriIliskiId = kategoriIliskiListesi.stream().filter(k->k.getFormBilgileriId() == formBilgileriId && k.getKodAlanlariId() == kategoriId).map(FormKategoriIliski::getFormKategoriIliskiId).collect(Collectors.toList()).get(0);

                    soru.setFormKategoriIliskiId(formKategoriIliskiId);

                    if(jsonObjectData.getInt("kapasite") > 0){
                        SoruKapasite soruKapasite = new SoruKapasite();
                        soruKapasite.setSoruId(soru.getSoruId());
                        soruKapasite.setKapasiteId(jsonObjectData.getInt("kapasite"));
                        listeKapasite.add(soruKapasite);
                    }

                    liste.add(soru);
                }

                ModelSoruBilgileri modelSoruBilgileri = new ModelSoruBilgileri();
                modelSoruBilgileri.soruListesi = liste;
                modelSoruBilgileri.soruKapasiteListesi = listeKapasite;

                return modelSoruBilgileri;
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

    public static List<SoruKapasite> GetSoruKapasiteFromJson(Context context, JSONObject jsonObject){

        try{
            if(jsonObject.getBoolean("isSuccess")){
                JSONArray jsonArray = jsonObject.getJSONObject("sonuc").getJSONArray("data");
                List<SoruKapasite> liste = new ArrayList<>();
                for(int i=0; i<jsonArray.length(); i++){
                    JSONObject jsonObjectData = jsonArray.getJSONObject(i);

                    SoruKapasite soruKapasite = new SoruKapasite();
                    soruKapasite.setSoruId(jsonObjectData.getInt("soru"));
                    soruKapasite.setKapasiteId(jsonObjectData.getInt("kapasite"));
                    soruKapasite.setSoruKapasiteId(jsonObjectData.getInt("soruKapasite"));

                    liste.add(soruKapasite);
                }

                return liste;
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

    public static CevapTaslakDTO GetCevapTaslakDTOFromJson(Context context, JSONObject jsonObject){

        try{
            if(jsonObject.getBoolean("isSuccess")){

                if(jsonObject.getJSONObject("sonuc").isNull("data")){
                    CevapTaslakDTO cevapTaslakDTOEmpty = new CevapTaslakDTO();
                    cevapTaslakDTOEmpty.cevapTaslakId = -1;
                    return cevapTaslakDTOEmpty;
                }

                JSONObject jsonObjectCevapTaslak = jsonObject.getJSONObject("sonuc").getJSONObject("data");

                Gson gson = new Gson();
                CevapTaslakDTO cevapTaslakDTO = gson.fromJson(jsonObjectCevapTaslak.toString(), CevapTaslakDTO.class);

                return cevapTaslakDTO;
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
