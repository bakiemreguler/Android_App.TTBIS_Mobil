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
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisRuhsatBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AdapterRuhsatBilgisi extends RecyclerView.Adapter<AdapterRuhsatBilgisi.MyViewHolder> {

    Activity context;
    List<TesisRuhsatBilgileri> ruhsatBilgileriListesi;

    View rowView;
    LayoutInflater inflater;

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ITEM = 1;

    public AdapterRuhsatBilgisi(Activity context, List<TesisRuhsatBilgileri> ruhsatBilgileriListesi) {

        inflater = LayoutInflater.from(context);
        this.context = context;
        this.ruhsatBilgileriListesi = new ArrayList<>();

        this.ruhsatBilgileriListesi.add(new TesisRuhsatBilgileri());
        this.ruhsatBilgileriListesi.addAll(ruhsatBilgileriListesi);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        TesisRuhsatBilgileri ruhsatBilgileri = ruhsatBilgileriListesi.get(position);

        if(holder.getItemViewType() == TYPE_ITEM)
            holder.setData(ruhsatBilgileri, position, holder);
        else
            holder.setDataHeader(holder);

        holder.setIsRecyclable(false);
    }

    @Override
    public int getItemCount() {
        return ruhsatBilgileriListesi.size();
    }

    @Override
    public int getItemViewType(int position) {
        if (position == 0)
            return TYPE_HEADER;

        return TYPE_ITEM;
    }

    @Override
    public long getItemId(int position) {
        return ruhsatBilgileriListesi.get(position).getTesisRuhsatBilgileriId();
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        if (viewType == TYPE_ITEM) {
            View view = inflater.inflate(R.layout.list_layout_ruhsat_bilgileri, parent, false);
            MyViewHolder holder = new MyViewHolder(view);
            return holder;
        } else {
            View view = inflater.inflate(R.layout.list_layout_ruhsat_bilgileri_header, parent, false);
            MyViewHolder holder = new MyViewHolder(view);
            return holder;
        }

    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        View rowView;
        EditText edtRuhsatBilgisiAda;
        EditText edtRuhsatBilgisiPafta;
        EditText edtRuhsatBilgisiParsel;
        ImageView imgRuhsatBilgisiSil;

        public MyViewHolder(View itemView) {

            super(itemView);

            rowView = itemView;
            edtRuhsatBilgisiAda = rowView.findViewById(R.id.edtRuhsatBilgisiAda);
            edtRuhsatBilgisiPafta = rowView.findViewById(R.id.edtRuhsatBilgisiPafta);
            edtRuhsatBilgisiParsel = rowView.findViewById(R.id.edtRuhsatBilgisiParsel);
            imgRuhsatBilgisiSil = rowView.findViewById(R.id.imgRuhsatBilgisiSil);

        }

        public void setData(TesisRuhsatBilgileri ruhsatBilgileri, int position, MyViewHolder holder) {

            if(StringHelper.IsStringValid(ruhsatBilgileri.getAda()))
                edtRuhsatBilgisiAda.setText(ruhsatBilgileri.getAda());

            if(StringHelper.IsStringValid(ruhsatBilgileri.getPafta()))
                edtRuhsatBilgisiPafta.setText(ruhsatBilgileri.getPafta());

            if(StringHelper.IsStringValid(ruhsatBilgileri.getParsel()))
                edtRuhsatBilgisiParsel.setText(ruhsatBilgileri.getParsel());

            edtRuhsatBilgisiAda.addTextChangedListener(new TextWatcher() {

                @Override
                public void afterTextChanged(Editable s) {}

                @Override
                public void beforeTextChanged(CharSequence s, int start,
                                              int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start,int before, int count) {
                    ruhsatBilgileri.setAda(s.toString());
                    ActivityTesisDetayYeni activityTesisDetay = (ActivityTesisDetayYeni) context;
                    activityTesisDetay.UygulamadaRuhsatBilgisiGuncelle(ruhsatBilgileri);
                }
            });

            edtRuhsatBilgisiPafta.addTextChangedListener(new TextWatcher() {

                @Override
                public void afterTextChanged(Editable s) {}

                @Override
                public void beforeTextChanged(CharSequence s, int start,
                                              int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start,int before, int count) {
                    ruhsatBilgileri.setPafta(s.toString());
                    ActivityTesisDetayYeni activityTesisDetay = (ActivityTesisDetayYeni) context;
                    activityTesisDetay.UygulamadaRuhsatBilgisiGuncelle(ruhsatBilgileri);
                }
            });

            edtRuhsatBilgisiParsel.addTextChangedListener(new TextWatcher() {

                @Override
                public void afterTextChanged(Editable s) {}

                @Override
                public void beforeTextChanged(CharSequence s, int start,
                                              int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start,int before, int count) {
                    ruhsatBilgileri.setParsel(s.toString());
                    ActivityTesisDetayYeni activityTesisDetay = (ActivityTesisDetayYeni) context;
                    activityTesisDetay.UygulamadaRuhsatBilgisiGuncelle(ruhsatBilgileri);
                }
            });

            imgRuhsatBilgisiSil.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ActivityTesisDetayYeni activityTesisDetay = (ActivityTesisDetayYeni) context;
                    activityTesisDetay.UygulamadaRuhsatBilgisiSil(ruhsatBilgileri, AdapterRuhsatBilgisi.this, ruhsatBilgileriListesi);
                }
            });

        }

        public void setDataHeader(MyViewHolder holder) {

            ImageView imgYeniRuhsatBilgisiEkle = holder.itemView.findViewById(R.id.imgYeniRuhsatBilgisiEkle);
            imgYeniRuhsatBilgisiEkle.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ActivityTesisDetayYeni activityTesisDetayYeni = (ActivityTesisDetayYeni) context;
                    activityTesisDetayYeni.UygulamadaRuhsatBilgisiEkle(AdapterRuhsatBilgisi.this, ruhsatBilgileriListesi);
                }
            });

        }

        @Override
        public void onClick(View v) { }

    }

}
