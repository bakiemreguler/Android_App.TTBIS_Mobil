package com.ttbis.ttbis_mobil_uygulama;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Handler;

import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KullaniciDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.Kullanici;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKoduKullaniciIliski;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.SharedPreferencesHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class ActivitySplash extends Activity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        Handler handler = new Handler();
        handler.postDelayed(new Runnable(){
            @Override
            public void run(){

                int varsayilanKullaniciId = SharedPreferencesHelper.GetIntegerSharedPreferences(getApplicationContext(), Enums.SharedTagKullaniciId);
                if(varsayilanKullaniciId > 0){

                    KullaniciDatabase kullaniciDatabase = new KullaniciDatabase(getApplicationContext());
                    KodAlanlariDatabase kodAlanlariDatabase = new KodAlanlariDatabase(getApplicationContext());

                    Kullanici kullaniciBilgisi = kullaniciDatabase.KullaniciBilgisiAl(varsayilanKullaniciId);
                    if(kullaniciBilgisi != null){
                        SessionUser.kullaniciBilgisi = kullaniciBilgisi;
                        SessionUser.token = "";
                        SessionUser.kullaniciTipi = Enums.GIRIS_TIPLERI.KONTROLOR;

                        if(kodAlanlariDatabase.VerilerMevcutMu()){
                            SharedPreferencesHelper.PutIntegerSharedPreferences(getApplicationContext(), Enums.SharedTagKullaniciId, SessionUser.kullaniciBilgisi.getKullaniciId());
                            startActivity(new Intent(ActivitySplash.this, ActivityMainNavigator.class));
                        }
                        else
                            startActivity(new Intent(ActivitySplash.this, ActivityIlkAktarim.class));
                    }
                }
                else{
                    startActivity(new Intent(ActivitySplash.this, ActivityLogin.class));
                    overridePendingTransition(R.anim.slide_in_right, R.anim.slide_out_left);
                }

            }
        }, 2000);
    }
}
