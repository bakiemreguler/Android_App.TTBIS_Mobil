package com.ttbis.ttbis_mobil_uygulama.Database;

import android.content.Context;

import com.ttbis.ttbis_mobil_uygulama.Dao.TesisDao;
import com.ttbis.ttbis_mobil_uygulama.Dto.GorevDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.KapasiteDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisAltIsletici;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisBelgeSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisEkOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKodu;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKoduKullaniciIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisMalSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisRuhsatBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisUygulamaVerileri;
import com.ttbis.ttbis_mobil_uygulama.Helper.DatabaseHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelOzellikEklemeSonuc;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class TesisDatabase {

    Context context;
    DatabaseContext dbContext;
    TesisDao tesisDao;
    int aktifKullaniciId = 0;

    public TesisDatabase(Context context) {
        this.context = context;
        dbContext = DatabaseHelper.GetDbContext(context);
        tesisDao = dbContext.tesisDao();
        this.aktifKullaniciId = SessionUser.kullaniciBilgisi.getKullaniciId();
    }

    //region Tesis Tablosu İle Alakalı İşlemler

    public boolean TesisEkle(Tesis tesis){

        try{
            tesisDao.InsertTesis(tesis);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisBelgeBilgileriGuncelle(Tesis tesis){

        try{
            tesisDao.UpdateTesis(tesis);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public Tesis GetTesisBilgisi(int tesisId){
        try{
            Tesis tesis = tesisDao.SelectTesisBilgisi(tesisId);
            return tesis;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }
    public int GetTesisDosyaTuruId(int tesisId){
        try{
            Tesis tesis = tesisDao.SelectTesisBilgisi(tesisId);
            if(tesis!=null)
                return tesis.getDosyaTurId();
            return 0;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }
    }



    public List<Tesis> GetTesisListesi(){
        try{
            return tesisDao.SelectTesisListesi();
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    //endregion

    //region Tesis Uygulama Verileri Tablosu İle Alakalı İşlemler

    public TesisUygulamaVerileri TesisUygulamaBilgileriEkle(TesisUygulamaVerileri tesisUygulamaVerileri){

        try{
            tesisUygulamaVerileri.setOlusturanKullaniciId(aktifKullaniciId);
            tesisDao.InsertTesisUygulamaBilgileri(tesisUygulamaVerileri);
            return TesisUygulamaVerileriGetir(tesisUygulamaVerileri.getTesisId());
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public boolean TesisUygulamaBilgileriGuncelle(TesisUygulamaVerileri tesisUygulamaVerileri){

        try{
            tesisUygulamaVerileri.setOlusturanKullaniciId(aktifKullaniciId);
            tesisDao.UpdateTesisUygulamaBilgileri(tesisUygulamaVerileri);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public TesisUygulamaVerileri TesisUygulamaVerileriGetir(int tesisId){
        try{
            TesisUygulamaVerileri data = tesisDao.SelectTesisUygulamaBilgileri(tesisId, aktifKullaniciId).get(0);
            return data;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }
    public int GetTesisUygulamaDosyaTuruId(int tesisId){
        try{
            TesisUygulamaVerileri data = tesisDao.SelectTesisUygulamaBilgileri(tesisId, aktifKullaniciId).get(0);
            if(data!=null){
                return data.getDosyaTurId();
            }
            return 0;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }
    }

    //endregion

    //region Tesis Kodu Tablosu İle Alakalı İşlemler

    public boolean TesisKoduEkle(List<TesisKodu> data){

        try{
            tesisDao.InsertTesisKodu(data);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisKoduKullaniciIliskiEkle(List<TesisKoduKullaniciIliski> data){

        try{
            tesisDao.InsertTesisKoduKullaniciIliski(data);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public TesisKodu GetTesisKoduBilgisi(int tesisKoduId){
        try{
            TesisKodu data = tesisDao.GetTesisKoduBilgisi(tesisKoduId);
            return data;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<GorevDTO> SelectGorevDTOListesi(){
        try{
            List<GorevDTO> datas = tesisDao.SelectGorevDTOListesi(SessionUser.kullaniciBilgisi.getKullaniciId());

            for(int i=0; i<datas.size(); i++){
                List<TesisOzellik> ozellikListesi = GetTesisOzellikListesi(datas.get(i).TesisId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
                datas.get(i).TurSinif = StringHelper.TesisOzellikStringAl(ozellikListesi, context);
            }

            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public TesisKoduKullaniciIliski SelectTesisKoduKullaniciIliski(int tesisKoduId, int kullaniciId){
        try{
            TesisKoduKullaniciIliski data = tesisDao.SelectTesisKoduKullaniciIliski(tesisKoduId, kullaniciId).get(0);
            return data;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<TesisKoduKullaniciIliski> SelectTesisKoduKullaniciIliski(int kullaniciId){
        try{
            return tesisDao.SelectTesisKoduKullaniciIliski(kullaniciId);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    //endregion

    //region Tesis Ruhsat Bilgileri Tablosu İle Alakalı İşlemler

    public boolean TesisRuhsatBilgileriEkle(List<TesisRuhsatBilgileri> tesisRuhsatBilgileriList){

        try{
            tesisDao.InsertTesisRuhsatBilgileri(tesisRuhsatBilgileriList);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public int TesisRuhsatBilgileriEkle(TesisRuhsatBilgileri tesisRuhsatBilgileri){

        try{
            tesisRuhsatBilgileri.setOlusturanKullaniciId(aktifKullaniciId);
            int eklenenId = (int)tesisDao.InsertTesisRuhsatBilgileri(tesisRuhsatBilgileri);
            return eklenenId;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }

    }

    public boolean TesisRuhsatBilgileriGuncelle(TesisRuhsatBilgileri tesisRuhsatBilgileri){

        try{
            if(tesisRuhsatBilgileri.getDegisiklikTurId() != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                tesisRuhsatBilgileri.setOlusturanKullaniciId(aktifKullaniciId);

            tesisDao.UpdateTesisRuhsatBilgileri(tesisRuhsatBilgileri);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public List<TesisRuhsatBilgileri> GetRuhsatBilgileriListesi(int tesisId, int degisiklikTurId){
        try{
            int olusturanKullaniciFiltresi = 0;
            if(degisiklikTurId != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                olusturanKullaniciFiltresi = aktifKullaniciId;

            List<TesisRuhsatBilgileri> datas = tesisDao.SelectTesisRuhsatBilgileri(tesisId, degisiklikTurId, olusturanKullaniciFiltresi);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public boolean TesisRuhsatBilgisiSil(TesisRuhsatBilgileri tesisRuhsatBilgileri){
        try{
            tesisDao.DeleteTesisRuhsatBilgileri(tesisRuhsatBilgileri);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }
    }

    public boolean TesisRuhsatBilgisiSil(int tesisId, int degisiklikTurId){
        try{
            int olusturanKullaniciFiltresi = 0;
            if(degisiklikTurId != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                olusturanKullaniciFiltresi = aktifKullaniciId;

            tesisDao.DeleteTesisRuhsatBilgileriBelgedeUygulamada(tesisId, degisiklikTurId, olusturanKullaniciFiltresi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }
    }

    //endregion

    //region Tesis Mal Sahibi Tablosu İle Alakalı İşlemler

    public boolean TesisMalSahibiEkle(List<TesisMalSahibi> tesisMalSahibiList){

        try{
            tesisDao.InsertTesisMalSahibi(tesisMalSahibiList);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public int TesisMalSahibiEkle(TesisMalSahibi tesisMalSahibi){

        try{
            tesisMalSahibi.setOlusturanKullaniciId(aktifKullaniciId);
            int eklenenId = (int)tesisDao.InsertTesisMalSahibi(tesisMalSahibi);
            return eklenenId;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }

    }

    public boolean TesisMalSahibiGuncelle(TesisMalSahibi tesisMalSahibi){

        try{
            if(tesisMalSahibi.getDegisiklikTurId() != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                tesisMalSahibi.setOlusturanKullaniciId(aktifKullaniciId);

            tesisDao.UpdateTesisMalSahibi(tesisMalSahibi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public List<TesisMalSahibi> GetMalSahibiListesi(int tesisId, int degisiklikTurId){
        try{
            int olusturanKullaniciFiltresi = 0;
            if(degisiklikTurId != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                olusturanKullaniciFiltresi = aktifKullaniciId;

            List<TesisMalSahibi> datas = tesisDao.SelectTesisMalSahibi(tesisId, degisiklikTurId, olusturanKullaniciFiltresi);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public boolean TesisMalSahibiSil(TesisMalSahibi tesisMalSahibi){
        try{
            tesisDao.DeleteTesisMalSahibi(tesisMalSahibi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }
    }

    public boolean TesisMalSahibiSil(int tesisId, int degisiklikTurId){
        try{
            int olusturanKullaniciFiltresi = 0;
            if(degisiklikTurId != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                olusturanKullaniciFiltresi = aktifKullaniciId;

            tesisDao.DeleteTesisMalSahibiBelgedeUygulamada(tesisId, degisiklikTurId, olusturanKullaniciFiltresi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }
    }

    //endregion

    //region Tesis Belge Sahibi Tablosu İle Alakalı İşlemler

    public boolean TesisBelgeSahibiEkle(List<TesisBelgeSahibi> tesisBelgeSahibiList){

        try{
            tesisDao.InsertTesisBelgeSahibi(tesisBelgeSahibiList);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public int TesisBelgeSahibiEkle(TesisBelgeSahibi tesisBelgeSahibi){

        try{
            tesisBelgeSahibi.setOlusturanKullaniciId(aktifKullaniciId);
            int eklenenId = (int)tesisDao.InsertTesisBelgeSahibi(tesisBelgeSahibi);
            return eklenenId;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }

    }

    public boolean TesisBelgeSahibiGuncelle(TesisBelgeSahibi tesisBelgeSahibi){

        try{
            if(tesisBelgeSahibi.getDegisiklikTurId() != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                tesisBelgeSahibi.setOlusturanKullaniciId(aktifKullaniciId);

            tesisDao.UpdateTesisBelgeSahibi(tesisBelgeSahibi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisBelgeSahibiSil(TesisBelgeSahibi tesisBelgeSahibi){
        try{
            tesisDao.DeleteTesisBelgeSahibi(tesisBelgeSahibi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }
    }

    public List<TesisBelgeSahibi> GetBelgeSahibiListesi(int tesisId, int degisiklikTurId){
        try{
            int olusturanKullaniciFiltresi = 0;
            if(degisiklikTurId != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                olusturanKullaniciFiltresi = aktifKullaniciId;

            List<TesisBelgeSahibi> datas = tesisDao.SelectTesisBelgeSahibi(tesisId, degisiklikTurId, olusturanKullaniciFiltresi);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public boolean TesisBelgeSahibiSil(int tesisId, int degisiklikTurId){
        try{
            int olusturanKullaniciFiltresi = 0;
            if(degisiklikTurId != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                olusturanKullaniciFiltresi = aktifKullaniciId;

            tesisDao.DeleteTesisBelgeSahibiBelgedeUygulamada(tesisId, degisiklikTurId, olusturanKullaniciFiltresi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }
    }

    //endregion

    //region Tesis Özellik Tablosu İle Alakalı İşlemler

    public List<ModelOzellikEklemeSonuc> TesisOzellikEkle(List<TesisOzellik> tesisOzellikList){

        try{
            List<ModelOzellikEklemeSonuc> eklemeSonucListesi = new ArrayList<>();
            for(TesisOzellik ozellik : tesisOzellikList){
                ModelOzellikEklemeSonuc modelOzellikEklemeSonuc = new ModelOzellikEklemeSonuc();
                modelOzellikEklemeSonuc.mevcutOzellikId = ozellik.getTtbisOzellikId();

                int eklenenId = (int)tesisDao.InsertTesisOzellik(ozellik);
                modelOzellikEklemeSonuc.yeniOzellikId = eklenenId;

                eklemeSonucListesi.add(modelOzellikEklemeSonuc);
            }

            return eklemeSonucListesi;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

    public int TesisOzellikEkle(TesisOzellik tesisOzellik){

        try{
            tesisOzellik.setOlusturanKullaniciId(aktifKullaniciId);
            return (int)tesisDao.InsertTesisOzellik(tesisOzellik);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }

    }

    public boolean TesisOzellikGuncelle(TesisOzellik tesisOzellik){

        try{
            if(tesisOzellik.getDegisiklikTurId() != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                tesisOzellik.setOlusturanKullaniciId(aktifKullaniciId);

            tesisDao.UpdateTesisOzellik(tesisOzellik);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisOzellikSil(TesisOzellik tesisOzellik){
        try{
            tesisDao.DeleteTesisOzellik(tesisOzellik);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }
    }

    public List<TesisOzellik> GetTesisOzellikListesi(int tesisId, int degisiklikTurId){
        try{
            int olusturanKullaniciFiltresi = 0;
            if(degisiklikTurId != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                olusturanKullaniciFiltresi = aktifKullaniciId;

            List<TesisOzellik> datas = tesisDao.SelectTesisOzellik(tesisId, degisiklikTurId, olusturanKullaniciFiltresi);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }
    public List<TesisOzellik> GetTesisOzellikListesiByTesisId(int tesisId){
        try{

            List<TesisOzellik> datas = tesisDao.SelectTesisOzellik(tesisId,Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA,aktifKullaniciId);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public TesisOzellik SelectTesisOzellikByTesisOzellikId(int tesisOzellikId){
        try{
            TesisOzellik datas = tesisDao.SelectTesisOzellikByTesisOzellikId(tesisOzellikId);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public TesisOzellik SelectTesisOzellikByTtbisOzellikId(int ttbisOzellikId){
        try{
            TesisOzellik datas = tesisDao.SelectTesisOzellikByTtbisOzellikId(ttbisOzellikId);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public boolean TesisOzellikSil(int tesisId, int degisiklikTurId){
        try{
            int olusturanKullaniciFiltresi = 0;
            if(degisiklikTurId != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                olusturanKullaniciFiltresi = aktifKullaniciId;

            tesisDao.DeleteTesisOzellikBelgedeUygulamada(tesisId, degisiklikTurId, olusturanKullaniciFiltresi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }
    }

    //endregion

    //region Tesis Ek Özellik Tablosu İle Alakalı İşlemler

    public boolean TesisEkOzellikEkle(List<TesisEkOzellik> tesisEkOzellikList){

        try{
            tesisDao.InsertTesisEkOzellik(tesisEkOzellikList);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public int TesisEkOzellikEkle(TesisEkOzellik tesisEkOzellik){

        try{
            tesisEkOzellik.setOlusturanKullaniciId(aktifKullaniciId);
            return (int)tesisDao.InsertTesisEkOzellik(tesisEkOzellik);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }

    }

    public boolean TesisEkOzellikGuncelle(TesisEkOzellik tesisEkOzellik){

        try{
            if(tesisEkOzellik.getDegisiklikTurId() != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                tesisEkOzellik.setOlusturanKullaniciId(aktifKullaniciId);

            tesisDao.UpdateTesisEkOzellik(tesisEkOzellik);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisEkOzellikSil(TesisEkOzellik tesisEkOzellik){
        try{
            tesisDao.DeleteTesisEkOzellik(tesisEkOzellik);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }
    }

    public List<TesisEkOzellik> GetTesisEkOzellikListesi(int tesisId, int degisiklikTurId){
        try{
            int olusturanKullaniciFiltresi = 0;
            if(degisiklikTurId != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                olusturanKullaniciFiltresi = aktifKullaniciId;

            List<TesisEkOzellik> datas = tesisDao.SelectTesisEkOzellik(tesisId, degisiklikTurId, olusturanKullaniciFiltresi);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public boolean TesisEkOzellikSil(int tesisId, int degisiklikTurId){
        try{
            int olusturanKullaniciFiltresi = 0;
            if(degisiklikTurId != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                olusturanKullaniciFiltresi = aktifKullaniciId;

            tesisDao.DeleteTesisEkOzellikBelgedeUygulamada(tesisId, degisiklikTurId, olusturanKullaniciFiltresi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }
    }

    //endregion

    //region Tesis Alt İşletici Tablosu İle Alakalı İşlemler

    public boolean TesisAltIsleticiEkle(List<TesisAltIsletici> tesisAltIsleticiList){

        try{
            tesisDao.InsertTesisAltIsletici(tesisAltIsleticiList);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    //endregion

    //region Tesis Kapasite Tablosu İle Alakalı İşlemler

    public boolean TesisKapasiteEkle(List<TesisKapasite> tesisKapasiteList){

        try{
            tesisDao.InsertTesisKapasite(tesisKapasiteList);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public int TesisKapasiteEkle(TesisKapasite tesisKapasite){

        try{
            tesisKapasite.setOlusturanKullaniciId(aktifKullaniciId);
            int eklenenId = (int)tesisDao.InsertTesisKapasite(tesisKapasite);
            return eklenenId;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }

    }

    public boolean TesisKapasiteGuncelle(TesisKapasite tesisKapasite){

        try{
            if(tesisKapasite.getDegisiklikTurId() != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                tesisKapasite.setOlusturanKullaniciId(aktifKullaniciId);

            tesisDao.UpdateTesisKapasite(tesisKapasite);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisKapasiteGuncelle(int tesisId, int degisiklikTurId, int eskiOzellikId, int yeniOzellikId){

        try{
            int kullaniciIdBilgisi = 0;
            if(degisiklikTurId != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                kullaniciIdBilgisi = aktifKullaniciId;

            tesisDao.UpdateTesisKapasite(tesisId, degisiklikTurId, kullaniciIdBilgisi, eskiOzellikId, yeniOzellikId);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisKapasiteSil(TesisKapasite data){

        try{
            tesisDao.DeleteTesisKapasite(data);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public List<TesisKapasite> GetKapasiteBilgisiByOzellikId(int tesisId, int degisiklikTurId, int ozellikId){
        try{
            int olusturanKullaniciFiltresi = 0;
            if(degisiklikTurId != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                olusturanKullaniciFiltresi = aktifKullaniciId;

            List<TesisKapasite> datas = tesisDao.SelectTesisKapasiteByOzellikId(tesisId, degisiklikTurId, olusturanKullaniciFiltresi, ozellikId);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<KapasiteDTO> GetKapasiteDTOByTesisIdByOzellikId(int tesisId, int degisiklikTurId, int ozellikId){
        try{
            int olusturanKullaniciFiltresi = 0;
            if(degisiklikTurId != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                olusturanKullaniciFiltresi = aktifKullaniciId;

            List<KapasiteDTO> datas = tesisDao.GetKapasiteDtoListesiByTesisIdByOzellikId(tesisId, degisiklikTurId, olusturanKullaniciFiltresi, ozellikId);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<TesisKapasite> GetKapasiteBilgisi(int tesisId, int degisiklikTurId){
        try{
            int olusturanKullaniciFiltresi = 0;
            if(degisiklikTurId != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                olusturanKullaniciFiltresi = aktifKullaniciId;

            List<TesisKapasite> datas = tesisDao.SelectTesisKapasite(tesisId, degisiklikTurId, olusturanKullaniciFiltresi);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<TesisKapasite> GetKapasiteBilgisi(int tesisId,int tesisOzellikId, int degisiklikTurId){
        try{
            int olusturanKullaniciFiltresi = 0;
            if(degisiklikTurId != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                olusturanKullaniciFiltresi = aktifKullaniciId;

            List<TesisKapasite> datas = tesisDao.SelectTesisKapasite(tesisId,tesisOzellikId, degisiklikTurId, olusturanKullaniciFiltresi);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<TesisKapasite> GetKapasiteBilgisi(int tesisId,int tesisOzellikId, int degisiklikTurId,int kismiDurumId){
        try{
            int olusturanKullaniciFiltresi = 0;
            if(degisiklikTurId != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                olusturanKullaniciFiltresi = aktifKullaniciId;

            List<TesisKapasite> datas = tesisDao.SelectTesisKapasite(tesisId,tesisOzellikId, degisiklikTurId, olusturanKullaniciFiltresi,kismiDurumId);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }





    public List<KapasiteDTO> GetKapasiteDTOByTesisId(int tesisId, int degisiklikTurId){
        try{
            int olusturanKullaniciFiltresi = 0;
            if(degisiklikTurId != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                olusturanKullaniciFiltresi = aktifKullaniciId;

            List<KapasiteDTO> datas = tesisDao.GetKapasiteDtoListesiByTesisId(tesisId, degisiklikTurId, olusturanKullaniciFiltresi);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public boolean TesisKapasiteSil(int tesisId, int degisiklikTurId){
        try{
            int olusturanKullaniciFiltresi = 0;
            if(degisiklikTurId != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE)
                olusturanKullaniciFiltresi = aktifKullaniciId;

            tesisDao.DeleteTesisKapasiteBelgedeUygulamada(tesisId, degisiklikTurId, olusturanKullaniciFiltresi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }
    }

    //endregion

    public TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO TesisBelgeKunyeBilgileriGetir(int tesisId){
        try{
            TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO data = tesisDao.SelectTesisBelgeKunyeBilgileri(tesisId);
            data.belgeSahibiList = data.belgeSahibiList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE).collect(Collectors.toList());
            data.malSahibiList = data.malSahibiList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE).collect(Collectors.toList());
            data.ruhsatBilgileriList = data.ruhsatBilgileriList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE).collect(Collectors.toList());
            data.tesisOzellikList = data.tesisOzellikList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE).collect(Collectors.toList());
            data.tesisEkOzellikList = data.tesisEkOzellikList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE).collect(Collectors.toList());
            return data;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }
    public TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO TesisUygulamaKunyeBilgileriGetir(int tesisId){
        try{
            TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO data = tesisDao.SelectTesisBelgeKunyeBilgileri(tesisId);
            data.belgeSahibiList = data.belgeSahibiList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA).collect(Collectors.toList());
            data.malSahibiList = data.malSahibiList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA).collect(Collectors.toList());
            data.ruhsatBilgileriList = data.ruhsatBilgileriList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA).collect(Collectors.toList());
            data.tesisOzellikList = data.tesisOzellikList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA).collect(Collectors.toList());
            data.tesisEkOzellikList = data.tesisEkOzellikList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA).collect(Collectors.toList());
            return data;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

}
