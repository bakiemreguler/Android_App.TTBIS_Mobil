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
    int aktifSektorTemsilcisiId = 0;

    public TesisDatabase(Context context) {
        this.context = context;
        dbContext = DatabaseContext.getInstance(context);
        tesisDao = dbContext.tesisDao();
        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
            this.aktifKullaniciId = SessionUser.kullaniciBilgisi.getKullaniciId();
        else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
            this.aktifSektorTemsilcisiId = SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId();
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
            if(aktifKullaniciId > 0)
                tesisUygulamaVerileri.setOlusturanKullaniciId(aktifKullaniciId);
            else if(aktifSektorTemsilcisiId > 0)
                tesisUygulamaVerileri.setOlusturanSektorTemsilcisiId(aktifSektorTemsilcisiId);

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
            if(aktifKullaniciId > 0)
                tesisUygulamaVerileri.setOlusturanKullaniciId(aktifKullaniciId);
            else if(aktifSektorTemsilcisiId > 0)
                tesisUygulamaVerileri.setOlusturanSektorTemsilcisiId(aktifSektorTemsilcisiId);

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
            if(aktifKullaniciId > 0)
                return tesisDao.SelectTesisUygulamaBilgileri(tesisId, aktifKullaniciId).get(0);
            else if(aktifSektorTemsilcisiId > 0)
                return tesisDao.SelectTesisUygulamaBilgileri_SektorTemsilcisi(tesisId, aktifSektorTemsilcisiId).get(0);

            return null;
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

    public boolean TesisKoduEkle(TesisKodu data){

        try{
            tesisDao.InsertTesisKodu(data);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisKoduGuncelle(TesisKodu data){

        try{
            tesisDao.UpdateTesisKodu(data);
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

    public boolean TesisKoduKullaniciIliskiEkle(TesisKoduKullaniciIliski data){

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

    public List<GorevDTO> SelectGorevDTOListesi_SektorTemsilcisi(){
        try{
            List<GorevDTO> datas = tesisDao.SelectGorevDTOListesi_SektorTemsilcisi(SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId());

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

    public boolean UpdateTesisKoduKullaniciIliski(TesisKoduKullaniciIliski data){
        try{
            tesisDao.UpdateTesisKoduKullaniciIliski(data);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }
    }

    public boolean TesisKoduKullaniciIliskiAktifYap(TesisKoduKullaniciIliski data){

        try{
            tesisDao.InsertTesisKoduKullaniciIliski(data);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisKoduKullaniciIliskiPasifYap(TesisKoduKullaniciIliski data){

        try{
            tesisDao.InsertTesisKoduKullaniciIliski(data);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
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
            if(aktifKullaniciId > 0)
                tesisRuhsatBilgileri.setOlusturanKullaniciId(aktifKullaniciId);
            else if(aktifSektorTemsilcisiId > 0)
                tesisRuhsatBilgileri.setOlusturanSektorTemsilcisiId(aktifSektorTemsilcisiId);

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
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(tesisRuhsatBilgileri.getDegisiklikTurId());
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                tesisRuhsatBilgileri.setOlusturanKullaniciId(filtreModel.olusturanKullaniciIdFiltresi);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                tesisRuhsatBilgileri.setOlusturanSektorTemsilcisiId(filtreModel.olusturanSektorTemsilcisiIdFiltresi);
            else{
                tesisRuhsatBilgileri.setOlusturanKullaniciId(0);
                tesisRuhsatBilgileri.setOlusturanSektorTemsilcisiId(0);
            }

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
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(degisiklikTurId);
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                return tesisDao.SelectTesisRuhsatBilgileri(tesisId, degisiklikTurId, filtreModel.olusturanKullaniciIdFiltresi);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                return tesisDao.SelectTesisRuhsatBilgileri_SektorTemsilcisi(tesisId, degisiklikTurId, filtreModel.olusturanSektorTemsilcisiIdFiltresi);
            else
                return tesisDao.SelectTesisRuhsatBilgileri(tesisId, degisiklikTurId, 0);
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
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(degisiklikTurId);
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                tesisDao.DeleteTesisRuhsatBilgileriBelgedeUygulamada(tesisId, degisiklikTurId, filtreModel.olusturanKullaniciIdFiltresi);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                tesisDao.DeleteTesisRuhsatBilgileriBelgedeUygulamada_SektorTemsilcisi(tesisId, degisiklikTurId, filtreModel.olusturanSektorTemsilcisiIdFiltresi);
            else
                tesisDao.DeleteTesisRuhsatBilgileriBelgedeUygulamada(tesisId, degisiklikTurId, 0);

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
            if(aktifKullaniciId > 0)
                tesisMalSahibi.setOlusturanKullaniciId(aktifKullaniciId);
            else if(aktifSektorTemsilcisiId > 0)
                tesisMalSahibi.setOlusturanSektorTemsilcisiId(aktifSektorTemsilcisiId);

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
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(tesisMalSahibi.getDegisiklikTurId());
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                tesisMalSahibi.setOlusturanKullaniciId(filtreModel.olusturanKullaniciIdFiltresi);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                tesisMalSahibi.setOlusturanSektorTemsilcisiId(filtreModel.olusturanSektorTemsilcisiIdFiltresi);
            else{
                tesisMalSahibi.setOlusturanKullaniciId(0);
                tesisMalSahibi.setOlusturanSektorTemsilcisiId(0);
            }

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
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(degisiklikTurId);
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                return tesisDao.SelectTesisMalSahibi(tesisId, degisiklikTurId, filtreModel.olusturanKullaniciIdFiltresi);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                return tesisDao.SelectTesisMalSahibi_SektorTemsilcisi(tesisId, degisiklikTurId, filtreModel.olusturanSektorTemsilcisiIdFiltresi);
            else
                return tesisDao.SelectTesisMalSahibi(tesisId, degisiklikTurId, 0);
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
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(degisiklikTurId);
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                tesisDao.DeleteTesisMalSahibiBelgedeUygulamada(tesisId, degisiklikTurId, filtreModel.olusturanKullaniciIdFiltresi);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                tesisDao.DeleteTesisMalSahibiBelgedeUygulamada_SektorTemsilcisi(tesisId, degisiklikTurId, filtreModel.olusturanSektorTemsilcisiIdFiltresi);
            else
                tesisDao.DeleteTesisMalSahibiBelgedeUygulamada(tesisId, degisiklikTurId, 0);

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
            if(aktifKullaniciId > 0)
                tesisBelgeSahibi.setOlusturanKullaniciId(aktifKullaniciId);
            else if(aktifSektorTemsilcisiId > 0)
                tesisBelgeSahibi.setOlusturanSektorTemsilcisiId(aktifSektorTemsilcisiId);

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
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(tesisBelgeSahibi.getDegisiklikTurId());
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                tesisBelgeSahibi.setOlusturanKullaniciId(filtreModel.olusturanKullaniciIdFiltresi);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                tesisBelgeSahibi.setOlusturanSektorTemsilcisiId(filtreModel.olusturanSektorTemsilcisiIdFiltresi);
            else{
                tesisBelgeSahibi.setOlusturanKullaniciId(0);
                tesisBelgeSahibi.setOlusturanSektorTemsilcisiId(0);
            }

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
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(degisiklikTurId);
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                return tesisDao.SelectTesisBelgeSahibi(tesisId, degisiklikTurId, filtreModel.olusturanKullaniciIdFiltresi);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                return tesisDao.SelectTesisBelgeSahibi_SektorTemsilcisi(tesisId, degisiklikTurId, filtreModel.olusturanSektorTemsilcisiIdFiltresi);
            else
                return tesisDao.SelectTesisBelgeSahibi(tesisId, degisiklikTurId, 0);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public boolean TesisBelgeSahibiSil(int tesisId, int degisiklikTurId){
        try{
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(degisiklikTurId);
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                tesisDao.DeleteTesisBelgeSahibiBelgedeUygulamada(tesisId, degisiklikTurId, filtreModel.olusturanKullaniciIdFiltresi);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                tesisDao.DeleteTesisBelgeSahibiBelgedeUygulamada_SektorTemsilcisi(tesisId, degisiklikTurId, filtreModel.olusturanSektorTemsilcisiIdFiltresi);
            else
                tesisDao.DeleteTesisBelgeSahibiBelgedeUygulamada(tesisId, degisiklikTurId, 0);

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
            if(aktifKullaniciId > 0)
                tesisOzellik.setOlusturanKullaniciId(aktifKullaniciId);
            else if(aktifSektorTemsilcisiId > 0)
                tesisOzellik.setOlusturanSektorTemsilcisiId(aktifSektorTemsilcisiId);

            return (int)tesisDao.InsertTesisOzellik(tesisOzellik);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }

    }

    public boolean TesisOzellikGuncelle(TesisOzellik tesisOzellik){

        try{
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(tesisOzellik.getDegisiklikTurId());
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                tesisOzellik.setOlusturanKullaniciId(filtreModel.olusturanKullaniciIdFiltresi);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                tesisOzellik.setOlusturanSektorTemsilcisiId(filtreModel.olusturanSektorTemsilcisiIdFiltresi);
            else{
                tesisOzellik.setOlusturanKullaniciId(0);
                tesisOzellik.setOlusturanSektorTemsilcisiId(0);
            }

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
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(degisiklikTurId);
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                return tesisDao.SelectTesisOzellik(tesisId, degisiklikTurId, filtreModel.olusturanKullaniciIdFiltresi);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                return tesisDao.SelectTesisOzellik_SektorTemsilcisi(tesisId, degisiklikTurId, filtreModel.olusturanSektorTemsilcisiIdFiltresi);
            else
                return tesisDao.SelectTesisOzellik(tesisId, degisiklikTurId, 0);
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
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(degisiklikTurId);
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                tesisDao.DeleteTesisOzellikBelgedeUygulamada(tesisId, degisiklikTurId, filtreModel.olusturanKullaniciIdFiltresi);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                tesisDao.DeleteTesisOzellikBelgedeUygulamada_SektorTemsilcisi(tesisId, degisiklikTurId, filtreModel.olusturanSektorTemsilcisiIdFiltresi);
            else
                tesisDao.DeleteTesisOzellikBelgedeUygulamada(tesisId, degisiklikTurId, 0);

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
            if(aktifKullaniciId > 0)
                tesisEkOzellik.setOlusturanKullaniciId(aktifKullaniciId);
            else if(aktifSektorTemsilcisiId > 0)
                tesisEkOzellik.setOlusturanSektorTemsilcisiId(aktifSektorTemsilcisiId);

            return (int)tesisDao.InsertTesisEkOzellik(tesisEkOzellik);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }

    }

    public boolean TesisEkOzellikGuncelle(TesisEkOzellik tesisEkOzellik){

        try{
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(tesisEkOzellik.getDegisiklikTurId());
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                tesisEkOzellik.setOlusturanKullaniciId(filtreModel.olusturanKullaniciIdFiltresi);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                tesisEkOzellik.setOlusturanSektorTemsilcisiId(filtreModel.olusturanSektorTemsilcisiIdFiltresi);
            else{
                tesisEkOzellik.setOlusturanKullaniciId(0);
                tesisEkOzellik.setOlusturanSektorTemsilcisiId(0);
            }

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
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(degisiklikTurId);
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                return tesisDao.SelectTesisEkOzellik(tesisId, degisiklikTurId, filtreModel.olusturanKullaniciIdFiltresi);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                return tesisDao.SelectTesisEkOzellik_SektorTemsilcisi(tesisId, degisiklikTurId, filtreModel.olusturanSektorTemsilcisiIdFiltresi);
            else
                return tesisDao.SelectTesisEkOzellik(tesisId, degisiklikTurId, 0);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public boolean TesisEkOzellikSil(int tesisId, int degisiklikTurId){
        try{
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(degisiklikTurId);
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                tesisDao.DeleteTesisEkOzellikBelgedeUygulamada(tesisId, degisiklikTurId, filtreModel.olusturanKullaniciIdFiltresi);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                tesisDao.DeleteTesisEkOzellikBelgedeUygulamada_SektorTemsilcisi(tesisId, degisiklikTurId, filtreModel.olusturanSektorTemsilcisiIdFiltresi);
            else
                tesisDao.DeleteTesisEkOzellikBelgedeUygulamada(tesisId, degisiklikTurId, 0);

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
            if(aktifKullaniciId > 0)
                tesisKapasite.setOlusturanKullaniciId(aktifKullaniciId);
            else if(aktifSektorTemsilcisiId > 0)
                tesisKapasite.setOlusturanSektorTemsilcisiId(aktifSektorTemsilcisiId);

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
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(tesisKapasite.getDegisiklikTurId());
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                tesisKapasite.setOlusturanKullaniciId(filtreModel.olusturanKullaniciIdFiltresi);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                tesisKapasite.setOlusturanSektorTemsilcisiId(filtreModel.olusturanSektorTemsilcisiIdFiltresi);
            else{
                tesisKapasite.setOlusturanKullaniciId(0);
                tesisKapasite.setOlusturanSektorTemsilcisiId(0);
            }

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
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(degisiklikTurId);
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                tesisDao.UpdateTesisKapasite(tesisId, degisiklikTurId, filtreModel.olusturanKullaniciIdFiltresi, eskiOzellikId, yeniOzellikId);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                tesisDao.UpdateTesisKapasite_SektorTemsilcisi(tesisId, degisiklikTurId, filtreModel.olusturanSektorTemsilcisiIdFiltresi, eskiOzellikId, yeniOzellikId);
            else
                tesisDao.UpdateTesisKapasite(tesisId, degisiklikTurId, 0, eskiOzellikId, yeniOzellikId);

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
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(degisiklikTurId);
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                return tesisDao.SelectTesisKapasiteByOzellikId(tesisId, degisiklikTurId, filtreModel.olusturanKullaniciIdFiltresi, ozellikId);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                return tesisDao.SelectTesisKapasiteByOzellikId_SektorTemsilcisi(tesisId, degisiklikTurId, filtreModel.olusturanSektorTemsilcisiIdFiltresi, ozellikId);
            else
                return tesisDao.SelectTesisKapasiteByOzellikId(tesisId, degisiklikTurId, 0, ozellikId);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<KapasiteDTO> GetKapasiteDTOByTesisIdByOzellikId(int tesisId, int degisiklikTurId, int ozellikId){
        try{
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(degisiklikTurId);
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                return tesisDao.GetKapasiteDtoListesiByTesisIdByOzellikId(tesisId, degisiklikTurId, filtreModel.olusturanKullaniciIdFiltresi, ozellikId);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                return tesisDao.GetKapasiteDtoListesiByTesisIdByOzellikId_SektorTemsilcisi(tesisId, degisiklikTurId, filtreModel.olusturanSektorTemsilcisiIdFiltresi, ozellikId);
            else
                return tesisDao.GetKapasiteDtoListesiByTesisIdByOzellikId(tesisId, degisiklikTurId, 0, ozellikId);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<TesisKapasite> GetKapasiteBilgisi(int tesisId, int degisiklikTurId){
        try{
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(degisiklikTurId);
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                return tesisDao.SelectTesisKapasite(tesisId, degisiklikTurId, filtreModel.olusturanKullaniciIdFiltresi);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                return tesisDao.SelectTesisKapasite_SektorTemsilcisi(tesisId, degisiklikTurId, filtreModel.olusturanSektorTemsilcisiIdFiltresi);
            else
                return tesisDao.SelectTesisKapasite(tesisId, degisiklikTurId, 0);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<TesisKapasite> GetKapasiteBilgisi(int tesisId,int tesisOzellikId, int degisiklikTurId){
        try{
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(degisiklikTurId);
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                return tesisDao.SelectTesisKapasite(tesisId,tesisOzellikId, degisiklikTurId, filtreModel.olusturanKullaniciIdFiltresi);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                return tesisDao.SelectTesisKapasite_SektorTemsilcisi(tesisId,tesisOzellikId, degisiklikTurId, filtreModel.olusturanSektorTemsilcisiIdFiltresi);
            else
                return tesisDao.SelectTesisKapasite(tesisId,tesisOzellikId, degisiklikTurId, 0);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<TesisKapasite> GetKapasiteBilgisi(int tesisId,int tesisOzellikId, int degisiklikTurId,int kismiDurumId){
        try{
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(degisiklikTurId);
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                return tesisDao.SelectTesisKapasite(tesisId,tesisOzellikId, degisiklikTurId, filtreModel.olusturanKullaniciIdFiltresi, kismiDurumId);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                return tesisDao.SelectTesisKapasite_SektorTemsilcisi(tesisId,tesisOzellikId, degisiklikTurId, filtreModel.olusturanSektorTemsilcisiIdFiltresi, kismiDurumId);
            else
                return tesisDao.SelectTesisKapasite(tesisId,tesisOzellikId, degisiklikTurId, 0, kismiDurumId);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<KapasiteDTO> GetKapasiteDTOByTesisId(int tesisId, int degisiklikTurId){
        try{
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(degisiklikTurId);
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                return tesisDao.GetKapasiteDtoListesiByTesisId(tesisId, degisiklikTurId, filtreModel.olusturanKullaniciIdFiltresi);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                return tesisDao.GetKapasiteDtoListesiByTesisId_SektorTemsilcisi(tesisId, degisiklikTurId, filtreModel.olusturanSektorTemsilcisiIdFiltresi);
            else
                return tesisDao.GetKapasiteDtoListesiByTesisId(tesisId, degisiklikTurId, 0);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public boolean TesisKapasiteSil(int tesisId, int degisiklikTurId){
        try{
            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(degisiklikTurId);
            if(filtreModel.olusturanKullaniciIdFiltresi > 0)
                tesisDao.DeleteTesisKapasiteBelgedeUygulamada(tesisId, degisiklikTurId, filtreModel.olusturanKullaniciIdFiltresi);
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0)
                tesisDao.DeleteTesisKapasiteBelgedeUygulamada_SektorTemsilcisi(tesisId, degisiklikTurId, filtreModel.olusturanSektorTemsilcisiIdFiltresi);
            else
                tesisDao.DeleteTesisKapasiteBelgedeUygulamada(tesisId, degisiklikTurId, 0);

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

            KullaniciFiltresiModel filtreModel = KullaniciFiltresiAl(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);

            if(filtreModel.olusturanKullaniciIdFiltresi > 0){
                data.belgeSahibiList = data.belgeSahibiList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA && t.getOlusturanKullaniciId() == filtreModel.olusturanKullaniciIdFiltresi).collect(Collectors.toList());
                data.malSahibiList = data.malSahibiList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA && t.getOlusturanKullaniciId() == filtreModel.olusturanKullaniciIdFiltresi).collect(Collectors.toList());
                data.ruhsatBilgileriList = data.ruhsatBilgileriList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA && t.getOlusturanKullaniciId() == filtreModel.olusturanKullaniciIdFiltresi).collect(Collectors.toList());
                data.tesisOzellikList = data.tesisOzellikList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA && t.getOlusturanKullaniciId() == filtreModel.olusturanKullaniciIdFiltresi).collect(Collectors.toList());
                data.tesisEkOzellikList = data.tesisEkOzellikList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA && t.getOlusturanKullaniciId() == filtreModel.olusturanKullaniciIdFiltresi).collect(Collectors.toList());
            }
            else if(filtreModel.olusturanSektorTemsilcisiIdFiltresi > 0){
                data.belgeSahibiList = data.belgeSahibiList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA && t.getOlusturanSektorTemsilcisiId() == filtreModel.olusturanSektorTemsilcisiIdFiltresi).collect(Collectors.toList());
                data.malSahibiList = data.malSahibiList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA && t.getOlusturanSektorTemsilcisiId() == filtreModel.olusturanSektorTemsilcisiIdFiltresi).collect(Collectors.toList());
                data.ruhsatBilgileriList = data.ruhsatBilgileriList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA && t.getOlusturanSektorTemsilcisiId() == filtreModel.olusturanSektorTemsilcisiIdFiltresi).collect(Collectors.toList());
                data.tesisOzellikList = data.tesisOzellikList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA && t.getOlusturanSektorTemsilcisiId() == filtreModel.olusturanSektorTemsilcisiIdFiltresi).collect(Collectors.toList());
                data.tesisEkOzellikList = data.tesisEkOzellikList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA && t.getOlusturanSektorTemsilcisiId() == filtreModel.olusturanSektorTemsilcisiIdFiltresi).collect(Collectors.toList());
            }

            return data;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    private class KullaniciFiltresiModel{
        public int olusturanKullaniciIdFiltresi = 0;
        public int olusturanSektorTemsilcisiIdFiltresi = 0;
    }

    public KullaniciFiltresiModel KullaniciFiltresiAl(int degisiklikTurId){
        int olusturanKullaniciFiltresi = 0;
        int olusturanSektorTemsilcisiFiltresi = 0;
        if(degisiklikTurId != Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE){
            if(aktifKullaniciId > 0)
                olusturanKullaniciFiltresi = aktifKullaniciId;
            else if(aktifSektorTemsilcisiId > 0)
                olusturanSektorTemsilcisiFiltresi = aktifSektorTemsilcisiId;
        }
        KullaniciFiltresiModel kullaniciFiltresiModel = new KullaniciFiltresiModel();
        kullaniciFiltresiModel.olusturanKullaniciIdFiltresi = olusturanKullaniciFiltresi;
        kullaniciFiltresiModel.olusturanSektorTemsilcisiIdFiltresi = olusturanSektorTemsilcisiFiltresi;

        return kullaniciFiltresiModel;
    }

    public void TesisleIlgiliVerileriSil(int tesisId){
        try{
            tesisDao.DeleteAllTesisByTesisId(tesisId);
            tesisDao.DeleteAllTesisAltIsleticiByTesisId(tesisId);
            tesisDao.DeleteAllTesisBelgeSahibiByTesisId(tesisId);
            tesisDao.DeleteAllTesisEkOzellikByTesisId(tesisId);
            tesisDao.DeleteAllTesisKapasiteByTesisId(tesisId);
            tesisDao.DeleteAllTesisKoduByTesisId(tesisId);
            tesisDao.DeleteAllTesisMalSahibiByTesisId(tesisId);
            tesisDao.DeleteAllTesisOzellikByTesisId(tesisId);
            tesisDao.DeleteAllTesisRuhsatBilgileriByTesisId(tesisId);

            int tesisKoduId = tesisDao.GetTesisKoduBilgisiByTesisId(tesisId).getTesisKoduId();
            tesisDao.DeleteAllTesisKoduKullaniciIliskiByTesisId(tesisKoduId);
        }
        catch (Exception ex){

        }
    }

}
