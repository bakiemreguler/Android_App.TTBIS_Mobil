package com.ttbis.ttbis_mobil_uygulama;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;

import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterNotlarListesi;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.NotDTO;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;


public class ActivityNotlar extends AppCompatActivity {
    RecyclerView rvNotlar;
    RecyclerView.LayoutManager layoutManager;
    SoruDatabase soruDatabase;
    int tesisKoduId = 0;
    int aktifOzellikId = 0;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_notlar);
        rvNotlar = findViewById(R.id.rvNotlar);

        tesisKoduId = getIntent().getIntExtra("tesisKoduId", 0);
        aktifOzellikId = getIntent().getIntExtra("aktifOzellikId", 0);

        ActionBarBasligiAyarla();

        NotlariListele();

    }
    private void NotlariListele(){
        rvNotlar.setHasFixedSize(true);

        // use a linear layout manager
        layoutManager = new LinearLayoutManager(this);
        rvNotlar.setLayoutManager(layoutManager);
        SoruDatabase soruDatabase = new SoruDatabase(getApplicationContext());
        List<NotDTO> notlar = soruDatabase.GetNotlarByOlusturanKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId(), tesisKoduId, aktifOzellikId);

        AdapterNotlarListesi adapterNotlarListesi = new AdapterNotlarListesi(notlar,getApplicationContext());
        rvNotlar.setAdapter(adapterNotlarListesi);

    }
    private void ActionBarBasligiAyarla(){

        ActionBar actionBar = getSupportActionBar();
        actionBar.setTitle("Notlar");
    }

}
