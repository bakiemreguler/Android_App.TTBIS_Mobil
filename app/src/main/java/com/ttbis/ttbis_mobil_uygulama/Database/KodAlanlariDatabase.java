package com.ttbis.ttbis_mobil_uygulama.Database;

import android.content.Context;

import com.ttbis.ttbis_mobil_uygulama.Dao.KodAlanlariDao;
import com.ttbis.ttbis_mobil_uygulama.Entity.KategoriVarsayilanSira;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodKategori;
import com.ttbis.ttbis_mobil_uygulama.Entity.SinifPuanIliski;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;

import java.util.List;

public class KodAlanlariDatabase {

    Context context;
    DatabaseContext dbContext;
    KodAlanlariDao kodAlanlariDao;

    public KodAlanlariDatabase(Context context) {
        this.context = context;
        dbContext = DatabaseContext.getInstance(context);
        kodAlanlariDao = dbContext.kodAlanlariDao();
    }

    public boolean KodKategoriEkle(List<KodKategori> kodKategoriListesi){

        try{
            kodAlanlariDao.InsertKodKategori(kodKategoriListesi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean KodAlanlariEkle(List<KodAlanlari> kodAlanlariListesi){

        try{
            kodAlanlariDao.InsertKodAlanlari(kodAlanlariListesi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean SinifPuanIliskiEkle(List<SinifPuanIliski> sinifPuanIliskiListesi){

        try{
            kodAlanlariDao.InsertSinifPuanIliski(sinifPuanIliskiListesi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public List<SinifPuanIliski> GetAllSinifPuanIliski(int turId, int altTurId){
        try{
            List<SinifPuanIliski> data = kodAlanlariDao.GetAllSinifPuanIliski(turId, altTurId);
            return data;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public boolean KategoriVarsayilanSiraEkle(List<KategoriVarsayilanSira> kategoriVarsayilanSiraListesi){

        try{
            kodAlanlariDao.InsertKategoriVarsayilanSira(kategoriVarsayilanSiraListesi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public List<KategoriVarsayilanSira> GetAllKategoriVarsayilanSira(){
        try{
            List<KategoriVarsayilanSira> data = kodAlanlariDao.GetAllKategoriVarsayilanSira();
            return data;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public KodAlanlari GetKodAlanlariById(int kodAlanlariId){
        try{
            KodAlanlari kodAlanlari = kodAlanlariDao.GetKodAlanlariByKodAlanlariId(kodAlanlariId);
            return kodAlanlari;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<KodAlanlari> GetKodAlanlariById(List<Integer> kodAlanlariId){
        try{
            List<KodAlanlari> kodAlanlari = kodAlanlariDao.GetKodAlanlariByKodAlanlariId(kodAlanlariId);
            return kodAlanlari;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<KodAlanlari> GetKodAlanlariByKategoriId(int kodKategoriId){
        try{
            List<KodAlanlari> kodAlanlari = kodAlanlariDao.GetKodAlanlariByKodKategoriId(kodKategoriId);
            return kodAlanlari;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<KodAlanlari> GetKodAlanlariByParentId(int parentId){
        try{
            List<KodAlanlari> kodAlanlari = kodAlanlariDao.GetKodAlanlariByParentId(parentId);
            return kodAlanlari;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<KodAlanlari> GetKodAlanlariByKategoriAndParentId(int kodKategoriId, int parentId){
        try{
            List<KodAlanlari> kodAlanlari = kodAlanlariDao.GetKodAlanlariByKategoriAndParentId(kodKategoriId, parentId);
            return kodAlanlari;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public KodAlanlari GetKodAlanlariByKategoriAndEkKod(int kategoriId, String ekKod){
        try{
            KodAlanlari kodAlanlari = kodAlanlariDao.GetKodAlanlariByKategoriAndEkKod(kategoriId, ekKod).get(0);
            return kodAlanlari;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public boolean VerilerMevcutMu(){
        try{
            List<KodAlanlari> kodAlanlariListesi = kodAlanlariDao.GetAllKodAlanlari();
            List<KodKategori> kodKategoriListesi = kodAlanlariDao.GetAllKodKategori();
            if(kodKategoriListesi.size() == 0 || kodAlanlariListesi.size() == 0)
                return false;

            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }
    }

    public void KategoriSirasiDegistir(int fromKategoriId, int toKategoriId){
        try {
            KodAlanlari fromKodAlanlari = GetKodAlanlariById(fromKategoriId);
            KodAlanlari toKodAlanlari = GetKodAlanlariById(toKategoriId);

            int tempFromKodAlanlariSira = fromKodAlanlari.getKodAlanlariOrderBy();
            int tempToKodAlanlariSira = toKodAlanlari.getKodAlanlariOrderBy();

            fromKodAlanlari.setKodAlanlariOrderBy(tempToKodAlanlariSira);
            toKodAlanlari.setKodAlanlariOrderBy(tempFromKodAlanlariSira);

            kodAlanlariDao.UpdateKodAlanlari(fromKodAlanlari);
            kodAlanlariDao.UpdateKodAlanlari(toKodAlanlari);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context,ex);
        }
    }

    public void OrderByGuncelle(int kodAlanlariId, int sira){
        try {
            KodAlanlari kodAlanlari = GetKodAlanlariById(kodAlanlariId);
            kodAlanlari.setKodAlanlariOrderBy(sira);

            kodAlanlariDao.UpdateKodAlanlari(kodAlanlari);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context,ex);
        }
    }
}
