package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresApi;
import androidx.cardview.widget.CardView;
import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.ActivitySiniflandirma;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.KategoriDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.SoruDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ItemMoveCallback;
import com.ttbis.ttbis_mobil_uygulama.Helper.SharedPreferencesHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;

import java.util.Collections;
import java.util.List;
import java.util.Random;

public class AdapterKategori extends RecyclerView.Adapter<AdapterKategori.MyViewHolder> implements ItemMoveCallback.ItemTouchHelperContract {

    public List<KategoriDTO> kategoriListesi;
    LayoutInflater inflater;
    Activity activity;
    Context context;
    float scale = 0f;

    public AdapterKategori(Activity activity, List<KategoriDTO> kategoriListesi) {
        this.kategoriListesi = kategoriListesi;
        this.activity = activity;
        this.context = activity.getApplicationContext();
        inflater = LayoutInflater.from(context);

        int secenek = SharedPreferencesHelper.GetTextSizePreference(context);
        Enums.YAZI_BOYUTLARI yaziBoyutu = Enums.YAZI_BOYUTLARI.valueOf(secenek);
        scale = yaziBoyutu.getFontSize();
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.list_layout_card_kategori, parent, false);
        MyViewHolder holder = new MyViewHolder(view);
        return holder;
    }

    public KategoriDTO getItem(int position) {
        return kategoriListesi.get(position);
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        KategoriDTO selectedKategori = kategoriListesi.get(position);
        holder.setData(selectedKategori, position, holder);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onClick(View view) {
                ActivitySiniflandirma activitySiniflandirma = (ActivitySiniflandirma) activity;
                activitySiniflandirma.KategoriyeGoreSoruGetir(selectedKategori, false);
            }
        });

        holder.setIsRecyclable(false);
    }

    @Override
    public int getItemCount() {
        return kategoriListesi.size();
    }

    public static int dpToSp(float dp, Context context) {
        return (int) (dpToPx(dp, context) / context.getResources().getDisplayMetrics().scaledDensity);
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

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        TextView kategoriAdi, kategoriAciklama, kategoriAlinanPuan;
        ImageView ikonKategori;
        View rowView;
        LinearLayout layoutLogo;
        LinearLayout layoutBackgroundKategori;
        LinearLayout rowBGKategori;
        TextView txtIsaretle;
        CardView cardViewNot;

        public MyViewHolder(View itemView) {

            super(itemView);

            kategoriAdi = (TextView) itemView.findViewById(R.id.txtKategoriAdi);
            kategoriAciklama = (TextView) itemView.findViewById(R.id.txtKategoriAciklamasi);
            kategoriAlinanPuan = (TextView) itemView.findViewById(R.id.txtAlinanPuan);
            ikonKategori = (ImageView) itemView.findViewById(R.id.ikonKategori);
            layoutLogo = (LinearLayout) itemView.findViewById(R.id.layoutLogo);
            layoutBackgroundKategori = (LinearLayout) itemView.findViewById(R.id.layoutBackgroundKategori);
            rowBGKategori = (LinearLayout) itemView.findViewById(R.id.rowBGKategori);
            txtIsaretle = (TextView) itemView.findViewById(R.id.txtIsaretle);
            cardViewNot = (CardView) itemView.findViewById(R.id.cardViewNot);
            rowView = itemView;

            kategoriAciklama.setTextSize((kategoriAciklama.getTextSize() / context.getResources().getDisplayMetrics().scaledDensity) * scale);
            kategoriAdi.setTextSize((kategoriAdi.getTextSize() / context.getResources().getDisplayMetrics().scaledDensity) * scale);
            kategoriAlinanPuan.setTextSize((kategoriAlinanPuan.getTextSize() / context.getResources().getDisplayMetrics().scaledDensity) * scale);

            int widthIkon = 40;
            int heightIkon = 40;
            float newWidthIkon = (widthIkon / context.getResources().getDisplayMetrics().scaledDensity) * scale;
            float newHeightIkon = (heightIkon / context.getResources().getDisplayMetrics().scaledDensity) * scale;

            int newWidthDp = spToDp(newWidthIkon, context);
            int newHeightDp = spToDp(newHeightIkon, context);

            LinearLayout.LayoutParams layoutParamsIkonYeni = new LinearLayout.LayoutParams(newWidthDp,newHeightDp);
            ikonKategori.setLayoutParams(layoutParamsIkonYeni);
        }

        public void setData(KategoriDTO selectedKategori, int position, MyViewHolder holder) {

            ActivitySiniflandirma activitySiniflandirma = (ActivitySiniflandirma) activity;

            this.kategoriAdi.setText(WordUtils.capitalizeFully(selectedKategori.kategoriAd));
            this.kategoriAciklama.setText(String.valueOf(selectedKategori.cevaplananSoruSayisi) + " / " + String.valueOf(selectedKategori.toplamSoruSayisi) + " Soru Cevaplandı.");
            this.kategoriAlinanPuan.setText(String.valueOf(selectedKategori.puan));
            this.ikonKategori.setImageDrawable(selectedKategori.ikon);

            /*try{
                holder.rowView.setBackgroundColor(Color.parseColor(selectedKategori.renk));
            }
            catch (Exception ex){
                holder.rowView.setBackgroundColor(context.getResources().getColor(R.color.colorGrayLight));
            }*/

            if(selectedKategori.cevaplananSoruSayisi == selectedKategori.toplamSoruSayisi && selectedKategori.toplamSoruSayisi > 0){
                layoutBackgroundKategori.setBackgroundColor(context.getResources().getColor(R.color.renkKategoriKapali));
                rowBGKategori.setBackgroundColor(context.getResources().getColor(R.color.renkKategoriAcik));
                txtIsaretle.setText("Geri Al");
                txtIsaretle.setTextColor(context.getResources().getColor(R.color.renkKategoriBorder));
            }
            else{
                layoutBackgroundKategori.setBackgroundColor(context.getResources().getColor(R.color.renkKategoriAcik));
                rowBGKategori.setBackgroundColor(context.getResources().getColor(R.color.renkKategoriBorder));
                txtIsaretle.setText("Cevaplandı Yap");
                txtIsaretle.setTextColor(context.getResources().getColor(R.color.renkKategoriAcik));
            }

            if(selectedKategori.kategoriId == -2){
                this.kategoriAciklama.setText("TTBİS Karşılaştırma Sayfasında İşaretlediğiniz Soruları Burada Görebilirsiniz.");
                this.kategoriAlinanPuan.setText("");
                this.kategoriAdi.setTextColor(context.getResources().getColor(R.color.colorWhite));
                this.kategoriAciklama.setTextColor(context.getResources().getColor(R.color.colorWhite));
                layoutBackgroundKategori.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmamisSoruBaslik));
                cardViewNot.setCardBackgroundColor(context.getResources().getColor(R.color.cevaplanmamisSoruBaslikYeni));
            }

            if(selectedKategori.kategoriId == -3){
                this.kategoriAciklama.setText("Cevaplamadığınız Tüm Soruları Burada Görebilirsiniz.");
                this.kategoriAlinanPuan.setText("");
                this.kategoriAdi.setTextColor(context.getResources().getColor(R.color.colorWhite));
                this.kategoriAciklama.setTextColor(context.getResources().getColor(R.color.colorWhite));
                layoutBackgroundKategori.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmamisSoruBaslik));
                cardViewNot.setCardBackgroundColor(context.getResources().getColor(R.color.cevaplanmamisSoruBaslikYeni));
            }

        }


        @Override
        public void onClick(View v) {


        }

    }

    public KategoriDTO getItemAtPosition(int position){
        return kategoriListesi.get(position);
    }

    @Override
    public void onRowMoved(int fromPosition, int toPosition) {
        if (fromPosition < toPosition) {
            for (int i = fromPosition; i < toPosition; i++) {
                Collections.swap(kategoriListesi, i, i + 1);
            }
        } else {
            for (int i = fromPosition; i > toPosition; i--) {
                Collections.swap(kategoriListesi, i, i - 1);
            }
        }

        ActivitySiniflandirma activitySiniflandirma = (ActivitySiniflandirma) activity;
        activitySiniflandirma.KategoriSiraGuncelle(fromPosition, toPosition);
        notifyItemMoved(fromPosition, toPosition);
    }

    @Override
    public void onRowSelected(AdapterKategori.MyViewHolder myViewHolder) {
        temp = ((ColorDrawable)myViewHolder.layoutBackgroundKategori.getBackground()).getColor();
        myViewHolder.layoutBackgroundKategori.setBackgroundColor(Color.WHITE);
    }

    @Override
    public void onRowClear(AdapterKategori.MyViewHolder myViewHolder) {
        myViewHolder.layoutBackgroundKategori.setBackgroundColor(temp);
    }

    int temp;

}
