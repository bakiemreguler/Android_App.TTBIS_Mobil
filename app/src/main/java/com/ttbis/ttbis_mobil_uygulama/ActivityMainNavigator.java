package com.ttbis.ttbis_mobil_uygulama;

import android.annotation.SuppressLint;
import android.content.Intent;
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
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentAyarlar;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentButunNotlar;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentTesisListesi;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentYardim;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.SharedPreferencesHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import androidx.drawerlayout.widget.DrawerLayout;

import androidx.appcompat.widget.Toolbar;

import android.view.Menu;
import android.widget.TextView;

public class ActivityMainNavigator extends ActivityBase implements NavigationView.OnNavigationItemSelectedListener {

    View headerView;
    TextView txtAdSoyad;
    TextView txtUnvan;
    KodAlanlariDatabase kodAlanlariDatabase;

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

        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
            txtAdSoyad.setText(SessionUser.kullaniciBilgisi.getAd() + " " + SessionUser.kullaniciBilgisi.getSoyad().toUpperCase());
            txtUnvan.setText(kodAlanlariDatabase.GetKodAlanlariById(SessionUser.kullaniciBilgisi.getUnvanId()).getKodAlanlariAd());
        }
        else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
            txtAdSoyad.setText(SessionUser.sektorTemsilcisiBilgisi.getAd() + " " + SessionUser.sektorTemsilcisiBilgisi.getSoyad().toUpperCase());
            txtUnvan.setText("Sektör Temsilcisi");
        }

        FragmentManager fragmentManager = getSupportFragmentManager();
        Fragment fragmentToOpen = new FragmentTesisListesi();
        fragmentToOpen.setEnterTransition(new Slide(Gravity.RIGHT));
        fragmentToOpen.setExitTransition(new Slide(Gravity.LEFT));

        fragmentManager.beginTransaction().replace(R.id.content_frame, fragmentToOpen, "").commit();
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
        if (drawer.isDrawerOpen(GravityCompat.START)) {
            drawer.closeDrawer(GravityCompat.START);
        } else {

        }

        if(getSupportFragmentManager().getBackStackEntryCount() > 0){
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
            fragmentToOpen = new FragmentTesisListesi();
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

}
