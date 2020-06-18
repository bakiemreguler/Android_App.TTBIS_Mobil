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
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Fragment.FragmentOnayDialog;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.LinkedHashMap;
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
    public int formBilgileriId = 0;
    private int fotografSayisi = 0;

    public SoruFotograflariRecyclerViewAdapter getAdapter() {
        return adapter;
    }

    private boolean isSelectedMode;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_soru_fotograflari);
        tesisKoduId = getIntent().getIntExtra("tesisKoduId", 0);
        aktifOzellikId = getIntent().getIntExtra("aktifOzellikId", 0);
        formBilgileriId = getIntent().getIntExtra("formBilgileriId", 0);


        this.actionCallback = new ActionCallback();
        this.soruDatabase = new SoruDatabase(ActivitySoruFotograflari.this);
        setUpRecyclerView();
        populateRecyclerView();

        ActionBar actionBar = getSupportActionBar();
        actionBar.setTitle("Fotoğraflar");
        actionBar.setSubtitle(String.format("%d gorüntü",fotografSayisi));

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
                if(isSelectedMode){
                    toggleActionBar(fotografDto,cevapFotografId,parentPosition);
                    //recyclerView.setX(dX);
                    //recyclerView.setY(dY);
                }
                else {
                    TamEkranFotografGoster(fotografDto.getFotografYolu());
                }
            }
            @Override
            public void onLongPress(View view, FotografDto fotografDto, int cevapFotografId,int parentPosition) {
                isSelectedMode=true;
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
        if (!isSelectedMode) {
            actionMode.finish();
        } else {
            actionMode.setTitle(String.format("%3d öğe seçildi",count));
            actionMode.invalidate();
        }
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu, menu);
        return true;
    }

    @Override
    public boolean onPrepareOptionsMenu(Menu menu) {
        MenuItem checkable = menu.findItem(R.id.chooseAllItem);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        switch (item.getItemId()) {
            case android.R.id.home:
                isSelectedMode=false;
                finish();
                break;
            case R.id.chooseAllItem:
                toggleAllSelectedItems(true);
                return true;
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
            MenuItem checkable = menu.findItem(R.id.chooseAllItem);
            if(adapter.getItemCount()==adapter.selectedItemCount()){
                checkable.setChecked(true);
            }
            return true;
        }
        @Override
        public boolean onActionItemClicked(ActionMode mode, MenuItem item) {
            switch (item.getItemId()) {
                case R.id.deleteItem:
                    openConfirmDialog();
                    //mode.finish();
                    return true;
                case R.id.chooseAllItem:
                    item.setChecked(!item.isChecked());

                    toggleAllSelectedItems(item.isChecked());
                    return true;

            }
            return false;
        }
        @Override
        public void onDestroyActionMode(ActionMode mode) {
            adapter.clearSelection();
            isSelectedMode=false;
            actionMode = null;
        }

    }



    private void toggleAllSelectedItems( boolean isChecked) {
        if (actionMode == null) {
            actionMode = startSupportActionMode(actionCallback);
        }
        adapter.toggleSelectAllItem(isChecked);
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
        List<FotografDto> fotografList = soruDatabase.GetSorularVeFotograflari(tesisKoduId, aktifOzellikId);
        this.fotografSayisi = fotografList.size();
        this.soruVeFotograflar = fotografList.stream()
                .sorted(Comparator.comparing(FotografDto::getSoruNo))
                .collect(Collectors.groupingBy(FotografDto::getSoruNo, LinkedHashMap::new,Collectors.toList()));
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
                Soru soruBilgisi = soruDatabase.GetSoruBySoruId(soruId, formBilgileriId);
                Cevap cevapBilgisi = soruDatabase.GetCevapBySoruId(soruId, tesisKoduId, aktifOzellikId);
                if(cevapBilgisi != null && cevapBilgisi.getCevapDegeri() == 0 && !StringHelper.IsStringValid(cevapBilgisi.getAciklama())){
                    List<CevapFotografIliski> fotografListesi = soruDatabase.GetFotografByCevapId(cevapBilgisi.getCevapId());
                    if(fotografListesi == null || fotografListesi.size() == 0){
                        if(soruBilgisi.getSoruTipiId() != Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE)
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
