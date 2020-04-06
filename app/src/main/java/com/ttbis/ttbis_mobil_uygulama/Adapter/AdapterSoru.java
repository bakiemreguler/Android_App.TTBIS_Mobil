package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.ActivitySiniflandirma;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ItemMoveCallback;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class AdapterSoru extends RecyclerView.Adapter<AdapterSoru.MyViewHolder> {

    //region Tanımlamalar

    List<Soru> soruListesi;
    LayoutInflater inflater;
    Context context;
    Activity activity;
    SoruDatabase soruDatabase;
    TesisDatabase tesisDatabase;

    //endregion

    //region Constructor

    public AdapterSoru(Activity activity, List<Soru> soruListesi) {
        inflater = LayoutInflater.from(activity.getApplicationContext());
        this.soruListesi = soruListesi;
        this.activity = activity;
        this.context = activity.getApplicationContext();
        this.soruDatabase = new SoruDatabase(context);
        this.tesisDatabase = new TesisDatabase(context);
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

                List<TesisKapasite> kapasiteBilgisi = tesisDatabase.GetKapasiteBilgisi(17);
                AdapterSoruKapasite adapter = new AdapterSoruKapasite(activity, kapasiteBilgisi);
                listView.setAdapter(adapter);
                GeneralHelper.SetListViewHeight(listView);

                if(listKapasiteHeader == null){
                    listKapasiteHeader = (ViewGroup) activity.getLayoutInflater().inflate(R.layout.list_layout_soru_kapasite_bilgileri_header, listKapasiteHeader, false);
                    ImageView img = listKapasiteHeader.findViewById(R.id.imgYeniKapasiteEkle);
                    img.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            kapasiteBilgisi.add(new TesisKapasite());
                            AdapterSoruKapasite adapter1 = new AdapterSoruKapasite(activity, kapasiteBilgisi);
                            listView.setAdapter(adapter1);
                            GeneralHelper.SetListViewHeight(listView);
                        }
                    });
                    listView.addHeaderView(listKapasiteHeader);
                }

                layoutCevap.addView(listView, paramsListView);
            }
            else if(soruTipiId == Enums.KOD_ALANLARI_SORU_TIPI_DIGER){

            }

            Cevap cevapBilgisi = soruDatabase.GetCevapBySoruId(selectedData.getSoruId());
            if(cevapBilgisi != null && !cevapBilgisi.getAciklama().isEmpty()){
                imgNotEkle.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_yorum_active));
            }
            else{
                imgNotEkle.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_yorum_passive));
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
                    imgKamera.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_photo_active));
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
