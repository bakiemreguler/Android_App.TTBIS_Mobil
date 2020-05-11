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
import android.graphics.drawable.ColorDrawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.core.app.ActivityCompat;

import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.AuthenticationFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.UserFunctions;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KullaniciDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Kullanici;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKoduKullaniciIliski;
import com.ttbis.ttbis_mobil_uygulama.Helper.Decryptor;
import com.ttbis.ttbis_mobil_uygulama.Helper.Encryptor;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.FileHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.SharedPreferencesHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ValidationHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.LoginSektorTemsilcisi_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.Login_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.Services.NotificationService;

import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.apache.http.params.BasicHttpParams;
import org.apache.http.params.HttpParams;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ActivityLogin extends Activity {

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

    JobScheduler jobSchedulerNotificationService;
    JobInfo jobInfoNotificationService;

    //endregion

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        setContentView(R.layout.activity_login);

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

        edtLoginKullaniciAd.setText("101");
        edtLoginSifre.setText("1234");

        girisTipiSecimi = Enums.GIRIS_TIPLERI.KONTROLOR;

        InitilizeService_NotificationService();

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
                LoginSektorTemsilcisi_PostModel sektorTemsilcisi = SektorTemsilcisiBilgileriniEdittexttenCek();
                new SektorTemsilcisiLoginTask().execute(sektorTemsilcisi);
            }
        }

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
                LoginSektorTemsilcisi_PostModel sektorTemsilcisi = SektorTemsilcisiBilgileriniEdittexttenCek();
                new SektorTemsilcisiLoginTask().execute(sektorTemsilcisi);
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

            selectSektorTemsilcisiGirisi.setCompoundDrawablesWithIntrinsicBounds( R.drawable.ic_icon_radio_passive, 0, 0, 0);
            selectKontrolorGirisi.setCompoundDrawablesWithIntrinsicBounds( R.drawable.ic_icon_radio_active, 0, 0, 0);

            selectSektorTemsilcisiGirisi.setBackground(getResources().getDrawable(R.drawable.button_passive_light));
            selectSektorTemsilcisiGirisi.setTextColor(getResources().getColor(R.color.colorGrayBold));

            selectKontrolorGirisi.setBackground(getResources().getDrawable(R.drawable.button_primary_light));
            selectKontrolorGirisi.setTextColor(getResources().getColor(R.color.colorPrimary));

            edtLoginKullaniciAd.setHint(getResources().getString(R.string.actLogin_edittext_kullanici_adi));
            edtLoginSifre.setHint(getResources().getString(R.string.actLogin_edittext_sifre));

            edtLoginKullaniciAd.setCompoundDrawablesWithIntrinsicBounds( R.drawable.ic_icon_user, 0, 0, 0);
            edtLoginSifre.setCompoundDrawablesWithIntrinsicBounds( R.drawable.ic_icon_password, 0, 0, 0);

        }
        else if(secimTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){

            selectSektorTemsilcisiGirisi.setCompoundDrawablesWithIntrinsicBounds( R.drawable.ic_icon_radio_active, 0, 0, 0);
            selectKontrolorGirisi.setCompoundDrawablesWithIntrinsicBounds( R.drawable.ic_icon_radio_passive, 0, 0, 0);

            selectSektorTemsilcisiGirisi.setBackground(getResources().getDrawable(R.drawable.button_primary_light));
            selectSektorTemsilcisiGirisi.setTextColor(getResources().getColor(R.color.colorPrimary));

            selectKontrolorGirisi.setBackground(getResources().getDrawable(R.drawable.button_passive_light));
            selectKontrolorGirisi.setTextColor(getResources().getColor(R.color.colorGrayBold));

            edtLoginKullaniciAd.setHint(getResources().getString(R.string.actLogin_edittext_mail));
            edtLoginSifre.setHint(getResources().getString(R.string.actLogin_edittext_tesis_kodu));

            edtLoginKullaniciAd.setText("");
            edtLoginSifre.setText("");

            edtLoginKullaniciAd.setCompoundDrawablesWithIntrinsicBounds( R.drawable.ic_icon_mail, 0, 0, 0);
            edtLoginSifre.setCompoundDrawablesWithIntrinsicBounds( R.drawable.ic_icon_input, 0, 0, 0);

        }

    }

    //endregion

    //region Loading Metotları

    public void LoadingStart(String text){
        dialogLoading = new AlertDialog.Builder(this).create();
        LayoutInflater layoutInflater = getLayoutInflater();
        progressView = layoutInflater.inflate(R.layout.layout_dialog_loading, null);

        if(!text.trim().isEmpty()){
            TextView txtInfo = (TextView) progressView.findViewById(R.id.txtProgress_login);
            txtInfo.setText(text);
        }

        dialogLoading.setView(progressView);
        dialogLoading.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialogLoading.setCancelable(false);
        dialogLoading.setCanceledOnTouchOutside(false);
        dialogLoading.show();
    }

    public void LoadingEnd(){
        if(progressView != null){
            dialogLoading.dismiss();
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
                AuthenticationFunctions.SetSessionUserToken(getApplicationContext(), apiResult.jsonObject);
                new GetKontrolorBilgileriTask().execute();
            }
            else{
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
                    kullaniciBilgisi.setSifre(Sifrele(edtLoginSifre.getText().toString()));
                    kullaniciBilgisi.setSifreIv(SessionUser.iv);
                    if(kullaniciDatabase.KullaniciEkle(kullaniciBilgisi)){
                        IlgiliSayfayaYonlendir();
                    }
                    else{
                        GeneralHelper.ApiExceptionOperations(apiResult, getResources().getString(R.string.kullanici_bilgileri_hatali), ActivityLogin.this);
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

    public String Sifrele(String input){
        try{
            Encryptor encryptor = new Encryptor();
            byte[] encryptedText = encryptor.encryptText(Enums.KEY_STORE_ALIAS_PASSWORD, input);
            return Base64.encodeToString(encryptedText, Base64.DEFAULT);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getApplicationContext(), ex);
            return "";
        }
    }

    public void KontrolorLoginOffline(String kullaniciAdi, String sifre){
        Kullanici kullanici = kullaniciDatabase.KullaniciBilgisiAl(kullaniciAdi);

        try{
            if(kullanici == null){
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.kullanici_bilgileri_hatali), ActivityLogin.this);
            }
            else{
                Decryptor decryptor = new Decryptor();
                String decryptedPassword = decryptor.decryptData(Enums.KEY_STORE_ALIAS_PASSWORD, Base64.decode(kullanici.getSifre(), 0), Base64.decode(kullanici.getSifreIv(), 0));

                if(decryptedPassword.equals(sifre)){
                    SessionUser.token = "";
                    SessionUser.kullaniciTipi = Enums.GIRIS_TIPLERI.KONTROLOR;
                    SessionUser.kullaniciBilgisi = kullanici;

                    IlgiliSayfayaYonlendir();
                }
                else{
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
            int result = jobSchedulerNotificationService.schedule(jobInfoNotificationService);
            if(result == 1){
                LogHelper.WriteLog_NotificationService(getApplicationContext(), "Servis Başladı!");
            }
            else{
                LogHelper.WriteLog_NotificationService(getApplicationContext(), "Servis Başlamadı!");
            }
        }

        if(kodAlanlariDatabase.VerilerMevcutMu()){
            SharedPreferencesHelper.PutIntegerSharedPreferences(getApplicationContext(), Enums.SharedTagKullaniciId, SessionUser.kullaniciBilgisi.getKullaniciId());
            startActivity(new Intent(ActivityLogin.this, ActivityMainNavigator.class));
        }
        else
            startActivity(new Intent(ActivityLogin.this, ActivityIlkAktarim.class));
    }

    //endregion

    //region Sektor Temsilcisi Login Metotları

    class SektorTemsilcisiLoginTask extends AsyncTask<LoginSektorTemsilcisi_PostModel,Void,ApiResult>{
        @Override
        protected void onPreExecute() {
            LoadingStart(getResources().getString(R.string.actLogin_loading_giris_yapiliyor));

        }

        @Override
        protected ApiResult doInBackground(LoginSektorTemsilcisi_PostModel... loginSektorTemsilcisi_postModels) {
            if(loginSektorTemsilcisi_postModels.length>0)
                return ApiFunctions.DoHttpPost(getApplicationContext(),Enums.AUTHENTICATION_LOGIN_SEKTOR_TEMSILCISI_URL,loginSektorTemsilcisi_postModels[0]);
            return null;
        }

        @Override
        protected void onPostExecute(ApiResult apiResult) {
            try{
                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL) {

                    startActivity(new Intent(ActivityLogin.this, ActivityMainNavigator.class));
                }
                else  GeneralHelper.ApiExceptionOperations(apiResult, getResources().getString(R.string.kullanici_bilgileri_hatali), ActivityLogin.this);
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

    //endregion

    //region Yardımcı Methodlar
    private LoginSektorTemsilcisi_PostModel SektorTemsilcisiBilgileriniEdittexttenCek() {
        String  emailAdresi = edtLoginKullaniciAd.getText().toString().trim();
        String otelKodu = edtLoginSifre.getText().toString().trim();
        return new LoginSektorTemsilcisi_PostModel(emailAdresi,otelKodu);

    }
    //endregion

    @Override
    public void onBackPressed() {
        this.finishAffinity();
    }
}
