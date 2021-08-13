package com.ttbis.ttbis_mobil_uygulama.Database;

import android.content.Context;

import com.ttbis.ttbis_mobil_uygulama.Dao.KullaniciDao;
import com.ttbis.ttbis_mobil_uygulama.Entity.Kullanici;
import com.ttbis.ttbis_mobil_uygulama.Entity.KullaniciNot;
import com.ttbis.ttbis_mobil_uygulama.Entity.SektorTemsilcisi;
import com.ttbis.ttbis_mobil_uygulama.Entity.SektorTemsilcisiTesisIliski;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import java.util.List;

public class KullaniciDatabase {

    Context context;
    DatabaseContext dbContext;
    KullaniciDao kullaniciDao;
    int aktifKullaniciId = 0;

    public KullaniciDatabase(Context context) {
        this.context = context;
        dbContext = DatabaseContext.getInstance(context);
        kullaniciDao = dbContext.kullaniciDao();

        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
            aktifKullaniciId = SessionUser.kullaniciBilgisi.getKullaniciId();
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

    public boolean KullaniciSifreGuncelle(int kullaniciId, String yeniSifre, String yeniSifreIv){

        try{
            Kullanici kullaniciBilgisi = kullaniciDao.GetKullaniciById(kullaniciId).get(0);
            if(kullaniciBilgisi != null){
                kullaniciBilgisi.setSifre(yeniSifre);
                kullaniciBilgisi.setSifreIv(yeniSifreIv);
                kullaniciDao.UpdateKullanici(kullaniciBilgisi);
            }
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public List<Kullanici> GetAllKullanicilar(){

        try{
            return kullaniciDao.GetAllKullanicilar();
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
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

    public Kullanici KullaniciBilgisiAl(String kullaniciAdi){

        try{
            return kullaniciDao.GetKullaniciByKullaniciAdi(kullaniciAdi).get(0);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public boolean SektorTemsilcisiEkle(SektorTemsilcisi sektorTemsilcisi){

        try{
            List<SektorTemsilcisi> sektorTemsilcisiList = kullaniciDao.GetSektorTemsilcisiById(sektorTemsilcisi.getSektorTemsilcisiId());
            if(sektorTemsilcisiList == null || sektorTemsilcisiList.size() == 0){
                kullaniciDao.InsertSektorTemsilcisi(sektorTemsilcisi);
            }
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public SektorTemsilcisi SektorTemsilcisiBilgisiAl(int sektorTemsilcisiId){

        try{
            return kullaniciDao.GetSektorTemsilcisiById(sektorTemsilcisiId).get(0);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public SektorTemsilcisi SektorTemsilcisiBilgisiAl(String kullaniciAdi){

        try{
            return kullaniciDao.GetSektorTemsilcisiByKullaniciAdi(kullaniciAdi).get(0);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public boolean SektorTemsilcisiTesisIliskiEkle(SektorTemsilcisiTesisIliski sektorTemsilcisiTesisIliski){

        try{
            List<SektorTemsilcisiTesisIliski> mevcutVeriler = SelectSektorTemsilcisiTesisIliski(sektorTemsilcisiTesisIliski.getSektorTemsilcisiId(), sektorTemsilcisiTesisIliski.getTesisKoduId());
            if(mevcutVeriler == null || mevcutVeriler.size() == 0)
                kullaniciDao.InsertSektorTemsilcisiTesisIliski(sektorTemsilcisiTesisIliski);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public List<SektorTemsilcisiTesisIliski> SelectSektorTemsilcisiTesisIliski(int sektorTemsilcisiId, int tesisKoduId){

        try{
            return kullaniciDao.GetSektorTemsilcisiTesisIliski(sektorTemsilcisiId, tesisKoduId);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public boolean SektorTemsilcisiTesisIliskiGuncelle(SektorTemsilcisiTesisIliski sektorTemsilcisiTesisIliski){

        try{
            kullaniciDao.UpdateSektorTemsilcisiTesisIliski(sektorTemsilcisiTesisIliski);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean KullaniciNotEkleGuncelle(KullaniciNot kullaniciNot){

        try{
            if(aktifKullaniciId > 0){
                List<KullaniciNot> notlar = kullaniciDao.GetKullaniciNot(aktifKullaniciId, kullaniciNot.getTesisKoduId());
                if(notlar != null && notlar.size() > 0){
                    kullaniciDao.UpdateKullaniciNot(kullaniciNot);
                }
                else{
                    kullaniciDao.InsertKullaniciNot(kullaniciNot);
                }
            }

            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public KullaniciNot GetKullaniciNot(int tesisKoduId){

        try{
            if(aktifKullaniciId > 0){
                return kullaniciDao.GetKullaniciNot(aktifKullaniciId, tesisKoduId).get(0);
            }

            return null;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

}
