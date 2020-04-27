package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.ActivityFullScreenImage;
import com.ttbis.ttbis_mobil_uygulama.Dto.FotografDto;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class SoruFotograflariRecyclerViewAdapter extends RecyclerView.Adapter<SoruFotograflariRecyclerViewAdapter.SectionViewHolder> {
    private Context context;



    private Map<Integer, List<FotografDto>> soruVeCevapFotograflari;
    private Map<Integer,FotografDto> seciliFotograflar;
    private Object[] soruListesi;
    private ItemFotografRecyclerViewAdapter.OnItemClick itemClick;

    public void setDeleteMode(boolean bool){
        adapter.setDeleteMode(true);
    }


    public void setItemClick(ItemFotografRecyclerViewAdapter.OnItemClick itemClick) {
        this.itemClick = itemClick;
    }
    public SoruFotograflariRecyclerViewAdapter(Context context, Map<Integer, List<FotografDto>> sorularVeCevapFotograflari) {
        this.context = context;
        this.soruVeCevapFotograflari = sorularVeCevapFotograflari;
        this.soruListesi = sorularVeCevapFotograflari.keySet().toArray();
        this.seciliFotograflar = new HashMap();
    }


    private ItemFotografRecyclerViewAdapter adapter;

    public Map<Integer, FotografDto> getSeciliFotograflar() {
       return  this.seciliFotograflar;
    }


    class SectionViewHolder extends RecyclerView.ViewHolder {
        private TextView sectionLabel, showAllButton;
        private RecyclerView itemRecyclerView;

        public SectionViewHolder(View itemView) {
            super(itemView);
            sectionLabel = (TextView) itemView.findViewById(R.id.section_label);
            itemRecyclerView = (RecyclerView) itemView.findViewById(R.id.item_soru_fotograflari_recycler_view);
        }
    }



    @Override
    public SectionViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.soru_fotograflari_recycler_view_layout, parent, false);
        return new SectionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(SectionViewHolder holder, int position) {
        final List<FotografDto> fotograflar = this.soruVeCevapFotograflari.get(soruListesi[position]);
        holder.sectionLabel.setText(String.format("Soru %3d",soruListesi[position]));

        //recycler view for items
        holder.itemRecyclerView.setHasFixedSize(true);
        holder.itemRecyclerView.setNestedScrollingEnabled(false);

        /* set layout manager on basis of recyclerview enum type */
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context, 5);
        holder.itemRecyclerView.setLayoutManager(gridLayoutManager);

        this.adapter = new ItemFotografRecyclerViewAdapter(context, fotograflar,position);

        holder.itemRecyclerView.setAdapter(adapter);
        adapter.setItemClick(itemClick);
        //show toast on click of show all button


    }

    @Override
    public int getItemCount() { return soruListesi.length; }
    public int selectedItemCount() {
        return seciliFotograflar.size();
    }
    public void toggleSelection(FotografDto fotografDto, int cevapFotografId,int parentPosition) {
        FotografDto soruFotograflariDTO = seciliFotograflar.get(cevapFotografId);
        if (soruFotograflariDTO != null) {
            seciliFotograflar.remove(cevapFotografId);
        } else {
            seciliFotograflar.put(cevapFotografId, fotografDto);
        }
        notifyDataSetChanged();

    }

    public void clearSelection() {
        seciliFotograflar.clear();
        notifyDataSetChanged();
    }

    public boolean isItemSelected(int cevapFotografId){
      FotografDto fotografDto =   seciliFotograflar.get(cevapFotografId);
      if(fotografDto==null) return false;
      return true;
    }


    private void TamEkranFotografGoster(String imagePath) {
        Intent fullScreenIntent = new Intent(context, ActivityFullScreenImage.class);
        fullScreenIntent.putExtra("imagePath",imagePath);
        context.startActivity(fullScreenIntent);
    }
    public void toggleSelectAllItem(boolean isSelectAll){
        if(isSelectAll){
            List<FotografDto> cevap = soruVeCevapFotograflari.values().stream().flatMap(Collection::parallelStream).collect(Collectors.toList());
            cevap.forEach(c->{
                seciliFotograflar.put(c.getCevapFotografId(),c);
            });
        }
        else seciliFotograflar.clear();
        notifyDataSetChanged();
    }
    public Map<Integer, List<FotografDto>> getSoruVeCevapFotograflari() {
        return soruVeCevapFotograflari;
    }

    public void setSoruVeCevapFotograflari(Map<Integer, List<FotografDto>> soruVeCevapFotograflari) {
        this.soruVeCevapFotograflari = soruVeCevapFotograflari;
        this.soruListesi = this.soruVeCevapFotograflari.keySet().toArray();
    }

}