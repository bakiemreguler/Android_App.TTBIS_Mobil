package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.ActivityTesisDetayYeni;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisMalSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisRuhsatBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AdapterMalSahibi extends RecyclerView.Adapter<AdapterMalSahibi.MyViewHolder> {

    Activity context;
    List<TesisMalSahibi> malSahibiListesi;

    View rowView;
    LayoutInflater inflater;

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ITEM = 1;

    public AdapterMalSahibi(Activity context, List<TesisMalSahibi> malSahibiListesi) {

        inflater = LayoutInflater.from(context);
        this.context = context;
        this.malSahibiListesi = new ArrayList<>();

        this.malSahibiListesi.add(new TesisMalSahibi());
        this.malSahibiListesi.addAll(malSahibiListesi);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        TesisMalSahibi malSahibi = malSahibiListesi.get(position);

        if(holder.getItemViewType() == TYPE_ITEM)
            holder.setData(malSahibi, position, holder);
        else
            holder.setDataHeader(holder);

        holder.setIsRecyclable(false);
    }

    @Override
    public int getItemCount() {
        return malSahibiListesi.size();
    }

    @Override
    public int getItemViewType(int position) {
        if (position == 0)
            return TYPE_HEADER;

        return TYPE_ITEM;
    }

    @Override
    public long getItemId(int position) {
        return malSahibiListesi.get(position).getTesisMalSahibiId();
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        if (viewType == TYPE_ITEM) {
            View view = inflater.inflate(R.layout.list_layout_mal_sahibi, parent, false);
            MyViewHolder holder = new MyViewHolder(view);
            return holder;
        } else {
            View view = inflater.inflate(R.layout.list_layout_mal_sahibi_header, parent, false);
            MyViewHolder holder = new MyViewHolder(view);
            return holder;
        }

    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        View rowView;
        EditText edtMalSahibiAdi;
        ImageView imgMalSahibiSil;

        public MyViewHolder(View itemView) {

            super(itemView);

            rowView = itemView;
            edtMalSahibiAdi = rowView.findViewById(R.id.edtMalSahibiAdi);
            imgMalSahibiSil = rowView.findViewById(R.id.imgMalSahibiSil);

        }

        public void setData(TesisMalSahibi malSahibi, int position, MyViewHolder holder) {

            if(StringHelper.IsStringValid(malSahibi.getMalSahibiAdi()))
                edtMalSahibiAdi.setText(malSahibi.getMalSahibiAdi());

            edtMalSahibiAdi.addTextChangedListener(new TextWatcher() {

                @Override
                public void afterTextChanged(Editable s) {}

                @Override
                public void beforeTextChanged(CharSequence s, int start,
                                              int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start,int before, int count) {
                    malSahibi.setMalSahibiAdi(s.toString());
                    ActivityTesisDetayYeni activityTesisDetay = (ActivityTesisDetayYeni) context;
                    activityTesisDetay.UygulamadaMalSahibiGuncelle(malSahibi);
                }
            });

            imgMalSahibiSil.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ActivityTesisDetayYeni activityTesisDetay = (ActivityTesisDetayYeni) context;
                    activityTesisDetay.UygulamadaMalSahibiSil(malSahibi, AdapterMalSahibi.this, malSahibiListesi);
                }
            });

        }

        public void setDataHeader(MyViewHolder holder) {

            ImageView imgYeniMalSahibiEkle = holder.itemView.findViewById(R.id.imgYeniMalSahibiEkle);
            imgYeniMalSahibiEkle.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ActivityTesisDetayYeni activityTesisDetayYeni = (ActivityTesisDetayYeni) context;
                    activityTesisDetayYeni.UygulamadaMalSahibiEkle(AdapterMalSahibi.this, malSahibiListesi);
                }
            });

        }

        @Override
        public void onClick(View v) { }

    }

}
