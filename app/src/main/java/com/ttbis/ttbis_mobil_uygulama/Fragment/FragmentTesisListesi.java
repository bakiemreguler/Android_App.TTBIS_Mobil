package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.ActivityTesisDetayYeni;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterTesisListesi;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.FormFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.TesisFunctions;
import com.ttbis.ttbis_mobil_uygulama.Database.FormDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.CevapTaslakDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.GorevDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormKategoriIliski;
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
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ValidationHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelOzellikEklemeSonuc;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelSoruBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelTesisKodu;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelTesisKoduTesisDurumu;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.CevapTaslagiAl_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.FormBilgileri_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.FormKategori_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.GorevBilgileri_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FragmentTesisListesi extends FragmentBase {

    View view;
    TesisDatabase tesisDatabase;
    SoruDatabase soruDatabase;
    FormDatabase formDatabase;
    ViewGroup headerView;
    Button btnTesisleriSenkronizeEt;
    List<Map<Integer, Integer>> guncellenecekVersiyonListesi = new ArrayList<>();

    RecyclerView listTesisler;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        try{
            view = inflater.inflate(R.layout.layout_fragment_tesis_listesi, container, false);

            new LoadPage().execute();

            /*listTesisler.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {



                }
            });*/

            btnTesisleriSenkronizeEt.setOnClickListener(view -> {

                if(ValidationHelper.IsInternetConnectionExist(getActivity().getApplicationContext())){
                    new GorevBilgileriniSenkronizeEt().execute();
                }
                else{
                    GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.no_internet_connection), getActivity());
                }

            });

            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
                btnTesisleriSenkronizeEt.setVisibility(View.GONE);
            }

            return view;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
            return null;
        }

    }

    class LoadPage extends AsyncTask<Void, Void, AdapterTesisListesi>{
        @Override
        protected void onPreExecute() {
            tesisDatabase = new TesisDatabase(getActivity().getApplicationContext());
            soruDatabase = new SoruDatabase(getActivity().getApplicationContext());
            formDatabase = new FormDatabase(getActivity().getApplicationContext());
            listTesisler = view.findViewById(R.id.listTesisler);
            btnTesisleriSenkronizeEt = view.findViewById(R.id.btnTesisleriSenkronizeEt);

            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
            linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
            listTesisler.setLayoutManager(linearLayoutManager);

            //listTesisler.addItemDecoration(new DividerItemDecoration(getActivity(), DividerItemDecoration.VERTICAL));

            LoadingStart("Yükleniyor..");
        }

        @Override
        protected AdapterTesisListesi doInBackground(Void... voids) {
            List<GorevDTO> gorevDTOList = new ArrayList<>();

            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                gorevDTOList = tesisDatabase.SelectGorevDTOListesi();
            else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
                gorevDTOList = tesisDatabase.SelectGorevDTOListesi_SektorTemsilcisi();
            }

            if(gorevDTOList != null && gorevDTOList.size() > 0){

                if(ValidationHelper.IsInternetConnectionExist(getActivity().getApplicationContext())){
                    gorevDTOList = GorevBilgilerininAktifliginiKontrolEt(gorevDTOList);
                    gorevDTOList = GorevBilgilerininDurumunuKontrolEt(gorevDTOList);
                }

                AdapterTesisListesi adapter = new AdapterTesisListesi(getActivity(), gorevDTOList, FragmentTesisListesi.this);
                return adapter;
            }

            return null;
        }

        private List<GorevDTO> GorevBilgilerininAktifliginiKontrolEt(List<GorevDTO> gorevDTOList) {
            try{
                for(GorevDTO gorevBilgisi : gorevDTOList.stream().filter(a->a.TesisId != 1).collect(Collectors.toList())){
                    List<NameValuePair> params = new ArrayList<>();
                    params.add(new BasicNameValuePair("tesisKodu", gorevBilgisi.TesisKodu));
                    ApiResult apiResult = ApiFunctions.DoHttpGet(getActivity().getApplicationContext(), Enums.OTEL_GET_TESIS_KODU_URL, params);
                    if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                        ModelTesisKoduTesisDurumu modelTesisKoduTesisDurumu = TesisFunctions.GetTesisKoduBilgisiFromJson(getActivity().getApplicationContext(), apiResult.jsonObject);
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
                for(GorevDTO gorevBilgisi : gorevDTOList.stream().filter(a->a.GorevDurumu != Enums.durum_gecmis_gorev && a.TesisId != 1).collect(Collectors.toList())){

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

                        ApiResult resultPost = ApiFunctions.DoHttpPost(getContext(), Enums.FORM_POST_GET_CEVAP_TASLAK_FROM_API_URL, cevapTaslagiAl_postModel);
                        if(resultPost.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                            CevapTaslakDTO cevapTaslakDTO = FormFunctions.GetCevapTaslakDTOFromJson(getContext(), resultPost.jsonObject);
                            if(cevapTaslakDTO != null){
                                if(cevapTaslakDTO.mobildeDuzenlenmeyeAcikMi){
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

        @Override
        protected void onPostExecute(AdapterTesisListesi adapter) {

            listTesisler.setAdapter(adapter);

            if(ValidationHelper.IsInternetConnectionExist(getContext()))
                new GetFormVersiyonGuncellemesiTask().execute();
            else{
                Handler handler = new Handler();
                handler.postDelayed(new Runnable(){
                    @Override
                    public void run(){
                        LoadingEnd();
                    }
                }, 1000);
            }

        }

    }

    public void Listele(){
        List<GorevDTO> gorevDTOList = new ArrayList<>();

        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
            gorevDTOList = tesisDatabase.SelectGorevDTOListesi();
        else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
            gorevDTOList = tesisDatabase.SelectGorevDTOListesi_SektorTemsilcisi();
        }

        if(gorevDTOList != null && gorevDTOList.size() > 0){
            AdapterTesisListesi adapter = new AdapterTesisListesi(getActivity(), gorevDTOList, FragmentTesisListesi.this);
            listTesisler.setAdapter(adapter);
        }
    }

    public void GorevDurumuGuncelle(int tesisKoduId, int durum){
        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
            TesisKoduKullaniciIliski tesisKoduKullaniciIliski = tesisDatabase.SelectTesisKoduKullaniciIliski(tesisKoduId, SessionUser.kullaniciBilgisi.getKullaniciId());
            tesisKoduKullaniciIliski.setGorevDurumu(durum);
            tesisDatabase.UpdateTesisKoduKullaniciIliski(tesisKoduKullaniciIliski);
        }
    }

    public void DetayaGit(GorevDTO selectedGorev){

        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
            if(selectedGorev.GorevDurumu != Enums.durum_gecmis_gorev){
                Intent intent = new Intent(getActivity().getApplicationContext(), ActivityTesisDetayYeni.class);
                intent.putExtra("tesisKoduId", selectedGorev.TesisKoduId);
                intent.putExtra("tesisId", selectedGorev.TesisId);
                startActivity(intent);
            }
        }
        else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
            if(!selectedGorev.SektorApiyeAktardiMi){
                Intent intent = new Intent(getActivity().getApplicationContext(), ActivityTesisDetayYeni.class);
                intent.putExtra("tesisKoduId", selectedGorev.TesisKoduId);
                intent.putExtra("tesisId", selectedGorev.TesisId);
                startActivity(intent);
            }
        }

    }

    class GorevBilgileriniSenkronizeEt extends AsyncTask<Void, Void, List<Integer>>{

        GorevBilgileri_PostModel gorevBilgileri_postModel = new GorevBilgileri_PostModel();
        List<TesisKoduKullaniciIliski> mevcutGorevBilgileri = new ArrayList<>();
        List<Integer> mevcutTesisKoduIds = new ArrayList<>();

        @Override
        protected void onPreExecute() {
            LoadingStart("Senkronize Ediliyor..");
            mevcutGorevBilgileri = tesisDatabase.SelectTesisKoduKullaniciIliski(SessionUser.kullaniciBilgisi.getKullaniciId());
            mevcutTesisKoduIds = mevcutGorevBilgileri.stream().map(TesisKoduKullaniciIliski::getTesisKoduId).collect(Collectors.toList());
            gorevBilgileri_postModel.gorevliKullaniciId = SessionUser.kullaniciBilgisi.getKullaniciId();
        }

        @Override
        protected List<Integer> doInBackground(Void... voids) {
            try{
                List<Integer> gorevliOlunanTesisler = new ArrayList<>();

                ApiResult apiResult = ApiFunctions.DoHttpPost(getActivity().getApplicationContext(), Enums.VARAKA_POST_GOREV_BILGILERI, gorevBilgileri_postModel);

                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){

                    List<ModelTesisKodu> modelTesisKoduList = TesisFunctions.GetModelTesisKoduListFromJson(getActivity().getApplicationContext(), apiResult.jsonObject);

                    if(modelTesisKoduList != null && modelTesisKoduList.size() > 0){
                        List<TesisKodu> tesisKoduList = new ArrayList<>();
                        List<TesisKoduKullaniciIliski> tesisKoduKullaniciIliskiList = new ArrayList<>();

                        for(ModelTesisKodu modelTesisKodu : modelTesisKoduList){
                            if(!mevcutTesisKoduIds.contains(modelTesisKodu.tesisKodu.getTesisKoduId())){
                                tesisKoduList.add(modelTesisKodu.tesisKodu);
                                tesisKoduKullaniciIliskiList.add(modelTesisKodu.tesisKoduKullaniciIliski);
                                gorevliOlunanTesisler.add(modelTesisKodu.tesisKodu.getTesisId());
                            }
                        }

                        for(TesisKodu tesisKodu : tesisKoduList){
                            tesisDatabase.TesisKoduEkle(tesisKodu);
                        }
                        for(TesisKoduKullaniciIliski tesisKoduKullaniciIliski : tesisKoduKullaniciIliskiList){
                            tesisDatabase.TesisKoduKullaniciIliskiEkle(tesisKoduKullaniciIliski);
                        }
                    }

                }
                else{
                    return null;
                }

                return gorevliOlunanTesisler;
            }
            catch (Exception ex){
                return null;
            }
        }

        @Override
        protected void onPostExecute(List<Integer> gorevliOlunanTesisler) {
            if(gorevliOlunanTesisler == null){
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.aktarim_hatasi), getActivity());
                LoadingEnd();
            }
            else if(gorevliOlunanTesisler.size() == 0){
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.WARNING, getResources().getString(R.string.yeni_gorev_bulunamadi), getActivity());
                LoadingEnd();
            }
            else{
                new GetTesisBilgileriTask().execute(gorevliOlunanTesisler);
            }
        }

    }

    class GetTesisBilgileriTask extends AsyncTask<List<Integer>, Void, Boolean> {

        List<Tesis> tesisListesi = new ArrayList<>();
        List<Integer> kayitliTesisIds = new ArrayList<>();

        @Override
        protected void onPreExecute() {
            tesisListesi = tesisDatabase.GetTesisListesi();
            kayitliTesisIds = tesisListesi.stream().map(Tesis::getTesisId).collect(Collectors.toList());
        }

        @Override
        protected Boolean doInBackground(List<Integer>... degerler) {

            try{
                List<Integer> gorevliOlunanTesisler = degerler[0];
                boolean isSuccess = true;

                for(int i=0; i<gorevliOlunanTesisler.size(); i++){

                    if(!kayitliTesisIds.contains(gorevliOlunanTesisler.get(i))){
                        List<NameValuePair> params = new ArrayList<>();
                        params.add(new BasicNameValuePair("otelId", String.valueOf(gorevliOlunanTesisler.get(i))));
                        ApiResult apiResult = ApiFunctions.DoHttpGet(getActivity().getApplicationContext(), Enums.OTEL_GET_TESIS_BILGILERI_URL, params);

                        if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){

                            Tesis tesis = TesisFunctions.GetTesisFromJson(getActivity().getApplicationContext(), apiResult.jsonObject);

                            List<TesisMalSahibi> tesisMalSahipleri = TesisFunctions.GetMalSahibiListFromJson(getActivity().getApplicationContext(), apiResult.jsonObject);
                            List<TesisBelgeSahibi> tesisBelgeSahipleri = TesisFunctions.GetTesisBelgeSahibiListFromJson(getActivity().getApplicationContext(), apiResult.jsonObject);
                            List<TesisAltIsletici> tesisAltIsletmecileri = TesisFunctions.GetAltIsleticiListFromJson(getActivity().getApplicationContext(), apiResult.jsonObject);
                            List<TesisKapasite> tesisKapasiteBilgileri = TesisFunctions.GetTesisKapasiteListFromJson(getActivity().getApplicationContext(), apiResult.jsonObject);
                            List<TesisOzellik> tesisOzellikleri = TesisFunctions.GetTesisOzellikListFromJson(getActivity().getApplicationContext(), apiResult.jsonObject);
                            List<TesisEkOzellik> tesisEkOzellikleri = TesisFunctions.GetEkOzellikListFromJson(getActivity().getApplicationContext(), apiResult.jsonObject);
                            List<TesisRuhsatBilgileri> tesisRuhsatBilgileri = TesisFunctions.GetRuhsatBilgileriListFromJson(getActivity().getApplicationContext(), apiResult.jsonObject);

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
                        else{
                            isSuccess = false;
                            break;
                        }
                    }

                }

                if(isSuccess){
                    List<GorevDTO> gorevDTOList = tesisDatabase.SelectGorevDTOListesi();
                    if(gorevDTOList != null && gorevDTOList.size() > 0){
                        if(ValidationHelper.IsInternetConnectionExist(getActivity().getApplicationContext())){
                            gorevDTOList = GorevBilgilerininAktifliginiKontrolEt(gorevDTOList);
                            gorevDTOList = GorevBilgilerininDurumunuKontrolEt(gorevDTOList);
                        }
                    }
                }

                return isSuccess;
            }
            catch (Exception ex){
                return false;
            }

        }

        @Override
        protected void onPostExecute(Boolean isSuccess) {

            if(isSuccess){
                List<GorevDTO> gorevDTOList = tesisDatabase.SelectGorevDTOListesi();

                AdapterTesisListesi adapter = new AdapterTesisListesi(getActivity(), gorevDTOList, FragmentTesisListesi.this);
                listTesisler.setAdapter(adapter);

                Handler handler = new Handler();
                handler.postDelayed(new Runnable(){
                    @Override
                    public void run(){
                        LoadingEnd();
                    }
                }, 1000);
            }
            else{
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.aktarim_hatasi), getActivity());
                LoadingEnd();
            }
        }

        private List<GorevDTO> GorevBilgilerininAktifliginiKontrolEt(List<GorevDTO> gorevDTOList) {
            try{
                for(GorevDTO gorevBilgisi : gorevDTOList){
                    List<NameValuePair> params = new ArrayList<>();
                    params.add(new BasicNameValuePair("tesisKodu", gorevBilgisi.TesisKodu));
                    ApiResult apiResult = ApiFunctions.DoHttpGet(getActivity().getApplicationContext(), Enums.OTEL_GET_TESIS_KODU_URL, params);
                    if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                        ModelTesisKoduTesisDurumu modelTesisKoduTesisDurumu = TesisFunctions.GetTesisKoduBilgisiFromJson(getActivity().getApplicationContext(), apiResult.jsonObject);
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

                        ApiResult resultPost = ApiFunctions.DoHttpPost(getContext(), Enums.FORM_POST_GET_CEVAP_TASLAK_FROM_API_URL, cevapTaslagiAl_postModel);
                        if(resultPost.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                            CevapTaslakDTO cevapTaslakDTO = FormFunctions.GetCevapTaslakDTOFromJson(getContext(), resultPost.jsonObject);
                            if(cevapTaslakDTO != null){
                                if(cevapTaslakDTO.mobildeDuzenlenmeyeAcikMi){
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

    }

    @Override
    public void onResume() {
        super.onResume();
        Listele();
    }

    //region Online Durumda Form Versiyonu Kontrolü

    class GetFormVersiyonGuncellemesiTask extends AsyncTask<Void, Void, Boolean> {

        @Override
        protected void onPreExecute() {

        }

        @Override
        protected Boolean doInBackground(Void... voids) {

            try{
                boolean isSuccess = true;

                ApiResult apiResult = ApiFunctions.DoHttpGet(getContext(), Enums.FORM_GET_VERSIYON_NUMARALARI, null);

                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){

                    List<FormKategoriIliski> formKategorileri = new ArrayList<>();

                    //region Form Versiyonu Sorgulama

                    List<Map<Integer, Integer>> versiyonListesiApi = FormFunctions.GetFormVersiyonlariFromJson(getContext(), apiResult.jsonObject);
                    for(int i=0; i<versiyonListesiApi.size(); i++){
                        int formBilgileriId = 0;
                        int tesisTuruId = 0;
                        for (Map.Entry<Integer, Integer> entry : versiyonListesiApi.get(i).entrySet()) {
                            formBilgileriId = entry.getValue();
                            tesisTuruId = entry.getKey();
                        }

                        FormBilgileri formBilgisi = formDatabase.SelectFormBilgileriByTesisTurId(tesisTuruId);
                        if(formBilgisi == null || formBilgisi.getFormBilgileriId() != formBilgileriId){
                            Map<Integer, Integer> dict = new HashMap<Integer, Integer>();
                            dict.put(tesisTuruId, formBilgileriId);
                            guncellenecekVersiyonListesi.add(dict);
                        }
                    }

                    //endregion

                    //region Güncellenecek Form Versiyonlarının Bilgilerini Alma ve Form Bilgileri Tablosuna Ekleme

                    if(guncellenecekVersiyonListesi.size() > 0){
                        for(int i=0; i<guncellenecekVersiyonListesi.size(); i++){

                            int formId = 0;
                            for (Map.Entry<Integer, Integer> entry : guncellenecekVersiyonListesi.get(i).entrySet()) {
                                formId = entry.getValue();
                            }

                            /*FormBilgileri eskiVersiyon = formDatabase.SelectFormBilgileriByTesisTurId(turId);
                            if(eskiVersiyon != null)
                                formDatabase.DeleteFormBilgisiById(eskiVersiyon.getFormBilgileriId());*/

                            FormBilgileri_PostModel model = new FormBilgileri_PostModel();
                            model.formBilgileriId = formId;

                            ApiResult apiResultFormBilgisi = ApiFunctions.DoHttpPost(getContext(), Enums.FORM_POST_FORM_BILGILERI, model);

                            if(apiResultFormBilgisi.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                                FormBilgileri formBilgisi = FormFunctions.GetFormBilgileriFromJson(getContext(), apiResultFormBilgisi.jsonObject);
                                formDatabase.FormBilgileriEkle(formBilgisi);
                            }
                        }
                    }

                    //endregion

                    //region Form Bilgilerinin Bağlı Olduğu Kategorileri Alma ve Form Kategori İlişki Tablosuna Ekleme

                    if(guncellenecekVersiyonListesi.size() > 0){
                        for(int i=0; i<guncellenecekVersiyonListesi.size(); i++){

                            int formId = 0;
                            for (Map.Entry<Integer, Integer> entry : guncellenecekVersiyonListesi.get(i).entrySet()) {
                                formId = entry.getValue();
                            }

                            FormKategori_PostModel model = new FormKategori_PostModel();
                            model.formBilgileriId = formId;

                            ApiResult apiResultKategori = ApiFunctions.DoHttpPost(getContext(), Enums.FORM_POST_KATEGORI_SELECT, model);

                            if(apiResultKategori.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                                List<FormKategoriIliski> formKategoriListesi = FormFunctions.GetFormKategoriBilgileriFromJson(getContext(), apiResultKategori.jsonObject);
                                formKategorileri.addAll(formKategoriListesi);
                                formDatabase.FormKategoriBilgileriEkle(formKategoriListesi);
                            }
                        }
                    }

                    //endregion

                    //region Form Soru Bilgilerini Alma ve Soru Tablosuna Ekleme

                    if(guncellenecekVersiyonListesi.size() > 0){
                        for(int i=0; i<guncellenecekVersiyonListesi.size(); i++){

                            int formId = 0;
                            for (Map.Entry<Integer, Integer> entry : guncellenecekVersiyonListesi.get(i).entrySet()) {
                                formId = entry.getValue();
                            }

                            FormKategori_PostModel model = new FormKategori_PostModel();
                            model.formBilgileriId = formId;

                            ApiResult apiResultSoruBilgileri = ApiFunctions.DoHttpPost(getContext(), Enums.FORM_POST_VIEW_SORU_SELECT, model);

                            if(apiResultSoruBilgileri.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                                ModelSoruBilgileri modelSoruBilgileri = FormFunctions.GetSorularFromJson(getContext(), apiResultSoruBilgileri.jsonObject, formKategorileri);
                                soruDatabase.SoruEkle(modelSoruBilgileri.soruListesi);
                                formDatabase.SoruKapasiteBilgileriEkle(modelSoruBilgileri.soruKapasiteListesi);
                            }
                        }
                    }

                    //endregion

                }
                else{
                    isSuccess = false;
                }

                return isSuccess;
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getContext(), ex);
                return false;
            }

        }

        @Override
        protected void onPostExecute(Boolean isSuccess) {

            Handler handler = new Handler();
            handler.postDelayed(new Runnable(){
                @Override
                public void run(){
                    LoadingEnd();
                }
            }, 1000);

        }

    }

    //endregion

}
