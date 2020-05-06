package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.Html;
import android.text.Layout;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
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
import com.ttbis.ttbis_mobil_uygulama.Dto.SoruDTO;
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

    public List<SoruDTO> soruListesi;
    List<Soru> kapasiteSorulari;
    LayoutInflater inflater;
    Context context;
    ActivitySiniflandirma activity;

    SoruDatabase soruDatabase;
    FormDatabase formDatabase;
    KodAlanlariDatabase kodAlanlariDatabase;
    TesisDatabase tesisDatabase;

    //endregion

    //region Constructor

    public AdapterSoru(Activity activity, List<SoruDTO> soruListesi) {
        inflater = LayoutInflater.from(activity.getApplicationContext());
        this.soruListesi = soruListesi;
        this.activity = (ActivitySiniflandirma) activity;
        this.context = activity.getApplicationContext();

        soruDatabase = new SoruDatabase(context);
        formDatabase = new FormDatabase(context);
        kodAlanlariDatabase = new KodAlanlariDatabase(context);
        tesisDatabase = new TesisDatabase(context);
    }

    //endregion

    //region Override Metotlar

    @RequiresApi(api = Build.VERSION_CODES.N)
    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        SoruDTO selectedSoru = soruListesi.get(position);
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

    public SoruDTO getItem(int position) {
        return soruListesi.get(position);
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        TextView txtSoruNumarasi;
        TextView txtSoruBaslik;
        ImageView imgNotEkle;
        ImageView imgSoruAciklamasi;
        ImageView imgKamera;
        RelativeLayout layoutCevap;
        RelativeLayout layoutSoru;
        RelativeLayout layoutTop;
        RelativeLayout layoutAciklama;
        View rowView;
        ViewGroup listKapasiteHeader;
        LinearLayout rowBG;
        ImageView imgIsaretle;
        TextView txtIsaretle;
        TextView txtAciklama;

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
            layoutSoru = (RelativeLayout) itemView.findViewById(R.id.layoutSoru);
            layoutTop = (RelativeLayout) itemView.findViewById(R.id.layoutTop);
            layoutAciklama = (RelativeLayout) itemView.findViewById(R.id.layoutAciklama);
            txtAciklama = (TextView) itemView.findViewById(R.id.txtAciklama);
            rowView = itemView;
            rowBG = (LinearLayout) itemView.findViewById(R.id.rowBG);
            imgIsaretle = (ImageView) itemView.findViewById(R.id.imgIsaretle);
            txtIsaretle = (TextView) itemView.findViewById(R.id.txtIsaretle);

        }

        @RequiresApi(api = Build.VERSION_CODES.N)
        public void setData(SoruDTO selectedData, int position, MyViewHolder holder) {

            this.txtSoruNumarasi.setText(String.valueOf(selectedData.sira));
            this.txtSoruBaslik.setText(Html.fromHtml(selectedData.soruAdi));

            imgNotEkle.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_yorum_passive));
            imgKamera.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_photo_passive));

            int soruTipiId = selectedData.soruTipiId;
            if(soruTipiId == Enums.KOD_ALANLARI_SORU_TIPI_COKTAN_SECMELI){

                if(selectedData.gridCevapTablosu.getParent() != null) {
                    ((ViewGroup)selectedData.gridCevapTablosu.getParent()).removeView(selectedData.gridCevapTablosu);
                }
                layoutCevap.addView(selectedData.gridCevapTablosu);

            }
            else if(soruTipiId == Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE){
                this.txtSoruNumarasi.setText("Kapasite Bilgisi");
                this.txtSoruBaslik.setText(Html.fromHtml(selectedData.belgeKapasitesi.replaceAll(", $", "")));

                if(selectedData.belgeKapasitesi.isEmpty()){
                    this.txtSoruBaslik.setText("Belge Kapasitesi Mevcut Değil.");
                }

                if(selectedData.listKapasiteTablosu.getParent() != null) {
                    ((ViewGroup)selectedData.listKapasiteTablosu.getParent()).removeView(selectedData.listKapasiteTablosu);
                }

                layoutCevap.addView(selectedData.listKapasiteTablosu);

                layoutSoru.setOnClickListener(new View.OnClickListener() {
                    @Override
                    public void onClick(View view) {

                        if(selectedData.listKapasiteTablosu.getHeight() == 0){
                            RelativeLayout.LayoutParams paramsListView = new RelativeLayout.LayoutParams(
                                    RelativeLayout.LayoutParams.MATCH_PARENT,
                                    RelativeLayout.LayoutParams.WRAP_CONTENT);
                            selectedData.listKapasiteTablosu.setLayoutParams(paramsListView);
                        }
                        else{
                            RelativeLayout.LayoutParams paramsListView = new RelativeLayout.LayoutParams(
                                    RelativeLayout.LayoutParams.MATCH_PARENT,
                                    0);
                            selectedData.listKapasiteTablosu.setLayoutParams(paramsListView);
                        }

                    }
                });
            }

            if(selectedData.soruGorunumu == Enums.SORU_GORUNUMLERI.CEVAPLANMIS){

                layoutAciklama.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmisSoruTopMenu));
                txtSoruNumarasi.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmisSoruBaslik));
                rowView.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmisSoruBaslik));
                layoutCevap.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmisSoruArkaplan));
                layoutSoru.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmisSoruArkaplan));
                layoutTop.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmisSoruTopMenu));

                if(selectedData.cevapBilgisi.getCevapDegeri() < 0){
                    rowBG.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmamisSoruBaslik));
                    txtIsaretle.setText("Geri Al");
                    imgIsaretle.setImageDrawable(context.getDrawable(R.drawable.ic_swipe_geri_al));
                }

                if(selectedData.cevapBilgisi.getAciklama() != null && !selectedData.cevapBilgisi.getAciklama().isEmpty())
                    imgNotEkle.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_yorum_active));

                if(selectedData.fotograflar !=null && selectedData.fotograflar.size() > 0)
                    imgKamera.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_photo_active));

            }
            else if(selectedData.soruGorunumu == Enums.SORU_GORUNUMLERI.CEVAPLANMAMIS){
                layoutAciklama.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmamisSoruTopMenu));
                txtSoruNumarasi.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmamisSoruBaslik));
                rowView.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmamisSoruBaslik));
                layoutCevap.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmamisSoruArkaplan));
                layoutSoru.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmamisSoruArkaplan));
                layoutTop.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmamisSoruTopMenu));

                imgNotEkle.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_yorum_passive));
                imgKamera.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_photo_passive));
                rowBG.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmisSoruBaslik));
                txtIsaretle.setText("Cevaplandı");
                imgIsaretle.setImageDrawable(context.getDrawable(R.drawable.ic_swipe_cevaplandi));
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

                    activity.AciklamayiGizle(position);

                    if(layoutAciklama.getVisibility() == View.VISIBLE){
                        layoutAciklama.setVisibility(View.GONE);
                    }
                    else{
                        layoutAciklama.setVisibility(View.VISIBLE);
                        activity.SetAktifAciklamaPosition(position);
                    }

                }
            });

            imgKamera.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ActivitySiniflandirma activitySiniflandirma = (ActivitySiniflandirma) activity;
                    activitySiniflandirma.SoruyaFotografGirisi(selectedData);
                }
            });

            if(!StringHelper.IsStringValid(selectedData.aciklama)){
                imgSoruAciklamasi.setVisibility(View.INVISIBLE);
            }
            else{
                txtAciklama.setText(Html.fromHtml(selectedData.aciklama));
            }

        }

        @Override
        public void onClick(View v) { }

    }
}
