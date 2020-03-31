package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.text.Html;
import android.util.TypedValue;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class SoruAdapter extends RecyclerView.Adapter<SoruAdapter.MyViewHolder> {

    List<Soru> soruListesi;
    LayoutInflater inflater;
    Context context;
    Activity activity;
    SoruDatabase soruDatabase;
    TesisDatabase tesisDatabase;

    public SoruAdapter(Activity activity, List<Soru> soruListesi) {
        inflater = LayoutInflater.from(activity.getApplicationContext());
        this.soruListesi = soruListesi;
        this.activity = activity;
        this.context = activity.getApplicationContext();
        this.soruDatabase = new SoruDatabase(context);
        this.tesisDatabase = new TesisDatabase(context);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {

        Soru selectedProduct = soruListesi.get(position);
        holder.setData(selectedProduct, position, holder);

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

    class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        TextView txtSoruNumarasi;
        TextView txtSoruBaslik;
        TextView txtTebligNo;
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
            txtTebligNo = (TextView) itemView.findViewById(R.id.txtTebligNo);
            imgNotEkle = (ImageView) itemView.findViewById(R.id.imgNotEkle);
            imgSoruAciklamasi = (ImageView) itemView.findViewById(R.id.imgSoruAciklamasi);
            imgKamera = (ImageView) itemView.findViewById(R.id.imgKamera);
            layoutCevap = (RelativeLayout) itemView.findViewById(R.id.layoutCevap);
            rowView = itemView;

        }

        public void setData(Soru selectedData, int position, MyViewHolder holder) {
            this.txtSoruNumarasi.setText("S: " + String.valueOf(selectedData.getSira()));
            this.txtTebligNo.setText("Tebliğ Soru: " + String.valueOf(selectedData.getTebligNo()));
            this.txtSoruBaslik.setText(Html.fromHtml(selectedData.getSoruAdi()));

            if(selectedData.getSoruTipiId() != 2){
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

                for(int i=minDeger; i<=maxDeger; i=i+artisMiktari){
                    alinabilecekDegerler.add(i);
                }

                TvAdapter adapter = new TvAdapter(activity, alinabilecekDegerler);
                gridView.setAdapter(adapter);
                layoutCevap.addView(gridView, paramsGridView);
            }
            else{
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

            imgNotEkle.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    imgNotEkle.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_yorum_active));
                }
            });

            imgSoruAciklamasi.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    imgSoruAciklamasi.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_info_active));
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
        public void onClick(View v) {


        }


    }

}
