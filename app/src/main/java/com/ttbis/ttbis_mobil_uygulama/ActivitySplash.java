package com.ttbis.ttbis_mobil_uygulama;

import android.app.Activity;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.util.Base64;

import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.KodYonetimFunctions;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KullaniciDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Kullanici;
import com.ttbis.ttbis_mobil_uygulama.Helper.Decryptor;
import com.ttbis.ttbis_mobil_uygulama.Helper.Encryptor;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.SharedPreferencesHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ValidationHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

public class ActivitySplash extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        Handler handler = new Handler();
        handler.postDelayed(new Runnable(){
            @Override
            public void run(){
                new UygulamaVersiyonKontroluTask().execute();
            }
        }, 500);

    }

    public void SetSessionUserIfExists(){
        int varsayilanKullaniciId = SharedPreferencesHelper.GetIntegerSharedPreferences(getApplicationContext(), Enums.SharedTagKullaniciId);
        if(varsayilanKullaniciId > 0){
            KullaniciDatabase kullaniciDatabase = new KullaniciDatabase(getApplicationContext());
            Kullanici kullaniciBilgisi = kullaniciDatabase.KullaniciBilgisiAl(varsayilanKullaniciId);
            if(kullaniciBilgisi != null){
                SessionUser.kullaniciBilgisi = kullaniciBilgisi;
                SessionUser.token = "";
                SessionUser.kullaniciTipi = Enums.GIRIS_TIPLERI.KONTROLOR;
            }
        }
    }

    public void StartNextPage(){

        if(SessionUser.kullaniciBilgisi != null){
            KodAlanlariDatabase kodAlanlariDatabase = new KodAlanlariDatabase(getApplicationContext());
            if(kodAlanlariDatabase.VerilerMevcutMu()){
                SharedPreferencesHelper.PutIntegerSharedPreferences(getApplicationContext(), Enums.SharedTagKullaniciId, SessionUser.kullaniciBilgisi.getKullaniciId());
                startActivity(new Intent(ActivitySplash.this, ActivityMainNavigator.class));
            }
            else
                startActivity(new Intent(ActivitySplash.this, ActivityIlkAktarim.class));
        }
        else{
            startActivity(new Intent(ActivitySplash.this, ActivityLogin.class));
            overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
        }

    }

    class UygulamaVersiyonKontroluTask extends AsyncTask<Void, Void, Integer> {

        @Override
        protected void onPreExecute() {
            SetSessionUserIfExists();
        }

        @Override
        protected Integer doInBackground(Void... voids) {

            if(ValidationHelper.IsInternetConnectionExist(getApplicationContext())
            && SessionUser.kullaniciBilgisi != null){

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
            if(result == 0){
                StartNextPage();
            }
            else{
                startActivity(new Intent(ActivitySplash.this, ActivityVersiyonGuncellemesi.class));
            }
        }

    }
}
