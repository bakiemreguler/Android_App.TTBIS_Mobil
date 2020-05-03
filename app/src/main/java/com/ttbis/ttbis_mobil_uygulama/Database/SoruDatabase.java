package com.ttbis.ttbis_mobil_uygulama.Database;

import android.content.Context;

import com.ttbis.ttbis_mobil_uygulama.Dto.FotografDto;
import com.ttbis.ttbis_mobil_uygulama.Dao.SoruDao;
import com.ttbis.ttbis_mobil_uygulama.Dto.NotDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.SoruOzetDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.CevapFotografIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Helper.DatabaseHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelAramaSonucu;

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

    public boolean FotografEkle(CevapFotografIliski data){

        try{
            soruDao.InsertCevapFotograf(data);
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

    public List<Soru> KapasiteSorulariniGetirByKategoriId(int kategoriId, int formBilgileriId){

        try{
            return soruDao.GetAllSorularByKategoriIdAndSoruTipi(kategoriId, formBilgileriId, Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public List<Soru> SorulariGetirByKategoriId(int kategoriId, int formBilgileriId){

        try{
            return soruDao.GetAllSorularByKategoriId(kategoriId, formBilgileriId);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public ModelAramaSonucu SoruGetirBySiraNo(int sira, int formBilgileriId){

        try{
            int kategoriId = soruDao.GetKategoriIdBySiraNo(sira, formBilgileriId);
            List<Soru> sorular = soruDao.GetAllSorularByKategoriId(kategoriId, formBilgileriId);
            int i = 0;
            for(Soru soru:sorular){
                if(soru.getSira() == sira){
                    ModelAramaSonucu modelAramaSonucu = new ModelAramaSonucu();
                    modelAramaSonucu.kategoriId = kategoriId;
                    modelAramaSonucu.positionSoru = i;
                    return modelAramaSonucu;
                }
                i++;
            }

            return null;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public ModelAramaSonucu SoruGetirByTebligNo(String tebligNo, int formBilgileriId){

        try{
            int kategoriId = soruDao.GetKategoriIdByTebligNo(tebligNo, formBilgileriId);
            List<Soru> sorular = soruDao.GetAllSorularByKategoriId(kategoriId, formBilgileriId);
            int i = 0;
            for(Soru soru:sorular){
                if(soru.getTebligNo().equals(tebligNo)){
                    ModelAramaSonucu modelAramaSonucu = new ModelAramaSonucu();
                    modelAramaSonucu.kategoriId = kategoriId;
                    modelAramaSonucu.positionSoru = i;
                    return modelAramaSonucu;
                }
                i++;
            }

            return null;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public int SoruGetirByKategoriIdAndSiraNo(int kategoriId, String sira, int formBilgileriId){

        try{
            List<Soru> sorular = soruDao.GetAllSorularByKategoriId(kategoriId, formBilgileriId);
            int i = 0;
            for(Soru soru:sorular){
                if(soru.getSira() == Integer.parseInt(sira)){
                    return i;
                }
                i++;
            }

            return 0;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }

    }

    public int SoruGetirByKategoriIdAndTebligNo(int kategoriId, String tebligNo, int formBilgileriId){

        try{
            List<Soru> sorular = soruDao.GetAllSorularByKategoriId(kategoriId, formBilgileriId);
            int i = 0;
            for(Soru soru:sorular){
                if(soru.getTebligNo().equals(tebligNo)){
                    return i;
                }
                i++;
            }

            return 0;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }

    }

    public Cevap GetCevapBySoruId(int soruId, int tesisKoduId){

        try{
            return soruDao.GetCevapBySoruId(soruId, tesisKoduId);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public List<CevapFotografIliski> GetFotografByCevapId(int cevapId){

        try{
            return soruDao.GetFotografByCevapId(cevapId);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public List<Cevap> GetAllCevaplarByKategoriId(int kategoriId, int tesisKoduId){
        try{
            return soruDao.GetAllCevaplarByKategoriId(kategoriId, tesisKoduId);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<NotDTO> GetNotlarByOlusturanKullaniciId(int olusturanKullaniciId, int tesisKoduId){
        try {
            return soruDao.GetNotlarByOlusturanKullaniciId(olusturanKullaniciId, tesisKoduId);
        }
        catch(Exception ex){
            LogHelper.WriteLog_Exception(context,ex);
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

    public boolean DeleteCevap(Cevap cevap){

        try{
            soruDao.DeleteCevap(cevap);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean DeleteAllCevaplar(){

        try{
            soruDao.DeleteAllCevaplar();
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public int ToplamAlinabilecekPuaniGetir(int formBilgileriId){
        try{
            int puan = soruDao.GetAlinabilecekMaksimumPuan(formBilgileriId);
            return puan;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }
    }

    public int ToplamAlinanPuaniGetir(int formBilgileriId, int tesisKoduId){
        try{
            int puan = soruDao.GetAlinanToplamPuan(formBilgileriId, tesisKoduId);
            return puan;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }
    }

    public int ToplamAlinanPuaniGetirByKategoriId(int kategoriId, int formBilgileriId, int tesisKoduId){
        try{
            int puan = soruDao.GetAlinanToplamPuanByKategoriId(kategoriId, formBilgileriId, tesisKoduId);
            return puan;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }
    }

    public int ToplamCevaplananSoruSayisiGetir(int formBilgileriId, int tesisKoduId){
        try{
            int puan = soruDao.GetCevaplananSoruSayisi(formBilgileriId, tesisKoduId);
            return puan;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }
    }

    public int ToplamCevaplananSoruSayisiGetirByKategoriId(int kategoriId, int formBilgileriId, int tesisKoduId){
        try{
            int puan = soruDao.GetCevaplananSoruSayisiByKategoriId(kategoriId, formBilgileriId, tesisKoduId);
            return puan;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }
    }

    public int ToplamSoruSayisiniGetir(int formBilgileriId){
        try{
            int puan = soruDao.GetToplamSoruSayisi(formBilgileriId);
            return puan;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }
    }

    public int ToplamSoruSayisiniGetirByKategoriId(int kategoriId, int formBilgileriId){
        try{
            int puan = soruDao.GetToplamSoruSayisiByKategoriId(kategoriId, formBilgileriId);
            return puan;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }
    }

    public List<FotografDto> GetSorularVeFotograflari(int tesisKoduId){

        try{
            List<FotografDto> sorularVeFotograflar = soruDao.GetSorularFotograflari(tesisKoduId);
            return sorularVeFotograflar;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public void DeleteSoruFotograflari(List<Integer> fotografIdleriList)
    {
        try {
            soruDao.deleteFotograflar(fotografIdleriList);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context,ex);
        }
    }

    public List<Soru> SorulariGetirByKelime(String kelime, int formBilgileriId){

        try{
            return soruDao.GetSorularByKelime("%" + kelime + "%", formBilgileriId);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public int GetKategoriIdBySoruId(int soruId){
        try{
            int kategoriId = soruDao.GetKategoriIdBySoruId(soruId);
            return kategoriId;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }
    }

    public List<SoruOzetDTO> SoruOzetBilgileriGetir(int olusturanKullaniciId,int tesisKoduId,int formBilgileriId){
        try{
            List<SoruOzetDTO> sorular = soruDao.CevapPuaniSifirdanBuyukSorulariGetir(olusturanKullaniciId,tesisKoduId,formBilgileriId);
            return sorular;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }
}
