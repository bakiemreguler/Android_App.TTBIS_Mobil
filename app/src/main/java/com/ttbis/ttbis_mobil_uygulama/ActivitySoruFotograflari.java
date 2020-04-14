package com.ttbis.ttbis_mobil_uygulama;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.os.Bundle;
import android.view.MenuItem;

import com.ttbis.ttbis_mobil_uygulama.Adapter.SoruFotograflariRecyclerViewAdapter;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.SoruFotograflariDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.CevapVeFotograflar;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Entity.SoruVeCevapFotograflari;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;

import java.util.ArrayList;
import java.util.List;

public class ActivitySoruFotograflari extends AppCompatActivity {
    protected static final String RECYCLER_VIEW_TYPE = "recycler_view_type";
    private Enums.RecyclerViewType recyclerViewType;
    private RecyclerView recyclerView;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_soru_fotograflari);

        recyclerViewType = (Enums.RecyclerViewType) getIntent().getSerializableExtra(RECYCLER_VIEW_TYPE);
        setUpToolbarTitle();
        setUpRecyclerView();
        populateRecyclerView();
    }
    private void setUpToolbarTitle() {
        getSupportActionBar().setDisplayHomeAsUpEnabled(true);
                getSupportActionBar().setTitle(getResources().getString(R.string.grid_sectioned_recyclerview));

    }

    //setup recycler view
    private void setUpRecyclerView() {
        recyclerView = (RecyclerView) findViewById(R.id.soru_fotograflari_recycler_view);
        recyclerView.setHasFixedSize(true);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        recyclerView.setLayoutManager(linearLayoutManager);
    }

    //populate recycler view
    private void populateRecyclerView() {
        ArrayList<SoruFotograflariDTO> soruFotograflariDTOArrayList = new ArrayList<>();
        SoruDatabase soruDatabase = new SoruDatabase(getApplicationContext());
        List<SoruVeCevapFotograflari> cevapVeFotograflar = soruDatabase.GetSorularVeFotograflari();
        //for loop for sections
        for (int i = 1; i <= 5; i++) {
            ArrayList<String> itemArrayList = new ArrayList<>();
            //for loop for items
            for (int j = 1; j <= 10; j++) {
                itemArrayList.add("Item " + j);
            }

            //add the section and items to array list
            soruFotograflariDTOArrayList.add(new SoruFotograflariDTO("Section " + i, itemArrayList));
        }

        SoruFotograflariRecyclerViewAdapter adapter = new SoruFotograflariRecyclerViewAdapter(this, recyclerViewType, soruFotograflariDTOArrayList);
        recyclerView.setAdapter(adapter);
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                finish();
                break;
        }
        return super.onOptionsItemSelected(item);
    }
}
