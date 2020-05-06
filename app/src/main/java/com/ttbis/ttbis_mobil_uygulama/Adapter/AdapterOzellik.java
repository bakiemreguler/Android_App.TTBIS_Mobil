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
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AdapterOzellik extends RecyclerView.Adapter<AdapterOzellik.MyViewHolder> {

    Activity context;
    List<TesisOzellik> ozellikListesi;

    KodAlanlariDatabase kodAlanlariDatabase;
    TesisDatabase tesisDatabase;

    List<KodAlanlari> turListesi;
    List<KodAlanlari> altTurListesi;
    List<KodAlanlari> sinifListesi;

    View rowView;
    LayoutInflater inflater;

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ITEM = 1;

    public AdapterOzellik(Activity context, List<TesisOzellik> ozellikListesi) {

        inflater = LayoutInflater.from(context);
        this.context = context;
        this.ozellikListesi = new ArrayList<>();

        this.ozellikListesi.add(new TesisOzellik());
        this.ozellikListesi.addAll(ozellikListesi);

        this.kodAlanlariDatabase = new KodAlanlariDatabase(context);
        this.tesisDatabase = new TesisDatabase(context);

        turListesi = kodAlanlariDatabase.GetKodAlanlariByKategoriId(Enums.KOD_KATEGORI_OZELLIK_TURLERI);
        altTurListesi = kodAlanlariDatabase.GetKodAlanlariByKategoriId(Enums.KOD_KATEGORI_OZELLIK_ALT_TURLERI);
        sinifListesi = kodAlanlariDatabase.GetKodAlanlariByKategoriId(Enums.KOD_KATEGORI_OZELLIK_SINIFLARI);

    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        TesisOzellik tesisOzellik = ozellikListesi.get(position);

        if(holder.getItemViewType() == TYPE_ITEM)
            holder.setData(tesisOzellik, position, holder);
        else
            holder.setDataHeader(holder);

        holder.setIsRecyclable(false);
    }

    @Override
    public int getItemCount() {
        return ozellikListesi.size();
    }

    @Override
    public int getItemViewType(int position) {
        if (position == 0)
            return TYPE_HEADER;

        return TYPE_ITEM;
    }

    @Override
    public long getItemId(int position) {
        return ozellikListesi.get(position).getTesisOzellikId();
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        if (viewType == TYPE_ITEM) {
            View view = inflater.inflate(R.layout.list_layout_ozellik, parent, false);
            MyViewHolder holder = new MyViewHolder(view);
            return holder;
        } else {
            View view = inflater.inflate(R.layout.list_layout_ozellik_header, parent, false);
            MyViewHolder holder = new MyViewHolder(view);
            return holder;
        }

    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        View rowView;
        Spinner spnOzellikTur;
        Spinner spnOzellikAltTur;
        Spinner spnOzellikSinif;
        ImageView imgOzellikSil;

        public MyViewHolder(View itemView) {

            super(itemView);

            rowView = itemView;
            spnOzellikTur = rowView.findViewById(R.id.spnOzellikTur);
            spnOzellikAltTur = rowView.findViewById(R.id.spnOzellikAltTur);
            spnOzellikSinif = rowView.findViewById(R.id.spnOzellikSinif);
            imgOzellikSil = rowView.findViewById(R.id.imgOzellikSil);

        }

        public void setData(TesisOzellik ozellikBilgisi, int position, MyViewHolder holder) {

            TurSpinnerDoldur(ozellikBilgisi);
            AltTurSpinnerDoldur(ozellikBilgisi);
            SinifSpinnerDoldur(ozellikBilgisi);

            SpinnerDegerAta(spnOzellikTur, ozellikBilgisi.getTurId());
            SpinnerDegerAta(spnOzellikAltTur, ozellikBilgisi.getAltTurId());
            SpinnerDegerAta(spnOzellikSinif, ozellikBilgisi.getSinifId());

            if(ozellikListesi.size() - 1 == 1){
                imgOzellikSil.setVisibility(View.GONE);
            }

            imgOzellikSil.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ActivityTesisDetayYeni activityTesisDetay = (ActivityTesisDetayYeni) context;
                    activityTesisDetay.UygulamadaOzellikSil(ozellikBilgisi, AdapterOzellik.this, ozellikListesi);
                }
            });

        }

        public void TurSpinnerDoldur(TesisOzellik ozellikBilgisi){
            ArrayAdapter adapter = new ArrayAdapter(context, R.layout.layout_spinner_text, turListesi);
            adapter.setDropDownViewResource(R.layout.layout_spinner_dropdown);
            spnOzellikTur.setAdapter(adapter);

            spnOzellikTur.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    KodAlanlari kodAlanlariSecilenTur = (KodAlanlari) spnOzellikTur.getItemAtPosition(i);

                    ozellikBilgisi.setTurId(kodAlanlariSecilenTur.getKodAlanlariId());
                    ActivityTesisDetayYeni activityTesisDetay = (ActivityTesisDetayYeni) context;
                    activityTesisDetay.UygulamadaOzellikGuncelle(ozellikBilgisi);

                    AltTurSpinnerDoldur(ozellikBilgisi);
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });
        }

        public void AltTurSpinnerDoldur(TesisOzellik ozellikBilgisi){
            List<KodAlanlari> listelenecekAltTurler = altTurListesi.stream().filter(a->a.getKodAlanlariParentId() == ozellikBilgisi.getTurId()).collect(Collectors.toList());
            ArrayAdapter adapter = new ArrayAdapter(context, R.layout.layout_spinner_text, listelenecekAltTurler);
            adapter.setDropDownViewResource(R.layout.layout_spinner_dropdown);
            spnOzellikAltTur.setAdapter(adapter);

            spnOzellikAltTur.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    KodAlanlari kodAlanlariSecilenAltTur = (KodAlanlari) spnOzellikAltTur.getItemAtPosition(i);

                    ozellikBilgisi.setAltTurId(kodAlanlariSecilenAltTur.getKodAlanlariId());
                    ActivityTesisDetayYeni activityTesisDetay = (ActivityTesisDetayYeni) context;
                    activityTesisDetay.UygulamadaOzellikGuncelle(ozellikBilgisi);
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });
        }

        public void SinifSpinnerDoldur(TesisOzellik ozellikBilgisi){
            ArrayAdapter adapter = new ArrayAdapter(context, R.layout.layout_spinner_text, sinifListesi);
            adapter.setDropDownViewResource(R.layout.layout_spinner_dropdown);
            spnOzellikSinif.setAdapter(adapter);

            spnOzellikSinif.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    KodAlanlari kodAlanlariSecilenSinif = (KodAlanlari) spnOzellikSinif.getItemAtPosition(i);

                    ozellikBilgisi.setSinifId(kodAlanlariSecilenSinif.getKodAlanlariId());
                    ActivityTesisDetayYeni activityTesisDetay = (ActivityTesisDetayYeni) context;
                    activityTesisDetay.UygulamadaOzellikGuncelle(ozellikBilgisi);
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });
        }

        public void SpinnerDegerAta(Spinner spinner, int kodAlaniId){
            for (int i = 0; i < spinner.getCount(); i++) {
                KodAlanlari kodAlanlari = (KodAlanlari) spinner.getItemAtPosition(i);
                if (kodAlanlari.getKodAlanlariId() == kodAlaniId) {
                    spinner.setSelection(i);
                    break;
                }
            }
        }

        public void setDataHeader(MyViewHolder holder) {

            ImageView imgYeniOzellikEkle = holder.itemView.findViewById(R.id.imgYeniOzellikEkle);

            if(ozellikListesi.size() - 1 == 1){
                imgYeniOzellikEkle.setVisibility(View.GONE);
            }

            imgYeniOzellikEkle.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ActivityTesisDetayYeni activityTesisDetayYeni = (ActivityTesisDetayYeni) context;
                    activityTesisDetayYeni.UygulamadaOzellikEkle(AdapterOzellik.this, ozellikListesi);
                }
            });

        }

        @Override
        public void onClick(View v) { }

    }

}
