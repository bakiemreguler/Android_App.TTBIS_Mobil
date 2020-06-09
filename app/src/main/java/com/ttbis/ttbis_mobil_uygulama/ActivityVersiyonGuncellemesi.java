package com.ttbis.ttbis_mobil_uygulama;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.content.pm.PackageInstaller;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.StrictMode;
import android.text.Html;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.FileHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ValidationHelper;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

public class ActivityVersiyonGuncellemesi extends ActivityBase {

    TextView txtOnemli;
    TextView txtAciklama;

    private static final String PACKAGE_INSTALLED_ACTION =
            "com.ttbis.ttbis_mobil_uygulama.SESSION_API_PACKAGE_INSTALLED";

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

        PackageInstaller.Session session = null;

        try {
            InputStream fileInputStream = new FileInputStream(file);
            PackageInstaller packageInstaller = getPackageManager().getPackageInstaller();
            PackageInstaller.SessionParams params = new PackageInstaller.SessionParams(PackageInstaller.SessionParams.MODE_FULL_INSTALL);

            int sessionId = packageInstaller.createSession(params);
            session = packageInstaller.openSession(sessionId);
            addApkToInstallSession(fileInputStream, session);
            Context context = ActivityVersiyonGuncellemesi.this;
            Intent intent = new Intent(context, ActivityVersiyonGuncellemesi.class);
            intent.setAction(PACKAGE_INSTALLED_ACTION);
            PendingIntent pendingIntent = PendingIntent.getActivity(context, 0, intent, 0);
            IntentSender statusReceiver = pendingIntent.getIntentSender();
            session.commit(statusReceiver);
        } catch (IOException e) {
            throw new RuntimeException("Hata", e);
        } catch (RuntimeException e) {
            if (session != null) {
                session.abandon();
            }
            throw e;
        }

    }

    @Override
    protected void onNewIntent(Intent intent) {
        super.onNewIntent(intent);
        Bundle extras = intent.getExtras();
        if (PACKAGE_INSTALLED_ACTION.equals(intent.getAction())) {
            int status = extras.getInt(PackageInstaller.EXTRA_STATUS);
            String message = extras.getString(PackageInstaller.EXTRA_STATUS_MESSAGE);
            switch (status) {
                case PackageInstaller.STATUS_PENDING_USER_ACTION:
                    Intent confirmIntent = (Intent) extras.get(Intent.EXTRA_INTENT);
                    startActivity(confirmIntent);
                    break;
                case PackageInstaller.STATUS_SUCCESS:
                    Intent launchIntent = getPackageManager().getLaunchIntentForPackage(getPackageName());
                    startActivity(launchIntent);
                    break;
                case PackageInstaller.STATUS_FAILURE:
                case PackageInstaller.STATUS_FAILURE_ABORTED:
                case PackageInstaller.STATUS_FAILURE_BLOCKED:
                case PackageInstaller.STATUS_FAILURE_CONFLICT:
                case PackageInstaller.STATUS_FAILURE_INCOMPATIBLE:
                case PackageInstaller.STATUS_FAILURE_INVALID:
                case PackageInstaller.STATUS_FAILURE_STORAGE:
                    Toast.makeText(this, "Hata Oluştu! " + status + ", " + message,
                            Toast.LENGTH_SHORT).show();
                    break;
                default:
                    Toast.makeText(this, "Hata Oluştu: " + status,
                            Toast.LENGTH_SHORT).show();
            }
        }
    }

    private void addApkToInstallSession(InputStream inputStream, PackageInstaller.Session session)
            throws IOException {
        // It's recommended to pass the file size to openWrite(). Otherwise installation may fail
        // if the disk is almost full.
        try (OutputStream packageInSession = session.openWrite("package", 0, -1);
             InputStream is = inputStream) {
            byte[] buffer = new byte[16384];
            int n;
            while ((n = is.read(buffer)) >= 0) {
                packageInSession.write(buffer, 0, n);
            }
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
