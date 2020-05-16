package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.ttbis.ttbis_mobil_uygulama.ActivityIlkAktarim;
import com.ttbis.ttbis_mobil_uygulama.ActivityTesisDetayYeni;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterTesisListesi;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.TesisFunctions;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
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
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ValidationHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelOzellikEklemeSonuc;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelTesisKodu;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.GorevBilgileri_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FragmentTesisListesi extends FragmentBase {

    View view;
    TesisDatabase tesisDatabase;
    ListView listTesisler;
    ViewGroup headerView;
    Button btnTesisleriSenkronizeEt;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        try{
            view = inflater.inflate(R.layout.layout_fragment_tesis_listesi, container, false);

            new LoadPage().execute();

            listTesisler.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {

                    GorevDTO selectedGorev = (GorevDTO) listTesisler.getItemAtPosition(i);
                    Intent intent = new Intent(getActivity().getApplicationContext(), ActivityTesisDetayYeni.class);
                    intent.putExtra("tesisKoduId", selectedGorev.TesisKoduId);
                    intent.putExtra("tesisId", selectedGorev.TesisId);
                    startActivity(intent);

                }
            });

            btnTesisleriSenkronizeEt.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    if(ValidationHelper.IsInternetConnectionExist(getActivity().getApplicationContext())){
                        new GorevBilgileriniSenkronizeEt().execute();
                    }
                    else{
                        GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.no_internet_connection), getActivity());
                    }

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
            listTesisler = view.findViewById(R.id.listTesisler);
            btnTesisleriSenkronizeEt = view.findViewById(R.id.btnTesisleriSenkronizeEt);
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
                AdapterTesisListesi adapter = new AdapterTesisListesi(getActivity(), gorevDTOList);
                return adapter;
            }
            return null;
        }

        @Override
        protected void onPostExecute(AdapterTesisListesi adapter) {
            if(headerView == null){
                headerView = (ViewGroup) getActivity().getLayoutInflater().inflate(R.layout.list_layout_tesis_listesi_header, listTesisler, false);
                listTesisler.addHeaderView(headerView);
            }

            listTesisler.setAdapter(adapter);

            Handler handler = new Handler();
            handler.postDelayed(new Runnable(){
                @Override
                public void run(){
                    LoadingEnd();
                }
            }, 1000);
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

                        tesisDatabase.TesisKoduEkle(tesisKoduList);
                        tesisDatabase.TesisKoduKullaniciIliskiEkle(tesisKoduKullaniciIliskiList);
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
                if(gorevDTOList != null && gorevDTOList.size() > 0){
                    AdapterTesisListesi adapter = new AdapterTesisListesi(getActivity(), gorevDTOList);
                    if(headerView == null){
                        headerView = (ViewGroup) getActivity().getLayoutInflater().inflate(R.layout.list_layout_tesis_listesi_header, listTesisler, false);
                        listTesisler.addHeaderView(headerView);
                    }

                    listTesisler.setAdapter(adapter);
                }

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

    }

}
