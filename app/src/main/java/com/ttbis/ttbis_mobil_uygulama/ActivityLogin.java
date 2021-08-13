package com.ttbis.ttbis_mobil_uygulama;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.text.InputType;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.app.ActivityCompat;
import androidx.core.content.res.ResourcesCompat;

import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.AuthenticationFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.KodYonetimFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.TesisFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.UserFunctions;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KullaniciDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Kullanici;
import com.ttbis.ttbis_mobil_uygulama.Entity.SektorTemsilcisi;
import com.ttbis.ttbis_mobil_uygulama.Entity.SektorTemsilcisiTesisIliski;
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
import com.ttbis.ttbis_mobil_uygulama.Helper.DateHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.Decryptor;
import com.ttbis.ttbis_mobil_uygulama.Helper.Encryptor;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.FileHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.SharedPreferencesHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ValidationHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelOzellikEklemeSonuc;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelTesisKoduTesisDurumu;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.LoginSektorTemsilcisi_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.Login_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.SektorTemsilcisiTesisKodu_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.Services.NotificationService;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpParams;

import java.io.File;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.LongAdder;
import java.util.stream.Collectors;

public class ActivityLogin extends ActivityBase {

    //region View ve Değişken Tanımlamaları

    Button selectKontrolorGirisi;
    Button selectSektorTemsilcisiGirisi;
    EditText edtLoginKullaniciAd;
    EditText edtLoginSifre;
    AlertDialog dialogLoading = null;
    View progressView = null;
    KullaniciDatabase kullaniciDatabase;
    KodAlanlariDatabase kodAlanlariDatabase;
    Enum girisTipiSecimi;
    TesisDatabase tesisDatabase;

    JobScheduler jobSchedulerNotificationService;
    JobInfo jobInfoNotificationService;

    //endregion

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        /*AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
        getDelegate().applyDayNight();*/

        setContentView(R.layout.activity_login);
        ShowActionBar();
        tesisDatabase = new TesisDatabase(getApplicationContext());

