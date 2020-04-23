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
import com.ttbis.ttbis_mobil_uygulama.Database.EvrakDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.FormDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KullaniciDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Evrak;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormKategoriIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodKategori;
import com.ttbis.ttbis_mobil_uygulama.Entity.Kullanici;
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
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ValidationHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelTesisKodu;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.FormBilgileri_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.FormKategori_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.GorevBilgileri_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.SoruKapasite_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.Soru_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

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

        txtWelcome.setText("Hoşgeldiniz, " + kullaniciBilgisi.getAd().trim() + " " + kullaniciBilgisi.getSoyad().trim());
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
        kullaniciBilgisi = SessionUser.kullaniciBilgisi;

        /*gorevliOlunanTesisler.add(15);
        gorevliOlunanTesisler.add(16);
        gorevliOlunanTesisler.add(17);
        gorevliOlunanTesisler.add(3732);
        gorevliOlunanTesisler.add(2321);*/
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
    }

    public void AktarimiBasariylaTamamla(){

        AlertDialog dialogAnim = new AlertDialog.Builder(this).create();
        View toastView = getLayoutInflater().inflate(R.layout.layout_dialog_aktarim_basarili, null);

        Button btnDevamEt = (Button) toastView.findViewById(R.id.btnDevamEt);

        btnDevamEt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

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
                        new GetGorevBilgileriTask().execute();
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
            gorevBilgileri_postModel.gorevliKullaniciId = SessionUser.kullaniciBilgisi.getKullaniciId();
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

                /*gorevliOlunanTesisler = new ArrayList<>();
                gorevliOlunanTesisler.add(4941);*/

                for(int i=0; i<gorevliOlunanTesisler.size(); i++){
                    List<NameValuePair> params = new ArrayList<>();
                    params.add(new BasicNameValuePair("otelId", String.valueOf(gorevliOlunanTesisler.get(i))));
                    ApiResult apiResult = ApiFunctions.DoHttpGet(getApplicationContext(), Enums.OTEL_GET_TESIS_BILGILERI_URL, params);

                    if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){

                        Tesis tesis = TesisFunctions.GetTesisFromJson(getApplicationContext(), apiResult.jsonObject);

                        /*Tesis tesis = new Tesis();
                        tesis.setAdres("PAŞAPINARI MAH. PAŞAPINARI SOK. NO:1");
                        tesis.setBelgeDurumId(7141);
                        tesis.setBelgeNo("17633");
                        tesis.setBelgeTarihi("2017-03-02");
                        tesis.setDosyaTurId(7146);
                        tesis.setIlAdi("SAMSUN");
                        tesis.setIlceAdi("HAVZA");
                        tesis.setIlceKodu("1386");
                        tesis.setIlKodu("55");
                        tesis.setTesisAdi("HAVZA ŞAMDAN TESİSLERİ");
                        tesis.setTesisId(4941);
                        tesis.setTesisTipId(7138);*/

                        List<TesisMalSahibi> tesisMalSahipleri = TesisFunctions.GetMalSahibiListFromJson(getApplicationContext(), apiResult.jsonObject);
                        List<TesisBelgeSahibi> tesisBelgeSahipleri = TesisFunctions.GetTesisBelgeSahibiListFromJson(getApplicationContext(), apiResult.jsonObject);
                        List<TesisAltIsletici> tesisAltIsletmecileri = TesisFunctions.GetAltIsleticiListFromJson(getApplicationContext(), apiResult.jsonObject);
                        List<TesisOzellik> tesisOzellikleri = TesisFunctions.GetTesisOzellikListFromJson(getApplicationContext(), apiResult.jsonObject);
                        List<TesisEkOzellik> tesisEkOzellikleri = TesisFunctions.GetEkOzellikListFromJson(getApplicationContext(), apiResult.jsonObject);
                        List<TesisKapasite> tesisKapasiteBilgileri = TesisFunctions.GetTesisKapasiteListFromJson(getApplicationContext(), apiResult.jsonObject);
                        List<TesisRuhsatBilgileri> tesisRuhsatBilgileri = TesisFunctions.GetRuhsatBilgileriListFromJson(getApplicationContext(), apiResult.jsonObject);

                        if(!tesisDatabase.TesisEkle(tesis) ||
                                !tesisDatabase.TesisMalSahibiEkle(tesisMalSahipleri) ||
                                !tesisDatabase.TesisBelgeSahibiEkle(tesisBelgeSahipleri) ||
                                !tesisDatabase.TesisAltIsleticiEkle(tesisAltIsletmecileri) ||
                                !tesisDatabase.TesisOzellikEkle(tesisOzellikleri) ||
                                !tesisDatabase.TesisEkOzellikEkle(tesisEkOzellikleri) ||
                                !tesisDatabase.TesisKapasiteEkle(tesisKapasiteBilgileri) ||
                                !tesisDatabase.TesisRuhsatBilgileriEkle(tesisRuhsatBilgileri)){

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
                        if(!evrakDatabase.EvrakEkle(evrakList)){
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
                    model.formBilgileriId = formId;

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
                    model.formBilgileriId = formId;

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
                new GetSorularTask().execute();
            }
            else{
                AktarimiDurdur();
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
            }

        }

    }

    class GetSorularTask extends AsyncTask<Void, Void, Boolean> {

        @Override
        protected Boolean doInBackground(Void... voids) {

            try{
                boolean isSuccess = true;

                for(int i=0; i<formKategorileri.size(); i++){

                    Soru_PostModel model = new Soru_PostModel();
                    model.formKategoriIliskiId = formKategorileri.get(i).getFormKategoriIliskiId();

                    ApiResult apiResult = ApiFunctions.DoHttpPost(getApplicationContext(), Enums.FORM_POST_SORU_SELECT, model);

                    if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                        List<Soru> soruListesi = FormFunctions.GetSorularFromJson(getApplicationContext(), apiResult.jsonObject);
                        sorular.addAll(soruListesi);
                        if(!soruDatabase.SoruEkle(soruListesi)){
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
                new GetSoruKapasiteTask().execute();
            }
            else{
                AktarimiDurdur();
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.aktarim_hatasi), ActivityIlkAktarim.this);
            }

        }

    }

    class GetSoruKapasiteTask extends AsyncTask<Void, Void, Boolean> {

        @Override
        protected Boolean doInBackground(Void... voids) {

            try{
                boolean isSuccess = true;

                for(int i=0; i<sorular.size(); i++){

                    SoruKapasite_PostModel model = new SoruKapasite_PostModel();
                    model.soruId = sorular.get(i).getSoruId();

                    ApiResult apiResult = ApiFunctions.DoHttpPost(getApplicationContext(), Enums.FORM_POST_SORU_KAPASITE_SELECT, model);

                    if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                        List<SoruKapasite> soruKapasiteListesi = FormFunctions.GetSoruKapasiteFromJson(getApplicationContext(), apiResult.jsonObject);
                        if(!formDatabase.SoruKapasiteBilgileriEkle(soruKapasiteListesi)){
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
}
