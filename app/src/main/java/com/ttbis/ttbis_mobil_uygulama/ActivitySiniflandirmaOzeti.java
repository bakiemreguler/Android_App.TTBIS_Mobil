package com.ttbis.ttbis_mobil_uygulama;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentStatePagerAdapter;
import androidx.viewpager.widget.ViewPager;

import android.content.Intent;
import android.os.Bundle;

import com.google.android.material.tabs.TabLayout;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentSiniflandirmaOzetiKapasite;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentSiniflandirmaOzetiKunye;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentSiniflandirmaOzetiSorular;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import org.apache.commons.text.WordUtils;

public class ActivitySiniflandirmaOzeti extends AppCompatActivity {

    TabLayout tabLayout;
    ViewPager viewPager;

    TesisDatabase tesisDatabase;
    FragmentSiniflandirmaOzetiKapasite fragmentSiniflandirmaOzetiKapasite;
    FragmentSiniflandirmaOzetiKunye fragmentSiniflandirmaOzetiKunye;
    FragmentSiniflandirmaOzetiSorular fragmentSiniflandirmaOzetiSorular;

    public int tesisId = 0;
    public Tesis tesisBilgisi;
    public  int tesisKoduId;
    public int formBilgileriId;
    public int ozellikId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_siniflandirma_ozeti);
        tesisDatabase = new TesisDatabase(getApplicationContext());
        InitializeComponents();

        TabsAdapter tabsAdapter = new TabsAdapter(getSupportFragmentManager(), tabLayout.getTabCount());

        Tesis tesis = tesisDatabase.GetTesisBilgisi(tesisId);
        getSupportActionBar().setTitle(String.format("Sınıflandırma Özeti | %s (%s)", WordUtils.capitalizeFully(tesis.getTesisAdi()),tesis.getBelgeNo()));

        viewPager.setAdapter(tabsAdapter);
        viewPager.addOnPageChangeListener(new TabLayout.TabLayoutOnPageChangeListener(tabLayout));
        viewPager.setOffscreenPageLimit(3);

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

        if(getIntent().getIntExtra("baslangic", 0) == 3){
            viewPager.post(new Runnable() {
                @Override
                public void run() {
                    viewPager.setCurrentItem(2);
                }
            });
        }

    }

    private void InitializeComponents() {

        tabLayout = (TabLayout) findViewById(R.id.tab_layout);
        viewPager = (ViewPager) findViewById(R.id.view_pager);
        tabLayout.addTab(tabLayout.newTab().setText("Form Soruları"));
        tabLayout.getTabAt(0).setIcon(R.drawable.ic_kapasite);

        if(SessionUser.kullaniciTipi != Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
            tabLayout.addTab(tabLayout.newTab().setText("Künye Bilgileri"));
            tabLayout.addTab(tabLayout.newTab().setText("Kapasite Bilgileri"));

            tabLayout.getTabAt(1).setIcon(R.drawable.ic_sync);
            tabLayout.getTabAt(2).setIcon(R.drawable.ic_kapasite);

        }

        tabLayout.setTabGravity(TabLayout.GRAVITY_FILL);

        fragmentSiniflandirmaOzetiKunye = new FragmentSiniflandirmaOzetiKunye();
        fragmentSiniflandirmaOzetiSorular = new FragmentSiniflandirmaOzetiSorular();
        fragmentSiniflandirmaOzetiKapasite = new FragmentSiniflandirmaOzetiKapasite();

        Intent intent = getIntent();
        tesisId = intent.getIntExtra("tesisId", 0);
        tesisKoduId = intent.getIntExtra("tesisKoduId",0);
        formBilgileriId = intent.getIntExtra("formBilgileriId",0);
        ozellikId = intent.getIntExtra("ozellikId",0);
        TesisDatabase tesisDatabase = new TesisDatabase(getApplicationContext());
        tesisBilgisi = tesisDatabase.GetTesisBilgisi(tesisId);

    }

    class TabsAdapter extends FragmentStatePagerAdapter {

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
                    return fragmentSiniflandirmaOzetiSorular;
                case 1:
                    return fragmentSiniflandirmaOzetiKunye;
                case 2:
                    return fragmentSiniflandirmaOzetiKapasite;
                default:
                    return null;
            }
        }

    }
}
