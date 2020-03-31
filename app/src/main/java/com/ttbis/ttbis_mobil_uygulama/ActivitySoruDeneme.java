package com.ttbis.ttbis_mobil_uygulama;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;

import com.ttbis.ttbis_mobil_uygulama.Adapter.SoruAdapter;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;

import java.util.List;

public class ActivitySoruDeneme extends Activity {

    RecyclerView listeSorular;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_soru_deneme);

        listeSorular = (RecyclerView) findViewById(R.id.listeSorular);

        listeSorular.setItemViewCacheSize(20);
        listeSorular.setHasFixedSize(true);
        listeSorular.setDrawingCacheEnabled(true);
        listeSorular.setDrawingCacheQuality(View.DRAWING_CACHE_QUALITY_HIGH);

        SoruDatabase soruDatabase = new SoruDatabase(getApplicationContext());
        List<Soru> sorular = soruDatabase.SorulariGetir();

        SoruAdapter soruAdapter = new SoruAdapter(ActivitySoruDeneme.this, sorular);
        soruAdapter.setHasStableIds(true);
        listeSorular.setAdapter(soruAdapter);

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        listeSorular.setLayoutManager(linearLayoutManager);
    }
}
