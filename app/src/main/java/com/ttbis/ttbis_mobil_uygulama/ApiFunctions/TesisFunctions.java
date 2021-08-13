package com.ttbis.ttbis_mobil_uygulama.ApiFunctions;

import android.content.Context;

import com.google.gson.JsonObject;
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisAltIsletici;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisBelgeSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisEkOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKodu;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKoduKullaniciIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisMalSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisRuhsatBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelTesisKodu;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelTesisKoduTesisDurumu;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.List;

public class TesisFunctions {

    /**
     * Json Objesini İşleyerek Tesis Objesi Döndüren Metottur.
     */
    public static Tesis GetTesisFromJson(Context context, JSONObject jsonObject){

        try{
            jsonObject = jsonObject.getJSONObject("otelBilgileri");
            if(jsonObject.getBoolean("isSuccess")){
                JSONObject jsonObjectData = jsonObject.getJSONObject("sonuc").getJSONObject("data");

                Tesis tesis = new Tesis();

                tesis.setAdres(jsonObjectData.getString("adres"));
                tesis.setBelgeDurumId(jsonObjectData.getInt("durum"));
                tesis.setBelgeNo(jsonObjectData.getString("otelNo"));
                tesis.setBelgeTarihi("");
                tesis.setBoylam(jsonObjectData.getString("boylam"));
                tesis.setDosyaTurId(jsonObjectData.getInt("belgeTuru"));
                tesis.setEnlem(jsonObjectData.getString("enlem"));
                tesis.setIlAdi(jsonObjectData.getString("ilIsmi"));
                tesis.setIlceAdi(jsonObjectData.getString("ilceIsmi"));
                tesis.setIlceKodu(jsonObjectData.getString("ilceKod"));
                tesis.setIlKodu(jsonObjectData.getString("ilKod"));
                tesis.setSureYil(0);
                tesis.setTesisAdi(jsonObjectData.getString("otelIsmi"));
                tesis.setTesisId(jsonObjectData.getInt("otelId"));
                tesis.setTesisIsletmeci(jsonObjectData.getString("otelIsleten"));
                tesis.setTesisIsletmeciTcVkn(jsonObjectData.getString("otelIsletenKimlikBilgisi"));
                tesis.setTesisTipId(jsonObjectData.getInt("tesisCesidi"));

                return tesis;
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

    public static ModelTesisKoduTesisDurumu GetTesisKoduBilgisiFromJson(Context context, JSONObject jsonObject){

        try{
            if(jsonObject.getBoolean("isSuccess")){
                JSONObject jsonObjectData = (jsonObject.getJSONObject("sonuc").getJSONArray("data")).getJSONObject(0);

                ModelTesisKoduTesisDurumu modelTesisKoduTesisDurumu = new ModelTesisKoduTesisDurumu();
                modelTesisKoduTesisDurumu.tesisKoduId = jsonObjectData.getInt("otelKodu");
                modelTesisKoduTesisDurumu.tesisKodu = jsonObjectData.getString("otelKoduAdi");
                modelTesisKoduTesisDurumu.tesisId = jsonObjectData.getInt("otel");
                modelTesisKoduTesisDurumu.aktifMi = jsonObjectData.getBoolean("varakaYazilsinMi");

                return modelTesisKoduTesisDurumu;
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
     * Json Objesini İşleyerek Tesis Belge Sahibi Listesi Döndüren Metottur.
     */
    public static List<TesisBelgeSahibi> GetTesisBelgeSahibiListFromJson(Context context, JSONObject jsonObject){

        try{
            List<TesisBelgeSahibi> belgeSahibiList = new ArrayList<>();

            jsonObject = jsonObject.getJSONObject("dokumanSahibi");
            if(jsonObject.getBoolean("isSuccess")){

                JSONArray jsonArrayData = jsonObject.getJSONObject("sonuc").getJSONArray("data");

                for(int i=0; i<jsonArrayData.length(); i++){
                    JSONObject jsonObjectBelgeSahibi = jsonArrayData.getJSONObject(i);

                    TesisBelgeSahibi tesisBelgeSahibi = new TesisBelgeSahibi();
                    tesisBelgeSahibi.setBelgeSahibiAdi(jsonObjectBelgeSahibi.getString("dokumanSahibiAdi"));
                    tesisBelgeSahibi.setBelgeSahibiTc(jsonObjectBelgeSahibi.getString("dokumanSahibiKimlik1"));
                    tesisBelgeSahibi.setBelgeSahibiVkn(jsonObjectBelgeSahibi.getString("dokumanSahibiKimlik2"));
                    tesisBelgeSahibi.setTesisId(jsonObjectBelgeSahibi.getInt("otelId"));
                    tesisBelgeSahibi.setVergiDairesi(jsonObjectBelgeSahibi.getString("vergiDairesi"));
                    tesisBelgeSahibi.setDegisiklikTurId(jsonObjectBelgeSahibi.getInt("degisiklikTalepTuru"));

                    belgeSahibiList.add(tesisBelgeSahibi);
                }

                return belgeSahibiList;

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
     * Json Objesini İşleyerek Tesis Özellik Listesi Döndüren Metottur.
     */
    public static List<TesisOzellik> GetTesisOzellikListFromJson(Context context, JSONObject jsonObject){

        try{
            List<TesisOzellik> ozellikList = new ArrayList<>();

            jsonObject = jsonObject.getJSONObject("ozellik");
            if(jsonObject.getBoolean("isSuccess")){

                JSONArray jsonArrayData = jsonObject.getJSONObject("sonuc").getJSONArray("data");

                for(int i=0; i<jsonArrayData.length(); i++){
                    JSONObject jsonObjectOzellik = jsonArrayData.getJSONObject(i);

                    TesisOzellik tesisOzellik = new TesisOzellik();
                    try{
                        tesisOzellik.setAltTurId(jsonObjectOzellik.getInt("otelAltTuru"));
                    }
                    catch (Exception ex){
                        tesisOzellik.setAltTurId(0);
                    }

                    try{
                        tesisOzellik.setSinifId(jsonObjectOzellik.getInt("otelSinifi"));
                    }
                    catch (Exception ex){
                        tesisOzellik.setSinifId(0);
                    }

                    tesisOzellik.setTesisId(jsonObjectOzellik.getInt("otelId"));
                    tesisOzellik.setTurId(jsonObjectOzellik.getInt("otelTuru"));
                    tesisOzellik.setDegisiklikTurId(jsonObjectOzellik.getInt("degisiklikTalepTuru"));
                    tesisOzellik.setTtbisOzellikId(jsonObjectOzellik.getInt("otelOzellik"));

                    ozellikList.add(tesisOzellik);
                }

                return ozellikList;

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
     * Json Objesini İşleyerek Tesis Kapasite Listesi Döndüren Metottur.
     */
    public static List<TesisKapasite> GetTesisKapasiteListFromJson(Context context, JSONObject jsonObject){

        try{
            List<TesisKapasite> kapasiteList = new ArrayList<>();

            jsonObject = jsonObject.getJSONObject("kapasite");
            if(jsonObject.getBoolean("isSuccess")){

                JSONArray jsonArrayData = jsonObject.getJSONObject("sonuc").getJSONArray("data");

                for(int i=0; i<jsonArrayData.length(); i++){
                    JSONObject jsonObjectKapasite = jsonArrayData.getJSONObject(i);

                    TesisKapasite tesisKapasite = new TesisKapasite();
                    tesisKapasite.setBirim1(jsonObjectKapasite.getInt("birim1KodluDeger"));
                    tesisKapasite.setBirim2(jsonObjectKapasite.getInt("birim2KodluDeger"));
                    tesisKapasite.setBirim3(jsonObjectKapasite.getInt("birim3KodluDeger"));
                    tesisKapasite.setDeger1(jsonObjectKapasite.getInt("deger1KodluDeger"));
                    tesisKapasite.setDeger2(jsonObjectKapasite.getInt("deger2KodluDeger"));
                    tesisKapasite.setDeger3(jsonObjectKapasite.getInt("deger3KodluDeger"));
                    tesisKapasite.setKapasiteBirimId(jsonObjectKapasite.getInt("kapasiteKodluDeger"));
                    tesisKapasite.setKapasiteTurId(jsonObjectKapasite.getInt("kapasiteAltTur"));
                    tesisKapasite.setKismiDurumId(jsonObjectKapasite.getInt("kismiDurum"));
                    tesisKapasite.setTesisId(jsonObjectKapasite.getInt("otelId"));
                    tesisKapasite.setTesisOzellikId(jsonObjectKapasite.getInt("otelOzellik"));
                    tesisKapasite.setDegisiklikTurId(jsonObjectKapasite.getInt("degisiklikTalepTuru"));

                    kapasiteList.add(tesisKapasite);
                }

                return kapasiteList;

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
     * Json Objesini İşleyerek Tesis Mal Sahibi Listesi Döndüren Metottur.
     */
    public static List<TesisMalSahibi> GetMalSahibiListFromJson(Context context, JSONObject jsonObject){

        try{
            List<TesisMalSahibi> malSahibiList = new ArrayList<>();

            jsonObject = jsonObject.getJSONObject("mulkSahibi");
            if(jsonObject.getBoolean("isSuccess")){

                JSONArray jsonArrayData = jsonObject.getJSONObject("sonuc").getJSONArray("data");

                for(int i=0; i<jsonArrayData.length(); i++){
                    JSONObject jsonObjectMalSahibi = jsonArrayData.getJSONObject(i);

                    TesisMalSahibi tesisMalSahibi = new TesisMalSahibi();
                    tesisMalSahibi.setMalSahibiAdi(jsonObjectMalSahibi.getString("mulkSahibiAdi"));
                    tesisMalSahibi.setTesisId(jsonObjectMalSahibi.getInt("otelId"));
                    tesisMalSahibi.setDegisiklikTurId(jsonObjectMalSahibi.getInt("degisiklikTalepTuru"));

                    malSahibiList.add(tesisMalSahibi);
                }

                return malSahibiList;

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
     * Json Objesini İşleyerek Tesis Ruhsat Bilgileri Listesi Döndüren Metottur.
     */
    public static List<TesisRuhsatBilgileri> GetRuhsatBilgileriListFromJson(Context context, JSONObject jsonObject){

        try{
            List<TesisRuhsatBilgileri> ruhsatBilgileriList = new ArrayList<>();

            jsonObject = jsonObject.getJSONObject("ruhsat");
            if(jsonObject.getBoolean("isSuccess")){

                JSONArray jsonArrayData = jsonObject.getJSONObject("sonuc").getJSONArray("data");

                for(int i=0; i<jsonArrayData.length(); i++){
                    JSONObject jsonObjectRuhsatBilgileri = jsonArrayData.getJSONObject(i);

                    TesisRuhsatBilgileri tesisRuhsatBilgileri = new TesisRuhsatBilgileri();
                    tesisRuhsatBilgileri.setAda(jsonObjectRuhsatBilgileri.getString("ada"));
                    tesisRuhsatBilgileri.setPafta(jsonObjectRuhsatBilgileri.getString("pafta"));
                    tesisRuhsatBilgileri.setParsel(jsonObjectRuhsatBilgileri.getString("parsel"));
                    tesisRuhsatBilgileri.setTesisId(jsonObjectRuhsatBilgileri.getInt("otelId"));
                    tesisRuhsatBilgileri.setDegisiklikTurId(jsonObjectRuhsatBilgileri.getInt("degisiklikTalepTuru"));

                    ruhsatBilgileriList.add(tesisRuhsatBilgileri);
                }

                return ruhsatBilgileriList;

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
     * Json Objesini İşleyerek Tesis Ek Özellik Listesi Döndüren Metottur.
     */
    public static List<TesisEkOzellik> GetEkOzellikListFromJson(Context context, JSONObject jsonObject){

        try{
            List<TesisEkOzellik> ekOzellikList = new ArrayList<>();

            jsonObject = jsonObject.getJSONObject("ekOzellik");
            if(jsonObject.getBoolean("isSuccess")){

                JSONArray jsonArrayData = jsonObject.getJSONObject("sonuc").getJSONArray("data");

                for(int i=0; i<jsonArrayData.length(); i++){
                    JSONObject jsonObjectRuhsatBilgileri = jsonArrayData.getJSONObject(i);

                    TesisEkOzellik tesisEkOzellik = new TesisEkOzellik();
                    tesisEkOzellik.setEkOzellikKodAlanlariId(jsonObjectRuhsatBilgileri.getInt("ekOzellikKodluDeger"));
                    tesisEkOzellik.setTesisOzellikId(jsonObjectRuhsatBilgileri.getInt("otelOzellik"));
                    tesisEkOzellik.setTesisId(jsonObjectRuhsatBilgileri.getInt("otelId"));
                    tesisEkOzellik.setDegisiklikTurId(jsonObjectRuhsatBilgileri.getInt("degisiklikTalepTuru"));

                    ekOzellikList.add(tesisEkOzellik);
                }

                return ekOzellikList;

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
     * Json Objesini İşleyerek Tesis Alt İşletici Listesi Döndüren Metottur.
     */
    public static List<TesisAltIsletici> GetAltIsleticiListFromJson(Context context, JSONObject jsonObject){

        try{
            List<TesisAltIsletici> tesisAltIsleticiList = new ArrayList<>();

            jsonObject = jsonObject.getJSONObject("altIsletmeci");
            if(jsonObject.getBoolean("isSuccess")){

                JSONArray jsonArrayData = jsonObject.getJSONObject("sonuc").getJSONArray("data");

                for(int i=0; i<jsonArrayData.length(); i++){
                    JSONObject jsonObjectAltIsletici = jsonArrayData.getJSONObject(i);

                    TesisAltIsletici tesisAltIsletici = new TesisAltIsletici();
                    tesisAltIsletici.setKapasiteBirimId(jsonObjectAltIsletici.getInt("kapasiteBirimi"));
                    tesisAltIsletici.setSerhEdilsinMi(jsonObjectAltIsletici.getBoolean("serhEdilsinMi"));
                    tesisAltIsletici.setTesisId(jsonObjectAltIsletici.getInt("otelId"));
                    tesisAltIsletici.setUnite(jsonObjectAltIsletici.getString("unite"));
                    tesisAltIsletici.setUnvan(jsonObjectAltIsletici.getString("altIsletmeciUnvan"));
                    tesisAltIsletici.setDegisiklikTurId(jsonObjectAltIsletici.getInt("degisiklikTalepTuru"));

                    tesisAltIsleticiList.add(tesisAltIsletici);
                }

                return tesisAltIsleticiList;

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

    public static List<ModelTesisKodu> GetModelTesisKoduListFromJson(Context context, JSONObject jsonObject){
        try{
            List<ModelTesisKodu> modelTesisKoduList = new ArrayList<>();

            if(jsonObject.getBoolean("isSuccess")){
                JSONArray jsonArrayData = jsonObject.getJSONObject("sonuc").getJSONArray("data");

                for(int i=0; i<jsonArrayData.length(); i++){
                    JSONObject object = jsonArrayData.getJSONObject(i);

                    TesisKodu tesisKodu = new TesisKodu();

                    tesisKodu.setGorevYazisiEvrakId(object.getInt("varakaIdGorevYazisi"));
                    tesisKodu.setTesisId(object.getInt("otelId"));
                    tesisKodu.setTesisKodu(object.getString("kodAciklama"));
                    tesisKodu.setTesisKoduId(object.getInt("kod"));
                    tesisKodu.setOncelikDurumu(object.getString("oncelikDurumu"));

                    tesisKodu.setIptalMi(0);
                    if(object.getBoolean("otelKoduIptalMi"))
                        tesisKodu.setIptalMi(1);

                    TesisKoduKullaniciIliski tesisKoduKullaniciIliski = new TesisKoduKullaniciIliski();

                    tesisKoduKullaniciIliski.setGorevOnayiEvrakId(object.getInt("varakaIdGorevOnayi"));
                    tesisKoduKullaniciIliski.setKullaniciId(object.getInt("kullanici"));
                    tesisKoduKullaniciIliski.setTesisKoduId(object.getInt("kod"));
                    tesisKoduKullaniciIliski.setGorevDurumu(Enums.durum_siniflandirma_baslamadi);

                    tesisKoduKullaniciIliski.setIptalMi(0);
                    if(object.getBoolean("otelKoduKullaniciIptalMi"))
                        tesisKoduKullaniciIliski.setIptalMi(1);

                    ModelTesisKodu modelTesisKodu = new ModelTesisKodu();
                    modelTesisKodu.tesisKodu = tesisKodu;
                    modelTesisKodu.tesisKoduKullaniciIliski = tesisKoduKullaniciIliski;

                    modelTesisKoduList.add(modelTesisKodu);
                }
            }
            else{
                return null;
            }

            return modelTesisKoduList;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }
}
