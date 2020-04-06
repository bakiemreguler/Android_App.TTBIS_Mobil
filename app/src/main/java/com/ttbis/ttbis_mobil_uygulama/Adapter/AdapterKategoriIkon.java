package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.List;

public class AdapterKategoriIkon extends RecyclerView.Adapter<AdapterKategoriIkon.MyViewHolder> {

    List<KodAlanlari> kodAlanlariList;
    LayoutInflater inflater;
    Context context;

    public AdapterKategoriIkon(Context context, List<KodAlanlari> kodAlanlariList) {
        inflater = LayoutInflater.from(context);
        this.kodAlanlariList = kodAlanlariList;
        this.context = context;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.list_layout_card_kategori_ikon, parent, false);
        MyViewHolder holder = new MyViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {

        KodAlanlari selectedKodAlanlari = kodAlanlariList.get(position);
        holder.setData(selectedKodAlanlari, position, holder);

    }

    @Override
    public int getItemCount() {
        return kodAlanlariList.size();
    }

    class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        ImageView kategoriIkon;
        LinearLayout layoutTes;
        View rowView;

        public MyViewHolder(View itemView) {

            super(itemView);

            kategoriIkon = (ImageView) itemView.findViewById(R.id.imgKategoriIkonNew);
            layoutTes = (LinearLayout) itemView.findViewById(R.id.layoutTes);
            rowView = itemView;

        }

        public void setData(KodAlanlari selectedData, int position, MyViewHolder holder) {

            this.kategoriIkon.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_dot_black));
            this.layoutTes.setBackgroundColor(Color.parseColor(selectedData.getEkKod()));

        }


        @Override
        public void onClick(View v) {


        }


    }

}
