package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.annotation.RequiresApi;
import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.ActivitySiniflandirma;
import com.ttbis.ttbis_mobil_uygulama.Database.FormDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.CevapFotografIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Entity.SoruKapasite;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ItemMoveCallback;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class AdapterSoru extends RecyclerView.Adapter<AdapterSoru.MyViewHolder> {

    //region Tanımlamalar

    List<Soru> soruListesi;
    List<Soru> kapasiteSorulari;
    LayoutInflater inflater;
    Context context;
    ActivitySiniflandirma activity;
    SoruDatabase soruDatabase;
    TesisDatabase tesisDatabase;
    FormDatabase formDatabase;
    KodAlanlariDatabase kodAlanlariDatabase;

    //endregion

    //region Constructor

    public AdapterSoru(Activity activity, List<Soru> soruListesi) {
        inflater = LayoutInflater.from(activity.getApplicationContext());
        this.soruListesi = soruListesi;
        this.activity = (ActivitySiniflandirma) activity;
        this.context = activity.getApplicationContext();
        this.soruDatabase = new SoruDatabase(context);
        this.tesisDatabase = new TesisDatabase(context);
        this.formDatabase = new FormDatabase(context);
        this.kodAlanlariDatabase = new KodAlanlariDatabase(context);

        this.kapasiteSorulari = soruDatabase.KapasiteSorulariniGetirByKategoriId(this.activity.currentKategoriId, this.activity.formBilgileri.getFormBilgileriId());
        if(kapasiteSorulari.size() > 0){
            Soru kapasiteSorusu = new Soru();
            kapasiteSorusu.setSira(0);
            kapasiteSorusu.setSoruTipiId(Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE);
            kapasiteSorusu.setSoruId(0);
            kapasiteSorusu.setSoruAdi("");

            List<Soru> tempSoru = soruListesi;
            this.soruListesi = new ArrayList<>();
            this.soruListesi.add(kapasiteSorusu);
            this.soruListesi.addAll(tempSoru);
        }

    }

    //endregion

    //region Override Metotlar

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        Soru selectedSoru = soruListesi.get(position);
        holder.setData(selectedSoru, position, holder);
        holder.setIsRecyclable(false);
    }

    @Override
    public int getItemCount() {
        return soruListesi.size();
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.list_layout_card_soru, parent, false);
        MyViewHolder holder = new MyViewHolder(view);
        return holder;
    }

    //endregion

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        TextView txtSoruNumarasi;
        TextView txtSoruBaslik;
        ImageView imgNotEkle;
        ImageView imgSoruAciklamasi;
        ImageView imgKamera;
        RelativeLayout layoutCevap;
        View rowView;
        ViewGroup listKapasiteHeader;

        String birim1 = "";
        String birim2 = "";
        List<TesisKapasite> kapasiteListesi;

        public MyViewHolder(View itemView) {

            super(itemView);

            txtSoruNumarasi = (TextView) itemView.findViewById(R.id.txtSoruNumarasi);
            txtSoruBaslik = (TextView) itemView.findViewById(R.id.txtSoruBaslik);
            imgNotEkle = (ImageView) itemView.findViewById(R.id.imgNotEkle);
            imgSoruAciklamasi = (ImageView) itemView.findViewById(R.id.imgSoruAciklamasi);
            imgKamera = (ImageView) itemView.findViewById(R.id.imgKamera);
            layoutCevap = (RelativeLayout) itemView.findViewById(R.id.layoutCevap);
            rowView = itemView;

        }

        @RequiresApi(api = Build.VERSION_CODES.N)
        public void setData(Soru selectedData, int position, MyViewHolder holder) {
            this.txtSoruNumarasi.setText(String.valueOf(selectedData.getSira()));
            this.txtSoruBaslik.setText(Html.fromHtml(selectedData.getSoruAdi()));

            int soruTipiId = selectedData.getSoruTipiId();
            if(soruTipiId == Enums.KOD_ALANLARI_SORU_TIPI_COKTAN_SECMELI){
                int artisMiktari = selectedData.getArtisMiktari();
                int minDeger = selectedData.getMinDeger();
                int maxDeger = selectedData.getMaxDeger();

                RelativeLayout.LayoutParams paramsGridView = new RelativeLayout.LayoutParams(
                        RelativeLayout.LayoutParams.MATCH_PARENT,
                        RelativeLayout.LayoutParams.WRAP_CONTENT);

                MyGridView gridView = new MyGridView(context);
                gridView.setId(selectedData.getSoruId());
                gridView.setLayoutParams(new GridView.LayoutParams(paramsGridView));
                gridView.setBackgroundColor(Color.WHITE);
                gridView.setNumColumns(GridView.AUTO_FIT);
                gridView.setColumnWidth(100);
                gridView.setHorizontalSpacing(30);
                gridView.setStretchMode(GridView.STRETCH_COLUMN_WIDTH);

                List<Integer> alinabilecekDegerler = new ArrayList<>();

                try{
                    if(maxDeger > minDeger && artisMiktari > 0){
                        for(int i=minDeger; i<=maxDeger; i=i+artisMiktari){
                            alinabilecekDegerler.add(i);
                        }
                    }
                    else if(maxDeger == minDeger && artisMiktari == 1){
                        alinabilecekDegerler.add(minDeger);
                    }
                    else if(maxDeger == minDeger && artisMiktari == minDeger){
                        alinabilecekDegerler.add(minDeger);
                    }
                    else if(artisMiktari == 0){
                        alinabilecekDegerler.add(minDeger);
                        alinabilecekDegerler.add(maxDeger);
                    }
                }
                catch (Exception ex){
                    int i = 2;
                }


                TvAdapter adapter = new TvAdapter(activity, alinabilecekDegerler);
                gridView.setAdapter(adapter);
                layoutCevap.addView(gridView, paramsGridView);
            }
            else if(soruTipiId == Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE){
                RelativeLayout.LayoutParams paramsListView = new RelativeLayout.LayoutParams(
                        RelativeLayout.LayoutParams.MATCH_PARENT,
                        RelativeLayout.LayoutParams.WRAP_CONTENT);

                ListView listView = new ListView(context);
                listView.setId(selectedData.getSoruId());
                listView.setLayoutParams(new GridView.LayoutParams(paramsListView));
                listView.setBackgroundColor(Color.WHITE);

                /*List<TesisKapasite> kapasiteBilgisi = tesisDatabase.GetKapasiteBilgisi(17);
                AdapterSoruKapasite adapter = new AdapterSoruKapasite(activity, kapasiteBilgisi);
                listView.setAdapter(adapter);
                GeneralHelper.SetListViewHeight(listView);*/

                int exKapasiteId = formDatabase.SelectSoruKapasiteBilgileri(kapasiteSorulari.get(0).getSoruId()).getKapasiteId();
                int parentId = kodAlanlariDatabase.GetKodAlanlariById(exKapasiteId).getKodAlanlariParentId();
                kapasiteListesi = tesisDatabase.GetKapasiteBilgisiByKodAlanlariParentId(activity.tesisBilgisi.getTesisId(), parentId);

                String belgeKapasitesi = "";
                for(TesisKapasite tesisKapasite : kapasiteListesi){
                    if(tesisKapasite.getBirim1() > 0  && tesisKapasite.getDeger1() > 0){
                        String birim1 = kodAlanlariDatabase.GetKodAlanlariById(tesisKapasite.getBirim1()).getKodAlanlariAd();
                        String deger1 = String.valueOf(tesisKapasite.getDeger1());
                        String kapasite = kodAlanlariDatabase.GetKodAlanlariById(tesisKapasite.getKapasiteBirimId()).getKodAlanlariAd();
                        belgeKapasitesi = belgeKapasitesi + deger1 + " " + birim1 + " " + kapasite;

                        if(tesisKapasite.getBirim2() > 0  && tesisKapasite.getDeger2() > 0){
                            String birim2 = kodAlanlariDatabase.GetKodAlanlariById(tesisKapasite.getBirim2()).getKodAlanlariAd();
                            String deger2 = String.valueOf(tesisKapasite.getDeger2());
                            belgeKapasitesi = belgeKapasitesi + "(" + deger2 + " " + birim2 + ")";
                        }
                    }

                    belgeKapasitesi = belgeKapasitesi + ", ";
                }



                if(listKapasiteHeader == null){
                    listKapasiteHeader = (ViewGroup) activity.getLayoutInflater().inflate(R.layout.list_layout_soru_kapasite_bilgileri_header, listKapasiteHeader, false);
                    ImageView img = listKapasiteHeader.findViewById(R.id.imgYeniKapasiteEkle);
                    img.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            kapasiteListesi.add(new TesisKapasite());
                            AdapterSoruKapasite adapter1 = new AdapterSoruKapasite(activity, kapasiteListesi, birim1, birim2, kapasiteSorulari);
                            listView.setAdapter(adapter1);
                            GeneralHelper.SetListViewHeight(listView);
                        }
                    });
                    TextView txtBirim1 = listKapasiteHeader.findViewById(R.id.txtBirim1);
                    TextView txtBirim2 = listKapasiteHeader.findViewById(R.id.txtBirim2);

                    if(kapasiteListesi.size() > 0){
                        TesisKapasite tk = kapasiteListesi.get(0);
                        if(tk.getBirim1() > 0){
                            birim1 = kodAlanlariDatabase.GetKodAlanlariById(tk.getBirim1()).getKodAlanlariAd();
                            txtBirim1.setText(birim1);
                        }
                        if(tk.getBirim2() > 0){
                            birim2 = kodAlanlariDatabase.GetKodAlanlariById(tk.getBirim2()).getKodAlanlariAd();
                            txtBirim2.setText(birim2);
                        }
                    }

                    listView.addHeaderView(listKapasiteHeader);
                }

                this.txtSoruNumarasi.setText("Kapasite Bilgisi");
                this.txtSoruBaslik.setText(Html.fromHtml(belgeKapasitesi.replaceAll(", $", "")));

                List<SoruKapasite> soruKapasiteListesi = new ArrayList<>();
                for(Soru soru:kapasiteSorulari){
                    SoruKapasite soruKapasite = formDatabase.SelectSoruKapasiteBilgileri(soru.getSoruId());
                    soruKapasiteListesi.add(soruKapasite);
                }

                List<Integer> soruKapasiteBirimIds = soruKapasiteListesi.stream().map(SoruKapasite::getKapasiteId).collect(Collectors.toList());
                List<TesisKapasite> tempTesisKapasite = kapasiteListesi;
                kapasiteListesi = new ArrayList<>();
                for(TesisKapasite tk:tempTesisKapasite){
                    int birimId = tk.getKapasiteBirimId();
                    if(soruKapasiteBirimIds.contains(birimId)){
                        kapasiteListesi.add(tk);
                    }
                }

                AdapterSoruKapasite soruKapasiteAdapter = new AdapterSoruKapasite(activity, kapasiteListesi, birim1, birim2, kapasiteSorulari);
                listView.setAdapter(soruKapasiteAdapter);

                layoutCevap.addView(listView, paramsListView);

                GeneralHelper.SetListViewHeight(listView);
            }
            else if(soruTipiId == Enums.KOD_ALANLARI_SORU_TIPI_DIGER){

            }

            Cevap cevapBilgisi = soruDatabase.GetCevapBySoruId(selectedData.getSoruId());
            if(cevapBilgisi != null){

                if(cevapBilgisi.getAciklama() != null && !cevapBilgisi.getAciklama().isEmpty()){
                    imgNotEkle.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_yorum_active));
                }
                else{
                    imgNotEkle.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_yorum_passive));
                }

                List<CevapFotografIliski> fotograflar = soruDatabase.GetFotografByCevapId(cevapBilgisi.getCevapId());
                if(fotograflar!=null && fotograflar.size() > 0){
                    imgKamera.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_photo_active));
                }
                else{
                    imgKamera.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_photo_passive));
                }

            }
            else{
                imgNotEkle.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_yorum_passive));
                imgKamera.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_photo_passive));
            }

            imgNotEkle.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ActivitySiniflandirma activitySiniflandirma = (ActivitySiniflandirma) activity;
                    activitySiniflandirma.SoruyaNotGirisi(selectedData);
                }
            });

            imgSoruAciklamasi.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ActivitySiniflandirma activitySiniflandirma = (ActivitySiniflandirma) activity;
                    activitySiniflandirma.SoruAciklamasiniGoster(selectedData, position);
                }
            });

            imgKamera.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ActivitySiniflandirma activitySiniflandirma = (ActivitySiniflandirma) activity;
                    activitySiniflandirma.SoruyaFotografGirisi(selectedData);
                }
            });

            if(!StringHelper.IsStringValid(selectedData.getAciklama())){
                imgSoruAciklamasi.setVisibility(View.INVISIBLE);
            }
        }

        @Override
        public void onClick(View v) { }

    }
}
