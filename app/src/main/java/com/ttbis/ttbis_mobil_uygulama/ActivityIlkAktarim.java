package com.ttbis.ttbis_mobil_uygulama;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;

import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.EvrakFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.FormFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.KodYonetimFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.TesisFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.UserFunctions;
import com.ttbis.ttbis_mobil_uygulama.Database.BaseDatabaseOperations;
import com.ttbis.ttbis_mobil_uygulama.Database.EvrakDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.FormDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KullaniciDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Evrak;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormKategoriIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.KategoriVarsayilanSira;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodKategori;
import com.ttbis.ttbis_mobil_uygulama.Entity.Kullanici;
import com.ttbis.ttbis_mobil_uygulama.Entity.SektorTemsilcisi;
import com.ttbis.ttbis_mobil_uygulama.Entity.SinifPuanIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Entity.SoruKapasite;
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
import com.ttbis.ttbis_mobil_uygulama.Helper.DummyPdf;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.SharedPreferencesHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ValidationHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelOzellikEklemeSonuc;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelSoruBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelTesisKodu;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.FormBilgileri_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.FormKategori_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.GorevBilgileri_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.SinifPuanSelect_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.SoruKapasite_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.Soru_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ActivityIlkAktarim extends Activity {

    KullaniciDatabase kullaniciDatabase;
    KodAlanlariDatabase kodAlanlariDatabase;
    EvrakDatabase evrakDatabase;
    TesisDatabase tesisDatabase;
    FormDatabase formDatabase;
    SoruDatabase soruDatabase;
    TextView txtWelcome;
    TextView txtOnemli;
    TextView txtAciklama;
    Kullanici kullaniciBilgisi;
    SektorTemsilcisi sektorTemsilcisiBilgisi;
    ProgressBar progressAktarim;
    TextView txtProgress;
    RelativeLayout layoutAktarimLoading;
    Button btnAktarimaBasla;

    List<Integer> gorevliOlunanTesisler = new ArrayList<>();
    List<FormKategoriIliski> formKategorileri = new ArrayList<>();
    List<Map<Integer, Integer>> versiyonListesi = new ArrayList<>();
    List<Soru> sorular = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ilk_aktarim);

        InitializeComponents();

        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
            txtWelcome.setText("Hoşgeldiniz, " + kullaniciBilgisi.getAd().trim() + " " + kullaniciBilgisi.getSoyad().trim());
        else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
            txtWelcome.setText("Hoşgeldiniz, " + sektorTemsilcisiBilgisi.getAd().trim() + " " + sektorTemsilcisiBilgisi.getSoyad().trim());

        txtOnemli.setText(Html.fromHtml("<b><u>ÖNEMLİ</u></b>"));
        txtAciklama.setText(Html.fromHtml("Uygulamayı Kullanmaya Başlamadan Önce Verilerin İndirilmesi Gerekmektedir. Lütfen Bu İşlem Öncesinde <b>İnternet Bağlantısına Sahip Olduğunuzdan</b> Emin Olunuz."));
    }

    public void InitializeComponents(){
        kullaniciDatabase = new KullaniciDatabase(getApplicationContext());
        kodAlanlariDatabase = new KodAlanlariDatabase(getApplicationContext());
        evrakDatabase = new EvrakDatabase(getApplicationContext());
        tesisDatabase = new TesisDatabase(getApplicationContext());
        formDatabase = new FormDatabase(getApplicationContext());
        soruDatabase = new SoruDatabase(getApplicationContext());
        txtWelcome = findViewById(R.id.txtWelcome);
        txtOnemli = findViewById(R.id.txtOnemli);
        txtAciklama = findViewById(R.id.txtAciklama);
        progressAktarim = findViewById(R.id.progressAktarim);
        txtProgress = findViewById(R.id.txtProgress);
        btnAktarimaBasla = findViewById(R.id.btnAktarimaBasla);
        layoutAktarimLoading = findViewById(R.id.layoutAktarimLoading);
        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
            kullaniciBilgisi = SessionUser.kullaniciBilgisi;
        else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
            sektorTemsilcisiBilgisi = SessionUser.sektorTemsilcisiBilgisi;
    }

    public void AktarimaBasla(View view) {

        if(!ValidationHelper.IsInternetConnectionExist(getApplicationContext())){
            GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.WARNING, getResources().getString(R.string.no_internet_connection), ActivityIlkAktarim.this);
        }
        else{
            view.setVisibility(View.INVISIBLE);
            layoutAktarimLoading.setVisibility(View.VISIBLE);
            txtProgress.setText("Veriler İndiriliyor, Lütfen Programı Kapatmayınız...");
            progressAktarim.setProgress(0);

            Handler handler = new Handler();
            handler.postDelayed(new Runnable(){
                @Override
                public void run(){
                    new GetKodKategoriTask().execute();
                }
            }, 1000);
        }

    }

    public void AktarimiDurdur(){
        layoutAktarimLoading.setVisibility(View.INVISIBLE);
        btnAktarimaBasla.setVisibility(View.VISIBLE);

        VerileriSil();
    }

    private void VerileriSil() {
        BaseDatabaseOperations.AktarimHatasindaVerileriTemizle(getApplicationContext());
    }

    public void AktarimiBasariylaTamamla(){

        AlertDialog dialogAnim = new AlertDialog.Builder(this).create();
        View toastView = getLayoutInflater().inflate(R.layout.layout_dialog_aktarim_basarili, null);

        Button btnDevamEt = (Button) toastView.findViewById(R.id.btnDevamEt);

        btnDevamEt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                    SharedPreferencesHelper.PutIntegerSharedPreferences(getApplicationContext(), Enums.SharedTagKullaniciId, kullaniciBilgisi.getKullaniciId());

                startActivity(new Intent(ActivityIlkAktarim.this, ActivityMainNavigator.class));

            }
        });

        dialogAnim.getWindow().getAttributes().windowAnimations = R.style.DialogSlideAnim;
        dialogAnim.setView(toastView);
        dialogAnim.setCancelable(false);
        dialogAnim.show();

    }

    class GetKodKategoriTask extends AsyncTask<Void, Void, ApiResult> {

        @Override
        protected void onPreExecute() {
            progressAktarim.setProgress(20);
            txtProgress.setText("Kod Kategori Verileri Alınıyor...");
        }

        @Override
        protected ApiResult doInBackground(Void... voids) {
            return ApiFunctions.DoHttpGet(getApplicationContext(), Enums.KODYONETIM_GET_KOD_KATEGORI_URL, null);
        }

        @Override
        protected void onPostExecute(ApiResult apiResult) {

            try{
                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                    List<KodKategori> kodKategoriList = KodYonetimFunctions.GetKodKategoriListFromJson(getApplicationContext(), apiResult.jsonObject);
                    if(kodAlanlariDatabase.KodKategoriEkle(kodKategoriList)){
                        new GetKodAlanlariTask().execute();
                    }
                    else{
                        AktarimiDurdur();
                        GeneralHelper.ApiExceptionOperations(apiResult, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
                    }
                }
                else{
                    AktarimiDurdur();
                    GeneralHelper.ApiExceptionOperations(apiResult, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
                }
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getApplicationContext(), ex);
                AktarimiDurdur();
                GeneralHelper.ApiExceptionOperations(apiResult, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
            }
            finally {

            }

        }

    }

    class GetKodAlanlariTask extends AsyncTask<Void, Void, ApiResult> {

        @Override
        protected void onPreExecute() {
            progressAktarim.setProgress(40);
            txtProgress.setText("Kod Alanları Verileri Alınıyor...");
        }

        @Override
        protected ApiResult doInBackground(Void... voids) {
            return ApiFunctions.DoHttpGet(getApplicationContext(), Enums.KODYONETIM_GET_KOD_ALANLARI_URL, null);
        }

        @Override
        protected void onPostExecute(ApiResult apiResult) {

            try{
                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                    List<KodAlanlari> kodAlanlariList = KodYonetimFunctions.GetKodAlanlariListFromJson(getApplicationContext(), apiResult.jsonObject);
                    if(kodAlanlariDatabase.KodAlanlariEkle(kodAlanlariList)){
                        VarsayilanKategoriSirasiniKaydet(kodAlanlariList);
                        new GetKodAlanlariKapasiteTask().execute();
                    }
                    else{
                        AktarimiDurdur();
                        GeneralHelper.ApiExceptionOperations(apiResult, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
                    }
                }
                else{
                    AktarimiDurdur();
                    GeneralHelper.ApiExceptionOperations(apiResult, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
                }
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getApplicationContext(), ex);
                AktarimiDurdur();
                GeneralHelper.ApiExceptionOperations(apiResult, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
            }
            finally {

            }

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

    class GetKodAlanlariKapasiteTask extends AsyncTask<Void, Void, ApiResult> {

        @Override
        protected void onPreExecute() {

        }

        @Override
        protected ApiResult doInBackground(Void... voids) {
            return ApiFunctions.DoHttpGet(getApplicationContext(), Enums.KODYONETIM_GET_KOD_ALANLARI_KAPASITE_URL, null);
        }

        @Override
        protected void onPostExecute(ApiResult apiResult) {

            try{
                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                    List<KodAlanlari> kodAlanlariList = KodYonetimFunctions.GetKodAlanlariListFromJson(getApplicationContext(), apiResult.jsonObject);
                    if(kodAlanlariDatabase.KodAlanlariEkle(kodAlanlariList)){
                        new GetSinifPuanIliskiTask().execute();
                    }
                    else{
                        AktarimiDurdur();
                        GeneralHelper.ApiExceptionOperations(apiResult, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
                    }
                }
                else{
                    AktarimiDurdur();
                    GeneralHelper.ApiExceptionOperations(apiResult, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
                }
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getApplicationContext(), ex);
                AktarimiDurdur();
                GeneralHelper.ApiExceptionOperations(apiResult, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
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
            return ApiFunctions.DoHttpPost(getApplicationContext(), Enums.FORM_POST_SINIF_PUAN_SELECT_URL, sinifPuanSelect_postModel);
        }

        @Override
        protected void onPostExecute(ApiResult apiResult) {

            try{
                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                    List<SinifPuanIliski> sinifPuanIliskiList = KodYonetimFunctions.GetSinifPuanIliskiListFromJson(getApplicationContext(), apiResult.jsonObject);
                    if(kodAlanlariDatabase.SinifPuanIliskiEkle(sinifPuanIliskiList)){
                        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                            new GetGorevBilgileriTask().execute();
                        else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
                            new GetFormVersiyonlariTask().execute();
                    }
                    else{
                        AktarimiDurdur();
                        GeneralHelper.ApiExceptionOperations(apiResult, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
                    }
                }
                else{
                    AktarimiDurdur();
                    GeneralHelper.ApiExceptionOperations(apiResult, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
                }
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getApplicationContext(), ex);
                AktarimiDurdur();
                GeneralHelper.ApiExceptionOperations(apiResult, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
            }
            finally {

            }

        }

    }

    class GetGorevBilgileriTask extends AsyncTask<Void, Void, Boolean> {

        GorevBilgileri_PostModel gorevBilgileri_postModel = new GorevBilgileri_PostModel();
        @Override
        protected void onPreExecute() {
            progressAktarim.setProgress(50);
            txtProgress.setText("Görevli Olunan Tesis Bilgileri Alınıyor...");

            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                gorevBilgileri_postModel.kullanici = kullaniciBilgisi.getKullaniciId();

            gorevliOlunanTesisler = new ArrayList<>();
        }

        @Override
        protected Boolean doInBackground(Void... voids) {

            try{
                boolean isSuccess = true;

                ApiResult apiResult = ApiFunctions.DoHttpPost(getApplicationContext(), Enums.VARAKA_POST_GOREV_BILGILERI, gorevBilgileri_postModel);

                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){

                    List<ModelTesisKodu> modelTesisKoduList = TesisFunctions.GetModelTesisKoduListFromJson(getApplicationContext(), apiResult.jsonObject);

                    if(modelTesisKoduList != null && modelTesisKoduList.size() > 0){
                        List<TesisKodu> tesisKoduList = new ArrayList<>();
                        List<TesisKoduKullaniciIliski> tesisKoduKullaniciIliskiList = new ArrayList<>();

                        for(ModelTesisKodu modelTesisKodu : modelTesisKoduList){
                            tesisKoduList.add(modelTesisKodu.tesisKodu);
                            tesisKoduKullaniciIliskiList.add(modelTesisKodu.tesisKoduKullaniciIliski);
                            gorevliOlunanTesisler.add(modelTesisKodu.tesisKodu.getTesisId());
                        }

                        if(!tesisDatabase.TesisKoduEkle(tesisKoduList) ||
                           !tesisDatabase.TesisKoduKullaniciIliskiEkle(tesisKoduKullaniciIliskiList)){

                            isSuccess = false;

                        }
                    }

                }
                else{
                    isSuccess = false;
                }

                return isSuccess;
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getApplicationContext(), ex);
                return false;
            }

        }

        @Override
        protected void onPostExecute(Boolean isSuccess) {

            if(isSuccess){
                new GetTesisBilgileriTask().execute();
            }
            else{
                AktarimiDurdur();
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
            }

        }

    }

    class GetTesisBilgileriTask extends AsyncTask<Void, Void, Boolean> {

        @Override
        protected void onPreExecute() {
            progressAktarim.setProgress(60);
            txtProgress.setText("Tesis Künye ve Kapasite Verileri Alınıyor...");

        }

        @Override
        protected Boolean doInBackground(Void... voids) {

            try{
                boolean isSuccess = true;

                for(int i=0; i<gorevliOlunanTesisler.size(); i++){
                    List<NameValuePair> params = new ArrayList<>();
                    params.add(new BasicNameValuePair("otelId", String.valueOf(gorevliOlunanTesisler.get(i))));
                    ApiResult apiResult = ApiFunctions.DoHttpGet(getApplicationContext(), Enums.OTEL_GET_TESIS_BILGILERI_URL, params);

                    if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){

                        Tesis tesis = TesisFunctions.GetTesisFromJson(getApplicationContext(), apiResult.jsonObject);

                        List<TesisMalSahibi> tesisMalSahipleri = TesisFunctions.GetMalSahibiListFromJson(getApplicationContext(), apiResult.jsonObject);
                        List<TesisBelgeSahibi> tesisBelgeSahipleri = TesisFunctions.GetTesisBelgeSahibiListFromJson(getApplicationContext(), apiResult.jsonObject);
                        List<TesisAltIsletici> tesisAltIsletmecileri = TesisFunctions.GetAltIsleticiListFromJson(getApplicationContext(), apiResult.jsonObject);
                        List<TesisKapasite> tesisKapasiteBilgileri = TesisFunctions.GetTesisKapasiteListFromJson(getApplicationContext(), apiResult.jsonObject);
                        List<TesisOzellik> tesisOzellikleri = TesisFunctions.GetTesisOzellikListFromJson(getApplicationContext(), apiResult.jsonObject);
                        List<TesisEkOzellik> tesisEkOzellikleri = TesisFunctions.GetEkOzellikListFromJson(getApplicationContext(), apiResult.jsonObject);
                        List<TesisRuhsatBilgileri> tesisRuhsatBilgileri = TesisFunctions.GetRuhsatBilgileriListFromJson(getApplicationContext(), apiResult.jsonObject);

                        if(tesisDatabase.TesisEkle(tesis))
                        {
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
                    else{
                        isSuccess = false;
                        break;
                    }
                }

                return isSuccess;
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getApplicationContext(), ex);
                return false;
            }

        }

        @Override
        protected void onPostExecute(Boolean isSuccess) {

            if(isSuccess){
                new GetFormVersiyonlariTask().execute();
            }
            else{
                AktarimiDurdur();
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
            }

        }

    }

    class GetTesisDosyalariTask extends AsyncTask<Void, Void, Boolean> {

        @Override
        protected void onPreExecute() {
            progressAktarim.setProgress(80);
            txtProgress.setText("Tesis Arşiv Dosyaları Alınıyor...");
        }

        @Override
        protected Boolean doInBackground(Void... voids) {

            try{
                boolean isSuccess = true;

                for(int i=0; i<gorevliOlunanTesisler.size(); i++){
                    List<NameValuePair> params = new ArrayList<>();
                    params.add(new BasicNameValuePair("otelId", String.valueOf(gorevliOlunanTesisler.get(i))));
                    ApiResult apiResult = ApiFunctions.DoHttpGet(getApplicationContext(), Enums.VARAKA_GET_TESIS_DOSYALARI_URL, params);

                    if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                        List<Evrak> evrakList = EvrakFunctions.GetEvrakListFromJson(getApplicationContext(), apiResult.jsonObject);
                        if(evrakList != null && !evrakDatabase.EvrakEkle(evrakList)){
                            isSuccess = false;
                            break;
                        }
                    }
                    else{
                        isSuccess = false;
                        break;
                    }
                }

                return isSuccess;

                //return true;
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getApplicationContext(), ex);
                return false;
            }

        }

        @Override
        protected void onPostExecute(Boolean isSuccess) {

            if(isSuccess){
               new GetFormVersiyonlariTask().execute();
            }
            else{
                AktarimiDurdur();
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
            }

        }

    }

    class GetFormVersiyonlariTask extends AsyncTask<Void, Void, Boolean> {

        @Override
        protected void onPreExecute() {
            progressAktarim.setProgress(90);
            txtProgress.setText("Form Verileri Alınıyor...");
        }

        @Override
        protected Boolean doInBackground(Void... voids) {

            try{
                boolean isSuccess = true;

                ApiResult apiResult = ApiFunctions.DoHttpGet(getApplicationContext(), Enums.FORM_GET_VERSIYON_NUMARALARI, null);

                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                    versiyonListesi = FormFunctions.GetFormVersiyonlariFromJson(getApplicationContext(), apiResult.jsonObject);
                }
                else{
                    isSuccess = false;
                }

                return isSuccess;
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getApplicationContext(), ex);
                return false;
            }

        }

        @Override
        protected void onPostExecute(Boolean isSuccess) {

            if(isSuccess){
                new GetFormBilgileriTask().execute();
            }
            else{
                AktarimiDurdur();
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
            }

        }

    }

    class GetFormBilgileriTask extends AsyncTask<Void, Void, Boolean> {

        @Override
        protected Boolean doInBackground(Void... voids) {

            try{
                boolean isSuccess = true;

                for(int i=0; i<versiyonListesi.size(); i++){

                    int formId = 0;
                    for (Map.Entry<Integer, Integer> entry : versiyonListesi.get(i).entrySet()) {
                        formId = entry.getValue();
                    }

                    FormBilgileri_PostModel model = new FormBilgileri_PostModel();
                    model.form = formId;

                    ApiResult apiResult = ApiFunctions.DoHttpPost(getApplicationContext(), Enums.FORM_POST_FORM_BILGILERI, model);

                    if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                        FormBilgileri formBilgisi = FormFunctions.GetFormBilgileriFromJson(getApplicationContext(), apiResult.jsonObject);
                        if(!formDatabase.FormBilgileriEkle(formBilgisi)){
                            isSuccess = false;
                            break;
                        }
                    }
                    else{
                        isSuccess = false;
                        break;
                    }
                }

                return isSuccess;
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getApplicationContext(), ex);
                return false;
            }

        }

        @Override
        protected void onPostExecute(Boolean isSuccess) {

            if(isSuccess){
                new GetFormKategorileriTask().execute();
            }
            else{
                AktarimiDurdur();
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
            }

        }

    }

    class GetFormKategorileriTask extends AsyncTask<Void, Void, Boolean> {

        @Override
        protected Boolean doInBackground(Void... voids) {

            try{
                boolean isSuccess = true;

                for(int i=0; i<versiyonListesi.size(); i++){

                    int formId = 0;
                    for (Map.Entry<Integer, Integer> entry : versiyonListesi.get(i).entrySet()) {
                        formId = entry.getValue();
                    }

                    FormKategori_PostModel model = new FormKategori_PostModel();
                    model.form = formId;

                    ApiResult apiResult = ApiFunctions.DoHttpPost(getApplicationContext(), Enums.FORM_POST_KATEGORI_SELECT, model);

                    if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                        List<FormKategoriIliski> formKategoriListesi = FormFunctions.GetFormKategoriBilgileriFromJson(getApplicationContext(), apiResult.jsonObject);
                        formKategorileri.addAll(formKategoriListesi);
                        if(!formDatabase.FormKategoriBilgileriEkle(formKategoriListesi)){
                            isSuccess = false;
                            break;
                        }
                    }
                    else{
                        isSuccess = false;
                        break;
                    }
                }

                return isSuccess;
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getApplicationContext(), ex);
                return false;
            }

        }

        @Override
        protected void onPostExecute(Boolean isSuccess) {

            if(isSuccess){
                new GetFormSoruBilgileriTask().execute();
            }
            else{
                AktarimiDurdur();
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
            }

        }

    }

    class GetFormSoruBilgileriTask extends AsyncTask<Void, Void, Boolean> {

        @Override
        protected Boolean doInBackground(Void... voids) {

            try{
                boolean isSuccess = true;

                for(int i=0; i<versiyonListesi.size(); i++){

                    int formId = 0;
                    for (Map.Entry<Integer, Integer> entry : versiyonListesi.get(i).entrySet()) {
                        formId = entry.getValue();
                    }

                    FormKategori_PostModel model = new FormKategori_PostModel();
                    model.form = formId;

                    ApiResult apiResult = ApiFunctions.DoHttpPost(getApplicationContext(), Enums.FORM_POST_VIEW_SORU_SELECT, model);

                    if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                        ModelSoruBilgileri modelSoruBilgileri = FormFunctions.GetSorularFromJson(getApplicationContext(), apiResult.jsonObject, formKategorileri);

                        if(!soruDatabase.SoruEkle(modelSoruBilgileri.soruListesi)){
                            isSuccess = false;
                            break;
                        }

                        if(!formDatabase.SoruKapasiteBilgileriEkle(modelSoruBilgileri.soruKapasiteListesi)){
                            isSuccess = false;
                            break;
                        }

                    }
                    else{
                        isSuccess = false;
                        break;
                    }
                }

                if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
                    GenerateDummyTesis();
                }

                return isSuccess;
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getApplicationContext(), ex);
                return false;
            }

        }

        @Override
        protected void onPostExecute(Boolean isSuccess) {

            if(isSuccess){

                progressAktarim.setProgress(100);
                txtProgress.setText("İşlem Tamamlanıyor...");
                Handler handler = new Handler();
                handler.postDelayed(new Runnable(){
                    @Override
                    public void run(){
                        txtProgress.setText("İşlem Tamamlandı!");
                        AktarimiBasariylaTamamla();
                    }
                }, 1000);

            }
            else{
                AktarimiDurdur();
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
            }

        }

    }

    public void GenerateDummyTesis(){

        Tesis mevcutDummy = tesisDatabase.GetTesisBilgisi(1);
        if(mevcutDummy == null){
            Tesis tesis = new Tesis();
            tesis.setTesisId(1);
            tesis.setBelgeNo("1");
            tesis.setBelgeTarihi("08.06.2018");
            tesis.setTesisTipId(7138);
            tesis.setBelgeDurumId(7141);
            tesis.setDosyaTurId(7144);
            tesis.setTesisAdi("TTBİS Test Tesisi");
            tesis.setTesisIsletmeci("");
            tesis.setTesisIsletmeciTcVkn("");
            tesis.setSureYil(0);
            tesis.setIlKodu("78");
            tesis.setIlAdi("KARABÜK");
            tesis.setIlceKodu("1587");
            tesis.setIlceAdi("SAFRANBOLU");
            tesis.setAdres("Bağlarbaşı Mahallesi Harmanlar Sokak No:97");

            tesisDatabase.TesisEkle(tesis);

            TesisKodu tesisKodu = new TesisKodu();
            tesisKodu.setTesisId(1);
            tesisKodu.setTesisKodu("123456789");
            tesisKodu.setTesisKoduId(9999);
            tesisKodu.setGorevYazisiEvrakId(1);

            tesisDatabase.TesisKoduEkle(tesisKodu);

            TesisKoduKullaniciIliski tesisKoduKullaniciIliski = new TesisKoduKullaniciIliski();
            tesisKoduKullaniciIliski.setGorevDurumu(Enums.durum_siniflandirma_baslamadi);
            tesisKoduKullaniciIliski.setTesisKoduId(9999);
            tesisKoduKullaniciIliski.setKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
            tesisKoduKullaniciIliski.setGorevOnayiEvrakId(2);

            tesisDatabase.TesisKoduKullaniciIliskiEkle(tesisKoduKullaniciIliski);

            List<TesisBelgeSahibi> tesisBelgeSahibiList = new ArrayList<>();

            TesisBelgeSahibi tesisBelgeSahibi = new TesisBelgeSahibi();
            tesisBelgeSahibi.setBelgeSahibiAdi("Örnek Turizm ve Otelcilik A.Ş.");
            tesisBelgeSahibi.setBelgeSahibiVkn("2086933456");
            tesisBelgeSahibi.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
            tesisBelgeSahibi.setTesisId(1);
            tesisBelgeSahibi.setVergiDairesi("Safranbolu");

            tesisBelgeSahibiList.add(tesisBelgeSahibi);
            tesisDatabase.TesisBelgeSahibiEkle(tesisBelgeSahibiList);

            List<TesisMalSahibi> tesisMalSahibiList = new ArrayList<>();

            TesisMalSahibi tesisMalSahibi = new TesisMalSahibi();
            tesisMalSahibi.setMalSahibiAdi("Kültür ve Turizm Bakanlığı");
            tesisMalSahibi.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
            tesisMalSahibi.setTesisId(1);

            tesisMalSahibiList.add(tesisMalSahibi);
            tesisDatabase.TesisMalSahibiEkle(tesisMalSahibiList);

            List<TesisRuhsatBilgileri> tesisRuhsatBilgileriList = new ArrayList<>();

            TesisRuhsatBilgileri tesisRuhsatBilgileri = new TesisRuhsatBilgileri();
            tesisRuhsatBilgileri.setAda("259");
            tesisRuhsatBilgileri.setPafta("562");
            tesisRuhsatBilgileri.setParsel("254");
            tesisRuhsatBilgileri.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
            tesisRuhsatBilgileri.setTesisId(1);

            tesisRuhsatBilgileriList.add(tesisRuhsatBilgileri);
            tesisDatabase.TesisRuhsatBilgileriEkle(tesisRuhsatBilgileriList);

            List<TesisOzellik> tesisOzellikList = new ArrayList<>();

            TesisOzellik tesisOzellik = new TesisOzellik();
            tesisOzellik.setSinifId(7164);
            tesisOzellik.setAltTurId(7154);
            tesisOzellik.setTurId(7147);
            tesisOzellik.setTtbisOzellikId(1234);
            tesisOzellik.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
            tesisOzellik.setTesisId(1);

            tesisOzellikList.add(tesisOzellik);
            ModelOzellikEklemeSonuc modelOzellikEklemeSonuc = tesisDatabase.TesisOzellikEkle(tesisOzellikList).get(0);

            int eklenenOzellikId = modelOzellikEklemeSonuc.yeniOzellikId;

            List<TesisKapasite> tesisKapasiteList = new ArrayList<>();

            for(int i=0; i<39; i++){
                TesisKapasite tesisKapasite = new TesisKapasite();

                tesisKapasite.setKismiDurumId(0);
                tesisKapasite.setTesisOzellikId(eklenenOzellikId);
                tesisKapasite.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
                tesisKapasite.setTesisId(1);

                if(i == 0){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setBirim2(8210);
                    tesisKapasite.setDeger1(66);
                    tesisKapasite.setDeger2(2);
                    tesisKapasite.setKapasiteBirimId(8066);
                    tesisKapasite.setKapasiteTurId(7921);
                }
                else if(i == 1){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setBirim2(8210);
                    tesisKapasite.setDeger1(111);
                    tesisKapasite.setDeger2(4);
                    tesisKapasite.setKapasiteBirimId(8087);
                    tesisKapasite.setKapasiteTurId(7921);
                }
                else if(i == 2){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setBirim2(8210);
                    tesisKapasite.setDeger1(114);
                    tesisKapasite.setDeger2(3);
                    tesisKapasite.setKapasiteBirimId(7960);
                    tesisKapasite.setKapasiteTurId(7921);
                }
                else if(i == 3){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setBirim2(8210);
                    tesisKapasite.setDeger1(56);
                    tesisKapasite.setDeger2(6);
                    tesisKapasite.setKapasiteBirimId(7973);
                    tesisKapasite.setKapasiteTurId(7921);
                }
                else if(i == 4){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setBirim2(8210);
                    tesisKapasite.setDeger1(67);
                    tesisKapasite.setDeger2(5);
                    tesisKapasite.setKapasiteBirimId(7959);
                    tesisKapasite.setKapasiteTurId(7921);
                }
                else if(i == 5){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setBirim2(8210);
                    tesisKapasite.setDeger1(98);
                    tesisKapasite.setDeger2(4);
                    tesisKapasite.setKapasiteBirimId(7959);
                    tesisKapasite.setKapasiteTurId(7921);
                }
                else if(i == 6){
                    tesisKapasite.setBirim1(8208);
                    tesisKapasite.setDeger1(450);
                    tesisKapasite.setKapasiteBirimId(7981);
                    tesisKapasite.setKapasiteTurId(7922);
                }
                else if(i == 7){
                    tesisKapasite.setBirim1(8208);
                    tesisKapasite.setDeger1(200);
                    tesisKapasite.setKapasiteBirimId(9836);
                    tesisKapasite.setKapasiteTurId(7922);
                }
                else if(i == 8){
                    tesisKapasite.setBirim1(8208);
                    tesisKapasite.setDeger1(60);
                    tesisKapasite.setKapasiteBirimId(9836);
                    tesisKapasite.setKapasiteTurId(7922);
                }
                else if(i == 9){
                    tesisKapasite.setBirim1(8208);
                    tesisKapasite.setDeger1(100);
                    tesisKapasite.setKapasiteBirimId(9836);
                    tesisKapasite.setKapasiteTurId(7922);
                }
                else if(i == 10){
                    tesisKapasite.setBirim1(8208);
                    tesisKapasite.setDeger1(200);
                    tesisKapasite.setKapasiteBirimId(7945);
                    tesisKapasite.setKapasiteTurId(7922);
                }
                else if(i == 11){
                    tesisKapasite.setBirim1(8208);
                    tesisKapasite.setDeger1(150);
                    tesisKapasite.setKapasiteBirimId(7945);
                    tesisKapasite.setKapasiteTurId(7922);
                }
                else if(i == 12){
                    tesisKapasite.setBirim1(8208);
                    tesisKapasite.setDeger1(100);
                    tesisKapasite.setKapasiteBirimId(7945);
                    tesisKapasite.setKapasiteTurId(7922);
                }
                else if(i == 13){
                    tesisKapasite.setBirim1(8208);
                    tesisKapasite.setDeger1(100);
                    tesisKapasite.setKapasiteBirimId(10882);
                    tesisKapasite.setKapasiteTurId(7922);
                }
                else if(i == 14){
                    tesisKapasite.setBirim1(8208);
                    tesisKapasite.setDeger1(105);
                    tesisKapasite.setKapasiteBirimId(8002);
                    tesisKapasite.setKapasiteTurId(14373);
                }
                else if(i == 15){
                    tesisKapasite.setBirim1(8208);
                    tesisKapasite.setDeger1(80);
                    tesisKapasite.setKapasiteBirimId(7971);
                    tesisKapasite.setKapasiteTurId(14373);
                }
                else if(i == 16){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setDeger1(1);
                    tesisKapasite.setKapasiteBirimId(9841);
                    tesisKapasite.setKapasiteTurId(14374);
                }
                else if(i == 17){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setDeger1(1);
                    tesisKapasite.setKapasiteBirimId(8082);
                    tesisKapasite.setKapasiteTurId(14374);
                }
                else if(i == 18){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setDeger1(1);
                    tesisKapasite.setKapasiteBirimId(10881);
                    tesisKapasite.setKapasiteTurId(14374);
                }
                else if(i == 19){
                    tesisKapasite.setBirim1(8208);
                    tesisKapasite.setDeger1(100);
                    tesisKapasite.setKapasiteBirimId(7962);
                    tesisKapasite.setKapasiteTurId(14375);
                }
                else if(i == 20){
                    tesisKapasite.setBirim1(8208);
                    tesisKapasite.setDeger1(250);
                    tesisKapasite.setKapasiteBirimId(7949);
                    tesisKapasite.setKapasiteTurId(7922);
                }
                else if(i == 21){
                    tesisKapasite.setBirim1(8208);
                    tesisKapasite.setDeger1(900);
                    tesisKapasite.setKapasiteBirimId(8095);
                    tesisKapasite.setKapasiteTurId(7929);
                }
                else if(i == 22){
                    tesisKapasite.setBirim1(8208);
                    tesisKapasite.setDeger1(900);
                    tesisKapasite.setKapasiteBirimId(8051);
                    tesisKapasite.setKapasiteTurId(7929);
                }
                else if(i == 23){
                    tesisKapasite.setBirim1(8208);
                    tesisKapasite.setDeger1(30);
                    tesisKapasite.setKapasiteBirimId(8080);
                    tesisKapasite.setKapasiteTurId(7929);
                }
                else if(i == 24){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setDeger1(2);
                    tesisKapasite.setKapasiteBirimId(9825);
                    tesisKapasite.setKapasiteTurId(14377);
                }
                else if(i == 25){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setDeger1(1);
                    tesisKapasite.setKapasiteBirimId(9826);
                    tesisKapasite.setKapasiteTurId(14377);
                }
                else if(i == 26){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setDeger1(1);
                    tesisKapasite.setKapasiteBirimId(9828);
                    tesisKapasite.setKapasiteTurId(7926);
                }
                else if(i == 27){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setDeger1(18);
                    tesisKapasite.setKapasiteBirimId(7966);
                    tesisKapasite.setKapasiteTurId(7926);
                }
                else if(i == 28){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setDeger1(1);
                    tesisKapasite.setKapasiteBirimId(8099);
                    tesisKapasite.setKapasiteTurId(7926);
                }
                else if(i == 29){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setDeger1(1);
                    tesisKapasite.setKapasiteBirimId(8076);
                    tesisKapasite.setKapasiteTurId(7926);
                }
                else if(i == 30){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setDeger1(1);
                    tesisKapasite.setKapasiteBirimId(7986);
                    tesisKapasite.setKapasiteTurId(7926);
                }
                else if(i == 31){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setDeger1(3);
                    tesisKapasite.setKapasiteBirimId(7990);
                    tesisKapasite.setKapasiteTurId(7926);
                }
                else if(i == 32){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setDeger1(14);
                    tesisKapasite.setKapasiteBirimId(8061);
                    tesisKapasite.setKapasiteTurId(7926);
                }
                else if(i == 33){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setDeger1(1);
                    tesisKapasite.setKapasiteBirimId(7955);
                    tesisKapasite.setKapasiteTurId(7926);
                }
                else if(i == 34){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setDeger1(1);
                    tesisKapasite.setKapasiteBirimId(8102);
                    tesisKapasite.setKapasiteTurId(7923);
                }
                else if(i == 35){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setDeger1(1);
                    tesisKapasite.setKapasiteBirimId(7994);
                    tesisKapasite.setKapasiteTurId(7930);
                }
                else if(i == 36){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setDeger1(1);
                    tesisKapasite.setKapasiteBirimId(7972);
                    tesisKapasite.setKapasiteTurId(7927);
                }
                else if(i == 37){
                    tesisKapasite.setBirim1(8207);
                    tesisKapasite.setDeger1(6);
                    tesisKapasite.setKapasiteBirimId(8075);
                    tesisKapasite.setKapasiteTurId(7928);
                }
                else if(i == 38){
                    tesisKapasite.setBirim1(8211);
                    tesisKapasite.setDeger1(30);
                    tesisKapasite.setKapasiteBirimId(10923);
                    tesisKapasite.setKapasiteTurId(7932);
                }

                tesisKapasiteList.add(tesisKapasite);
            }

            tesisDatabase.TesisKapasiteEkle(tesisKapasiteList);

            List<Evrak> evrakList = new ArrayList<>();

            for(int i=0; i<3; i++){
                Evrak evrak = new Evrak();
                evrak.setTesisId(1);
                evrak.setEvrakId(i+1);
                evrak.setEvrakSayi("KTB-2020_" + String.valueOf(i+1));
                evrak.setEvrakTarihi("2020-06-08T00:00:00");

                if(i==0){
                    evrak.setEvrakTipiId(8471);
                    evrak.setDosyaYolu(DummyPdf.dummy1);
                }
                else if(i==1){
                    evrak.setEvrakTipiId(7173);
                    evrak.setDosyaYolu(DummyPdf.dummy2);
                }
                else if(i==2){
                    evrak.setEvrakTipiId(8196);
                    evrak.setDosyaYolu(DummyPdf.dummy3);
                }

                evrakList.add(evrak);
            }

            evrakDatabase.EvrakEkle(evrakList);
        }

    }

    @Override
    public void onBackPressed() {
        return;
    }

}
