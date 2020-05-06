package com.ttbis.ttbis_mobil_uygulama.Database;

import android.content.Context;

import com.ttbis.ttbis_mobil_uygulama.Dao.KullaniciDao;
import com.ttbis.ttbis_mobil_uygulama.Entity.Kullanici;
import com.ttbis.ttbis_mobil_uygulama.Helper.DatabaseHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;

import java.util.List;

public class KullaniciDatabase {

    Context context;
    DatabaseContext dbContext;
    KullaniciDao kullaniciDao;

    public KullaniciDatabase(Context context) {
        this.context = context;
        dbContext = DatabaseHelper.GetDbContext(context);
        kullaniciDao = dbContext.kullaniciDao();
    }

    public boolean KullaniciEkle(Kullanici kullanici){

        try{
            List<Kullanici> kullaniciBilgisi = kullaniciDao.GetKullaniciById(kullanici.getKullaniciId());
            if(kullaniciBilgisi == null || kullaniciBilgisi.size() == 0){
                kullaniciDao.InsertKullanici(kullanici);
            }
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public Kullanici KullaniciBilgisiAl(int kullaniciId){

        try{
            return kullaniciDao.GetKullaniciById(kullaniciId).get(0);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public Kullanici KullaniciBilgisiAl(String kullaniciAdi, String sifre){

        try{
            return kullaniciDao.GetKullaniciByKullaniciAdiVeSifre(kullaniciAdi, sifre).get(0);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

}
