package com.ttbis.ttbis_mobil_uygulama;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.WindowManager;
import android.widget.TextView;

import com.google.android.material.tabs.TabLayout;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentTesisDosyaArsivi;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentTesisKapasiteBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentTesisKunyeBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;

import org.apache.commons.text.WordUtils;

public class ActivityTesisDetay extends AppCompatActivity {

    TabLayout tabLayout;
    ViewPager viewPager;

    FragmentTesisKunyeBilgileri fragmentTesisKunyeBilgileri;
    FragmentTesisKapasiteBilgileri fragmentTesisKapasiteBilgileri;
    FragmentTesisDosyaArsivi fragmentTesisDosyaArsivi;

    public int tesisKoduId = 0;
    public int tesisId = 0;
    public Tesis tesisBilgisi;

    @Override
    protected void onCreate(Bundle savedInstanceState) {

        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tesis_detay);

        InitializeComponents();

        getWindow().setSoftInputMode(WindowManager.LayoutParams.SOFT_INPUT_STATE_HIDDEN);

        TabsAdapter tabsAdapter = new TabsAdapter(getSupportFragmentManager(), tabLayout.getTabCount());

        viewPager.setAdapter(tabsAdapter);
        viewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabLayout));
        viewPager.setOffscreenPageLimit(1);

        tabLayout.setOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            @Override
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager.setCurrentItem(tab.getPosition());
            }
            @Override
            public void onTabUnselected(TabLayout.Tab tab) {

            }
            @Override
            public void onTabReselected(TabLayout.Tab tab) {

            }
        });

    }

    private void InitializeComponents() {

        tabLayout = (TabLayout) findViewById(R.id.tab_layout);
        viewPager = (ViewPager) findViewById(R.id.view_pager);

        tabLayout.addTab(tabLayout.newTab().setText("Künye Bilgileri"));
        tabLayout.addTab(tabLayout.newTab().setText("Kapasite Bilgileri"));
        tabLayout.addTab(tabLayout.newTab().setText("Dosya Arşivi"));

        tabLayout.getTabAt(0).setIcon(R.drawable.ic_sync);
        tabLayout.getTabAt(1).setIcon(R.drawable.ic_kapasite);
        tabLayout.getTabAt(2).setIcon(R.drawable.ic_file);

        tabLayout.setTabGravity(TabLayout.GRAVITY_FILL);

        ActionBar actionBar = getSupportActionBar();
        actionBar.hide();

        fragmentTesisKunyeBilgileri = new FragmentTesisKunyeBilgileri();
        fragmentTesisKapasiteBilgileri = new FragmentTesisKapasiteBilgileri();
        fragmentTesisDosyaArsivi = new FragmentTesisDosyaArsivi();

        Intent intent = getIntent();
        tesisKoduId = intent.getIntExtra("tesisKoduId", 0);
        tesisId = intent.getIntExtra("tesisId", 0);

        TesisDatabase tesisDatabase = new TesisDatabase(getApplicationContext());
        tesisBilgisi = tesisDatabase.GetTesisBilgisi(tesisId);

    }

    public void AktifPasifYap(View imageView){
        fragmentTesisKunyeBilgileri.AktifPasifYap(imageView);
    }

    public void DosyaListesiGoster(View view){
        fragmentTesisDosyaArsivi.DosyaListesiGoster(view);
    }

    public void IndirilebilirDosyalar(View view){
        fragmentTesisDosyaArsivi.IndirilebilirDosyalar(view);
    }

    public void RuhsatBilgisiEkleDialogAc(View view) {
        fragmentTesisKunyeBilgileri.RuhsatBilgisiEkleDialogAc(view);
    }

    public void BelgeSahibiEkleDialogAc(View view) {
        fragmentTesisKunyeBilgileri.BelgeSahibiEkleDialogAc(view);
    }

    public void MalSahibiEkleDialogAc(View view) {
        fragmentTesisKunyeBilgileri.MalSahibiEkleDialogAc(view);
    }

    public void OzellikEkleDialogAc(View view) {
        fragmentTesisKunyeBilgileri.OzellikEkleDialogAc(view);
    }

    class TabsAdapter extends FragmentStatePagerAdapter{

        int mNumOfTabs;
        public TabsAdapter(FragmentManager fm, int NoofTabs){
            super(fm);
            this.mNumOfTabs = NoofTabs;
        }
        @Override
        public int getCount() {
            return mNumOfTabs;
        }
        @Override
        public Fragment getItem(int position){
            switch (position){
                case 0:
                    return fragmentTesisKunyeBilgileri;
                case 1:
                    return fragmentTesisKapasiteBilgileri;
                case 2:
                    return fragmentTesisDosyaArsivi;
                default:
                    return null;
            }
        }

    }

}
