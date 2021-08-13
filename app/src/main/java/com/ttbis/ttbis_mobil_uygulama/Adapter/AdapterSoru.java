package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.text.Html;
import android.text.Layout;
import android.util.TypedValue;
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
import com.ttbis.ttbis_mobil_uygulama.Helper.SharedPreferencesHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class AdapterSoru extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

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
    float scale = 0f;

    private static final int FOOTER_VIEW = 1;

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

        int secenek = SharedPreferencesHelper.GetTextSizePreference(context);
        Enums.YAZI_BOYUTLARI yaziBoyutu = Enums.YAZI_BOYUTLARI.valueOf(secenek);
        scale = yaziBoyutu.getFontSize();
    }

    //endregion

    //region Override Metotlar

    @RequiresApi(api = Build.VERSION_CODES.N)
    @Override
    public void onBindViewHolder(RecyclerView.ViewHolder holder, int position) {

        if(holder instanceof MyViewHolder){
            SoruDTO selectedSoru = soruListesi.get(position);
            MyViewHolder viewHolder = (MyViewHolder) holder;
            viewHolder.setData(selectedSoru, position, viewHolder);
            viewHolder.setIsRecyclable(false);
        }
        else if(holder instanceof FooterViewHolder)
        {
            FooterViewHolder viewHolder = (FooterViewHolder) holder;
            viewHolder.setData();
        }
    }

    @Override
    public int getItemCount() {
        return soruListesi.size() + 1;
    }

    @Override
    public int getItemViewType(int position) {
        if (position == soruListesi.size()) {
            return FOOTER_VIEW;
        }

        return super.getItemViewType(position);
    }


    @Override
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View v;

        if (viewType == FOOTER_VIEW) {
            v = LayoutInflater.from(context).inflate(R.layout.list_layout_card_soru_footer, parent, false);
            FooterViewHolder vh = new FooterViewHolder(v);
            return vh;
        }

        v = LayoutInflater.from(context).inflate(R.layout.list_layout_card_soru, parent, false);
        MyViewHolder vh = new MyViewHolder(v);
        return vh;
    }

    //endregion

    public SoruDTO getItem(int position) {
        return soruListesi.get(position);
    }

    public static int dpToPx(float dp, Context context) {
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, dp, context.getResources().getDisplayMetrics());
    }

    public static int spToPx(float sp, Context context) {
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_SP, sp, context.getResources().getDisplayMetrics());
    }

    public static int spToDp(float sp, Context context) {
        return (int) (spToPx(sp, context) * context.getResources().getDisplayMetrics().scaledDensity);
    }

    public void KapasiteSorulariniGoster(SoruDTO selectedData){
        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
            if(selectedData.listKapasiteTablosu.getHeight() == 0){
                RelativeLayout.LayoutParams paramsListView = new RelativeLayout.LayoutParams(
                        RelativeLayout.LayoutParams.MATCH_PARENT,
                        RelativeLayout.LayoutParams.WRAP_CONTENT);
                selectedData.listKapasiteTablosu.setLayoutParams(paramsListView);
            }
        }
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
        RelativeLayout rltNotEkle;
        RelativeLayout rltSoruAciklamasi;
        RelativeLayout rltKamera;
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
            rltNotEkle = (RelativeLayout) itemView.findViewById(R.id.rltNotEkle);
            rltKamera = (RelativeLayout) itemView.findViewById(R.id.rltKamera);
            rltSoruAciklamasi = (RelativeLayout) itemView.findViewById(R.id.rltSoruAciklamasi);
            txtAciklama = (TextView) itemView.findViewById(R.id.txtAciklama);
            rowView = itemView;
            rowBG = (LinearLayout) itemView.findViewById(R.id.rowBG);
            imgIsaretle = (ImageView) itemView.findViewById(R.id.imgIsaretle);
            txtIsaretle = (TextView) itemView.findViewById(R.id.txtIsaretle);

            txtSoruNumarasi.setTextSize((txtSoruNumarasi.getTextSize() / context.getResources().getDisplayMetrics().scaledDensity) * scale);
            txtSoruBaslik.setTextSize((txtSoruBaslik.getTextSize() / context.getResources().getDisplayMetrics().scaledDensity) * scale);
            txtAciklama.setTextSize((txtAciklama.getTextSize() / context.getResources().getDisplayMetrics().scaledDensity) * scale);

            int widthIkon = 30;
            int heightIkon = 30;
            float newWidthIkon = (widthIkon / context.getResources().getDisplayMetrics().scaledDensity) * scale;
            float newHeightIkon = (heightIkon / context.getResources().getDisplayMetrics().scaledDensity) * scale;
            int newWidthDp = spToDp(newWidthIkon, context);
            int newHeightDp = spToDp(newHeightIkon, context);

            RelativeLayout.LayoutParams layoutParamsIkonNot = (RelativeLayout.LayoutParams) imgNotEkle.getLayoutParams();
            RelativeLayout.LayoutParams layoutParamsIkonSoru = (RelativeLayout.LayoutParams) imgSoruAciklamasi.getLayoutParams();
            RelativeLayout.LayoutParams layoutParamsIkonKamera = (RelativeLayout.LayoutParams) imgKamera.getLayoutParams();

            layoutParamsIkonNot.width = newWidthDp;
            layoutParamsIkonNot.height = newWidthDp;
            layoutParamsIkonSoru.width = newWidthDp;
            layoutParamsIkonSoru.height = newHeightDp;
            layoutParamsIkonKamera.width = newWidthDp;
            layoutParamsIkonKamera.height = newHeightDp;

            imgNotEkle.setLayoutParams(layoutParamsIkonNot);
            imgSoruAciklamasi.setLayoutParams(layoutParamsIkonSoru);
            imgKamera.setLayoutParams(layoutParamsIkonKamera);
        }

        public void setData(SoruDTO selectedData, int position, MyViewHolder holder) {

            this.txtSoruNumarasi.setText(String.valueOf(selectedData.sira));
            this.txtSoruBaslik.setText(Html.fromHtml(selectedData.soruAdi));

            imgNotEkle.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_yorum_passive));
            imgKamera.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_photo_passive));

            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
                imgNotEkle.setVisibility(View.VISIBLE);
                imgKamera.setVisibility(View.VISIBLE);
            }
            else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
                imgNotEkle.setVisibility(View.INVISIBLE);
                imgKamera.setVisibility(View.INVISIBLE);
                rltNotEkle.setVisibility(View.INVISIBLE);
                rltKamera.setVisibility(View.INVISIBLE);
            }

            int soruTipiId = selectedData.soruTipiId;
            if(soruTipiId == Enums.KOD_ALANLARI_SORU_TIPI_COKTAN_SECMELI){

                if(selectedData.gridCevapTablosu.getParent() != null) {
                    ((ViewGroup)selectedData.gridCevapTablosu.getParent()).removeView(selectedData.gridCevapTablosu);
                }
                layoutCevap.addView(selectedData.gridCevapTablosu);

                this.imgIsaretle.setVisibility(View.VISIBLE);
                this.txtIsaretle.setVisibility(View.VISIBLE);

            }
            else if(soruTipiId == Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE){
                this.txtSoruNumarasi.setText("Kapasite Bilgisi");

                this.txtSoruBaslik.setText(Html.fromHtml("<b>" + WordUtils.capitalizeFully(selectedData.soruAdi) + "</b><br>" + selectedData.belgeKapasitesi.replaceAll(", $", "") + "<br><b>Kapasite eklemek veya düzenlemek için dokununuz.</b>"));

                if(selectedData.belgeKapasitesi.isEmpty()){
                    this.txtSoruBaslik.setText(Html.fromHtml("Belge Kapasitesi Mevcut Değil." + "<br><b>Kapasite eklemek veya düzenlemek için dokununuz.</b>"));
                    if(!selectedData.soruAdi.isEmpty())
                        this.txtSoruBaslik.setText(Html.fromHtml("<b>" + WordUtils.capitalizeFully(selectedData.soruAdi) + "</b><br>Belge Kapasitesi Mevcut Değil." + "<br><b>Kapasite eklemek veya düzenlemek için dokununuz.</b>"));
                }

                if(selectedData.listKapasiteTablosu.getParent() != null) {
                    ((ViewGroup)selectedData.listKapasiteTablosu.getParent()).removeView(selectedData.listKapasiteTablosu);
                }

                layoutCevap.addView(selectedData.listKapasiteTablosu);

                if(selectedData.soruGorunumu != Enums.SORU_GORUNUMLERI.PASIF){
                    layoutSoru.setOnClickListener(new View.OnClickListener() {
                        @Override
                        public void onClick(View view) {
                            KapasiteSorulariToogle(selectedData);
                        }
                    });
                }

                this.imgIsaretle.setVisibility(View.GONE);
                this.txtIsaretle.setVisibility(View.GONE);

                if(!selectedData.soruAdi.isEmpty()){
                    this.imgNotEkle.setVisibility(View.INVISIBLE);
                    this.imgKamera.setVisibility(View.INVISIBLE);
                }

            }

            if(!StringHelper.IsStringValid(selectedData.aciklama)){
                imgSoruAciklamasi.setVisibility(View.INVISIBLE);
                rltSoruAciklamasi.setVisibility(View.INVISIBLE);
            }
            else{
                txtAciklama.setText(Html.fromHtml(selectedData.aciklama));
            }

            if(selectedData.soruGorunumu == Enums.SORU_GORUNUMLERI.CEVAPLANMIS){

                layoutAciklama.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmisSoruTopMenuYeni));
                txtSoruNumarasi.setBackground(context.getResources().getDrawable(R.drawable.background_soru_numarasi_cevaplanmis));
                txtSoruNumarasi.setTextColor(context.getResources().getColor(R.color.cevaplanmisSoruBaslikYeni));
                rowView.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmisSoruBaslikYeni));
                layoutCevap.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmisSoruArkaplanYeni));
                layoutSoru.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmisSoruArkaplanYeni));
                layoutTop.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmisSoruTopMenuYeni));

                if(selectedData.cevapBilgisi.getCevapDegeri() < 0){
                    rowBG.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmamisSoruBaslikYeni));
                    txtIsaretle.setText("Geri Al");
                    imgIsaretle.setImageDrawable(context.getDrawable(R.drawable.ic_swipe_geri_al));
                }

                rltNotEkle.setBackground(context.getResources().getDrawable(R.drawable.background_soru_numarasi_cevaplanmis));
                imgNotEkle.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_yorum_active));
                rltKamera.setBackground(context.getResources().getDrawable(R.drawable.background_soru_numarasi_cevaplanmis));
                imgKamera.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_photo_active));
                rltSoruAciklamasi.setBackground(context.getResources().getDrawable(R.drawable.background_soru_numarasi_cevaplanmis));
                imgSoruAciklamasi.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_info_active));

                if(selectedData.cevapBilgisi.getAciklama() != null && !selectedData.cevapBilgisi.getAciklama().isEmpty()){
                    imgNotEkle.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_yorum_active_isaretli));
                    rltNotEkle.setBackground(context.getResources().getDrawable(R.drawable.background_soru_numarasi_cevaplanmis_isaretli));
                }

                if(selectedData.fotograflar !=null && selectedData.fotograflar.size() > 0){
                    imgKamera.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_photo_active_isaretli));
                    rltKamera.setBackground(context.getResources().getDrawable(R.drawable.background_soru_numarasi_cevaplanmis_isaretli));
                }

            }
            else if(selectedData.soruGorunumu == Enums.SORU_GORUNUMLERI.CEVAPLANMAMIS){
                layoutAciklama.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmamisSoruTopMenuYeni));
                txtSoruNumarasi.setBackground(context.getResources().getDrawable(R.drawable.background_soru_numarasi_cevaplanmamis));
                txtSoruNumarasi.setTextColor(context.getResources().getColor(R.color.cevaplanmamisSoruBaslikYeni));
                rowView.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmamisSoruBaslikYeni));
                layoutCevap.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmamisSoruArkaplanYeni));
                layoutSoru.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmamisSoruArkaplanYeni));
                layoutTop.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmamisSoruTopMenuYeni));

                rowBG.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmisSoruBaslikYeni));
                txtIsaretle.setText("Cevaplandı");
                imgIsaretle.setImageDrawable(context.getDrawable(R.drawable.ic_swipe_cevaplandi));

                rltNotEkle.setBackground(context.getResources().getDrawable(R.drawable.background_soru_numarasi_cevaplanmamis));
                imgNotEkle.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_yorum_passive));
                rltKamera.setBackground(context.getResources().getDrawable(R.drawable.background_soru_numarasi_cevaplanmamis));
                imgKamera.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_photo_passive));
                rltSoruAciklamasi.setBackground(context.getResources().getDrawable(R.drawable.background_soru_numarasi_cevaplanmamis));
                imgSoruAciklamasi.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_info_passive));
            }
            else if(selectedData.soruGorunumu == Enums.SORU_GORUNUMLERI.PASIF){
                layoutAciklama.setBackgroundColor(context.getResources().getColor(R.color.pasifSoruTopMenuYeni));
                txtSoruNumarasi.setBackgroundColor(context.getResources().getColor(R.color.pasifSoruTopMenuYeni));
                txtSoruNumarasi.setTextColor(context.getResources().getColor(R.color.pasifSoruAcikYeni));
                rowView.setBackgroundColor(context.getResources().getColor(R.color.pasifSoruBaslikYeni));
                layoutCevap.setBackgroundColor(context.getResources().getColor(R.color.pasifSoruArkaplanYeni));
                layoutSoru.setBackgroundColor(context.getResources().getColor(R.color.pasifSoruArkaplanYeni));
                layoutTop.setBackgroundColor(context.getResources().getColor(R.color.pasifSoruTopMenuYeni));

                imgNotEkle.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_yorum_passive));
                imgKamera.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_soru_photo_passive));
                rowBG.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmisSoruBaslik));
                txtIsaretle.setText("Cevaplandı");
                imgIsaretle.setImageDrawable(context.getDrawable(R.drawable.ic_swipe_cevaplandi));

                imgNotEkle.setVisibility(View.INVISIBLE);
                imgKamera.setVisibility(View.INVISIBLE);
                imgSoruAciklamasi.setVisibility(View.INVISIBLE);
                rltNotEkle.setVisibility(View.INVISIBLE);
                rltKamera.setVisibility(View.INVISIBLE);
                rltSoruAciklamasi.setVisibility(View.INVISIBLE);
                this.imgIsaretle.setVisibility(View.GONE);
                this.txtIsaretle.setVisibility(View.GONE);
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

        }

        @Override
        public void onClick(View v) { }

        public void KapasiteSorulariToogle(SoruDTO selectedData){
            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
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
        }

    }

    public class FooterViewHolder extends RecyclerView.ViewHolder {

        TextView txtAciklamaFooter;

        public FooterViewHolder(View itemView) {
            super(itemView);
            txtAciklamaFooter = itemView.findViewById(R.id.txtAciklamaFooter);
        }

        public void setData(){
            if(soruListesi.size() == 0){
                txtAciklamaFooter.setText("Bu Kategoriye Ait Çoktan Seçmeli Soru Bulunmamaktadır.");
            }
            else{
                txtAciklamaFooter.setText("Bu Kategorideki Soruları Tamamladınız. Cevaplarınızı Kontrol Ediniz.");
            }
        }

    }
}
