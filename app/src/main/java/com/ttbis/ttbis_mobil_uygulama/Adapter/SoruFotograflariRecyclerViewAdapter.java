package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.Dto.SoruFotograflariDTO;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;

public class SoruFotograflariRecyclerViewAdapter extends RecyclerView.Adapter<SoruFotograflariRecyclerViewAdapter.SectionViewHolder> {


    class SectionViewHolder extends RecyclerView.ViewHolder {
        private TextView sectionLabel, showAllButton;
        private RecyclerView itemRecyclerView;

        public SectionViewHolder(View itemView) {
            super(itemView);
            sectionLabel = (TextView) itemView.findViewById(R.id.section_label);
            showAllButton = (TextView) itemView.findViewById(R.id.section_show_all_button);
            itemRecyclerView = (RecyclerView) itemView.findViewById(R.id.item_soru_fotograflari_recycler_view);
        }
    }

    private Context context;
    private Enums.RecyclerViewType recyclerViewType;
    private ArrayList<SoruFotograflariDTO> soruFotograflariArrayList;

    public SoruFotograflariRecyclerViewAdapter(Context context, Enums.RecyclerViewType recyclerViewType, ArrayList<SoruFotograflariDTO> sectionModelArrayList) {
        this.context = context;
        this.recyclerViewType = recyclerViewType;
        this.soruFotograflariArrayList = sectionModelArrayList;
    }

    @Override
    public SectionViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.soru_fotograflari_recycler_view_layout, parent, false);
        return new SectionViewHolder(view);
    }

    @Override
    public void onBindViewHolder(SectionViewHolder holder, int position) {
        final SoruFotograflariDTO sectionModel = soruFotograflariArrayList.get(position);
        holder.sectionLabel.setText(sectionModel.getSoruNo());

        //recycler view for items
        holder.itemRecyclerView.setHasFixedSize(true);
        holder.itemRecyclerView.setNestedScrollingEnabled(false);

        /* set layout manager on basis of recyclerview enum type */
        GridLayoutManager gridLayoutManager = new GridLayoutManager(context, 3);
        holder.itemRecyclerView.setLayoutManager(gridLayoutManager);

        ItemRecyclerViewAdapter adapter = new ItemRecyclerViewAdapter(context, sectionModel.getFotograflar());
        holder.itemRecyclerView.setAdapter(adapter);

        //show toast on click of show all button
        holder.showAllButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(context, "You clicked on Show All of : " + sectionModel.getSoruNo(), Toast.LENGTH_SHORT).show();
            }
        });

    }

    @Override
    public int getItemCount() {
        return soruFotograflariArrayList.size();
    }


}