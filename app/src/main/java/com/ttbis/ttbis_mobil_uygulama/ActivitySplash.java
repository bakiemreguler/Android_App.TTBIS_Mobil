package com.ttbis.ttbis_mobil_uygulama;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.WallpaperManager;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.util.Base64;
import android.widget.Toast;

import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.KodYonetimFunctions;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KullaniciDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Kullanici;
import com.ttbis.ttbis_mobil_uygulama.Helper.Decryptor;
import com.ttbis.ttbis_mobil_uygulama.Helper.Encryptor;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.SharedPreferencesHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ValidationHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import java.io.IOException;

public class ActivitySplash extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        SetSessionUserIfExists();

        Handler handler = new Handler();
        handler.postDelayed(new Runnable(){
            @Override
            public void run(){
                //SetBackground();
                StartNextPage();
            }
        }, 500);

    }

    @SuppressLint("ResourceType")
    private void SetBackground() {

        try{
            Bitmap bitmap = BitmapFactory.decodeResource(getResources(), R.drawable.devicebg);
            WallpaperManager manager = WallpaperManager.getInstance(getApplicationContext());
            try{
                manager.setBitmap(bitmap);
            } catch (IOException e) {

            }
        }
        catch (Exception ex){

        }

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
                SessionUser.sektorTemsilcisiBilgisi = null;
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

}
