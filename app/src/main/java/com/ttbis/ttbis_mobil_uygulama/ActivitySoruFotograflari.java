package com.ttbis.ttbis_mobil_uygulama;

import androidx.annotation.NonNull;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.ActionMode;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import com.ttbis.ttbis_mobil_uygulama.Adapter.ItemFotografRecyclerViewAdapter;
import com.ttbis.ttbis_mobil_uygulama.Adapter.SoruFotograflariRecyclerViewAdapter;
import com.ttbis.ttbis_mobil_uygulama.Dto.FotografDto;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.CevapFotografIliski;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentOnayDialog;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ActivitySoruFotograflari extends AppCompatActivity implements FragmentOnayDialog.OnayDialogListener {
    private RecyclerView recyclerView;
    private SoruFotograflariRecyclerViewAdapter adapter;

    ActionMode actionMode;
    ActionCallback actionCallback;
    private int dX;
    private int dY;
    private Map<Integer, List<FotografDto>> soruVeFotograflar;

    private SoruDatabase soruDatabase;
    public int tesisKoduId = 0;
    public int aktifOzellikId = 0;

    public SoruFotograflariRecyclerViewAdapter getAdapter() {
        return adapter;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_soru_fotograflari);
        tesisKoduId = getIntent().getIntExtra("tesisKoduId", 0);
        aktifOzellikId = getIntent().getIntExtra("aktifOzellikId", 0);

        ActionBar actionBar = getSupportActionBar();
        actionBar.setTitle("Fotoğraflar");


        this.actionCallback = new ActionCallback();
        this.soruDatabase = new SoruDatabase(ActivitySoruFotograflari.this);
        setUpRecyclerView();
        populateRecyclerView();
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
        refreshFotograflar();
        this.adapter = new SoruFotograflariRecyclerViewAdapter(this, soruVeFotograflar);
        ;
        recyclerView.setAdapter(adapter);


        LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
        recyclerView.setLayoutManager(layoutManager);
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(recyclerView.getContext(),
                layoutManager.getOrientation());
        recyclerView.addItemDecoration(dividerItemDecoration);



        adapter.setItemClick(new ItemFotografRecyclerViewAdapter.OnItemClick() {
            @Override
            public void onItemClick(View view, FotografDto fotografDto, int cevapFotografId,int parentPosition) {
                if(adapter.selectedItemCount()>0){
                    toggleActionBar(fotografDto,cevapFotografId,parentPosition);
                    recyclerView.setX(dX);
                    recyclerView.setY(dY);
                }
                else {
                    TamEkranFotografGoster(fotografDto.getFotografYolu());
                }
            }
            @Override
            public void onLongPress(View view, FotografDto fotografDto, int cevapFotografId,int parentPosition) {
                toggleActionBar(fotografDto,cevapFotografId,parentPosition);
            }
        });
        recyclerView.addOnScrollListener(new RecyclerView.OnScrollListener() {
            @Override
            public void onScrollStateChanged(@NonNull RecyclerView recyclerView, int newState) {
                super.onScrollStateChanged(recyclerView, newState);
            }

            @Override
            public void onScrolled(@NonNull RecyclerView recyclerView, int dx, int dy) {
                    dX = dx;
                    dY = dy;
            }
        });
    }

    private void toggleActionBar(FotografDto fotografDto, int cevapFotografId,int parentPosition) {
        if (actionMode == null) {
            actionMode = startSupportActionMode(actionCallback);
        }
        adapter.toggleSelection(fotografDto,cevapFotografId,parentPosition);
        int count = adapter.selectedItemCount();
        if (count == 0) {
            actionMode.finish();
        } else {
            actionMode.setTitle(String.format("%3d öğe seçildi",count));
            actionMode.invalidate();
        }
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

    @Override
    public void onOnayDialogClose(Boolean isOk) {
        if(isOk)
        deleteFotograflar();
    }


    private class ActionCallback implements ActionMode.Callback {
        private Boolean  isDismiss=false;
        @Override
        public boolean onCreateActionMode(ActionMode mode, Menu menu) {

            mode.getMenuInflater().inflate(R.menu.menu, menu);
            return true;
        }

        @Override
        public boolean onPrepareActionMode(ActionMode mode, Menu menu) {
            return false;
        }

        @Override
        public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
            switch (item.getItemId()) {
                case R.id.deleteItem:
                    openConfirmDialog();
                    //mode.finish();
                    return true;
                case R.id.chooseAllItem:
                    toggleAllSelectedItems(item);
                    return true;

            }
            return false;
        }




        @Override
        public void onDestroyActionMode(ActionMode mode) {
            adapter.clearSelection();
            actionMode = null;
        }

    }



    private void toggleAllSelectedItems(MenuItem item) {
        item.setChecked(!item.isChecked());
        adapter.toggleSelectAllItem(item.isChecked());
        int count = adapter.selectedItemCount();
        actionMode.setTitle(String.format("%3d öğe seçildi",count));
        actionMode.invalidate();
    }
    private void TamEkranFotografGoster(String imagePath) {

        Intent fullScreenIntent = new Intent(getApplicationContext(), ActivityFullScreenImage.class);
        ArrayList<FotografDto> fotografDtoArrayList = soruVeFotograflar.values()
                .stream()
                .flatMap(Collection::parallelStream)
                .sorted(Comparator.comparing(FotografDto::getSoruNo))
                .collect(Collectors.toCollection(ArrayList::new));
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("images",fotografDtoArrayList);
        bundle.putString("selectedImagePath",imagePath);
        fullScreenIntent.putExtras(bundle);
        startActivity(fullScreenIntent);
    }
    private void refreshFotograflar(){
        this.soruVeFotograflar = soruDatabase.GetSorularVeFotograflari(tesisKoduId, aktifOzellikId).stream()
                .collect(Collectors.groupingBy(FotografDto::getSoruNo));
    }
    private void deleteFotograflar() {
        List<Integer> seciliFotografIdleri =adapter.getSeciliFotograflar().keySet().stream().collect(Collectors.toList());
        List<Integer> soruIdler = adapter.getSeciliFotograflar().values().stream().map(s -> s.getSoruId()).distinct().collect(Collectors.toList());
        soruDatabase.DeleteSoruFotograflari(seciliFotografIdleri);
        refreshFotograflar();
        adapter.setSoruVeCevapFotograflari(soruVeFotograflar);
        adapter.notifyDataSetChanged();
        actionMode.finish();

        SilinenFotograflaraAitSorulariGuncelle(soruIdler);
    }

    private void SilinenFotograflaraAitSorulariGuncelle(List<Integer> soruIds){

        try{
            for(Integer soruId : soruIds.stream().distinct().collect(Collectors.toList())){
                Cevap cevapBilgisi = soruDatabase.GetCevapBySoruId(soruId, tesisKoduId, aktifOzellikId);
                if(cevapBilgisi != null && cevapBilgisi.getCevapDegeri() == 0 && !StringHelper.IsStringValid(cevapBilgisi.getAciklama())){
                    List<CevapFotografIliski> fotografListesi = soruDatabase.GetFotografByCevapId(cevapBilgisi.getCevapId());
                    if(fotografListesi == null || fotografListesi.size() == 0){
                        soruDatabase.DeleteCevap(cevapBilgisi);
                    }
                }
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getApplicationContext(), ex);
        }

    }


    private void openConfirmDialog(){
        FragmentOnayDialog onayDialog = new FragmentOnayDialog();
        onayDialog.show(getSupportFragmentManager(),"silme dialog");
    }

}
