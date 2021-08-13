package com.ttbis.ttbis_mobil_uygulama.Database;

import android.content.Context;

import com.ttbis.ttbis_mobil_uygulama.Dao.FormDao;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormKategoriIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.SoruKapasite;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;

import java.util.List;

public class FormDatabase {

    Context context;
    DatabaseContext dbContext;
    FormDao formDao;

    public FormDatabase(Context context) {
        this.context = context;
        dbContext = DatabaseContext.getInstance(context);
        formDao = dbContext.formDao();
    }

    public boolean FormBilgileriEkle(FormBilgileri data){

        try{
            formDao.InsertFormBilgileri(data);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    /*public boolean FormBilgileriEskiyeAl(){

        try{
            formDao.FormBilgileriEskiyeAl();
            formDao.FormBilgileriEskiyeAl2();
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }*/

    public boolean FormKategoriBilgileriEkle(List<FormKategoriIliski> data){

        try{
            formDao.InsertFormKategoriBilgileri(data);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public FormBilgileri SelectFormBilgileriByTesisTurId(int tesisAltTurId){
        try{
            FormBilgileri formBilgileri = formDao.GetFormBilgileriByTesisTurId(tesisAltTurId).get(0);
            return formBilgileri;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public FormBilgileri SelectFormBilgileri(int formBilgileriId){
        try{
            FormBilgileri formBilgileri = formDao.GetFormBilgileri(formBilgileriId);
            return formBilgileri;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public boolean DeleteFormBilgisiById(int formBilgileriId){
        try{
            formDao.DeleteFormBilgisiById(formBilgileriId);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }
    }

    public List<FormKategoriIliski> SelectFormKategoriBilgileri(int formBilgileriId){
        try{
            List<FormKategoriIliski> formKategoriBilgileri = formDao.GetFormKategoriBilgileri(formBilgileriId);
            return formKategoriBilgileri;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<FormKategoriIliski> SelectFormKategoriBilgileriByKategoriId(int formBilgileriId, int kategoriId){
        try{
            List<FormKategoriIliski> formKategoriBilgileri = formDao.SelectFormKategoriBilgileriByKategoriId(formBilgileriId, kategoriId);
            return formKategoriBilgileri;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public boolean SoruKapasiteBilgileriEkle(List<SoruKapasite> data){

        try{
            if(data.size() > 0)
                formDao.InsertSoruKapasiteBilgileri(data);

            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public SoruKapasite SelectSoruKapasiteBilgileri(int soruId){
        try{
            List<SoruKapasite> soruKapasiteBilgileri = formDao.GetSoruKapasiteBilgileri(soruId);
            return soruKapasiteBilgileri.get(0);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<SoruKapasite> SelectSoruKapasiteBilgileri(List<Integer> soruId){
        try{
            List<SoruKapasite> soruKapasiteBilgileri = formDao.GetSoruKapasiteBilgileri(soruId);
            return soruKapasiteBilgileri;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

}
