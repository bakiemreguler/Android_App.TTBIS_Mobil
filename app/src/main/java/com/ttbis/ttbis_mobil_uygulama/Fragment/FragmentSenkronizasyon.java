package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import com.ttbis.ttbis_mobil_uygulama.ActivityIlkAktarim;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.KodYonetimFunctions;
import com.ttbis.ttbis_mobil_uygulama.Database.BaseDatabaseOperations;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.KategoriVarsayilanSira;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodKategori;
import com.ttbis.ttbis_mobil_uygulama.Entity.SinifPuanIliski;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ValidationHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.SinifPuanSelect_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class FragmentSenkronizasyon extends FragmentBase {

    View view;
    TextView txtOnemli;
    TextView txtAciklama;
    Button btnSenkronizeEt;

    KodAlanlariDatabase kodAlanlariDatabase;

    List<KodKategori> eklenecekKodKategoriler;
    List<KodAlanlari> eklenecekKodAlanlari;
    List<KodAlanlari> eklenecekKodAlanlariKapasite;
    List<SinifPuanIliski> eklenecekSinifPuanIliski;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.layout_fragment_senkronizasyon, container, false);

        txtOnemli = view.findViewById(R.id.txtOnemli);
        txtAciklama = view.findViewById(R.id.txtAciklama);
        btnSenkronizeEt = view.findViewById(R.id.btnSenkronizeEt);
        kodAlanlariDatabase = new KodAlanlariDatabase(getContext());

        txtOnemli.setText(Html.fromHtml("<b><u>SENKRONİZASYON İŞLEMİ</u></b>"));
        txtAciklama.setText(Html.fromHtml("Bu İşlem Güncel Sistem Verilerini İndirmenizi Sağlar. Lütfen Bu İşlem Öncesinde <b>İnternet Bağlantısına Sahip Olduğunuzdan</b> Emin Olunuz."));

        btnSenkronizeEt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(ValidationHelper.IsInternetConnectionExist(getContext())){
                    new GetKodKategoriTask().execute();
                }
                else{

                }
            }
        });

        return view;

    }

    private void VerileriSil() {
        BaseDatabaseOperations.AktarimHatasindaVerileriTemizleSenkronizasyon(getContext());
    }

    private void AktarimiDurdur() {
        GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.SUCCESS, getResources().getString(R.string.aktarim_hatasi), getActivity());
        LoadingEnd();
    }

    class GetKodKategoriTask extends AsyncTask<Void, Void, ApiResult> {

        @Override
        protected void onPreExecute() {
            LoadingStart("Aktarım Devam Ediyor, Lütfen Bekleyiniz...");
        }

        @Override
        protected ApiResult doInBackground(Void... voids) {
            return ApiFunctions.DoHttpGet(getContext(), Enums.KODYONETIM_GET_KOD_KATEGORI_URL, null);
        }

        @Override
        protected void onPostExecute(ApiResult apiResult) {

            KontrolSession();

            try{
                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                    List<KodKategori> kodKategoriList = KodYonetimFunctions.GetKodKategoriListFromJson(getContext(), apiResult.jsonObject);
                    eklenecekKodKategoriler = kodKategoriList;
                    new GetKodAlanlariTask().execute();
                }
                else{
                    AktarimiDurdur();
                }
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getContext(), ex);
                AktarimiDurdur();
            }
            finally {

            }

        }

    }

    class GetKodAlanlariTask extends AsyncTask<Void, Void, ApiResult> {

        @Override
        protected void onPreExecute() {

        }

        @Override
        protected ApiResult doInBackground(Void... voids) {
            return ApiFunctions.DoHttpGet(getContext(), Enums.KODYONETIM_GET_KOD_ALANLARI_URL, null);
        }

        @Override
        protected void onPostExecute(ApiResult apiResult) {

            KontrolSession();

            try{
                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                    List<KodAlanlari> kodAlanlariList = KodYonetimFunctions.GetKodAlanlariListFromJson(getContext(), apiResult.jsonObject);
                    eklenecekKodAlanlari = kodAlanlariList;
                    new GetKodAlanlariKapasiteTask().execute();
                }
                else{
                    AktarimiDurdur();
                }
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getContext(), ex);
                AktarimiDurdur();
            }
            finally {

            }

        }

    }

    class GetKodAlanlariKapasiteTask extends AsyncTask<Void, Void, ApiResult> {

        @Override
        protected void onPreExecute() {

        }

        @Override
        protected ApiResult doInBackground(Void... voids) {
            return ApiFunctions.DoHttpGet(getContext(), Enums.KODYONETIM_GET_KOD_ALANLARI_KAPASITE_URL, null);
        }

        @Override
        protected void onPostExecute(ApiResult apiResult) {

            KontrolSession();

            try{
                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                    List<KodAlanlari> kodAlanlariList = KodYonetimFunctions.GetKodAlanlariListFromJson(getContext(), apiResult.jsonObject);
                    eklenecekKodAlanlariKapasite = kodAlanlariList;
                    new GetSinifPuanIliskiTask().execute();
                }
                else{
                    AktarimiDurdur();
                }
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getContext(), ex);
                AktarimiDurdur();
            }
            finally {

            }

        }

    }

    class GetSinifPuanIliskiTask extends AsyncTask<Void, Void, ApiResult> {

        SinifPuanSelect_PostModel sinifPuanSelect_postModel = new SinifPuanSelect_PostModel();

        @Override
        protected void onPreExecute() {
            sinifPuanSelect_postModel.otelSinifi = 0;
            sinifPuanSelect_postModel.otelAltTuru = 0;
            sinifPuanSelect_postModel.otelTuru = 0;
        }

        @Override
        protected ApiResult doInBackground(Void... voids) {
            return ApiFunctions.DoHttpPost(getContext(), Enums.FORM_POST_SINIF_PUAN_SELECT_URL, sinifPuanSelect_postModel);
        }

        @Override
        protected void onPostExecute(ApiResult apiResult) {

            try{
                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                    List<SinifPuanIliski> sinifPuanIliskiList = KodYonetimFunctions.GetSinifPuanIliskiListFromJson(getContext(), apiResult.jsonObject);
                    eklenecekSinifPuanIliski = sinifPuanIliskiList;
                    new VerileriVeritabaninaKaydet().execute();
                }
                else{
                    KontrolSession();
                    AktarimiDurdur();
                }
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getContext(), ex);
                AktarimiDurdur();
            }
            finally {

            }

        }

    }

    class VerileriVeritabaninaKaydet extends AsyncTask<Void, Void, Boolean> {

        @Override
        protected void onPreExecute() {
        }

        @Override
        protected Boolean doInBackground(Void... voids) {
            if(eklenecekKodKategoriler != null
                    && eklenecekKodAlanlari != null
                    && eklenecekKodAlanlariKapasite != null
                    && eklenecekSinifPuanIliski != null
                    && eklenecekKodKategoriler.size() > 0 && eklenecekKodAlanlari.size() > 0
                    && eklenecekKodAlanlariKapasite.size() > 0 && eklenecekSinifPuanIliski.size() > 0){

                VerileriSil();
                boolean sonuc1 = kodAlanlariDatabase.KodKategoriEkle(eklenecekKodKategoriler);
                boolean sonuc2 = kodAlanlariDatabase.KodAlanlariEkle(eklenecekKodAlanlari);
                boolean sonuc3 = kodAlanlariDatabase.KodAlanlariEkle(eklenecekKodAlanlariKapasite);
                boolean sonuc4 = kodAlanlariDatabase.SinifPuanIliskiEkle(eklenecekSinifPuanIliski);

                if(sonuc1 && sonuc2 && sonuc3 && sonuc4)
                    return true;
            }

            return false;
        }

        @Override
        protected void onPostExecute(Boolean isSuccess) {
            if(isSuccess){
                VarsayilanKategoriSirasiniKaydet(eklenecekKodAlanlari);
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.SUCCESS, "Veri Aktarımı Başarıyla Tamamlandı!", getActivity());
            }
            else{
                AktarimiDurdur();
            }

            Handler handler = new Handler();
            handler.postDelayed(new Runnable(){
                @Override
                public void run(){
                    LoadingEnd();
                }
            }, 1000);
        }

        public void VarsayilanKategoriSirasiniKaydet(List<KodAlanlari> kodAlanlariList){
            try{
                List<KategoriVarsayilanSira> kategoriVarsayilanSiras = new ArrayList<>();
                List<KodAlanlari> kategoriListesi = kodAlanlariList.stream().filter(a->a.getKodKategoriId() == Enums.KOD_KATEGORI_SORU_KATEGORILERI).collect(Collectors.toList());
                for(KodAlanlari kategori : kategoriListesi){
                    KategoriVarsayilanSira item = new KategoriVarsayilanSira();
                    item.setKategoriKodAlaniId(kategori.getKodAlanlariId());
                    item.setSira(kategori.getKodAlanlariOrderBy());

                    kategoriVarsayilanSiras.add(item);
                }

                kodAlanlariDatabase.KategoriVarsayilanSiraEkle(kategoriVarsayilanSiras);
            }
            catch (Exception ex){

            }
        }

    }

}
