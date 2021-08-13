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
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelAramaSonucu;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.Dto.SoruOzetDTO;

import java.util.ArrayList;
import java.util.List;

public class SoruDatabase {

    Context context;
    DatabaseContext dbContext;
    SoruDao soruDao;
    int aktifKullaniciId = 0;
    int aktifSektorTemsilcisiId = 0;

    public SoruDatabase(Context context) {
        this.context = context;
        dbContext = DatabaseContext.getInstance(context);
        soruDao = dbContext.soruDao();
        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
            this.aktifKullaniciId = SessionUser.kullaniciBilgisi.getKullaniciId();
        else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
            this.aktifSektorTemsilcisiId = SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId();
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
            if(aktifKullaniciId > 0)
                return soruDao.GetCevapBySoruId(soruId, tesisKoduId, aktifKullaniciId, ozellikId);
            else if(aktifSektorTemsilcisiId > 0)
                return soruDao.GetCevapBySoruId_SektorTemsilcisi(soruId, tesisKoduId, aktifSektorTemsilcisiId, ozellikId);

            return null;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public Soru GetSoruBySoruId(int soruId, int formBilgileriId){

        try{
            return soruDao.GetSoruBySoruId(soruId, formBilgileriId);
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

    public int GetFormBilgileriIdBySoruId(int soruId){

        try{
            return soruDao.GetFormBilgileriIdBySoruId(soruId);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }

    }

    public List<Cevap> GetAllCevaplarByKategoriId(int kategoriId, int tesisKoduId, int ozellikId){
        try{
            if(aktifKullaniciId > 0)
                return soruDao.GetAllCevaplarByKategoriId(kategoriId, tesisKoduId, aktifKullaniciId, ozellikId);
            else if(aktifSektorTemsilcisiId > 0)
                return soruDao.GetAllCevaplarByKategoriId_SektorTemsilcisi(kategoriId, tesisKoduId, aktifSektorTemsilcisiId, ozellikId);

            return new ArrayList<>();
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<NotDTO> GetNotlarByOlusturanKullaniciId(int tesisKoduId, int ozellikId){
        try {
            if(aktifKullaniciId > 0)
                return soruDao.GetNotlarByOlusturanKullaniciId(aktifKullaniciId, tesisKoduId, ozellikId);
            else if(aktifSektorTemsilcisiId > 0)
                return soruDao.GetNotlarByOlusturanKullaniciId_SektorTemsilcisi(aktifSektorTemsilcisiId, tesisKoduId, ozellikId);

            return new ArrayList<>();
        }
        catch(Exception ex){
            LogHelper.WriteLog_Exception(context,ex);
            return null;
        }
    }

    public List<NotDTO> GetNotlarByOlusturanKullaniciId(){
        try {
            if(aktifKullaniciId > 0)
                return soruDao.GetNotlarByOlusturanKullaniciId(aktifKullaniciId);
            else if(aktifSektorTemsilcisiId > 0)
                return soruDao.GetNotlarByOlusturanKullaniciId_SektorTemsilcisi(aktifSektorTemsilcisiId);

            return new ArrayList<>();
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
            if(aktifKullaniciId > 0)
                soruDao.UpdateCevapSenkronizasyonSonrasi(tesisKoduId, eskiOzellikId, yeniOzellikId, aktifKullaniciId);
            else if(aktifSektorTemsilcisiId > 0)
                soruDao.UpdateCevapSenkronizasyonSonrasi_SektorTemsilcisi(tesisKoduId, eskiOzellikId, yeniOzellikId, aktifSektorTemsilcisiId);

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
            int puan = 0;

            if(aktifKullaniciId > 0)
                puan = soruDao.GetAlinanToplamPuan(formBilgileriId, tesisKoduId, aktifKullaniciId, ozellikId);
            else if(aktifSektorTemsilcisiId > 0)
                puan = soruDao.GetAlinanToplamPuan_SektorTemsilcisi(formBilgileriId, tesisKoduId, aktifSektorTemsilcisiId, ozellikId);

            return puan;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }
    }

    public int ToplamAlinanPuaniGetirByKategoriId(int kategoriId, int formBilgileriId, int tesisKoduId, int ozellikId){
        try{
            int puan = 0;

            if(aktifKullaniciId > 0)
                puan = soruDao.GetAlinanToplamPuanByKategoriId(kategoriId, formBilgileriId, tesisKoduId, aktifKullaniciId, ozellikId);
            else if(aktifSektorTemsilcisiId > 0)
                puan = soruDao.GetAlinanToplamPuanByKategoriId_SektorTemsilcisi(kategoriId, formBilgileriId, tesisKoduId, aktifSektorTemsilcisiId, ozellikId);

            return puan;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }
    }

    public int ToplamCevaplananSoruSayisiGetir(int formBilgileriId, int tesisKoduId, int ozellikId){
        try{
            int puan = 0;

            if(aktifKullaniciId > 0)
                puan = soruDao.GetCevaplananSoruSayisi(formBilgileriId, tesisKoduId, aktifKullaniciId, ozellikId);
            else if(aktifSektorTemsilcisiId > 0)
                puan = soruDao.GetCevaplananSoruSayisi_SektorTemsilcisi(formBilgileriId, tesisKoduId, aktifSektorTemsilcisiId, ozellikId);

            return puan;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }
    }

    public int ToplamCevaplananSoruSayisiGetirByKategoriId(int kategoriId, int formBilgileriId, int tesisKoduId, int ozellikId){
        try{
            int puan = 0;

            if(aktifKullaniciId > 0)
                puan = soruDao.GetCevaplananSoruSayisiByKategoriId(kategoriId, formBilgileriId, tesisKoduId, aktifKullaniciId, ozellikId);
            else if(aktifSektorTemsilcisiId > 0)
                puan = soruDao.GetCevaplananSoruSayisiByKategoriId_SektorTemsilcisi(kategoriId, formBilgileriId, tesisKoduId, aktifSektorTemsilcisiId, ozellikId);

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
            List<FotografDto> sorularVeFotograflar = new ArrayList<>();

            if(aktifKullaniciId > 0)
                sorularVeFotograflar = soruDao.GetSorularFotograflari(tesisKoduId, aktifKullaniciId, ozellikId);
            else if(aktifSektorTemsilcisiId > 0)
                sorularVeFotograflar = soruDao.GetSorularFotograflari_SektorTemsilcisi(tesisKoduId, aktifSektorTemsilcisiId, ozellikId);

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

    public void DeleteFotografByCevapId(int cevapId)
    {
        try {
            soruDao.DeleteFotografByCevapId(cevapId);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context,ex);
        }
    }

    public void UpdateFotograflar_KapasiteSilmeSonrasi(int yeniCevapId, int eskiCevapId){
        try {
            soruDao.UpdateFotograflar_KapasiteSilmeSonrasi(yeniCevapId, eskiCevapId);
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

    public List<Soru> CevaplanmayanTumSorulariGetir(int formBilgileriId, int tesisKoduId, int ozellikId){

        try{

            if(aktifKullaniciId > 0)
                return soruDao.CevaplanmayanTumSorulariGetir(formBilgileriId, tesisKoduId, ozellikId, aktifKullaniciId);
            else if(aktifSektorTemsilcisiId > 0)
                return soruDao.CevaplanmayanTumSorulariGetir(formBilgileriId, tesisKoduId, ozellikId, aktifSektorTemsilcisiId);

            return null;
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

    public List<CevapDTO> KullaniciyaAitCevaplariGetir(int tesisKoduId, int ozellikId){
        try{
            if(aktifKullaniciId > 0)
                return soruDao.KullaniciyaAitCevaplariGetir(aktifKullaniciId, tesisKoduId, ozellikId);
            else if(aktifSektorTemsilcisiId > 0)
                return soruDao.KullaniciyaAitCevaplariGetir_SektorTemsilcisi(aktifSektorTemsilcisiId, tesisKoduId, ozellikId);

            return new ArrayList<>();
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<SoruOzetDTO> SoruOzetBilgileriGetir(int tesisKoduId,int formBilgileriId, int ozellikId){
        try{
            List<SoruOzetDTO> sorular = new ArrayList<>();

            if(aktifKullaniciId > 0)
                sorular = soruDao.CevapPuaniSifirdanBuyukSorulariGetir(aktifKullaniciId,tesisKoduId,formBilgileriId, ozellikId);
            else if(aktifSektorTemsilcisiId > 0)
                sorular = soruDao.CevapPuaniSifirdanBuyukSorulariGetir_SektorTemsilcisi(aktifSektorTemsilcisiId,tesisKoduId,formBilgileriId, ozellikId);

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
            if(aktifKullaniciId > 0)
                return soruDao.IsaretliSorulariGetir(tesisKoduId, aktifKullaniciId, ozellikId);

            return new ArrayList<>();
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
