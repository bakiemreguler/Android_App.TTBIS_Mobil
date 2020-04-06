package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.ActivitySiniflandirma;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Helper.ItemMoveCallback;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;

import java.util.Collections;
import java.util.List;
import java.util.Random;

public class AdapterKategori extends RecyclerView.Adapter<AdapterKategori.MyViewHolder> implements ItemMoveCallback.ItemTouchHelperContract {

    List<KodAlanlari> kodAlanlariList;
    LayoutInflater inflater;
    Activity activity;
    Context context;

    public AdapterKategori(Activity activity, List<KodAlanlari> kodAlanlariList) {
        this.kodAlanlariList = kodAlanlariList;
        this.activity = activity;
        this.context = activity.getApplicationContext();
        inflater = LayoutInflater.from(context);
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = inflater.inflate(R.layout.list_layout_card_kategori, parent, false);
        MyViewHolder holder = new MyViewHolder(view);
        return holder;
    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        KodAlanlari selectedKodAlanlari = kodAlanlariList.get(position);
        holder.setData(selectedKodAlanlari, position, holder);

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                ActivitySiniflandirma activitySiniflandirma = (ActivitySiniflandirma) activity;
                activitySiniflandirma.KategoriyeGoreSoruGetir(selectedKodAlanlari, false);
            }
        });
    }

    @Override
    public int getItemCount() {
        return kodAlanlariList.size();
    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        TextView kategoriAdi, kategoriAciklama, kategoriAlinanPuan;
        View rowView;

        public MyViewHolder(View itemView) {

            super(itemView);

            kategoriAdi = (TextView) itemView.findViewById(R.id.txtKategoriAdi);
            kategoriAciklama = (TextView) itemView.findViewById(R.id.txtKategoriAciklamasi);
            kategoriAlinanPuan = (TextView) itemView.findViewById(R.id.txtAlinanPuan);
            rowView = itemView;

        }

        public void setData(KodAlanlari selectedKodAlanlari, int position, MyViewHolder holder) {

           /* Random randomAlinanPuan = new Random();
            int randomAlinanPuanSonuc = randomAlinanPuan.nextInt(100 - 10 + 1) + 10;

            Random randomCevaplananSayi = new Random();
            int randomCevaplananSayiSonuc = randomCevaplananSayi.nextInt(20 - 10 + 1) + 10;

            Random randomToplamSayi = new Random();
            int max = randomCevaplananSayiSonuc + 30;
            int randomToplamSayiSonuc = randomToplamSayi.nextInt(max - randomCevaplananSayiSonuc + 1) + randomCevaplananSayiSonuc;*/

            SoruDatabase soruDatabase = new SoruDatabase(context);
            ActivitySiniflandirma activitySiniflandirma = (ActivitySiniflandirma) activity;
            List<Soru> sorular = soruDatabase.SorulariGetirByKategoriId(selectedKodAlanlari.getKodAlanlariId(), activitySiniflandirma.formBilgileri.getFormBilgileriId());
            int toplamPuan = 0;
            int cevaplananSoruSayisi = 0;
            for(Soru soru:sorular){
                Cevap cevap = soruDatabase.GetCevapBySoruId(soru.getSoruId());
                if(cevap != null){
                    cevaplananSoruSayisi++;
                    toplamPuan += cevap.getCevapDegeri();
                }
            }

            this.kategoriAdi.setText(WordUtils.capitalizeFully(selectedKodAlanlari.getKodAlanlariAd()));
            this.kategoriAciklama.setText(String.valueOf(cevaplananSoruSayisi) + " / " + String.valueOf(sorular.size()) + " Soru Cevaplandı.");
            this.kategoriAlinanPuan.setText(String.valueOf(toplamPuan));

            holder.rowView.setBackgroundColor(Color.parseColor(selectedKodAlanlari.getEkKod()));

        }


        @Override
        public void onClick(View v) {


        }

    }

    @Override
    public void onRowMoved(int fromPosition, int toPosition) {
        if (fromPosition < toPosition) {
            for (int i = fromPosition; i < toPosition; i++) {
                Collections.swap(kodAlanlariList, i, i + 1);
            }
        } else {
            for (int i = fromPosition; i > toPosition; i--) {
                Collections.swap(kodAlanlariList, i, i - 1);
            }
        }
        notifyItemMoved(fromPosition, toPosition);
    }

    @Override
    public void onRowSelected(AdapterKategori.MyViewHolder myViewHolder) {
        temp = ((ColorDrawable)myViewHolder.rowView.getBackground()).getColor();
        myViewHolder.rowView.setBackgroundColor(Color.WHITE);
    }

    @Override
    public void onRowClear(AdapterKategori.MyViewHolder myViewHolder) {
        myViewHolder.rowView.setBackgroundColor(temp);
    }

    int temp;

}
