package com.ttbis.ttbis_mobil_uygulama.AsyncMethods;

import android.content.Context;
import android.os.AsyncTask;

import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.FormFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.TesisFunctions;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.CevapTaslakDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.GorevDTO;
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
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelOzellikEklemeSonuc;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelTesisKodu;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelTesisKoduTesisDurumu;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.CevapTaslagiAl_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.GorevBilgileri_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class GorevBilgileriSenkronizasyonu extends AsyncTask<Void, Void, Void> {

    public Context mContext;
    public TesisDatabase tesisDatabase;

    public GorevBilgileriSenkronizasyonu (Context context){
        mContext = context;
        tesisDatabase = new TesisDatabase(mContext);
    }

    @Override
    protected void onPreExecute() {
        super.onPreExecute();
    }

    @Override
    protected Void doInBackground(Void... voids) {

        ApiResult apiResultGorevListesi = ApiFunctions.DoHttpPost(mContext, Enums.VARAKA_POST_GOREV_BILGILERI, GorevBilgileriPostModelOlustur());

        if(apiResultGorevListesi.isSuccess){
            List<ModelTesisKodu> modelTesisKoduList = TesisFunctions.GetModelTesisKoduListFromJson(mContext, apiResultGorevListesi.jsonObject);
            List<Integer> yeniTesisIds = YeniGorevleriTesisKoduTablosunaYaz(modelTesisKoduList);
            YeniTesislereAitBilgileriEkle(yeniTesisIds);
            List<GorevDTO> gorevDTOList = tesisDatabase.SelectGorevDTOListesi();
            gorevDTOList = GorevBilgilerininAktifliginiKontrolEt(gorevDTOList);
            gorevDTOList = GorevBilgilerininDurumunuKontrolEt(gorevDTOList);
        }
        else
            return null;

        return null;
    }

    @Override
    protected void onPostExecute(Void aVoid) {
        super.onPostExecute(aVoid);
    }

    private GorevBilgileri_PostModel GorevBilgileriPostModelOlustur(){
        GorevBilgileri_PostModel gorevBilgileri_postModel = new GorevBilgileri_PostModel();
        gorevBilgileri_postModel.kullanici = SessionUser.kullaniciBilgisi.getKullaniciId();

        return gorevBilgileri_postModel;
    }

    private List<Integer> YeniGorevleriTesisKoduTablosunaYaz(List<ModelTesisKodu> modelTesisKoduList){

        List<Integer> gorevliOlunanYeniTesisIds = new ArrayList<>();

        if(modelTesisKoduList != null && modelTesisKoduList.size() > 0){
            List<TesisKoduKullaniciIliski> mevcutGorevBilgileri = tesisDatabase.SelectTesisKoduKullaniciIliski(SessionUser.kullaniciBilgisi.getKullaniciId());
            List<Integer> mevcutTesisKoduIds = mevcutGorevBilgileri.stream().map(TesisKoduKullaniciIliski::getTesisKoduId).collect(Collectors.toList());

            for(ModelTesisKodu modelTesisKodu : modelTesisKoduList){
                if(!mevcutTesisKoduIds.contains(modelTesisKodu.tesisKodu.getTesisKoduId())){
                    gorevliOlunanYeniTesisIds.add(modelTesisKodu.tesisKodu.getTesisId());
                    tesisDatabase.TesisKoduEkle(modelTesisKodu.tesisKodu);
                    tesisDatabase.TesisKoduKullaniciIliskiEkle(modelTesisKodu.tesisKoduKullaniciIliski);
                }
                else{

                }
            }
        }

        return gorevliOlunanYeniTesisIds;

    }

    private void YeniTesislereAitBilgileriEkle(List<Integer> yeniTesisIds){
        List<Integer> sistemdeKayitliTesisIds = tesisDatabase.GetTesisListesi().stream().map(Tesis::getTesisId).collect(Collectors.toList());

        for(int i=0; i<yeniTesisIds.size(); i++){

            if(!sistemdeKayitliTesisIds.contains(yeniTesisIds.get(i))){
                List<NameValuePair> params = new ArrayList<>();
                params.add(new BasicNameValuePair("otelId", String.valueOf(yeniTesisIds.get(i))));
                ApiResult apiResult = ApiFunctions.DoHttpGet(mContext, Enums.OTEL_GET_TESIS_BILGILERI_URL, params);

                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){

                    Tesis tesis = TesisFunctions.GetTesisFromJson(mContext, apiResult.jsonObject);

                    List<TesisMalSahibi> tesisMalSahipleri = TesisFunctions.GetMalSahibiListFromJson(mContext, apiResult.jsonObject);
                    List<TesisBelgeSahibi> tesisBelgeSahipleri = TesisFunctions.GetTesisBelgeSahibiListFromJson(mContext, apiResult.jsonObject);
                    List<TesisAltIsletici> tesisAltIsletmecileri = TesisFunctions.GetAltIsleticiListFromJson(mContext, apiResult.jsonObject);
                    List<TesisKapasite> tesisKapasiteBilgileri = TesisFunctions.GetTesisKapasiteListFromJson(mContext, apiResult.jsonObject);
                    List<TesisOzellik> tesisOzellikleri = TesisFunctions.GetTesisOzellikListFromJson(mContext, apiResult.jsonObject);
                    List<TesisEkOzellik> tesisEkOzellikleri = TesisFunctions.GetEkOzellikListFromJson(mContext, apiResult.jsonObject);
                    List<TesisRuhsatBilgileri> tesisRuhsatBilgileri = TesisFunctions.GetRuhsatBilgileriListFromJson(mContext, apiResult.jsonObject);

                    tesisDatabase.TesisEkle(tesis);
                    tesisDatabase.TesisMalSahibiEkle(tesisMalSahipleri);
                    tesisDatabase.TesisBelgeSahibiEkle(tesisBelgeSahipleri);
                    tesisDatabase.TesisAltIsleticiEkle(tesisAltIsletmecileri);
                    tesisDatabase.TesisRuhsatBilgileriEkle(tesisRuhsatBilgileri);

                    List<ModelOzellikEklemeSonuc> ozellikEklemeSonuclari = tesisDatabase.TesisOzellikEkle(tesisOzellikleri);

                    for(ModelOzellikEklemeSonuc ozellikSonuc : ozellikEklemeSonuclari){
                        List<TesisKapasite> eklenecekKapasiteler = tesisKapasiteBilgileri.stream().filter(k->k.getTesisOzellikId() == ozellikSonuc.mevcutOzellikId).collect(Collectors.toList());
                        List<TesisEkOzellik> eklenecekEkOzellikler = tesisEkOzellikleri.stream().filter(k->k.getTesisOzellikId() == ozellikSonuc.mevcutOzellikId).collect(Collectors.toList());

                        for(int j=0; j<eklenecekKapasiteler.size(); j++){
                            eklenecekKapasiteler.get(j).setTesisOzellikId(ozellikSonuc.yeniOzellikId);
                        }

                        for(int j=0; j<eklenecekEkOzellikler.size(); j++){
                            eklenecekEkOzellikler.get(j).setTesisOzellikId(ozellikSonuc.yeniOzellikId);
                        }

                        tesisDatabase.TesisEkOzellikEkle(eklenecekEkOzellikler);
                        tesisDatabase.TesisKapasiteEkle(eklenecekKapasiteler);
                    }

                }
            }

        }
    }

    private List<GorevDTO> GorevBilgilerininAktifliginiKontrolEt(List<GorevDTO> gorevDTOList) {
        try{
            for(GorevDTO gorevBilgisi : gorevDTOList){
                List<NameValuePair> params = new ArrayList<>();
                params.add(new BasicNameValuePair("otelKodu", gorevBilgisi.TesisKodu));
                ApiResult apiResult = ApiFunctions.DoHttpGet(mContext, Enums.OTEL_GET_TESIS_KODU_URL, params);
                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                    ModelTesisKoduTesisDurumu modelTesisKoduTesisDurumu = TesisFunctions.GetTesisKoduBilgisiFromJson(mContext, apiResult.jsonObject);
                    TesisKodu mevcutTesisKodu = tesisDatabase.GetTesisKoduBilgisi(gorevBilgisi.TesisKoduId);

                    if(modelTesisKoduTesisDurumu != null){
                        if(modelTesisKoduTesisDurumu.aktifMi){
                            if(gorevBilgisi.GorevDurumu == Enums.durum_gecmis_gorev){
                                gorevBilgisi.GorevDurumu = Enums.durum_veriler_gonderildi;
                                GorevDurumuGuncelle(mevcutTesisKodu.getTesisKoduId(), Enums.durum_veriler_gonderildi);
                            }
                        }
                        else{
                            GorevDurumuGuncelle(mevcutTesisKodu.getTesisKoduId(), Enums.durum_gecmis_gorev);
                            gorevBilgisi.GorevDurumu = Enums.durum_gecmis_gorev;
                        }
                    }
                    else{
                        GorevDurumuGuncelle(mevcutTesisKodu.getTesisKoduId(), Enums.durum_gecmis_gorev);
                        gorevBilgisi.GorevDurumu = Enums.durum_gecmis_gorev;
                    }
                }
            }
            return gorevDTOList;
        }
        catch (Exception ex){
            return gorevDTOList;
        }
    }

    private List<GorevDTO> GorevBilgilerininDurumunuKontrolEt(List<GorevDTO> gorevDTOList) {
        try{
            for(GorevDTO gorevBilgisi : gorevDTOList.stream().filter(a->a.GorevDurumu != Enums.durum_gecmis_gorev).collect(Collectors.toList())){

                CevapTaslagiAl_PostModel cevapTaslagiAl_postModel = new CevapTaslagiAl_PostModel();

                List<TesisOzellik> belgedeOzellikler = new ArrayList<>();
                belgedeOzellikler = tesisDatabase.GetTesisOzellikListesi(gorevBilgisi.TesisId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

                boolean verilerGonderilmisMi = true;
                boolean verilerEnAzBirOzellikIcinGonderilmisMi = false;
                boolean islemBasariliMi = true;

                for(TesisOzellik tesisOzellik : belgedeOzellikler){
                    cevapTaslagiAl_postModel.olusturanKullaniciId = SessionUser.kullaniciBilgisi.getKullaniciId();
                    cevapTaslagiAl_postModel.tesisKoduId = gorevBilgisi.TesisKoduId;
                    cevapTaslagiAl_postModel.tesisOzellikId = tesisOzellik.getTtbisOzellikId();
                    cevapTaslagiAl_postModel.aktifMi = true;
                    cevapTaslagiAl_postModel.iptalMi = false;

                    ApiResult resultPost = ApiFunctions.DoHttpPost(mContext, Enums.FORM_POST_GET_CEVAP_TASLAK_FROM_API_URL, cevapTaslagiAl_postModel);
                    if(resultPost.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                        CevapTaslakDTO cevapTaslakDTO = FormFunctions.GetCevapTaslakDTOFromJson(mContext, resultPost.jsonObject);
                        if(cevapTaslakDTO != null){
                            if(cevapTaslakDTO.cevapTaslakId == -1){
                                islemBasariliMi = false;
                                if(gorevBilgisi.GorevDurumu == Enums.durum_veriler_gonderildi){
                                    gorevBilgisi.GorevDurumu = Enums.durum_siniflandirma_asamasinda;
                                    GorevDurumuGuncelle(gorevBilgisi.TesisKoduId, Enums.durum_siniflandirma_asamasinda);
                                }
                            }
                            else if(cevapTaslakDTO.mobildeDuzenlenmeyeAcikMi){
                                verilerGonderilmisMi = false;
                            }
                            else{
                                verilerEnAzBirOzellikIcinGonderilmisMi = true;
                            }
                        }
                        else
                            islemBasariliMi = false;
                    }
                }

                if(belgedeOzellikler.size() == 0)
                    islemBasariliMi = false;

                if(islemBasariliMi){
                    if(verilerGonderilmisMi){
                        gorevBilgisi.GorevDurumu = Enums.durum_veriler_gonderildi;
                        GorevDurumuGuncelle(gorevBilgisi.TesisKoduId, Enums.durum_veriler_gonderildi);
                    }
                    else if(verilerEnAzBirOzellikIcinGonderilmisMi){
                        gorevBilgisi.GorevDurumu = Enums.durum_siniflandirma_asamasinda;
                        GorevDurumuGuncelle(gorevBilgisi.TesisKoduId, Enums.durum_siniflandirma_asamasinda);
                    }
                    else{
                        gorevBilgisi.GorevDurumu = Enums.durum_siniflandirma_asamasinda;
                        GorevDurumuGuncelle(gorevBilgisi.TesisKoduId, Enums.durum_siniflandirma_asamasinda);
                    }
                }
            }
            return gorevDTOList;
        }
        catch (Exception ex){
            return gorevDTOList;
        }
    }

    public void GorevDurumuGuncelle(int tesisKoduId, int durum){
        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR && tesisKoduId != 9999){
            TesisKoduKullaniciIliski tesisKoduKullaniciIliski = tesisDatabase.SelectTesisKoduKullaniciIliski(tesisKoduId, SessionUser.kullaniciBilgisi.getKullaniciId());
            tesisKoduKullaniciIliski.setGorevDurumu(durum);
            tesisDatabase.UpdateTesisKoduKullaniciIliski(tesisKoduKullaniciIliski);
        }
    }

}
