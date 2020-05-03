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
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import java.util.List;
import java.util.stream.Collectors;

public class TesisDatabase {

    Context context;
    DatabaseContext dbContext;
    TesisDao tesisDao;

    public TesisDatabase(Context context) {
        this.context = context;
        dbContext = DatabaseHelper.GetDbContext(context);
        tesisDao = dbContext.tesisDao();
    }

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
            tesisDao.UpdateTesisKapasite(tesisKapasite);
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

    public List<TesisKapasite> GetKapasiteBilgisi(int tesisId, int degisiklikTurId){
        try{
            List<TesisKapasite> datas = tesisDao.SelectTesisKapasite(tesisId, degisiklikTurId);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<TesisKapasite> GetKapasiteBilgisiByKodAlanlariParentId(int tesisId, int parentId){
        try{
            List<TesisKapasite> datas = tesisDao.SelectTesisKapasiteByKodAlanlariParentId(tesisId, parentId);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public List<KapasiteDTO> GetKapasiteDTOByTesisId(int tesisId){
        try{
            List<KapasiteDTO> datas = tesisDao.GetKapasiteDtoListesiByTesisId(tesisId);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    //region Tesis Özellik Bilgileri İle İlgili Metotlar

    public boolean TesisOzellikEkle(List<TesisOzellik> tesisOzellikList){

        try{
            tesisDao.InsertTesisOzellik(tesisOzellikList);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public int TesisOzellikEkle(TesisOzellik tesisOzellik){

        try{
            return (int)tesisDao.InsertTesisOzellik(tesisOzellik);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return 0;
        }

    }

    public boolean TesisOzellikGuncelle(TesisOzellik tesisOzellik){

        try{
            tesisDao.UpdateTesisOzellik(tesisOzellik);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean BelgedekiOzellikBilgileriniGuncelle(List<TesisOzellik> tesisOzellikList, int tesisId){

        try{
            List<TesisOzellik> varOlanVeriler = tesisDao.SelectTesisOzellik(tesisId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
            tesisDao.InsertTesisOzellik(tesisOzellikList);

            for(TesisOzellik tesisOzellik:varOlanVeriler){
                tesisDao.DeleteTesisOzellikByTesisOzellikId(tesisOzellik.getTesisOzellikId());
            }

            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisOzellikSil(int tesisId, int degisiklikTurId){
        try{
            tesisDao.DeleteTesisOzellik(tesisId, degisiklikTurId);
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
            List<TesisOzellik> datas = tesisDao.SelectTesisOzellik(tesisId, degisiklikTurId);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    //endregion

    //region Tesis Belge Sahibi İle İlgili Metotlar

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
            tesisDao.UpdateTesisBelgeSahibi(tesisBelgeSahibi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean BelgedekiBelgeSahipleriniGuncelle(List<TesisBelgeSahibi> tesisBelgeSahibiList, int tesisId){

        try{
            List<TesisBelgeSahibi> varOlanVeriler = tesisDao.SelectTesisBelgeSahibi(tesisId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
            tesisDao.InsertTesisBelgeSahibi(tesisBelgeSahibiList);

            for(TesisBelgeSahibi tesisBelgeSahibi:varOlanVeriler){
                tesisDao.DeleteTesisBelgeSahibiByBelgeSahibiId(tesisBelgeSahibi.getTesisBelgeSahibiId());
            }

            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean TesisBelgeSahibiSil(int tesisId, int degisiklikTurId){
        try{
            tesisDao.DeleteTesisBelgeSahibi(tesisId, degisiklikTurId);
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
            List<TesisBelgeSahibi> datas = tesisDao.SelectTesisBelgeSahibi(tesisId, degisiklikTurId);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    //endregion

    //region Tesis Mal Sahibi İle İlgili Metotlar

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
            tesisDao.UpdateTesisMalSahibi(tesisMalSahibi);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean BelgedekiMalSahipleriniGuncelle(List<TesisMalSahibi> tesisMalSahibiList, int tesisId){

        try{
            List<TesisMalSahibi> varOlanVeriler = tesisDao.SelectTesisMalSahibi(tesisId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
            tesisDao.InsertTesisMalSahibi(tesisMalSahibiList);

            for(TesisMalSahibi tesisMalSahibi:varOlanVeriler){
                tesisDao.DeleteTesisMalSahibiByMalSahibiId(tesisMalSahibi.getTesisMalSahibiId());
            }

            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public List<TesisMalSahibi> GetMalSahibiListesi(int tesisId, int degisiklikTurId){
        try{
            List<TesisMalSahibi> datas = tesisDao.SelectTesisMalSahibi(tesisId, degisiklikTurId);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public boolean TesisMalSahibiSil(int tesisId, int degisiklikTurId){
        try{
            tesisDao.DeleteTesisMalSahibi(tesisId, degisiklikTurId);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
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

    //endregion

    //region Tesis Ruhsat Bilgisi İle İlgili Metotlar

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
            tesisDao.UpdateTesisRuhsatBilgileri(tesisRuhsatBilgileri);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public boolean BelgedekiRuhsatBilgisiniGuncelle(List<TesisRuhsatBilgileri> tesisRuhsatBilgileriList, int tesisId){

        try{
            List<TesisRuhsatBilgileri> varOlanVeriler = tesisDao.SelectTesisRuhsatBilgileri(tesisId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
            tesisDao.InsertTesisRuhsatBilgileri(tesisRuhsatBilgileriList);

            for(TesisRuhsatBilgileri tesisRuhsatBilgileri:varOlanVeriler){
                tesisDao.DeleteTesisRuhsatBilgileriByRuhsatId(tesisRuhsatBilgileri.getTesisRuhsatBilgileriId());
            }

            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
        }

    }

    public List<TesisRuhsatBilgileri> GetRuhsatBilgileriListesi(int tesisId, int degisiklikTurId){
        try{
            List<TesisRuhsatBilgileri> datas = tesisDao.SelectTesisRuhsatBilgileri(tesisId, degisiklikTurId);
            return datas;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public boolean TesisRuhsatBilgisiSil(int tesisId, int degisiklikTurId){
        try{
            tesisDao.DeleteTesisRuhsatBilgileri(tesisId, degisiklikTurId);
            return true;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return false;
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

    //endregion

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

    public TesisUygulamaVerileri TesisUygulamaBilgileriEkle(TesisUygulamaVerileri tesisUygulamaVerileri){

        try{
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
            TesisUygulamaVerileri data = tesisDao.SelectTesisUygulamaBilgileri(tesisId).get(0);
            return data;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO TesisBelgeKunyeBilgileriGetir(int tesisId){
        try{
            TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO data = tesisDao.SelectTesisBelgeKunyeBilgileri(tesisId);
            data.belgeSahibiList = data.belgeSahibiList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE).collect(Collectors.toList());
            data.malSahibiList = data.malSahibiList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE).collect(Collectors.toList());
            data.ruhsatBilgileriList = data.ruhsatBilgileriList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE).collect(Collectors.toList());
            data.tesisOzellikList = data.tesisOzellikList.stream().filter(t->t.getDegisiklikTurId()==Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE).collect(Collectors.toList());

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

            return data;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }
}
