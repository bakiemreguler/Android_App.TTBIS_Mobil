package com.ttbis.ttbis_mobil_uygulama.Database;

import android.content.Context;

import com.ttbis.ttbis_mobil_uygulama.Dao.SoruDao;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Helper.DatabaseHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;

import java.util.List;

public class SoruDatabase {

    Context context;
    DatabaseContext dbContext;
    SoruDao soruDao;

    public SoruDatabase(Context context) {
        this.context = context;
        dbContext = DatabaseHelper.GetDbContext(context);
        soruDao = dbContext.soruDao();
    }

    public boolean SoruEkle(List<Soru> soruListesi){

        try{
            soruDao.InsertSoru(soruListesi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean CevapEkle(List<Cevap> cevapListesi){

        try{
            soruDao.InsertCevap(cevapListesi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public List<Soru> SorulariGetir(){

        try{
            return soruDao.GetAllSorular();
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public Cevap GetCevapBySoruId(int soruId){

        try{
            return soruDao.GetCevapBySoruId(soruId);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public boolean CevapEkle(Cevap cevap){

        try{
            soruDao.InsertCevap(cevap);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean UpdateCevap(Cevap cevap){

        try{
            soruDao.UpdateCevap(cevap);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

}
