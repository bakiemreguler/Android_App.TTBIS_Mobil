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
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisEkOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Model.SpinnerModelTesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AdapterEkOzellik extends RecyclerView.Adapter<AdapterEkOzellik.MyViewHolder> {

    Activity context;
    List<TesisEkOzellik> ekOzellikListesi;

    KodAlanlariDatabase kodAlanlariDatabase;
    TesisDatabase tesisDatabase;

    List<SpinnerModelTesisOzellik> uygulamadaOzellikListesi;
    List<KodAlanlari> ekOzellikKodAlanlari;

    View rowView;
    LayoutInflater inflater;

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ITEM = 1;

    public AdapterEkOzellik(Activity context, List<TesisEkOzellik> ekOzellikListesi, List<SpinnerModelTesisOzellik> uygulamadaOzellikListesi) {

        inflater = LayoutInflater.from(context);
        this.context = context;
        this.ekOzellikListesi = new ArrayList<>();

        this.ekOzellikListesi.add(new TesisEkOzellik());
        this.ekOzellikListesi.addAll(ekOzellikListesi);

        this.kodAlanlariDatabase = new KodAlanlariDatabase(context);
        this.tesisDatabase = new TesisDatabase(context);
        this.uygulamadaOzellikListesi = uygulamadaOzellikListesi;

        this.ekOzellikKodAlanlari = kodAlanlariDatabase.GetKodAlanlariByKategoriId(Enums.KOD_KATEGORI_EK_OZELLIK);

    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        TesisEkOzellik tesisEkOzellik = ekOzellikListesi.get(position);

        if(holder.getItemViewType() == TYPE_ITEM)
            holder.setData(tesisEkOzellik, position, holder);
        else
            holder.setDataHeader(holder);

        holder.setIsRecyclable(false);
    }

    @Override
    public int getItemCount() {
        return ekOzellikListesi.size();
    }

    @Override
    public int getItemViewType(int position) {
        if (position == 0)
            return TYPE_HEADER;

        return TYPE_ITEM;
    }

    @Override
    public long getItemId(int position) {
        return ekOzellikListesi.get(position).getTesisOzellikId();
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        if (viewType == TYPE_ITEM) {
            View view = inflater.inflate(R.layout.list_layout_ek_ozellik, parent, false);
            MyViewHolder holder = new MyViewHolder(view);
            return holder;
        } else {
            View view = inflater.inflate(R.layout.list_layout_ek_ozellik_header, parent, false);
            MyViewHolder holder = new MyViewHolder(view);
            return holder;
        }

    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        View rowView;
        Spinner spnEkOzellikTurSinif;
        Spinner spnEkOzellik;
        ImageView imgEkOzellikSil;

        public MyViewHolder(View itemView) {

            super(itemView);

            rowView = itemView;
            spnEkOzellikTurSinif = rowView.findViewById(R.id.spnEkOzellikTurSinif);
            spnEkOzellik = rowView.findViewById(R.id.spnEkOzellik);
            imgEkOzellikSil = rowView.findViewById(R.id.imgEkOzellikSil);

        }

        public void setData(TesisEkOzellik ekOzellikBilgisi, int position, MyViewHolder holder) {

            OzellikSpinnerDoldur(ekOzellikBilgisi);
            EkOzellikSpinnerDoldur(ekOzellikBilgisi);

            for (int i = 0; i < spnEkOzellikTurSinif.getCount(); i++) {
                SpinnerModelTesisOzellik spinnerModelTesisOzellik = (SpinnerModelTesisOzellik) spnEkOzellikTurSinif.getItemAtPosition(i);
                if (spinnerModelTesisOzellik.tesisOzellikId == ekOzellikBilgisi.getTesisOzellikId()) {
                    spnEkOzellikTurSinif.setSelection(i);
                    break;
                }
            }

            for (int i = 0; i < spnEkOzellik.getCount(); i++) {
                KodAlanlari kodAlanlari = (KodAlanlari) spnEkOzellik.getItemAtPosition(i);
                if (kodAlanlari.getKodAlanlariId() == ekOzellikBilgisi.getEkOzellikKodAlanlariId()) {
                    spnEkOzellik.setSelection(i);
                    break;
                }
            }

            imgEkOzellikSil.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ActivityTesisDetayYeni activityTesisDetay = (ActivityTesisDetayYeni) context;
                    activityTesisDetay.UygulamadaEkOzellikSil(ekOzellikBilgisi, AdapterEkOzellik.this, ekOzellikListesi);
                }
            });

        }

        public void OzellikSpinnerDoldur(TesisEkOzellik ekOzellikBilgisi){

            ArrayAdapter adapter = new ArrayAdapter(context, R.layout.layout_spinner_text, uygulamadaOzellikListesi);
            adapter.setDropDownViewResource(R.layout.layout_spinner_dropdown);
            spnEkOzellikTurSinif.setAdapter(adapter);

            spnEkOzellikTurSinif.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    SpinnerModelTesisOzellik spinnerModelTesisOzellik = (SpinnerModelTesisOzellik) spnEkOzellikTurSinif.getItemAtPosition(i);

                    ekOzellikBilgisi.setTesisOzellikId(spinnerModelTesisOzellik.tesisOzellikId);
                    ActivityTesisDetayYeni activityTesisDetay = (ActivityTesisDetayYeni) context;
                    activityTesisDetay.UygulamadaEkOzellikGuncelle(ekOzellikBilgisi);
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });
        }

        public void EkOzellikSpinnerDoldur(TesisEkOzellik ekOzellikBilgisi){
            ArrayAdapter adapter = new ArrayAdapter(context, R.layout.layout_spinner_text, ekOzellikKodAlanlari);
            adapter.setDropDownViewResource(R.layout.layout_spinner_dropdown);
            spnEkOzellik.setAdapter(adapter);

            spnEkOzellik.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    KodAlanlari secilenKodAlanlari = (KodAlanlari) spnEkOzellik.getItemAtPosition(i);

                    ekOzellikBilgisi.setEkOzellikKodAlanlariId(secilenKodAlanlari.getKodAlanlariId());
                    ActivityTesisDetayYeni activityTesisDetay = (ActivityTesisDetayYeni) context;
                    activityTesisDetay.UygulamadaEkOzellikGuncelle(ekOzellikBilgisi);
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });
        }

        public void setDataHeader(MyViewHolder holder) {

            ImageView imgYeniEkOzellikEkle = holder.itemView.findViewById(R.id.imgYeniEkOzellikEkle);
            imgYeniEkOzellikEkle.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ActivityTesisDetayYeni activityTesisDetayYeni = (ActivityTesisDetayYeni) context;
                    activityTesisDetayYeni.UygulamadaEkOzellikEkle(AdapterEkOzellik.this, ekOzellikListesi);
                }
            });

        }

        @Override
        public void onClick(View v) { }

    }

}