        InitializeComponents();
    }

    //region View ve Değişkenlere Atama Yapılıyor

    public void InitializeComponents(){

        selectKontrolorGirisi = findViewById(R.id.selectKontrolorGirisi);
        selectSektorTemsilcisiGirisi = findViewById(R.id.selectSektorTemsilcisiGirisi);
        selectSektorTemsilcisiGirisi = findViewById(R.id.selectSektorTemsilcisiGirisi);
        selectSektorTemsilcisiGirisi = findViewById(R.id.selectSektorTemsilcisiGirisi);
        edtLoginKullaniciAd = findViewById(R.id.edtLoginKullaniciAd);
        edtLoginSifre = findViewById(R.id.edtLoginSifre);
        kullaniciDatabase = new KullaniciDatabase(getApplicationContext());
        kodAlanlariDatabase = new KodAlanlariDatabase(getApplicationContext());

        /*edtLoginKullaniciAd.setText("101");
        edtLoginSifre.setText("1234");*/

        girisTipiSecimi = Enums.GIRIS_TIPLERI.KONTROLOR;


    }

    public void InitilizeService_NotificationService() {

        ComponentName componentNameNotificationService = new ComponentName(this, NotificationService.class);
        JobInfo.Builder builderNotificationService = new JobInfo.Builder(Enums.JOB_ID_Notification_Service, componentNameNotificationService);

        builderNotificationService.setPeriodic(900000);
        builderNotificationService.setRequiredNetworkType(JobInfo.NETWORK_TYPE_ANY);
        builderNotificationService.setPersisted(true);

        jobInfoNotificationService = builderNotificationService.build();
        jobSchedulerNotificationService = (JobScheduler) getSystemService(JOB_SCHEDULER_SERVICE);

    }

    //endregion

    //region XML Tasarımda Tanımlanan Butonların Tetiklendiği Metotlar

    public void KontrolorSecimi(View view) {
        girisTipiSecimi = Enums.GIRIS_TIPLERI.KONTROLOR;
        SecimeGoreIslemYap(girisTipiSecimi);
    }

    public void SektorTemsilcisiSecimi(View view) {
        girisTipiSecimi = Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI;
        SecimeGoreIslemYap(girisTipiSecimi);
    }

    public void GirisYap(View view) {

        if(ZorunluAlanKontrolu()){
            if(!IzinKontroluYap(ActivityLogin.this, Enums.PERMISSIONS)){
                ActivityCompat.requestPermissions(ActivityLogin.this, Enums.PERMISSIONS, 1);
            }
            else{
                if(girisTipiSecimi == Enums.GIRIS_TIPLERI.KONTROLOR){
                    if(ValidationHelper.IsInternetConnectionExist(getApplicationContext()))
                        new KontrolorLoginTask().execute();
                    else
                        KontrolorLoginOffline(edtLoginKullaniciAd.getText().toString(), edtLoginSifre.getText().toString());
                }
                else if(girisTipiSecimi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
                    if(ValidationHelper.IsInternetConnectionExist(getApplicationContext()))
                        new SektorTemsilcisiLoginTask().execute();
                    else
                        GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.no_internet_connection), ActivityLogin.this);
                }
            }
        }

    }

    private boolean ZorunluAlanKontrolu() {
        List<EditText> zorunluAlanlar = new ArrayList<>();
        zorunluAlanlar.add(edtLoginKullaniciAd);
        zorunluAlanlar.add(edtLoginSifre);

        boolean isOk = true;

        for(EditText editText : zorunluAlanlar){
            if(!StringHelper.IsStringValid(editText.getText().toString())){
                isOk = false;
                editText.setBackground(getResources().getDrawable(R.drawable.edittext_bordered_error));
            }
            else
                editText.setBackground(getResources().getDrawable(R.drawable.edittext_bordered));
        }

        return isOk;
    }

    @Override
    public void onRequestPermissionsResult(int requestCode, @NonNull String[] permissions, @NonNull int[] grantResults) {
        int izinVerilenSayisi = 0;
        for (int i=0; i<grantResults.length; i++){
            if(grantResults[i] == getPackageManager().PERMISSION_GRANTED)
                izinVerilenSayisi++;
        }

        if(izinVerilenSayisi == permissions.length){
            if(girisTipiSecimi == Enums.GIRIS_TIPLERI.KONTROLOR){
                if(ValidationHelper.IsInternetConnectionExist(getApplicationContext()))
                    new KontrolorLoginTask().execute();
                else
                    KontrolorLoginOffline(edtLoginKullaniciAd.getText().toString(), edtLoginSifre.getText().toString());
            }
            else if(girisTipiSecimi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
                if(ValidationHelper.IsInternetConnectionExist(getApplicationContext()))
                    new SektorTemsilcisiLoginTask().execute();
                else
                    GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.no_internet_connection), ActivityLogin.this);
            }
        }
        else{
            Toast.makeText(getApplicationContext(), "Uygulama İzinlerini Vermeniz Gerekmektedir!", Toast.LENGTH_LONG).show();
        }
    }

    public boolean IzinKontroluYap(Context context, String... permissions) {

        if (context != null && permissions != null) {
            for (String permission : permissions) {
                if (ActivityCompat.checkSelfPermission(context, permission) != PackageManager.PERMISSION_GRANTED) {
                    return false;
                }
            }
        }

        return true;
    }

    //endregion

    //region Giriş Tipine Göre İşlemler Yapılacak

    public void SecimeGoreIslemYap(Enum secimTipi){

        if(secimTipi == Enums.GIRIS_TIPLERI.KONTROLOR){

            selectSektorTemsilcisiGirisi.setCompoundDrawablesWithIntrinsicBounds( 0, 0, R.drawable.ic_icon_radio_passive, 0);
            selectKontrolorGirisi.setCompoundDrawablesWithIntrinsicBounds( R.drawable.ic_icon_radio_active, 0, 0, 0);
/*
            selectSektorTemsilcisiGirisi.setBackground(getResources().getDrawable(R.drawable.button_passive_light));
            selectSektorTemsilcisiGirisi.setTextColor(getResources().getColor(R.color.colorGrayBold));

            selectKontrolorGirisi.setBackground(getResources().getDrawable(R.drawable.button_primary_light));
            selectKontrolorGirisi.setTextColor(getResources().getColor(R.color.colorPrimary));*/

            edtLoginKullaniciAd.setHint("Kullanıcı Adı");
            edtLoginSifre.setHint("Şifre");

            edtLoginSifre.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            Typeface customTypeface = ResourcesCompat.getFont(this, R.font.fontregular);
            edtLoginSifre.setTypeface(customTypeface);

            edtLoginKullaniciAd.setText("");
            edtLoginSifre.setText("");

        }
        else if(secimTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){

            selectSektorTemsilcisiGirisi.setCompoundDrawablesWithIntrinsicBounds( 0, 0, R.drawable.ic_icon_radio_active, 0);
            selectKontrolorGirisi.setCompoundDrawablesWithIntrinsicBounds( R.drawable.ic_icon_radio_passive, 0, 0, 0);

            /*selectSektorTemsilcisiGirisi.setBackground(getResources().getDrawable(R.drawable.button_primary_light));
            selectSektorTemsilcisiGirisi.setTextColor(getResources().getColor(R.color.colorPrimary));

            selectKontrolorGirisi.setBackground(getResources().getDrawable(R.drawable.button_passive_light));
            selectKontrolorGirisi.setTextColor(getResources().getColor(R.color.colorGrayBold));*/

            edtLoginKullaniciAd.setHint("T.C. Kimlik Numarası");
            edtLoginSifre.setHint("Giriş Şifresi");

            edtLoginSifre.setInputType(InputType.TYPE_CLASS_NUMBER);
            Typeface customTypeface = ResourcesCompat.getFont(this, R.font.fontregular);
            edtLoginSifre.setTypeface(customTypeface);

            /*edtLoginKullaniciAd.setText("00000000001");
            edtLoginSifre.setText("193372677");*/

        }

    }

    //endregion

    //region Kontrolor Login Metotları

    class KontrolorLoginTask extends AsyncTask<Void, Void, ApiResult>{

        Login_PostModel model = null;

        @Override
        protected void onPreExecute() {
            LoadingStart(getResources().getString(R.string.actLogin_loading_giris_yapiliyor));

            model = new Login_PostModel();
            model.userName = edtLoginKullaniciAd.getText().toString().trim();
            model.password = edtLoginSifre.getText().toString().trim();
        }

        @Override
        protected ApiResult doInBackground(Void... voids) {
            return ApiFunctions.DoHttpPost(getApplicationContext(), Enums.AUTHENTICATION_LOGIN_URL, model);
        }

        @Override
        protected void onPostExecute(ApiResult apiResult) {

            if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                LogHelper.WriteLog_Information(getApplicationContext(), "Kullanıcı ile Online Başarılı Giriş Yapıldı. Kullanıcı Adı: " + model.userName);
                AuthenticationFunctions.SetSessionUserToken(getApplicationContext(), apiResult.jsonObject);
                new GetKontrolorBilgileriTask().execute();
            }
            else{
                LogHelper.WriteLog_Information(getApplicationContext(), "Kullanıcı ile Online Hatalı Giriş Yapıldı. Kullanıcı Adı: " + model.userName);
                LoadingEnd();
                GeneralHelper.ApiExceptionOperations(apiResult, getResources().getString(R.string.kullanici_bilgileri_hatali), ActivityLogin.this);
            }

        }

    }

    class GetKontrolorBilgileriTask extends AsyncTask<Void, Void, ApiResult>{

        List<NameValuePair> params = new ArrayList<>();

        @Override
        protected void onPreExecute() {
            params.add(new BasicNameValuePair("user", String.valueOf(SessionUser.kullaniciBilgisi.getKullaniciId())));
        }

        @Override
        protected ApiResult doInBackground(Void... voids) {
            return ApiFunctions.DoHttpGet(getApplicationContext(), Enums.USER_GET_KULLANICI_BILGILERI_URL, params);
        }

        @Override
        protected void onPostExecute(ApiResult apiResult) {

            try{
                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                    Kullanici kullaniciBilgisi = UserFunctions.GetKullaniciFromJson(getApplicationContext(), apiResult.jsonObject);
                    SessionUser.kullaniciBilgisi = kullaniciBilgisi;
                    SessionUser.kullaniciTipi = Enums.GIRIS_TIPLERI.KONTROLOR;
                    kullaniciBilgisi.setKullaniciAd(edtLoginKullaniciAd.getText().toString());
                    kullaniciBilgisi.setSifre(StringHelper.Sifrele(edtLoginSifre.getText().toString(), getApplicationContext()));
                    kullaniciBilgisi.setSifreIv(SessionUser.iv);

                    Kullanici mevcutKullanici = kullaniciDatabase.KullaniciBilgisiAl(kullaniciBilgisi.getKullaniciId());

                    if(mevcutKullanici == null){
                        if(kullaniciDatabase.KullaniciEkle(kullaniciBilgisi)){
                            IlgiliSayfayaYonlendir();
                        }
                        else{
                            GeneralHelper.ApiExceptionOperations(apiResult, getResources().getString(R.string.kullanici_bilgileri_hatali), ActivityLogin.this);
                        }
                    }
                    else{
                        if(kullaniciDatabase.KullaniciSifreGuncelle(kullaniciBilgisi.getKullaniciId(), kullaniciBilgisi.getSifre(), kullaniciBilgisi.getSifreIv())){
                            IlgiliSayfayaYonlendir();
                        }
                        else{
                            GeneralHelper.ApiExceptionOperations(apiResult, getResources().getString(R.string.kullanici_bilgileri_hatali), ActivityLogin.this);
                        }
                    }

                }
                else{
                    GeneralHelper.ApiExceptionOperations(apiResult, getResources().getString(R.string.kullanici_bilgileri_hatali), ActivityLogin.this);
                }

            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getApplicationContext(), ex);
                GeneralHelper.ApiExceptionOperations(apiResult, getResources().getString(R.string.kullanici_bilgileri_hatali), ActivityLogin.this);
            }
            finally {
                LoadingEnd();
            }

        }

    }

    public void KontrolorLoginOffline(String kullaniciAdi, String sifre){

        List<Kullanici> sistemdeKayitliOlanKullanicilar = kullaniciDatabase.GetAllKullanicilar();

        if(sistemdeKayitliOlanKullanicilar == null || sistemdeKayitliOlanKullanicilar.size() == 0){
            GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.no_internet_connection), ActivityLogin.this);
            return;
        }

        Kullanici kullanici = kullaniciDatabase.KullaniciBilgisiAl(kullaniciAdi);

        try{
            if(kullanici == null){
                LogHelper.WriteLog_Information(getApplicationContext(), "Kullanıcı ile Offline Hatalı Giriş Yapıldı. Kullanıcı Adı: " + kullaniciAdi);
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.kullanici_bilgileri_hatali), ActivityLogin.this);
            }
            else{
                Decryptor decryptor = new Decryptor();
                String decryptedPassword = "";

                if(StringHelper.IsStringValid(kullanici.getSifre()) && StringHelper.IsStringValid(kullanici.getSifreIv())){
                    decryptedPassword = decryptor.decryptData(Enums.KEY_STORE_ALIAS_PASSWORD, Base64.decode(kullanici.getSifre(), 0), Base64.decode(kullanici.getSifreIv(), 0));
                }

                if(StringHelper.IsStringValid(decryptedPassword) && decryptedPassword.equals(sifre)){
                    LogHelper.WriteLog_Information(getApplicationContext(), "Kullanıcı ile Offline Başarılı Giriş Yapıldı. Kullanıcı Adı: " + kullaniciAdi);

                    SessionUser.token = "";
                    SessionUser.kullaniciTipi = Enums.GIRIS_TIPLERI.KONTROLOR;
                    SessionUser.kullaniciBilgisi = kullanici;
                    SessionUser.sektorTemsilcisiBilgisi = null;

                    IlgiliSayfayaYonlendir();
                }
                else{
                    LogHelper.WriteLog_Information(getApplicationContext(), "Kullanıcı ile Offline Hatalı Giriş Yapıldı. Kullanıcı Adı: " + kullaniciAdi);
                    GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.kullanici_bilgileri_hatali), ActivityLogin.this);
                }
            }
        }
        catch (Exception ex){
            GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.bir_hata_olustu), ActivityLogin.this);
        }

    }

    private void IlgiliSayfayaYonlendir() {

        if(!ValidationHelper.IsJobServiceOn(Enums.JOB_ID_Notification_Service, getApplicationContext())){
            InitilizeService_NotificationService();
            jobSchedulerNotificationService.schedule(jobInfoNotificationService);
        }

        if(kodAlanlariDatabase.VerilerMevcutMu()){
            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                SharedPreferencesHelper.PutIntegerSharedPreferences(getApplicationContext(), Enums.SharedTagKullaniciId, SessionUser.kullaniciBilgisi.getKullaniciId());

            startActivity(new Intent(ActivityLogin.this, ActivityMainNavigator.class));
        }
        else
            startActivity(new Intent(ActivityLogin.this, ActivityIlkAktarim.class));
    }

    //endregion

    //region Sektor Temsilcisi Login Metotları

    class SektorTemsilcisiLoginTask extends AsyncTask<Void,Void,Boolean>{

        LoginSektorTemsilcisi_PostModel loginSektorTemsilcisi_postModel;

        @Override
        protected void onPreExecute() {
            loginSektorTemsilcisi_postModel = SektorTemsilcisiBilgileriniEdittexttenCek();
            LoadingStart(getResources().getString(R.string.actLogin_loading_giris_yapiliyor));
        }

        @Override
        protected Boolean doInBackground(Void... voids) {
            ApiResult apiResult = ApiFunctions.DoHttpPost(getApplicationContext(),Enums.AUTHENTICATION_LOGIN_SEKTOR_TEMSILCISI_URL,loginSektorTemsilcisi_postModel);
            if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                AuthenticationFunctions.SetSessionSektorTemsilcisi(getApplicationContext(), apiResult.jsonObject);

                SektorTemsilcisi sektorTemsilcisi = new SektorTemsilcisi();
                sektorTemsilcisi.setKullaniciAdi(SessionUser.sektorTemsilcisiBilgisi.getKullaniciAdi());
                sektorTemsilcisi.setAd(SessionUser.sektorTemsilcisiBilgisi.getAd());
                sektorTemsilcisi.setSoyad(SessionUser.sektorTemsilcisiBilgisi.getSoyad());
                sektorTemsilcisi.setSektorTemsilcisiId(SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId());

                SessionUser.sektorTemsilcisiTesisKodu = loginSektorTemsilcisi_postModel.getOtelKodu();

                if(kullaniciDatabase.SektorTemsilcisiEkle(sektorTemsilcisi))
                    return true;

            }
            return false;
        }

        @Override
        protected void onPostExecute(Boolean isSuccess) {
            try{
                if(isSuccess) {
                    LogHelper.WriteLog_Information(getApplicationContext(), "Sektör Temsilcisi ile Başarılı Giriş Yapıldı. Kullanıcı Adı: " + loginSektorTemsilcisi_postModel.getUsername() + ", Tesis Kodu: " + loginSektorTemsilcisi_postModel.getOtelKodu());
                    new GetTesisBilgisiByTesisKoduTask().execute();
                }
                else
                {
                    LoadingEnd();
                    LogHelper.WriteLog_Information(getApplicationContext(), "Sektör Temsilcisi ile Hatalı Giriş Yapıldı. Kullanıcı Adı: " + loginSektorTemsilcisi_postModel.getUsername() + ", Tesis Kodu: " + loginSektorTemsilcisi_postModel.getOtelKodu());
                    GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.kullanici_bilgileri_hatali), ActivityLogin.this);
                }
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getApplicationContext(), ex);
                LoadingEnd();
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.kullanici_bilgileri_hatali), ActivityLogin.this);
            }
        }

    }

    class GetTesisBilgisiByTesisKoduTask extends AsyncTask<Void,Void,SektorTemsilcisiTesisKodu_PostModel>{

        List<NameValuePair> params = new ArrayList<>();

        @Override
        protected void onPreExecute() {
            params.add(new BasicNameValuePair("otelKodu", edtLoginSifre.getText().toString()));
        }

        @Override
        protected SektorTemsilcisiTesisKodu_PostModel doInBackground(Void... voids) {
            ApiResult apiResult = ApiFunctions.DoHttpGet(getApplicationContext(), Enums.OTEL_GET_TESIS_KODU_URL, params);

            if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                ModelTesisKoduTesisDurumu modelTesisKoduTesisDurumu = TesisFunctions.GetTesisKoduBilgisiFromJson(getApplicationContext(), apiResult.jsonObject);
                if(modelTesisKoduTesisDurumu != null){

                    if(!modelTesisKoduTesisDurumu.aktifMi){
                        return null;
                    }

                    TesisKodu tesisKodu = new TesisKodu();
                    tesisKodu.setGorevYazisiEvrakId(0);
                    tesisKodu.setTesisId(modelTesisKoduTesisDurumu.tesisId);
                    tesisKodu.setTesisKoduId(modelTesisKoduTesisDurumu.tesisKoduId);
                    tesisKodu.setTesisKodu(modelTesisKoduTesisDurumu.tesisKodu);
                    tesisKodu.setOncelikDurumu("");
                    tesisDatabase.TesisKoduEkle(tesisKodu);

                    SektorTemsilcisiTesisKodu_PostModel sektorTemsilcisiTesisKodu_postModel = new SektorTemsilcisiTesisKodu_PostModel();
                    sektorTemsilcisiTesisKodu_postModel.aktif = 1;
                    sektorTemsilcisiTesisKodu_postModel.iptal = 0;
                    sektorTemsilcisiTesisKodu_postModel.sektor = SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId();
                    sektorTemsilcisiTesisKodu_postModel.otelKodu = modelTesisKoduTesisDurumu.tesisKoduId;

                    return sektorTemsilcisiTesisKodu_postModel;
                }
            }

            return null;
        }

        @Override
        protected void onPostExecute(SektorTemsilcisiTesisKodu_PostModel sektorTemsilcisiTesisKodu_PostModel) {
            if(sektorTemsilcisiTesisKodu_PostModel != null){
                new SektorTemsilcisiOtelKoduInsertTask().execute(sektorTemsilcisiTesisKodu_PostModel);
            }
            else{
                LoadingEnd();
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.kullanici_bilgileri_hatali), ActivityLogin.this);
            }
        }

    }

    class SektorTemsilcisiOtelKoduInsertTask extends AsyncTask<SektorTemsilcisiTesisKodu_PostModel,Void,Integer>{

        SektorTemsilcisiTesisKodu_PostModel sektorTemsilcisiTesisKodu_postModel;

        @Override
        protected void onPreExecute() {

        }

        @Override
        protected Integer doInBackground(SektorTemsilcisiTesisKodu_PostModel... sektorTemsilcisiTesisKodu_PostModels) {
            sektorTemsilcisiTesisKodu_postModel = sektorTemsilcisiTesisKodu_PostModels[0];

            List<SektorTemsilcisiTesisIliski> mevcutVeriler = kullaniciDatabase.SelectSektorTemsilcisiTesisIliski(sektorTemsilcisiTesisKodu_postModel.sektor, sektorTemsilcisiTesisKodu_postModel.otelKodu);

            if(mevcutVeriler == null || mevcutVeriler.size() == 0){
                ApiResult apiResult = ApiFunctions.DoHttpPost(getApplicationContext(),Enums.VARAKA_POST_SEKTOR_TESIS_KODU_URL,sektorTemsilcisiTesisKodu_postModel);

                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL) {
                    SektorTemsilcisiTesisIliski sektorTemsilcisiTesisIliski = new SektorTemsilcisiTesisIliski();
                    sektorTemsilcisiTesisIliski.setTesisKoduId(sektorTemsilcisiTesisKodu_postModel.otelKodu);
                    sektorTemsilcisiTesisIliski.setSektorTemsilcisiId(sektorTemsilcisiTesisKodu_postModel.sektor);
                    sektorTemsilcisiTesisIliski.setApiyeAktarildiMi(false);

                    if(kullaniciDatabase.SektorTemsilcisiTesisIliskiEkle(sektorTemsilcisiTesisIliski)){
                        TesisKodu tesisKodu = tesisDatabase.GetTesisKoduBilgisi(sektorTemsilcisiTesisKodu_postModel.otelKodu);
                        if(tesisKodu != null)
                            return tesisKodu.getTesisId();
                    }
                }
            }
            else{
                TesisKodu tesisKodu = tesisDatabase.GetTesisKoduBilgisi(mevcutVeriler.get(0).getTesisKoduId());
                if(tesisKodu != null)
                    return tesisKodu.getTesisId();
            }

            return 0;
        }

        @Override
        protected void onPostExecute(Integer tesisId) {
            if(tesisId > 0) {
                Tesis tesisBilgisi = tesisDatabase.GetTesisBilgisi(tesisId);
                if(tesisBilgisi == null)
                    new GetTesisBilgileriTask().execute(tesisId);
                else{
                    LoadingEnd();
                    IlgiliSayfayaYonlendir();
                }
            }
            else{
                LoadingEnd();
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.bir_hata_olustu), ActivityLogin.this);
            }
        }

    }

    class GetTesisBilgileriTask extends AsyncTask<Integer, Void, Boolean> {

        @Override
        protected void onPreExecute() {

        }

        @Override
        protected Boolean doInBackground(Integer... tesisIds) {

            try{
                boolean isSuccess = true;

                List<NameValuePair> params = new ArrayList<>();
                params.add(new BasicNameValuePair("otelId", String.valueOf(tesisIds[0])));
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

                    if(tesisDatabase.TesisEkle(tesis)){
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
                IlgiliSayfayaYonlendir();
            }
            else{
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.aktarim_hatasi), ActivityLogin.this);
            }

            LoadingEnd();

        }

    }

    //endregion

    //region Yardımcı Methodlar
    private LoginSektorTemsilcisi_PostModel SektorTemsilcisiBilgileriniEdittexttenCek() {
        String kullaniciAdi = edtLoginKullaniciAd.getText().toString().trim();
        String otelKodu = edtLoginSifre.getText().toString().trim();
        return new LoginSektorTemsilcisi_PostModel(GeneralHelper.SifreleSha(kullaniciAdi),otelKodu);

    }
    //endregion

    private void ShowActionBar() {
        View v = getLayoutInflater().inflate(R.layout.menu_siniflandirma, null);
        ActionBar actionBar = getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(false);
        actionBar.setDisplayShowHomeEnabled (false);
        actionBar.setDisplayShowCustomEnabled(true);
        actionBar.setDisplayShowTitleEnabled(false);
        actionBar.setCustomView(v);

        androidx.appcompat.widget.Toolbar parent = (androidx.appcompat.widget.Toolbar) v.getParent();
        parent.setPadding(0,0,0,0);
        parent.setContentInsetsAbsolute(0,0);

        ImageView btnKategoriAcKapat = v.findViewById(R.id.btnKategoriAcKapat);
        btnKategoriAcKapat.setVisibility(View.GONE);

        ImageView btnFiltreAcKapat = v.findViewById(R.id.btnFiltreAcKapat);
        btnFiltreAcKapat.setVisibility(View.GONE);

        actionBar.hide();
    }

    @Override
    public void onBackPressed() {
        return;
    }

    /*class UygulamaVersiyonKontroluTask extends AsyncTask<Void, Void, Integer> {

        @Override
        protected void onPreExecute() {
            LoadingStart("Lütfen Bekleyiniz...");
        }

        @Override
        protected Integer doInBackground(Void... voids) {

            if(ValidationHelper.IsInternetConnectionExist(getApplicationContext())){

                ApiResult apiResult = ApiFunctions.DoHttpGet(getApplicationContext(), Enums.KODYONETIM_GET_MOBIL_GUNCEL_VERSIYON_URL, null);

                if(apiResult != null && apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                    String guncelVersiyon = KodYonetimFunctions.GetMobilGuncelVersiyonFromJson(getApplicationContext(), apiResult.jsonObject);
                    String mevcutVersiyon = BuildConfig.VERSION_NAME;
                    if(!guncelVersiyon.isEmpty() && !mevcutVersiyon.isEmpty() && !guncelVersiyon.trim().equals(mevcutVersiyon.trim())){
                        return 1;
                    }
                }

            }

            return 0;

        }

        @Override
        protected void onPostExecute(Integer result) {

            LoadingEnd();

            if(result == 0){
                IlgiliSayfayaYonlendir();
            }
            else{
                startActivity(new Intent(ActivityLogin.this, ActivityVersiyonGuncellemesi.class));
            }
        }

    }*/
}
