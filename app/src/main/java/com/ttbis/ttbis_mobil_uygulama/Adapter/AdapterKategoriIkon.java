package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.ActivitySiniflandirma;
import com.ttbis.ttbis_mobil_uygulama.Dto.KategoriDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.SharedPreferencesHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.List;

public class AdapterKategoriIkon extends RecyclerView.Adapter<AdapterKategoriIkon.MyViewHolder> {

    public List<KategoriDTO> kategoriListesi;
    LayoutInflater inflater;
    Context context;
    ActivitySiniflandirma activitySiniflandirma;
    float scale = 0f;

    public AdapterKategoriIkon(ActivitySiniflandirma activity, List<KategoriDTO> kategoriListesi) {
        inflater = LayoutInflater.from(activity.getApplicationContext());
        this.kategoriListesi = kategoriListesi;
        this.activitySiniflandirma = activity;
        this.context = activity.getApplicationContext();

        int secenek = SharedPreferencesHelper.GetTextSizePreference(context);
        Enums.YAZI_BOYUTLARI yaziBoyutu = Enums.YAZI_BOYUTLARI.valueOf(secenek);
        scale = yaziBoyutu.getFontSize();
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.list_layout_card_kategori_ikon, parent, false);
        MyViewHolder holder = new MyViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {

        KategoriDTO selectedKategori = kategoriListesi.get(position);
        holder.setData(selectedKategori, position, holder);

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

    class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        ImageView kategoriIkon;
        LinearLayout layoutTes;
        View rowView;

        public MyViewHolder(View itemView) {

            super(itemView);

            kategoriIkon = (ImageView) itemView.findViewById(R.id.imgKategoriIkonNew);
            layoutTes = (LinearLayout) itemView.findViewById(R.id.layoutTes);
            rowView = itemView;

            int widthIkon = 30;
            int heightIkon = 30;
            float newWidthIkon = (widthIkon / context.getResources().getDisplayMetrics().scaledDensity) * scale;
            float newHeightIkon = (heightIkon / context.getResources().getDisplayMetrics().scaledDensity) * scale;

            int newWidthDp = spToDp(newWidthIkon, context);
            int newHeightDp = spToDp(newHeightIkon, context);

            LinearLayout.LayoutParams layoutParamsIkonYeni = new LinearLayout.LayoutParams(newWidthDp,newHeightDp);
            kategoriIkon.setLayoutParams(layoutParamsIkonYeni);

        }

        public void setData(KategoriDTO selectedKategori, int position, MyViewHolder holder) {

            this.kategoriIkon.setImageDrawable(selectedKategori.ikon);

            /*try{
                this.layoutTes.setBackgroundColor(Color.parseColor(selectedKategori.renk));
            }
            catch (Exception ex){
                this.layoutTes.setBackgroundColor(context.getResources().getColor(R.color.colorGrayLight));
            }*/

            holder.rowView.setBackgroundColor(context.getResources().getColor(R.color.renkKategoriAcik));

            if(selectedKategori.kategoriId == -2){
                holder.rowView.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmamisSoruBaslik));
            }

            if(selectedKategori.kategoriId == -3){
                holder.rowView.setBackgroundColor(context.getResources().getColor(R.color.cevaplanmamisSoruBaslik));
            }

            rowView.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    activitySiniflandirma.KategoriyeGoreSoruGetir(selectedKategori, true);
                }
            });

        }

        @Override
        public void onClick(View v) {


        }


    }

}
