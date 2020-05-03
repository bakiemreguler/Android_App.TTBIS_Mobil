package com.ttbis.ttbis_mobil_uygulama.Adapter;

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
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.ActivitySiniflandirma;
import com.ttbis.ttbis_mobil_uygulama.Database.FormDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Entity.SoruKapasite;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AdapterSoruKapasite extends RecyclerView.Adapter<AdapterSoruKapasite.MyViewHolder> {

    ActivitySiniflandirma context;
    List<Soru> kapasiteSorulari;
    View rowView;
    LayoutInflater inflater;
    KodAlanlariDatabase kodAlanlariDatabase;
    List<TesisKapasite> kapasiteListesi = new ArrayList<>();
    List<SoruKapasite> soruKapasiteListesi = new ArrayList<>();
    List<KodAlanlari> kodAlanlariKapasiteListesi = new ArrayList<>();

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ITEM = 1;

    public AdapterSoruKapasite(Activity context, List<TesisKapasite> kapasiteListesi, List<Soru> kapasiteSorulari) {
        inflater = LayoutInflater.from(context);
        this.context= (ActivitySiniflandirma) context;
        this.kapasiteSorulari = kapasiteSorulari;
        this.kodAlanlariDatabase = new KodAlanlariDatabase(context);

        this.kapasiteListesi.add(new TesisKapasite());
        this.kapasiteListesi.addAll(kapasiteListesi);

        List<Integer> kapasiteSorulariSoruIds = kapasiteSorulari.stream().map(Soru::getSoruId).collect(Collectors.toList());
        FormDatabase formDatabase = new FormDatabase(this.context.getApplicationContext());
        List<Integer> kapasiteBirimIds = (formDatabase.SelectSoruKapasiteBilgileri(kapasiteSorulariSoruIds)).stream().map(SoruKapasite::getKapasiteId).collect(Collectors.toList());
        kodAlanlariKapasiteListesi = kodAlanlariDatabase.GetKodAlanlariById(kapasiteBirimIds);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        TesisKapasite kapasiteBilgisi = kapasiteListesi.get(position);

        if(holder.getItemViewType() == TYPE_ITEM)
            holder.setData(kapasiteBilgisi, position, holder);
        else
            holder.setDataHeader(kapasiteBilgisi, position, holder);

        holder.setIsRecyclable(false);
    }

    @Override
    public int getItemCount() {
        return kapasiteListesi.size();
    }

    @Override
    public int getItemViewType(int position) {
        if (position == 0)
            return TYPE_HEADER;

        return TYPE_ITEM;
    }

    @Override
    public long getItemId(int position) {
        return kapasiteListesi.get(position).getTesisKapasiteId();
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        if (viewType == TYPE_ITEM) {
            View view = inflater.inflate(R.layout.list_layout_soru_kapasite_bilgileri, parent, false);
            MyViewHolder holder = new MyViewHolder(view);
            return holder;
        } else {
            View view = inflater.inflate(R.layout.list_layout_soru_kapasite_bilgileri_header, parent, false);
            MyViewHolder holder = new MyViewHolder(view);
            return holder;
        }

    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        View rowView;
        Spinner spnKapasite;
        EditText edtBirim1;
        EditText edtBirim2;
        EditText edtPuan;
        ImageView imgKapasiteSil;

        public MyViewHolder(View itemView) {

            super(itemView);

            rowView = itemView;
            spnKapasite = rowView.findViewById(R.id.spnKapasite);
            edtBirim1 = rowView.findViewById(R.id.edtBirim1);
            edtBirim2 = rowView.findViewById(R.id.edtBirim2);
            edtPuan = rowView.findViewById(R.id.edtPuan);
            imgKapasiteSil = rowView.findViewById(R.id.imgKapasiteSil);


        }

        public void setData(TesisKapasite kapasiteBilgisi, int position, MyViewHolder holder) {

            if(kapasiteBilgisi.getDeger1() > 0){
                edtBirim1.setText(String.valueOf(kapasiteBilgisi.getDeger1()));
            }
            if(kapasiteBilgisi.getDeger2() > 0){
                edtBirim2.setText(String.valueOf(kapasiteBilgisi.getDeger2()));
            }

            edtBirim1.addTextChangedListener(new TextWatcher() {

                @Override
                public void afterTextChanged(Editable s) {}

                @Override
                public void beforeTextChanged(CharSequence s, int start,
                                              int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start,
                                          int before, int count) {
                    try{
                        if(s.toString().isEmpty())
                            kapasiteBilgisi.setDeger1(0);
                        else
                            kapasiteBilgisi.setDeger1(Integer.parseInt(s.toString()));

                        context.UygulamaKapasitesiGuncelle(kapasiteBilgisi);
                    }
                    catch (Exception ex){
                        LogHelper.WriteLog_Exception(context.getApplicationContext(), ex);
                    }
                }
            });

            edtBirim2.addTextChangedListener(new TextWatcher() {

                @Override
                public void afterTextChanged(Editable s) {}

                @Override
                public void beforeTextChanged(CharSequence s, int start,
                                              int count, int after) {
                }

                @Override
                public void onTextChanged(CharSequence s, int start,
                                          int before, int count) {

                    try{
                        if(s.toString().isEmpty())
                            kapasiteBilgisi.setDeger2(0);
                        else
                            kapasiteBilgisi.setDeger2(Integer.parseInt(s.toString()));

                        context.UygulamaKapasitesiGuncelle(kapasiteBilgisi);
                    }
                    catch (Exception ex){
                        LogHelper.WriteLog_Exception(context.getApplicationContext(), ex);
                    }

                }
            });

            spnKapasite.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    KodAlanlari kodAlanlariSecilen = (KodAlanlari) spnKapasite.getItemAtPosition(i);
                    kapasiteBilgisi.setKapasiteBirimId(kodAlanlariSecilen.getKodAlanlariId());
                    kapasiteBilgisi.setKapasiteTurId(kodAlanlariSecilen.getKodAlanlariParentId());

                    context.UygulamaKapasitesiGuncelle(kapasiteBilgisi);
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });

            FillKapasiteSpinner(kapasiteBilgisi);

            imgKapasiteSil.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    context.UygulamaKapasitesiSil(kapasiteBilgisi, AdapterSoruKapasite.this, kapasiteListesi);
                }
            });

        }

        public void setDataHeader(TesisKapasite kapasiteBilgisi, int position, MyViewHolder holder) {

            ImageView imgYeniKapasiteEkle = holder.itemView.findViewById(R.id.imgYeniKapasiteEkle);
            imgYeniKapasiteEkle.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    context.UygulamaKapasitesiEkle(AdapterSoruKapasite.this, kapasiteListesi, kodAlanlariKapasiteListesi.get(0));
                }
            });

        }

        @Override
        public void onClick(View v) { }

        public void FillKapasiteSpinner(TesisKapasite tk){

            try{
                ArrayAdapter adapter = new ArrayAdapter(context, R.layout.layout_spinner_text, kodAlanlariKapasiteListesi);
                adapter.setDropDownViewResource(R.layout.layout_spinner_dropdown);
                spnKapasite.setAdapter(adapter);

                for(int i=0; i<spnKapasite.getCount(); i++){
                    KodAlanlari itemKodAlanlari = (KodAlanlari) spnKapasite.getItemAtPosition(i);
                    if(itemKodAlanlari.getKodAlanlariId() == tk.getKapasiteBirimId()){
                        spnKapasite.setSelection(i);
                        break;
                    }
                }
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(context, ex);
            }

        }

    }

}
