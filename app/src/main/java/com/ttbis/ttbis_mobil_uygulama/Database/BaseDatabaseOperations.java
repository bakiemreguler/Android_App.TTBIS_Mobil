package com.ttbis.ttbis_mobil_uygulama.Database;

import android.content.Context;

import com.ttbis.ttbis_mobil_uygulama.Dao.EvrakDao;
import com.ttbis.ttbis_mobil_uygulama.Dao.FormDao;
import com.ttbis.ttbis_mobil_uygulama.Dao.KodAlanlariDao;
import com.ttbis.ttbis_mobil_uygulama.Dao.SoruDao;
import com.ttbis.ttbis_mobil_uygulama.Dao.TesisDao;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;

public class BaseDatabaseOperations {

    public static void AktarimHatasindaVerileriTemizle(Context context){

        try{
            DatabaseContext dbContext = DatabaseContext.getInstance(context);

            KodAlanlariDao kodAlanlariDao = dbContext.kodAlanlariDao();
            EvrakDao evrakDao = dbContext.evrakDao();
            SoruDao soruDao = dbContext.soruDao();
            FormDao formDao = dbContext.formDao();
            TesisDao tesisDao = dbContext.tesisDao();

            kodAlanlariDao.DeleteAllKodAlanlari();
            kodAlanlariDao.DeleteAllKodKategori();
            kodAlanlariDao.DeleteAllSinifPuanIliski();
            kodAlanlariDao.DeleteAllKategoriVarsayilanSira();
            evrakDao.DeleteAllEvrak();
            formDao.DeleteAllFormBilgileri();
            formDao.DeleteAllFormKategoriIliski();
            soruDao.DeleteAllSoru();
            soruDao.DeleteAllSoruKapasite();
            tesisDao.DeleteAllTesis();
            tesisDao.DeleteAllTesisAltIsletici();
            tesisDao.DeleteAllTesisBelgeSahibi();
            tesisDao.DeleteAllTesisEkOzellik();
            tesisDao.DeleteAllTesisKapasite();
            tesisDao.DeleteAllTesisKodu();
            tesisDao.DeleteAllTesisKoduKullaniciIliski();
            tesisDao.DeleteAllTesisMalSahibi();
            tesisDao.DeleteAllTesisOzellik();
            tesisDao.DeleteAllTesisRuhsatBilgileri();
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
        }

    }

    public static void AktarimHatasindaVerileriTemizleSenkronizasyon(Context context){

        try{
            DatabaseContext dbContext = DatabaseContext.getInstance(context);

            KodAlanlariDao kodAlanlariDao = dbContext.kodAlanlariDao();

            kodAlanlariDao.DeleteAllKodAlanlari();
            kodAlanlariDao.DeleteAllKodKategori();
            kodAlanlariDao.DeleteAllSinifPuanIliski();
            kodAlanlariDao.DeleteAllKategoriVarsayilanSira();
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
        }

    }

}
