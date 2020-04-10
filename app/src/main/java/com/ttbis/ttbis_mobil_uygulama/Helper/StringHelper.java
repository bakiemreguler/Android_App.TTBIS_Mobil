package com.ttbis.ttbis_mobil_uygulama.Helper;

import android.content.Context;
import android.os.Environment;

import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisBelgeSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisMalSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisRuhsatBilgileri;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

public class StringHelper {

    /**
     Gelen Stream Objesini Stringe Çeviren Metottur.
     */
    public static String ConvertInputStreamToString(InputStream inputStream) throws IOException {

        BufferedReader bufferedReader = new BufferedReader( new InputStreamReader(inputStream));
        String line = "";
        String result = "";
        while((line = bufferedReader.readLine()) != null)
            result += line;

        inputStream.close();
        return result;

    }

    public static boolean IsStringValid(String input){
        if(input != null && !input.isEmpty() && !input.trim().toLowerCase().equals("null")){
            return true;
        }
        return false;
    }

    public static String GenerateGuid(){
        return java.util.UUID.randomUUID().toString();
    }

    public static String FormatDateForList(String dateInput, Context context){

        try{
            SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss");
            Date date = formatter.parse(dateInput);
            formatter = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault());
            String strDate= formatter.format(date);
            return strDate;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return dateInput;
        }

    }

    public static File YeniResimYoluAl(){

        String root = Environment.getExternalStorageDirectory().toString();
        File mediaStorageDir = new File(root);

        if (!mediaStorageDir.exists()){
            if (!mediaStorageDir.mkdirs()){
                return null;
            }
        }

        String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
        return new File(mediaStorageDir.getPath() + File.separator +
                "IMG_"+ timeStamp + ".jpg");
    }

    //region Tesis İle Alakalı Metotlar

    /**
     * Tesis Özellik Listesine Göre Özellik Stringi Dönen Metottur. (2 Yıldızlı Otel gibi)
     * @return
     */
    public static String TesisOzellikStringAl(List<TesisOzellik> tesisOzellikListesi, Context context){
        KodAlanlariDatabase kodAlanlariDatabase = new KodAlanlariDatabase(context);
        try{
            String sonuc = "";
            for (int i=0; i<tesisOzellikListesi.size(); i++){
                TesisOzellik tesisOzellik = tesisOzellikListesi.get(i);
                if(tesisOzellik.getAltTurId() > 0 && tesisOzellik.getSinifId() > 0){
                    sonuc += kodAlanlariDatabase.GetKodAlanlariById(tesisOzellik.getSinifId()).getKodAlanlariAd();
                    sonuc += " " + kodAlanlariDatabase.GetKodAlanlariById(tesisOzellik.getAltTurId()).getKodAlanlariAd();
                }
                else if(tesisOzellik.getAltTurId() > 0){
                    sonuc += kodAlanlariDatabase.GetKodAlanlariById(tesisOzellik.getAltTurId()).getKodAlanlariAd();
                }

                sonuc += ",";
            }
            return sonuc.substring(0, sonuc.lastIndexOf(","));
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return "";
        }
    }

    /**
     * Tesis Belge Sahibi Listesine Göre BelgeSahibi Stringi Dönen Metottur.
     * @return
     */
    public static String TesisBelgeSahibiStringAl(List<TesisBelgeSahibi> tesisBelgeSahibiListesi, Context context){
        try{
            String sonuc = "";
            for (int i=0; i<tesisBelgeSahibiListesi.size(); i++){
                TesisBelgeSahibi tesisBelgeSahibi = tesisBelgeSahibiListesi.get(i);

                sonuc += tesisBelgeSahibi.getBelgeSahibiAdi() + " ";
                if(IsStringValid(tesisBelgeSahibi.getBelgeSahibiVkn())){
                    sonuc += "(" + tesisBelgeSahibi.getBelgeSahibiVkn() + ")";
                }
                else if(IsStringValid(tesisBelgeSahibi.getBelgeSahibiTc())){
                    sonuc += "(" + tesisBelgeSahibi.getBelgeSahibiTc() + ")";
                }

                sonuc += ",";
            }
            return sonuc.substring(0, sonuc.lastIndexOf(","));
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return "";
        }
    }

    /**
     * Tesis Mal Sahibi Listesine Göre MalSahibi Stringi Dönen Metottur.
     * @return
     */
    public static String TesisMalSahibiStringAl(List<TesisMalSahibi> tesisMalSahibiListesi, Context context){
        try{
            String sonuc = "";
            for (int i=0; i<tesisMalSahibiListesi.size(); i++){
                TesisMalSahibi tesisMalSahibi = tesisMalSahibiListesi.get(i);
                sonuc += tesisMalSahibi.getMalSahibiAdi() + ",";
            }
            return sonuc.substring(0, sonuc.lastIndexOf(","));
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return "";
        }
    }

    /**
     * Tesis Ruhsat Bilgileri Listesine Göre RuhsatBilgisi Stringi Dönen Metottur.
     * @return
     */
    public static String TesisRuhsatBilgisiStringAl(List<TesisRuhsatBilgileri> tesisRuhsatBilgileriListesi, Context context){
        try{
            String sonuc = "";
            for (int i=0; i<tesisRuhsatBilgileriListesi.size(); i++){
                TesisRuhsatBilgileri tesisRuhsatBilgileri = tesisRuhsatBilgileriListesi.get(i);
                if(IsStringValid(tesisRuhsatBilgileri.getPafta())){
                    sonuc += tesisRuhsatBilgileri.getPafta() + " Pafta ";
                }
                if(IsStringValid(tesisRuhsatBilgileri.getAda())){
                    sonuc += tesisRuhsatBilgileri.getAda() + " Ada ";
                }
                if(IsStringValid(tesisRuhsatBilgileri.getParsel())){
                    sonuc += tesisRuhsatBilgileri.getParsel() + " Parsel ";
                }

                sonuc += ",";
            }
            return sonuc.substring(0, sonuc.lastIndexOf(","));
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return "";
        }
    }

    //endregion

}
