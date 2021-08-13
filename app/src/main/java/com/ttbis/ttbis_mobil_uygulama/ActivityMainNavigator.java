package com.ttbis.ttbis_mobil_uygulama;

import android.annotation.SuppressLint;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;

import android.transition.Slide;
import android.view.Gravity;
import android.view.MenuItem;
import android.view.View;

import androidx.appcompat.app.ActionBarDrawerToggle;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.view.GravityCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;

import com.google.android.material.navigation.NavigationView;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.KodYonetimFunctions;
import com.ttbis.ttbis_mobil_uygulama.Database.BildirimDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Bildirim;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentAyarlar;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentBildirimler;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentButunNotlar;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentHakkinda;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentKilavuz;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentSenkronizasyon;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentTesisListesi;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentTesisNavigasyon;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentYardim;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.SharedPreferencesHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ValidationHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.Services.NotificationService;

import androidx.drawerlayout.widget.DrawerLayout;

import androidx.appcompat.widget.Toolbar;

import android.view.Menu;
import android.widget.TextView;

public class ActivityMainNavigator extends ActivityBase implements NavigationView.OnNavigationItemSelectedListener {

    View headerView;
    TextView txtAdSoyad;
    TextView txtUnvan;
    KodAlanlariDatabase kodAlanlariDatabase;

