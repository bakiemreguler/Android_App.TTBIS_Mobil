package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.content.Context;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.text.HtmlCompat;
import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.Dto.SoruOzetDTO;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.List;

public class AdapterSiniflandirmaOzetiSorularItem extends RecyclerView.Adapter<AdapterSiniflandirmaOzetiSorularItem.ViewHolder> {
    List<SoruOzetDTO> sorular;
    private Context context;

    public AdapterSiniflandirmaOzetiSorularItem(List<SoruOzetDTO>sorular, Context context){
        this.sorular = sorular;
        this.context = context;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_siniflandirma_ozeti_soru, parent, false);
         return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        SoruOzetDTO soru  = sorular.get(position);
        holder.tvSoru.setText(soru.getSoruNo()+". "+ Html.fromHtml(soru.getSoruAdi(), HtmlCompat.FROM_HTML_MODE_LEGACY));
        holder.tvPuan.setText(String.valueOf(soru.getPuan()));
    }

    @Override
    public int getItemCount() {
       return sorular.size();
    }

    class ViewHolder extends RecyclerView.ViewHolder{
        TextView tvSoru;
        TextView tvPuan;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvSoru = itemView.findViewById(R.id.tvSoruSiniflandirmaOzetiSorular);
            tvPuan = itemView.findViewById(R.id.tvPuanSiniflandirmaOzetiSorular);
        }
    }

}
