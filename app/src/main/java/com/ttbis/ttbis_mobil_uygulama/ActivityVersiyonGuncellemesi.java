package com.ttbis.ttbis_mobil_uygulama;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.Html;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.FileHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ValidationHelper;

import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;

public class ActivityVersiyonGuncellemesi extends ActivityBase {

    TextView txtOnemli;
    TextView txtAciklama;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_versiyon_guncellemesi);

        ShowActionBar();

        StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
        StrictMode.setVmPolicy(builder.build());

        txtOnemli = findViewById(R.id.txtOnemli);
        txtAciklama = findViewById(R.id.txtAciklama);

        txtOnemli.setText(Html.fromHtml("<b><u>YENİ GÜNCELLEME MEVCUT</u></b>"));
        txtAciklama.setText(Html.fromHtml("Uygulamayı Kullanmaya Devam Etmek İçin Güncel Versiyonu İndirmeniz Gerekmektedir. Lütfen Bu İşlem Öncesinde <b>İnternet Bağlantısına Sahip Olduğunuzdan</b> Emin Olunuz."));
    }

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
    }

    public void VersiyonGuncellemesiniIndir(View view) {
        if(ValidationHelper.IsInternetConnectionExist(getApplicationContext()))
            new DownloadApkTask().execute();
        else
            GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.no_internet_connection), ActivityVersiyonGuncellemesi.this);
    }

    public void DosyayiAc(File file){

        try {
            LogHelper.WriteLog_Information(getApplicationContext(), "Uygulamanın yeni versiyonu indirildi.");

            Uri path = Uri.fromFile(file);
            Intent apkIntent = new Intent(Intent.ACTION_VIEW);
            apkIntent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
            apkIntent.setDataAndType(path, "application/vnd.android.package-archive");
            apkIntent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
            startActivity(apkIntent);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getApplicationContext(), ex);
            GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.bir_hata_olustu), ActivityVersiyonGuncellemesi.this);
        }

    }

    class DownloadApkTask extends AsyncTask<Void, Void, File> {

        @Override
        protected void onPreExecute() {
            LoadingStart("Lütfen Bekleyiniz...");
        }

        @Override
        protected File doInBackground(Void... voids) {
            InputStream inputStream = ApiFunctions.DoHttpGetAndDownloadFile(getApplicationContext(), Enums.FORM_GET_DOWNLOAD_APK_URL, null);
            if(inputStream != null)
                return FileHelper.ApkYukle(getApplicationContext(), inputStream);

            return null;
        }

        @Override
        protected void onPostExecute(File result) {
            if(result != null)
                DosyayiAc(result);
            else
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.bir_hata_olustu), ActivityVersiyonGuncellemesi.this);

            LoadingEnd();
        }

    }
}
