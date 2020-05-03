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
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisBelgeSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisRuhsatBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AdapterBelgeSahibi extends RecyclerView.Adapter<AdapterBelgeSahibi.MyViewHolder> {

    Activity context;
    public List<TesisBelgeSahibi> belgeSahibiListesi;

    View rowView;
    LayoutInflater inflater;

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ITEM = 1;

    public AdapterBelgeSahibi(Activity context, List<TesisBelgeSahibi> belgeSahibiListesi) {

        inflater = LayoutInflater.from(context);
        this.context = context;
        this.belgeSahibiListesi = new ArrayList<>();

        this.belgeSahibiListesi.add(new TesisBelgeSahibi());
        this.belgeSahibiListesi.addAll(belgeSahibiListesi);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        TesisBelgeSahibi belgeSahibi = belgeSahibiListesi.get(position);

        if(holder.getItemViewType() == TYPE_ITEM)
            holder.setData(belgeSahibi, position, holder);
        else
            holder.setDataHeader(holder);

        holder.setIsRecyclable(false);
    }

    @Override
    public int getItemCount() {
        return belgeSahibiListesi.size();
    }

    @Override
    public int getItemViewType(int position) {
        if (position == 0)
            return TYPE_HEADER;

        return TYPE_ITEM;
    }

    @Override
    public long getItemId(int position) {
        return belgeSahibiListesi.get(position).getTesisBelgeSahibiId();
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        if (viewType == TYPE_ITEM) {
            View view = inflater.inflate(R.layout.list_layout_belge_sahibi, parent, false);
            MyViewHolder holder = new MyViewHolder(view);
            return holder;
        } else {
            View view = inflater.inflate(R.layout.list_layout_belge_sahibi_header, parent, false);
            MyViewHolder holder = new MyViewHolder(view);
            return holder;
        }

    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        View rowView;
        EditText edtBelgeSahibiAdi;
        EditText edtBelgeSahibiTcVkn;
        EditText edtBelgeSahibiVergiDairesi;
        ImageView imgBelgeSahibiSil;

        public MyViewHolder(View itemView) {

            super(itemView);

            rowView = itemView;
            edtBelgeSahibiAdi = rowView.findViewById(R.id.edtBelgeSahibiAdi);
            edtBelgeSahibiTcVkn = rowView.findViewById(R.id.edtBelgeSahibiTcVkn);
            edtBelgeSahibiVergiDairesi = rowView.findViewById(R.id.edtBelgeSahibiVergiDairesi);
            imgBelgeSahibiSil = rowView.findViewById(R.id.imgBelgeSahibiSil);

        }

        public void setData(TesisBelgeSahibi belgeSahibi, int position, MyViewHolder holder) {

            if(StringHelper.IsStringValid(belgeSahibi.getBelgeSahibiAdi()))
                edtBelgeSahibiAdi.setText(belgeSahibi.getBelgeSahibiAdi());

            if(StringHelper.IsStringValid(belgeSahibi.getBelgeSahibiTc()))
                edtBelgeSahibiTcVkn.setText(belgeSahibi.getBelgeSahibiTc());
            else if(StringHelper.IsStringValid(belgeSahibi.getBelgeSahibiVkn()))
                edtBelgeSahibiTcVkn.setText(belgeSahibi.getBelgeSahibiVkn());

            if(StringHelper.IsStringValid(belgeSahibi.getVergiDairesi()))
                edtBelgeSahibiVergiDairesi.setText(belgeSahibi.getVergiDairesi());

            edtBelgeSahibiAdi.addTextChangedListener(new TextWatcher() {

                @Override
                public void afterTextChanged(Editable s) {}

                @Override
                public void beforeTextChanged(CharSequence s, int start,
                                              int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start,int before, int count) {
                    belgeSahibi.setBelgeSahibiAdi(s.toString());
                    ActivityTesisDetayYeni activityTesisDetay = (ActivityTesisDetayYeni) context;
                    activityTesisDetay.UygulamadaBelgeSahibiGuncelle(belgeSahibi);
                }
            });

            edtBelgeSahibiTcVkn.addTextChangedListener(new TextWatcher() {

                @Override
                public void afterTextChanged(Editable s) {}

                @Override
                public void beforeTextChanged(CharSequence s, int start,
                                              int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start,int before, int count) {

                    if(s.toString().length() == 10 || s.toString().length() == 11){
                        if(s.toString().length() == 10){
                            belgeSahibi.setBelgeSahibiVkn(s.toString());
                            belgeSahibi.setBelgeSahibiTc("");
                        }
                        else if(s.toString().length() == 11){
                            belgeSahibi.setBelgeSahibiTc(s.toString());
                            belgeSahibi.setBelgeSahibiVkn("");
                        }

                        ActivityTesisDetayYeni activityTesisDetay = (ActivityTesisDetayYeni) context;
                        activityTesisDetay.UygulamadaBelgeSahibiGuncelle(belgeSahibi);
                    }

                }
            });

            edtBelgeSahibiVergiDairesi.addTextChangedListener(new TextWatcher() {

                @Override
                public void afterTextChanged(Editable s) {}

                @Override
                public void beforeTextChanged(CharSequence s, int start,
                                              int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start,int before, int count) {
                    belgeSahibi.setVergiDairesi(s.toString());
                    ActivityTesisDetayYeni activityTesisDetay = (ActivityTesisDetayYeni) context;
                    activityTesisDetay.UygulamadaBelgeSahibiGuncelle(belgeSahibi);
                }
            });

            imgBelgeSahibiSil.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ActivityTesisDetayYeni activityTesisDetay = (ActivityTesisDetayYeni) context;
                    activityTesisDetay.UygulamadaBelgeSahibiSil(belgeSahibi, AdapterBelgeSahibi.this, belgeSahibiListesi);
                }
            });

        }

        public void setDataHeader(MyViewHolder holder) {

            ImageView imgYeniBelgeSahibiEkle = holder.itemView.findViewById(R.id.imgYeniBelgeSahibiEkle);
            imgYeniBelgeSahibiEkle.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ActivityTesisDetayYeni activityTesisDetayYeni = (ActivityTesisDetayYeni) context;
                    activityTesisDetayYeni.UygulamadaBelgeSahibiEkle(AdapterBelgeSahibi.this, belgeSahibiListesi);
                }
            });

        }

        @Override
        public void onClick(View v) { }

    }

}
