package com.ttbis.ttbis_mobil_uygulama;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.view.ActionMode;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;

import com.ttbis.ttbis_mobil_uygulama.Adapter.ItemFotografRecyclerViewAdapter;
import com.ttbis.ttbis_mobil_uygulama.Adapter.SoruFotograflariRecyclerViewAdapter;
import com.ttbis.ttbis_mobil_uygulama.Dao.FotografDto;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;

import java.io.File;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class ActivitySoruFotograflari extends AppCompatActivity {
    protected static final String RECYCLER_VIEW_TYPE = "recycler_view_type";
    private RecyclerView recyclerView;



    private SoruFotograflariRecyclerViewAdapter adapter;

    ActionMode actionMode;
    ActionCallback actionCallback;

    private boolean isDeleteMode;
    private Map<Integer, List<FotografDto>> soruVeFotograflar;
    private SoruDatabase soruDatabase;

    public SoruFotograflariRecyclerViewAdapter getAdapter() {
        return adapter;
    }




    public boolean isDeleteMode(){
        return isDeleteMode;
    }
    public void setDeleteMode(boolean bool){
        this.isDeleteMode = bool;
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_soru_fotograflari);

        this.actionCallback = new ActionCallback();
        this.soruDatabase = new SoruDatabase(getApplicationContext());
        ActionBar actionBar = getSupportActionBar();
        actionBar.setTitle("Fotoğraflar");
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
                }
                else {
                    TamEkranFotografGoster(fotografDto.getFotografYolu());
                }


            }

            @Override
            public void onLongPress(View view, FotografDto fotografDto, int cevapFotografId,int parentPosition) {
                setDeleteMode(true);
                toggleActionBar(fotografDto,cevapFotografId,parentPosition);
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

    private class ActionCallback implements ActionMode.Callback {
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
                    deleteFotograflar();
                    mode.finish();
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

    private void deleteFotograflar() {
        Map<Integer, FotografDto> seciliFotograflar = adapter.getSeciliFotograflar();
        List<Integer> seciliFotografIdleri = seciliFotograflar.keySet().stream().collect(Collectors.toList());
        this.soruDatabase.DeleteSoruFotograflari(seciliFotografIdleri);
        this.refreshFotograflar();
        this.adapter.setSoruVeCevapFotograflari(this.soruVeFotograflar);
        this.adapter.notifyDataSetChanged();
    }

    private void toggleAllSelectedItems(MenuItem item) {
        item.setChecked(!item.isChecked());
        adapter.toggleSelectAllItem(item.isChecked());
        int count = adapter.selectedItemCount();
        actionMode.setTitle(String.format("%3d öğe seçildi",count));
        actionMode.invalidate();
    }
    private void TamEkranFotografGoster(String imagePath) {
        imagePath = getApplicationContext().getFilesDir()+ File.separator+Enums.FOTOGRAF_FILE_PATH+ File.separator+imagePath;
        Intent fullScreenIntent = new Intent(getApplicationContext(), ActivityFullScreenImage.class);
        fullScreenIntent.putExtra("imagePath",imagePath);
        getApplicationContext().startActivity(fullScreenIntent);
    }
    private void refreshFotograflar(){
        this.soruVeFotograflar = soruDatabase.GetSorularVeFotograflari().stream()
                .collect(Collectors.groupingBy(FotografDto::getSoruNo));
    }
}
