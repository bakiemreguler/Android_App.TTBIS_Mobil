package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.Entity.Bildirim;
import com.ttbis.ttbis_mobil_uygulama.Helper.DateHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;

import java.util.List;

public class AdapterBildirimler extends RecyclerView.Adapter<AdapterBildirimler.MyViewHolder> {

    Activity context;
    public List<Bildirim> bildirimListesi;
    LayoutInflater inflater;

    public AdapterBildirimler(Activity context, List<Bildirim> bildirimListesi) {
        inflater = LayoutInflater.from(context);
        this.context = context;
        this.bildirimListesi = bildirimListesi;
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        Bildirim bildirim = bildirimListesi.get(position);
        holder.setData(bildirim, position, holder);
        holder.setIsRecyclable(false);
    }

    @Override
    public int getItemCount() {
        return bildirimListesi.size();
    }

    @Override
    public long getItemId(int position) {
        return bildirimListesi.get(position).getBildirimId();
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = inflater.inflate(R.layout.list_layout_card_bildirimler, parent, false);
        MyViewHolder holder = new MyViewHolder(view);
        return holder;

    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        View rowView;
        TextView txtBaslik;
        TextView txtTarih;
        TextView txtIcerik;

        public MyViewHolder(View itemView) {

            super(itemView);

            rowView = itemView;
            txtBaslik = rowView.findViewById(R.id.txtBaslik);
            txtTarih = rowView.findViewById(R.id.txtTarih);
            txtIcerik = rowView.findViewById(R.id.txtIcerik);

        }

        public void setData(Bildirim bildirim, int position, MyViewHolder holder) {

            txtBaslik.setText(WordUtils.capitalizeFully(bildirim.getBaslik()));
            txtIcerik.setText(bildirim.getIcerik());
            txtTarih.setText(DateHelper.FormatIsoDate(bildirim.getTarih()));

        }

        @Override
        public void onClick(View v) { }

    }

}
