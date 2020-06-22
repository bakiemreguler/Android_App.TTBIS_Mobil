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
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.ActivitySiniflandirma;
import com.ttbis.ttbis_mobil_uygulama.Database.FormDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Entity.SoruKapasite;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.security.PublicKey;
import java.text.Collator;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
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
    List<KodAlanlari> kismiDurumListesi = new ArrayList<>();
    int dosyaTuru = 0;
    int birim1Id = 0;
    int birim2Id = 0;
    String birim1 = "";
    String birim2 = "";

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ITEM = 1;

    public AdapterSoruKapasite(Activity context, List<TesisKapasite> kapasiteListesi, List<Soru> kapasiteSorulari, int uygulamadaDosyaTuru, String birim1, String birim2, int birim1Id, int birim2Id) {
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
        this.kismiDurumListesi = kodAlanlariDatabase.GetKodAlanlariByKategoriId(Enums.KOD_KATEGORI_KISMI_DURUMLARI);
        this.dosyaTuru = uygulamadaDosyaTuru;
        this.birim1 = birim1;
        this.birim2 = birim2;
        this.birim1Id = birim1Id;
        this.birim2Id = birim2Id;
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

            if(dosyaTuru == Enums.KOD_ALANLARI_DOSYA_TURU_KTIB){
                View view = inflater.inflate(R.layout.list_layout_soru_kapasite_bilgileri_header, parent, false);
                MyViewHolder holder = new MyViewHolder(view);
                return holder;
            }
            else{
                View view = inflater.inflate(R.layout.list_layout_soru_kapasite_bilgileri_header_no_ktib, parent, false);
                MyViewHolder holder = new MyViewHolder(view);
                return holder;
            }

        }

    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        View rowView;
        Spinner spnKapasite;
        Spinner spnKismiDurum;
        EditText edtBirim1;
        EditText edtBirim2;
        ImageView imgKapasiteSil;
        LinearLayout layoutKismiDurum;
        LinearLayout layoutKapasiteBirimi;
        LinearLayout layoutBirim1;
        LinearLayout layoutBirim2;

        public MyViewHolder(View itemView) {

            super(itemView);

            rowView = itemView;
            spnKapasite = rowView.findViewById(R.id.spnKapasite);
            edtBirim1 = rowView.findViewById(R.id.edtBirim1);
            edtBirim2 = rowView.findViewById(R.id.edtBirim2);
            spnKismiDurum = rowView.findViewById(R.id.spnKismiDurum);
            imgKapasiteSil = rowView.findViewById(R.id.imgKapasiteSil);
            layoutKismiDurum = rowView.findViewById(R.id.layoutKismiDurum);
            layoutKapasiteBirimi = rowView.findViewById(R.id.layoutKapasiteBirimi);
            layoutBirim1 = rowView.findViewById(R.id.layoutBirim1);
            layoutBirim2 = rowView.findViewById(R.id.layoutBirim2);

        }

        public void setData(TesisKapasite kapasiteBilgisi, int position, MyViewHolder holder) {

            edtBirim1.setHint(birim1);
            edtBirim2.setHint(birim2);

            SetBirimVeriGirisAlanlari();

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
                        if(s.toString().isEmpty() || Integer.parseInt(s.toString()) <= 0){
                            edtBirim1.setBackground(context.getResources().getDrawable(R.drawable.edittext_bordered_error));
                            kapasiteBilgisi.setDeger1(0);
                            kapasiteBilgisi.setBirim1(birim1Id);
                            context.UygulamaKapasitesiGuncelle(kapasiteBilgisi);
                        }
                        else{
                            edtBirim1.setBackground(context.getResources().getDrawable(R.drawable.edittext_bordered));
                            kapasiteBilgisi.setDeger1(Integer.parseInt(s.toString()));
                            kapasiteBilgisi.setBirim1(birim1Id);
                            context.UygulamaKapasitesiGuncelle(kapasiteBilgisi);
                        }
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
                        if(s.toString().isEmpty() || Integer.parseInt(s.toString()) <= 0){
                            edtBirim2.setBackground(context.getResources().getDrawable(R.drawable.edittext_bordered_error));
                            kapasiteBilgisi.setDeger2(0);
                            kapasiteBilgisi.setBirim2(birim2Id);
                            context.UygulamaKapasitesiGuncelle(kapasiteBilgisi);
                        }
                        else{
                            edtBirim2.setBackground(context.getResources().getDrawable(R.drawable.edittext_bordered));
                            kapasiteBilgisi.setDeger2(Integer.parseInt(s.toString()));
                            kapasiteBilgisi.setBirim2(birim2Id);
                            context.UygulamaKapasitesiGuncelle(kapasiteBilgisi);
                        }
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

            spnKismiDurum.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {

                    if(dosyaTuru == Enums.KOD_ALANLARI_DOSYA_TURU_KTIB){
                        KodAlanlari kodAlanlariSecilen = (KodAlanlari) spnKismiDurum.getItemAtPosition(i);
                        kapasiteBilgisi.setKismiDurumId(kodAlanlariSecilen.getKodAlanlariId());
                        context.UygulamaKapasitesiGuncelle(kapasiteBilgisi);
                    }

                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });

            FillKapasiteSpinner(kapasiteBilgisi);
            FillKismiDurumSpinner(kapasiteBilgisi);

            if(dosyaTuru == Enums.KOD_ALANLARI_DOSYA_TURU_TIB){
                spnKismiDurum.setEnabled(false);
                spnKismiDurum.setBackground(context.getResources().getDrawable(R.drawable.spinner_passive));

                LinearLayout.LayoutParams param = new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        0f
                );
                layoutKismiDurum.setLayoutParams(param);

                LinearLayout.LayoutParams param2 = new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        3.1f
                );
                layoutKapasiteBirimi.setLayoutParams(param2);
            }
            else if(dosyaTuru == Enums.KOD_ALANLARI_DOSYA_TURU_TYB){
                spnKismiDurum.setEnabled(false);
                spnKismiDurum.setBackground(context.getResources().getDrawable(R.drawable.spinner_passive));

                LinearLayout.LayoutParams param = new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        0f
                );
                layoutKismiDurum.setLayoutParams(param);

                LinearLayout.LayoutParams param2 = new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        3.1f
                );
                layoutKapasiteBirimi.setLayoutParams(param2);
            }
            else if(dosyaTuru == Enums.KOD_ALANLARI_DOSYA_TURU_KTIB){
                spnKismiDurum.setEnabled(true);
                spnKismiDurum.setBackground(context.getResources().getDrawable(R.drawable.spinner_active));

                LinearLayout.LayoutParams param = new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        1.1f
                );
                layoutKismiDurum.setLayoutParams(param);

                LinearLayout.LayoutParams param2 = new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        2f
                );
                layoutKapasiteBirimi.setLayoutParams(param2);
            }

            if(birim1Id > 0 && kapasiteBilgisi.getDeger1() <= 0)
                edtBirim1.setBackground(context.getResources().getDrawable(R.drawable.edittext_bordered_error));

            if(birim2Id > 0 && kapasiteBilgisi.getDeger2() <= 0)
                edtBirim2.setBackground(context.getResources().getDrawable(R.drawable.edittext_bordered_error));

            /*if(kapasiteBilgisi.getBirim3() > 0 && kapasiteBilgisi.getDeger3() <= 0)
                edtBirim1.setBackground(context.getResources().getDrawable(R.drawable.edittext_bordered_error));*/

            imgKapasiteSil.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    context.UygulamaKapasitesiSil(kapasiteBilgisi, AdapterSoruKapasite.this, kapasiteListesi);
                }
            });

        }

        public void setDataHeader(TesisKapasite kapasiteBilgisi, int position, MyViewHolder holder) {

            ImageView imgYeniKapasiteEkle = holder.itemView.findViewById(R.id.imgYeniKapasiteEkle);
            TextView txtBirim1 = holder.itemView.findViewById(R.id.txtBirim1);
            TextView txtBirim2 = holder.itemView.findViewById(R.id.txtBirim2);

            txtBirim1.setText(birim1);
            txtBirim2.setText(birim2);

            imgYeniKapasiteEkle.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    context.UygulamaKapasitesiEkle(AdapterSoruKapasite.this, kapasiteListesi, kodAlanlariKapasiteListesi.get(0), birim1Id, birim2Id);
                }
            });

        }

        @Override
        public void onClick(View v) { }

        public void FillKapasiteSpinner(TesisKapasite tk){

            try{
                //kodAlanlariKapasiteListesi = kodAlanlariKapasiteListesi.stream().sorted(Comparator.comparing(KodAlanlari::getKodAlanlariAd)).collect(Collectors.toList());

                Collections.sort(kodAlanlariKapasiteListesi,new Comparator<KodAlanlari>(){
                    @Override
                    public int compare(KodAlanlari s1,KodAlanlari s2){
                        Collator collator = Collator.getInstance(new Locale("tr", "TR"));
                        return collator.compare(s1.getKodAlanlariAd(), s2.getKodAlanlariAd());
                    }
                });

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

        public void FillKismiDurumSpinner(TesisKapasite tk){
            try{
                ArrayAdapter adapter = new ArrayAdapter(context, R.layout.layout_spinner_text, kismiDurumListesi);
                adapter.setDropDownViewResource(R.layout.layout_spinner_dropdown);
                spnKismiDurum.setAdapter(adapter);

                if(dosyaTuru == Enums.KOD_ALANLARI_DOSYA_TURU_TIB){
                    spnKismiDurum.setSelection(0);
                }
                else if(dosyaTuru == Enums.KOD_ALANLARI_DOSYA_TURU_TYB){
                    spnKismiDurum.setSelection(1);
                }
                else{
                    for(int i=0; i<spnKismiDurum.getCount(); i++){
                        KodAlanlari itemKodAlanlari = (KodAlanlari) spnKismiDurum.getItemAtPosition(i);
                        if(itemKodAlanlari.getKodAlanlariId() == tk.getKismiDurumId()){
                            spnKismiDurum.setSelection(i);
                            break;
                        }
                    }
                }
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(context, ex);
            }
        }

        public void SetBirimVeriGirisAlanlari(){
            if(birim1Id > 0 && birim2Id > 0){
                LinearLayout.LayoutParams paramBirim1 = new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        0.7f
                );
                layoutBirim1.setLayoutParams(paramBirim1);

                LinearLayout.LayoutParams paramBirim2 = new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        0.7f
                );
                layoutBirim2.setLayoutParams(paramBirim2);
            }
            else if(birim1Id > 0){
                LinearLayout.LayoutParams paramBirim1 = new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        1.4f
                );
                layoutBirim1.setLayoutParams(paramBirim1);

                LinearLayout.LayoutParams paramBirim2 = new LinearLayout.LayoutParams(
                        0,
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        0f
                );
                layoutBirim2.setLayoutParams(paramBirim2);
            }
        }

    }

}
