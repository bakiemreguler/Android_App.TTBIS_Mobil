package com.ttbis.ttbis_mobil_uygulama.Database;

import android.content.Context;

import com.ttbis.ttbis_mobil_uygulama.Dao.BildirimDao;
import com.ttbis.ttbis_mobil_uygulama.Entity.Bildirim;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import java.util.ArrayList;
import java.util.List;

public class BildirimDatabase {

    Context context;
    DatabaseContext dbContext;
    BildirimDao bildirimDao;
    int aktifKullaniciId = 0;

    public BildirimDatabase(Context context) {
        this.context = context;
        dbContext = DatabaseContext.getInstance(context);
        bildirimDao = dbContext.bildirimDao();
        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
            this.aktifKullaniciId = SessionUser.kullaniciBilgisi.getKullaniciId();
    }

    public boolean InsertBildirim(Bildirim data){
        try{
            Bildirim mevcutBildirim = bildirimDao.SelectBildirimByBildirimId(data.getBildirimId());
            if(mevcutBildirim == null)
                bildirimDao.InsertBildirim(data);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }
    }

    public List<Bildirim> SelectBildirimByKullaniciId(){
        try{
            if(aktifKullaniciId > 0){
                List<Bildirim> bildirimler = bildirimDao.SelectBildirimByKullaniciId(aktifKullaniciId);
                return bildirimler;
            }
            return new ArrayList<>();
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

}
