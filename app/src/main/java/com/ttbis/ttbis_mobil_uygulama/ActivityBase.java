package com.ttbis.ttbis_mobil_uygulama;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;
import android.widget.Toolbar;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.preference.PreferenceManager;
import androidx.work.BackoffPolicy;
import androidx.work.Constraints;
import androidx.work.Data;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.OneTimeWorkRequest;
import androidx.work.WorkManager;

import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.SharedPreferencesHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.Workers.SendCrashReportWorker;

import java.util.concurrent.TimeUnit;

public class ActivityBase extends AppCompatActivity {

    AlertDialog dialogLoading = null;
    View progressView = null;
    private SharedPreferences prefs;
    SharedPreferences.OnSharedPreferenceChangeListener mPrefsFabListener =(prefs, key) -> {
        if(key.equals("text_size")){
            RescaleFontSize();
            this.recreate();
        }

    };
    final Thread.UncaughtExceptionHandler oldHandler =
            Thread.getDefaultUncaughtExceptionHandler();

    private Thread.UncaughtExceptionHandler handleAppCrash = (thread, throwable) -> {
        Exception ex = new Exception(throwable);
        LogHelper.WriteCrashException(getApplicationContext(),ex);
        LogHelper.WriteCrashExceptionToExternalResource(getApplicationContext(),ex);

        Constraints constraints = new Constraints.Builder()
                .setRequiredNetworkType(NetworkType.CONNECTED)
                .build();

        Data.Builder dataBuilder = new Data.Builder();
        if(SessionUser.kullaniciTipi!=null){
            int kullaniciTipi = SessionUser.kullaniciTipi.ordinal();
            dataBuilder.putInt("kullaniciTipi",kullaniciTipi);
            if(SessionUser.kullaniciTipi==Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
                dataBuilder.putInt("kullaniciId",SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId());
            }
            else {
                dataBuilder.putInt("kullaniciId",SessionUser.kullaniciBilgisi.getKullaniciId());

            }

        }
        OneTimeWorkRequest sendCrashReportWork = new OneTimeWorkRequest.Builder(SendCrashReportWorker.class)
                .setConstraints(constraints)
                .setInputData(dataBuilder.build())
                //.setBackoffCriteria(BackoffPolicy.LINEAR,1, TimeUnit.SECONDS)
                .build();

        WorkManager.getInstance(getApplicationContext()).enqueue(sendCrashReportWork);





        if (oldHandler != null)
            oldHandler.uncaughtException(
                    thread,
                    throwable
            ); //Delegates to Android's error handling
        else
            System.exit(2); //Prevents the service/app from freezing



    };


    @Override
    protected void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        this.prefs = PreferenceManager.getDefaultSharedPreferences(this);

        prefs.registerOnSharedPreferenceChangeListener(mPrefsFabListener);
        Thread.setDefaultUncaughtExceptionHandler(handleAppCrash);
        RescaleFontSize();

        Toolbar toolbar = findViewById(R.id.toolbar);

        if(getSupportActionBar()!=null){
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

    }

    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        if(item.getItemId()==android.R.id.home){
            finish();
        }


        return super.onOptionsItemSelected(item);
    }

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

    @Override
    protected void onDestroy() {
        prefs.unregisterOnSharedPreferenceChangeListener(mPrefsFabListener);
        super.onDestroy();
    }

    private void RescaleFontSize(){
        int secenek = SharedPreferencesHelper.GetTextSizePreference(getApplicationContext());
        Enums.YAZI_BOYUTLARI yaziBoyutu = Enums.YAZI_BOYUTLARI.valueOf(secenek);
        Configuration configuration = getResources().getConfiguration();
        float scale = yaziBoyutu.getFontSize();
        configuration.fontScale = scale;
        DisplayMetrics metrics = getResources().getDisplayMetrics();
        WindowManager wm = (WindowManager) getSystemService(WINDOW_SERVICE);
        wm.getDefaultDisplay().getMetrics(metrics);
        metrics.scaledDensity = configuration.fontScale * metrics.density;
        getBaseContext().getResources().updateConfiguration(configuration, metrics);
    }

    public boolean KontrolSession(){

        try{
            if(SessionUser.kullaniciTipi == null){
                startActivity(new Intent(this, ActivityLogin.class));
                return true;
            }

            return false;
        }
        catch (Exception ex){
            return false;
        }

    }
}