    JobScheduler jobSchedulerNotificationService;
    JobInfo jobInfoNotificationService;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main_navigator);

        Toolbar toolbar = (Toolbar) findViewById(R.id.toolbar);
        setSupportActionBar(toolbar);
        getSupportActionBar().setTitle("Turizm Tesisleri Bilgi Sistemi - Mobil");

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        ActionBarDrawerToggle toggle = new ActionBarDrawerToggle(
                this, drawer, toolbar, R.string.navigation_drawer_open, R.string.navigation_drawer_close);
        drawer.addDrawerListener(toggle);
        toggle.syncState();

        NavigationView navigationView = (NavigationView) findViewById(R.id.nav_view);
        navigationView.setNavigationItemSelectedListener(this);

        headerView = navigationView.getHeaderView(0);

        kodAlanlariDatabase = new KodAlanlariDatabase(getApplicationContext());
        txtAdSoyad = headerView.findViewById(R.id.txtAdSoyad);
        txtUnvan = headerView.findViewById(R.id.txtUnvan);

        if(!ValidationHelper.IsJobServiceOn(Enums.JOB_ID_Notification_Service, getApplicationContext())){
            InitilizeService_NotificationService();
            jobSchedulerNotificationService.schedule(jobInfoNotificationService);
        }

        Menu menu = navigationView.getMenu();
        MenuItem menuItemBildirimler = menu.findItem(R.id.nav_bildirimler);
        MenuItem menuItemNotlar = menu.findItem(R.id.nav_notlar);

        Fragment fragmentToOpen = null;

        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
            txtAdSoyad.setText(SessionUser.kullaniciBilgisi.getAd() + " " + SessionUser.kullaniciBilgisi.getSoyad().toUpperCase());
            txtUnvan.setText(kodAlanlariDatabase.GetKodAlanlariById(SessionUser.kullaniciBilgisi.getUnvanId()).getKodAlanlariAd());
            fragmentToOpen = new FragmentTesisNavigasyon();
        }
        else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
            txtAdSoyad.setText(SessionUser.sektorTemsilcisiBilgisi.getAd() + " " + SessionUser.sektorTemsilcisiBilgisi.getSoyad().toUpperCase());
            txtUnvan.setText("Sektör Temsilcisi");
            menuItemBildirimler.setVisible(false);
            menuItemNotlar.setVisible(false);
            fragmentToOpen = new FragmentTesisListesi();
        }

        //GenerateBildirimler();
        FragmentManager fragmentManager = getSupportFragmentManager();
        fragmentToOpen.setEnterTransition(new Slide(Gravity.RIGHT));
        fragmentToOpen.setExitTransition(new Slide(Gravity.LEFT));

        fragmentManager.beginTransaction().replace(R.id.content_frame, fragmentToOpen, "").commit();

        new UygulamaVersiyonKontroluTask().execute();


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

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.activity_main_navigator, menu);
        return true;
    }

    @Override
    public void onBackPressed() {
        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        Intent intent = getIntent();

        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        }
        else if(intent.getBooleanExtra("siniflandirma", false)){
            super.onBackPressed();
        }
        else if(getSupportFragmentManager().getBackStackEntryCount() > 0){
            getSupportFragmentManager().popBackStackImmediate();
        }
    }

    @SuppressLint("ResourceType")
    @SuppressWarnings("StatementWithEmptyBody")
    @Override
    public boolean onNavigationItemSelected(MenuItem item) {

        int id = item.getItemId();

        Fragment fragmentToOpen = new Fragment();
        FragmentManager fragmentManager = getSupportFragmentManager();

        if (id == R.id.nav_tesisler) {
            fragmentToOpen = new FragmentTesisNavigasyon();
        }
        else if (id == R.id.nav_yardim) {
            fragmentToOpen = new FragmentYardim();
        }
        else if(id== R.id.nav_ayarlar){
            fragmentToOpen = new FragmentAyarlar();
        }
        else if(id==R.id.nav_notlar){
            fragmentToOpen = new FragmentButunNotlar();
        }
        else if(id==R.id.nav_bildirimler){
            fragmentToOpen = new FragmentBildirimler();
        }
        else if(id==R.id.nav_hakkinda){
            fragmentToOpen = new FragmentHakkinda();
        }
        else if(id==R.id.nav_kilavuz){
            fragmentToOpen = new FragmentKilavuz();
        }
        else if(id==R.id.nav_senkronizasyon){
            fragmentToOpen = new FragmentSenkronizasyon();
        }
        else if(id== R.id.nav_cikis_yap){
            SharedPreferencesHelper.PutIntegerSharedPreferences(getApplicationContext(), Enums.SharedTagKullaniciId, 0);
            SessionUser.kullaniciTipi = null;
            SessionUser.sektorTemsilcisiBilgisi = null;
            SessionUser.sektorTemsilcisiTesisKodu = "";
            SessionUser.kullaniciBilgisi = null;
            SessionUser.iv = "";
            SessionUser.token = "";
            startActivity(new Intent(ActivityMainNavigator.this, ActivityLogin.class));
        }


        fragmentToOpen.setEnterTransition(new Slide(Gravity.RIGHT));
        fragmentToOpen.setExitTransition(new Slide(Gravity.LEFT));

        fragmentManager.beginTransaction().replace(R.id.content_frame, fragmentToOpen, "").commit();

        DrawerLayout drawer = (DrawerLayout) findViewById(R.id.drawer_layout);
        drawer.closeDrawer(GravityCompat.START);
        return true;

    }

    class UygulamaVersiyonKontroluTask extends AsyncTask<Void, Void, Integer> {

        @Override
        protected void onPreExecute() {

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

            if(result > 0){
                startActivity(new Intent(ActivityMainNavigator.this, ActivityVersiyonGuncellemesi.class));
            }

            KontrolSession();

        }

    }

    public void GenerateBildirimler(){
        BildirimDatabase bildirimDatabase = new BildirimDatabase(getApplicationContext());
        for(int i=0; i<20; i++){
            Bildirim bildirim = new Bildirim();
            bildirim.setBaslik("");
            bildirim.setBildirimId(i+1);
            bildirim.setBildirimTipId(0);
            bildirim.setEvrakId(0);
            bildirim.setIcerik("");
            bildirim.setKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
            bildirim.setTarih("05.06.2020");

            if(i%5 == 0){
                bildirim.setBaslik("Yeni Görev Bildirimi");
                bildirim.setIcerik("Yeni bir görev onayınız var.");
                bildirim.setTarih("2020-06-05T16:00:37.128Z");
            }
            else if(i%5 == 1){
                bildirim.setBaslik("Yapılan Duyuru");
                bildirim.setIcerik("2020/6 sıra sayılı konaklama tesislerinde kontrollü normalleşme süreci genelgesi değişikliği konulu 2020/9 sayılı bakanlık genelgemiz mevzuat sayfasında yayımlanmıştır.");
                bildirim.setTarih("2020-04-22T12:41:04.2");
            }
            else if(i%5 == 2){
                bildirim.setBaslik("Mobil Uygulama Versiyon Güncellemesi");
                bildirim.setIcerik("Mobil uygulama versiyonu güncellenmiştir. Yeni versiyonu indirip uygulamayı güncelleyebilirsiniz.");
                bildirim.setTarih("2020-06-05T16:00:37.128Z");
            }
            else if(i%5 == 3){
                bildirim.setBaslik("Sistem Verileri Güncellemesi");
                bildirim.setIcerik("Sistem verilerinde güncelleme yapılmıştır. Online durumda senkronize edebilirsiniz.");
                bildirim.setTarih("2020-04-22T12:41:04.2");
            }
            else{
                bildirim.setBaslik("Form Versiyon Güncellemesi");
                bildirim.setIcerik("Yeni bir form versiyonu yayınlanmıştır. Sınıflandırma formunu görüntüleyebilirsiniz.");
                bildirim.setTarih("2020-04-22T12:41:04.2");
            }

            bildirimDatabase.InsertBildirim(bildirim);
        }
    }

}
