package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.Dto.SoruOzetDTO;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;

import java.util.List;
import java.util.Map;

public class AdapterSiniflandirmaOzetiSorular extends RecyclerView.Adapter<AdapterSiniflandirmaOzetiSorular.ItemViewHolder>  {

    private final Object[] kategoriler;
    private final LayoutInflater mInflater;
    private Context context;
    private Map<String, List<SoruOzetDTO>> sorularKategoriBazli;



    public AdapterSiniflandirmaOzetiSorular(Context context, Map<String, List<SoruOzetDTO>> sorularKategoriBazli){
        this.context = context;
        this.sorularKategoriBazli = sorularKategoriBazli;
        this.kategoriler = sorularKategoriBazli.keySet().toArray();
        this.mInflater = LayoutInflater.from(context);
    }

    @NonNull
    @Override
    public ItemViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
            View view = mInflater.inflate(R.layout.list_layout_siniflandirma_ozeti_sorular, parent, false);
            return new ItemViewHolder(view);



    }

    @Override
    public void onBindViewHolder(@NonNull ItemViewHolder holder, int position) {



            holder.itemRecyclerView.setHasFixedSize(true);

            LinearLayoutManager layoutManager = new LinearLayoutManager(context);
            holder.itemRecyclerView.setLayoutManager(layoutManager);

            String kategori = kategoriler[position].toString();
            List<SoruOzetDTO> sorular = sorularKategoriBazli.get(kategori);

            AdapterSiniflandirmaOzetiSorularItem adapter = new AdapterSiniflandirmaOzetiSorularItem(sorular,context);
            holder.itemRecyclerView.setAdapter(adapter);

            holder.tvKategori.setText(Html.fromHtml("<b>" + WordUtils.capitalizeFully(kategori) + "</b>"));



    }

    @Override
    public int getItemCount() {
        return sorularKategoriBazli.size();
    }



    class ItemViewHolder extends RecyclerView.ViewHolder{
        TextView tvKategori;
        RecyclerView itemRecyclerView;

        public ItemViewHolder(@NonNull View itemView) {
            super(itemView);
            tvKategori = itemView.findViewById(R.id.tvKategori);
            itemRecyclerView = itemView.findViewById(R.id.rvSoruOzet);
        }
    }





}
