package com.ttbis.ttbis_mobil_uygulama.Database;

import android.content.Context;

import com.ttbis.ttbis_mobil_uygulama.Dto.CevapDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.FotografDto;
import com.ttbis.ttbis_mobil_uygulama.Dao.SoruDao;
import com.ttbis.ttbis_mobil_uygulama.Dto.NotDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.CevapFotografIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormIsaretliSorular;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Helper.DatabaseHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelAramaSonucu;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.Dto.SoruOzetDTO;

import java.util.List;

public class SoruDatabase {

    Context context;
    DatabaseContext dbContext;
    SoruDao soruDao;
    int aktifKullaniciId = 0;

    public SoruDatabase(Context context) {
        this.context = context;
        dbContext = DatabaseHelper.GetDbContext(context);
        soruDao = dbContext.soruDao();
        this.aktifKullaniciId = SessionUser.kullaniciBilgisi.getKullaniciId();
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

    public List<Soru> KapasiteSorulariniGetirByKategoriId(int kategoriId, int formBilgileriId){

        try{
            return soruDao.GetAllSorularByKategoriIdAndSoruTipi(kategoriId, formBilgileriId, Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public List<Soru> SoruTipineGoreSorulariGetir(int soruTipiId, int formBilgileriId){

        try{
            return soruDao.GetAllSorularBySoruTipiId(soruTipiId, formBilgileriId);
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

    public Cevap GetCevapBySoruId(int soruId, int tesisKoduId, int ozellikId){

        try{
            return soruDao.GetCevapBySoruId(soruId, tesisKoduId, aktifKullaniciId, ozellikId);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public List<Soru> SorulariGetirBySoruId(List<Integer> soruIds, int formBilgileriId){

        try{
            return soruDao.GetSorularBySoruId(soruIds, formBilgileriId);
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

    public List<Cevap> GetAllCevaplarByKategoriId(int kategoriId, int tesisKoduId, int ozellikId){
        try{
            return soruDao.GetAllCevaplarByKategoriId(kategoriId, tesisKoduId, aktifKullaniciId, ozellikId);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<NotDTO> GetNotlarByOlusturanKullaniciId(int olusturanKullaniciId, int tesisKoduId, int ozellikId){
        try {
            return soruDao.GetNotlarByOlusturanKullaniciId(olusturanKullaniciId, tesisKoduId, ozellikId);
        }
        catch(Exception ex){
            LogHelper.WriteLog_Exception(context,ex);
            return null;
        }
    }
    public List<NotDTO> GetNotlarByOlusturanKullaniciId(int olusturanKullaniciId){
        try {


            return soruDao.GetNotlarByOlusturanKullaniciId(olusturanKullaniciId);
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

    public boolean UpdateCevapSenkronizasyonSonrasi(int tesisKoduId, int eskiOzellikId, int yeniOzellikId){

        try{
            soruDao.UpdateCevapSenkronizasyonSonrasi(tesisKoduId, eskiOzellikId, yeniOzellikId, aktifKullaniciId);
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

    public int ToplamAlinanPuaniGetir(int formBilgileriId, int tesisKoduId, int ozellikId){
        try{
            int puan = soruDao.GetAlinanToplamPuan(formBilgileriId, tesisKoduId, aktifKullaniciId, ozellikId);
            return puan;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }
    }

    public int ToplamAlinanPuaniGetirByKategoriId(int kategoriId, int formBilgileriId, int tesisKoduId, int ozellikId){
        try{
            int puan = soruDao.GetAlinanToplamPuanByKategoriId(kategoriId, formBilgileriId, tesisKoduId, aktifKullaniciId, ozellikId);
            return puan;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }
    }

    public int ToplamCevaplananSoruSayisiGetir(int formBilgileriId, int tesisKoduId, int ozellikId){
        try{
            int puan = soruDao.GetCevaplananSoruSayisi(formBilgileriId, tesisKoduId, aktifKullaniciId, ozellikId);
            return puan;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }
    }

    public int ToplamCevaplananSoruSayisiGetirByKategoriId(int kategoriId, int formBilgileriId, int tesisKoduId, int ozellikId){
        try{
            int puan = soruDao.GetCevaplananSoruSayisiByKategoriId(kategoriId, formBilgileriId, tesisKoduId, aktifKullaniciId, ozellikId);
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

    public List<FotografDto> GetSorularVeFotograflari(int tesisKoduId, int ozellikId){

        try{
            List<FotografDto> sorularVeFotograflar = soruDao.GetSorularFotograflari(tesisKoduId, aktifKullaniciId, ozellikId);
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

    public List<CevapDTO> KullaniciyaAitCevaplariGetir(int kullaniciId, int tesisKoduId, int ozellikId){
        try{
            return soruDao.KullaniciyaAitCevaplariGetir(kullaniciId, tesisKoduId, ozellikId);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<SoruOzetDTO> SoruOzetBilgileriGetir(int olusturanKullaniciId,int tesisKoduId,int formBilgileriId, int ozellikId){
        try{
            List<SoruOzetDTO> sorular = soruDao.CevapPuaniSifirdanBuyukSorulariGetir(olusturanKullaniciId,tesisKoduId,formBilgileriId, ozellikId);
            return sorular;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public boolean DeleteFormIsaretliSorular(List<Integer> sorular){

        try{
            soruDao.DeleteFormIsaretliSorular(sorular);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public List<FormIsaretliSorular> IsaretliSorulariGetir(int tesisKoduId, int ozellikId){

        try{
            List<FormIsaretliSorular> data = soruDao.IsaretliSorulariGetir(tesisKoduId, aktifKullaniciId, ozellikId);
            return data;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public boolean FormIsaretliSoruEkle(List<FormIsaretliSorular> soruListesi){

        try{
            soruDao.InsertFormIsaretliSorular(soruListesi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

}
