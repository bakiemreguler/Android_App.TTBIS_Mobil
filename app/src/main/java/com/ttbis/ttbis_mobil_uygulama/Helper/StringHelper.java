package com.ttbis.ttbis_mobil_uygulama.Helper;

import android.content.Context;
import android.os.Environment;
import android.util.Pair;

import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisBelgeSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisMalSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisRuhsatBilgileri;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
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

    public static String KapasiteYazisiGetir(List<TesisKapasite> kapasiteListesi, Context context){
            try{
                KodAlanlariDatabase kodAlanlariDatabase = new KodAlanlariDatabase(context);
                String sonuc = "";

                int toplamOdaSayisi = 0;
                int toplamYatakSayisi = 0;
                boolean toplamBilgisiYazildiMi = false;

                for (TesisKapasite item : kapasiteListesi)
                {
                    int parentIdKapasite = kodAlanlariDatabase.GetKodAlanlariById(item.getKapasiteBirimId()).getKodAlanlariParentId();
                    if (parentIdKapasite == 7921 && item.getKapasiteBirimId() != 8069 && item.getKapasiteBirimId() != 8070)
                    {
                        int odaSayisiItem = 0;

                        if (item.getBirim1() == 8207)
                            odaSayisiItem = item.getDeger1();

                        else if (item.getBirim2() == 8207)
                            odaSayisiItem = item.getDeger2();

                        else if (item.getBirim3() == 8207)
                            odaSayisiItem = item.getDeger1();

                        if (item.getBirim1() == 8210)
                            toplamYatakSayisi += item.getDeger1() * odaSayisiItem;

                        else if (item.getBirim2() == 8210)
                            toplamYatakSayisi += item.getDeger2() * odaSayisiItem;

                        else if (item.getBirim3() == 8210)
                            toplamYatakSayisi += item.getDeger3() * odaSayisiItem;

                        toplamOdaSayisi += odaSayisiItem;
                    }
                }

                for (TesisKapasite item : kapasiteListesi)
                {
                    String eklenecekStr = "";

                    if (item.getDeger1() > 0 && item.getBirim1() != 8207 && (item.getDeger2() <= 0))
                    {
                        int tempBirim1 = item.getBirim1();
                        int tempDeger1 = item.getDeger1();

                        item.setBirim1(8207);
                        item.setDeger1(1);

                        item.setBirim2(tempBirim1);
                        item.setDeger2(tempDeger1);
                    }

                    if (item.getDeger1() > 0)
                    {
                        boolean basaYazildiMi = false;

                        if (item.getBirim1() == 8207 && kodAlanlariDatabase.GetKodAlanlariById(item.getKapasiteBirimId()).getKodAlanlariParentId() != 7921)
                        {
                            if (item.getDeger1() <= 1)
                                eklenecekStr += kodAlanlariDatabase.GetKodAlanlariById(item.getKapasiteBirimId()).getKodAlanlariAd();
                            else
                                eklenecekStr += kodAlanlariDatabase.GetKodAlanlariById(item.getKapasiteBirimId()).getKodAlanlariAd() + "(" + item.getDeger1() + " " + kodAlanlariDatabase.GetKodAlanlariById(item.getBirim1()).getKodAlanlariAd() + ")";
                        }
                        else
                        {
                            eklenecekStr += item.getDeger1() + " " + kodAlanlariDatabase.GetKodAlanlariById(item.getKapasiteBirimId()).getKodAlanlariAd();
                            basaYazildiMi = true;
                        }

                        if (item.getDeger2() > 0)
                        {
                            if (basaYazildiMi == false)
                            {
                                eklenecekStr = item.getDeger2() + " " + kodAlanlariDatabase.GetKodAlanlariById(item.getBirim2()).getKodAlanlariAd() + " " + eklenecekStr;

                                if (item.getDeger3() > 0)
                                {
                                    eklenecekStr += ", ";
                                    eklenecekStr += item.getDeger3() + " " + kodAlanlariDatabase.GetKodAlanlariById(item.getBirim3()).getKodAlanlariAd();
                                }
                            }
                            else
                            {
                                eklenecekStr += " (";
                                eklenecekStr += item.getDeger2() + " " + kodAlanlariDatabase.GetKodAlanlariById(item.getBirim2()).getKodAlanlariAd();

                                if (item.getDeger3() > 0)
                                {
                                    eklenecekStr += ", ";
                                    eklenecekStr += item.getDeger3() + " " + kodAlanlariDatabase.GetKodAlanlariById(item.getBirim3()).getKodAlanlariAd();
                                }

                                eklenecekStr += ")";
                            }
                        }
                    }

                    if (item.getBirim2() != 8210 && toplamBilgisiYazildiMi == false)
                    {
                        if (toplamOdaSayisi > 0 && toplamYatakSayisi > 0)
                        {
                            eklenecekStr = " TOPLAM: " + toplamOdaSayisi + " ODA - " + toplamYatakSayisi + " YATAK, " + eklenecekStr;
                            toplamBilgisiYazildiMi = true;
                        }
                    }

                    if (eklenecekStr.trim().equals( "0"))
                        eklenecekStr = "-";

                    sonuc += eklenecekStr;
                    sonuc += ", ";
                }

                return sonuc.substring(0, sonuc.lastIndexOf(","));
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(context, ex);
                return "";
            }
    }

    public static String KapasiteYazisiGetir2(List<TesisKapasite> kapasiteListesi, Context context){
        try{
            KodAlanlariDatabase kodAlanlariDatabase = new KodAlanlariDatabase(context);
            String sonuc = "";

            int toplamOdaSayisi = 0;
            int toplamYatakSayisi = 0;
            boolean toplamBilgisiYazildiMi = false;

            for (TesisKapasite item : kapasiteListesi)
            {
                int parentIdKapasite = kodAlanlariDatabase.GetKodAlanlariById(item.getKapasiteBirimId()).getKodAlanlariParentId();
                if (parentIdKapasite == 7921 && item.getKapasiteBirimId() != 8069 && item.getKapasiteBirimId() != 8070)
                {
                    int odaSayisiItem = 0;

                    if (item.getBirim1() == 8207)
                        odaSayisiItem = item.getDeger1();

                    else if (item.getBirim2() == 8207)
                        odaSayisiItem = item.getDeger2();

                    else if (item.getBirim3() == 8207)
                        odaSayisiItem = item.getDeger1();

                    if (item.getBirim1() == 8210)
                        toplamYatakSayisi += item.getDeger1() * odaSayisiItem;

                    else if (item.getBirim2() == 8210)
                        toplamYatakSayisi += item.getDeger2() * odaSayisiItem;

                    else if (item.getBirim3() == 8210)
                        toplamYatakSayisi += item.getDeger3() * odaSayisiItem;

                    toplamOdaSayisi += odaSayisiItem;
                }
            }

            for (TesisKapasite item : kapasiteListesi)
            {
                String eklenecekStr = "";

                if (item.getDeger1() > 0 && item.getBirim1() != 8207 && (item.getDeger2() <= 0))
                {
                    int tempBirim1 = item.getBirim1();
                    int tempDeger1 = item.getDeger1();

                    item.setBirim1(8207);
                    item.setDeger1(1);

                    item.setBirim2(tempBirim1);
                    item.setDeger2(tempDeger1);
                }

                if (item.getDeger1() > 0)
                {
                    boolean basaYazildiMi = false;

                    if (item.getBirim1() == 8207 && kodAlanlariDatabase.GetKodAlanlariById(item.getKapasiteBirimId()).getKodAlanlariParentId() != 7921)
                    {
                        if (item.getDeger1() <= 1)
                            eklenecekStr += kodAlanlariDatabase.GetKodAlanlariById(item.getKapasiteBirimId()).getKodAlanlariAd();
                        else
                            eklenecekStr += kodAlanlariDatabase.GetKodAlanlariById(item.getKapasiteBirimId()).getKodAlanlariAd() + "(" + item.getDeger1() + " " + kodAlanlariDatabase.GetKodAlanlariById(item.getBirim1()).getKodAlanlariAd() + ")";
                    }
                    else
                    {
                        eklenecekStr += item.getDeger1() + " " + kodAlanlariDatabase.GetKodAlanlariById(item.getKapasiteBirimId()).getKodAlanlariAd();
                        basaYazildiMi = true;
                    }

                    if (item.getDeger2() > 0)
                    {
                        if (basaYazildiMi == false)
                        {
                            eklenecekStr = item.getDeger2() + " " + kodAlanlariDatabase.GetKodAlanlariById(item.getBirim2()).getKodAlanlariAd() + " " + eklenecekStr;

                            if (item.getDeger3() > 0)
                            {
                                eklenecekStr += ", ";
                                eklenecekStr += item.getDeger3() + " " + kodAlanlariDatabase.GetKodAlanlariById(item.getBirim3()).getKodAlanlariAd();
                            }
                        }
                        else
                        {
                            eklenecekStr += " (";
                            eklenecekStr += item.getDeger2() + " " + kodAlanlariDatabase.GetKodAlanlariById(item.getBirim2()).getKodAlanlariAd();

                            if (item.getDeger3() > 0)
                            {
                                eklenecekStr += ", ";
                                eklenecekStr += item.getDeger3() + " " + kodAlanlariDatabase.GetKodAlanlariById(item.getBirim3()).getKodAlanlariAd();
                            }

                            eklenecekStr += ")";
                        }
                    }
                }

                if (item.getBirim2() != 8210 && toplamBilgisiYazildiMi == false)
                {
                    if (toplamOdaSayisi > 0 && toplamYatakSayisi > 0)
                    {
                        eklenecekStr = " TOPLAM: " + toplamOdaSayisi + " ODA - " + toplamYatakSayisi + " YATAK, " + eklenecekStr;
                        toplamBilgisiYazildiMi = true;
                    }
                }

                if (eklenecekStr.trim().equals( "0"))
                    eklenecekStr = "-";

                sonuc += eklenecekStr;
                sonuc += ", ";
            }

            return sonuc.substring(0, sonuc.lastIndexOf(","));
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return "";
        }
    }





    public static List<Pair<String,Boolean>> KapasiteStringListGetir(List<Pair<TesisKapasite,Boolean>> kapasiteListesi, Context context){
        try{
            KodAlanlariDatabase kodAlanlariDatabase = new KodAlanlariDatabase(context);
            List<Pair<String,Boolean>> sonuc = new ArrayList<>();

            int toplamOdaSayisi = 0;
            int toplamYatakSayisi = 0;
            boolean toplamBilgisiYazildiMi = false;

            for (Pair<TesisKapasite,Boolean> eleman : kapasiteListesi)
            {
                TesisKapasite item = eleman.first;
                int parentIdKapasite = kodAlanlariDatabase.GetKodAlanlariById(item.getKapasiteBirimId()).getKodAlanlariParentId();
                if (parentIdKapasite == 7921 && item.getKapasiteBirimId() != 8069 && item.getKapasiteBirimId() != 8070)
                {
                    int odaSayisiItem = 0;

                    if (item.getBirim1() == 8207)
                        odaSayisiItem = item.getDeger1();

                    else if (item.getBirim2() == 8207)
                        odaSayisiItem = item.getDeger2();

                    else if (item.getBirim3() == 8207)
                        odaSayisiItem = item.getDeger1();

                    if (item.getBirim1() == 8210)
                        toplamYatakSayisi += item.getDeger1() * odaSayisiItem;

                    else if (item.getBirim2() == 8210)
                        toplamYatakSayisi += item.getDeger2() * odaSayisiItem;

                    else if (item.getBirim3() == 8210)
                        toplamYatakSayisi += item.getDeger3() * odaSayisiItem;

                    toplamOdaSayisi += odaSayisiItem;
                }
            }

            for (Pair<TesisKapasite,Boolean> eleman : kapasiteListesi)
            {
                TesisKapasite item = eleman.first;
                String eklenecekStr = "";

                if (item.getDeger1() > 0 && item.getBirim1() != 8207 && (item.getDeger2() <= 0))
                {
                    int tempBirim1 = item.getBirim1();
                    int tempDeger1 = item.getDeger1();

                    item.setBirim1(8207);
                    item.setDeger1(1);

                    item.setBirim2(tempBirim1);
                    item.setDeger2(tempDeger1);
                }

                if (item.getDeger1() > 0)
                {
                    boolean basaYazildiMi = false;

                    if (item.getBirim1() == 8207 && kodAlanlariDatabase.GetKodAlanlariById(item.getKapasiteBirimId()).getKodAlanlariParentId() != 7921)
                    {
                        if (item.getDeger1() <= 1)
                            eklenecekStr += kodAlanlariDatabase.GetKodAlanlariById(item.getKapasiteBirimId()).getKodAlanlariAd();
                        else
                            eklenecekStr += kodAlanlariDatabase.GetKodAlanlariById(item.getKapasiteBirimId()).getKodAlanlariAd() + "(" + item.getDeger1() + " " + kodAlanlariDatabase.GetKodAlanlariById(item.getBirim1()).getKodAlanlariAd() + ")";
                    }
                    else
                    {
                        eklenecekStr += item.getDeger1() + " " + kodAlanlariDatabase.GetKodAlanlariById(item.getKapasiteBirimId()).getKodAlanlariAd();
                        basaYazildiMi = true;
                    }

                    if (item.getDeger2() > 0)
                    {
                        if (basaYazildiMi == false)
                        {
                            eklenecekStr = item.getDeger2() + " " + kodAlanlariDatabase.GetKodAlanlariById(item.getBirim2()).getKodAlanlariAd() + " " + eklenecekStr;

                            if (item.getDeger3() > 0)
                            {
                                eklenecekStr += ", ";
                                eklenecekStr += item.getDeger3() + " " + kodAlanlariDatabase.GetKodAlanlariById(item.getBirim3()).getKodAlanlariAd();
                            }
                        }
                        else
                        {
                            eklenecekStr += " (";
                            eklenecekStr += item.getDeger2() + " " + kodAlanlariDatabase.GetKodAlanlariById(item.getBirim2()).getKodAlanlariAd();

                            if (item.getDeger3() > 0)
                            {
                                eklenecekStr += ", ";
                                eklenecekStr += item.getDeger3() + " " + kodAlanlariDatabase.GetKodAlanlariById(item.getBirim3()).getKodAlanlariAd();
                            }

                            eklenecekStr += ")";
                        }
                    }
                }

                if (item.getBirim2() != 8210 && toplamBilgisiYazildiMi == false)
                {
                    if (toplamOdaSayisi > 0 && toplamYatakSayisi > 0)
                    {
                        eklenecekStr = " TOPLAM: " + toplamOdaSayisi + " ODA - " + toplamYatakSayisi + " YATAK, " + eklenecekStr;
                        toplamBilgisiYazildiMi = true;
                    }
                }

                if (eklenecekStr.trim().equals("0"))
                    eklenecekStr = "-";

                sonuc.add(new Pair<String,Boolean>(eklenecekStr,eleman.second));
            }

            return sonuc;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }




    //endregion

}
