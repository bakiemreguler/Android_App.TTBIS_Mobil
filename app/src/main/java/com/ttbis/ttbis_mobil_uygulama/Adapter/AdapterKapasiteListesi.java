package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.ActivityTesisDetayYeni;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.KapasiteDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AdapterKapasiteListesi extends RecyclerView.Adapter<AdapterKapasiteListesi.MyViewHolder> {

    Activity context;
    List<KapasiteDTO> kapasiteListesi;
    String ozellikStr;

    View rowView;
    LayoutInflater inflater;

    private static final int TYPE_HEADER = 0;
    private static final int TYPE_ITEM = 1;

    public AdapterKapasiteListesi(Activity context, List<KapasiteDTO> kapasiteListesi, String ozellikStr) {

        inflater = LayoutInflater.from(context);

        this.context=context;
        this.kapasiteListesi = new ArrayList<>();

        this.kapasiteListesi.add(new KapasiteDTO());
        this.kapasiteListesi.addAll(kapasiteListesi);
        this.ozellikStr = ozellikStr;

    }

    @Override
    public void onBindViewHolder(MyViewHolder holder, int position) {
        KapasiteDTO kapasiteDTO = kapasiteListesi.get(position);

        if(holder.getItemViewType() == TYPE_ITEM)
            holder.setData(kapasiteDTO, position, holder);
        else
            holder.setDataHeader(kapasiteDTO, holder);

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
        return kapasiteListesi.get(position).KapasiteId;
    }

    @Override
    public MyViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        if (viewType == TYPE_ITEM) {
            View view = inflater.inflate(R.layout.list_layout_kapasite_listesi, parent, false);
            MyViewHolder holder = new MyViewHolder(view);
            return holder;
        } else {
            View view = inflater.inflate(R.layout.list_layout_kapasite_listesi_header, parent, false);
            MyViewHolder holder = new MyViewHolder(view);
            return holder;
        }

    }

    public class MyViewHolder extends RecyclerView.ViewHolder implements View.OnClickListener {

        View rowView;
        TextView txtKapasite;
        TextView txtDeger;
        TextView txtDurum;
        ImageView imgKapasiteIcon;

        LinearLayout layoutDurum;

        public MyViewHolder(View itemView) {

            super(itemView);

            rowView = itemView;
            txtKapasite = rowView.findViewById(R.id.txtKapasite);
            txtDeger = rowView.findViewById(R.id.txtDeger);
            txtDurum = rowView.findViewById(R.id.txtDurum);
            layoutDurum = rowView.findViewById(R.id.layoutDurum);
            imgKapasiteIcon = rowView.findViewById(R.id.imgKapasiteIcon);

        }

        public void setData(KapasiteDTO kapasiteDTO, int position, MyViewHolder holder) {

            txtKapasite.setText(WordUtils.capitalizeFully(kapasiteDTO.KapasiteBirimi));

            String degerler = "";
            if(kapasiteDTO.Deger1 > 0){
                degerler += "<b>" + String.valueOf(kapasiteDTO.Deger1) + "</b>" + " " + kapasiteDTO.Birim1 + ", ";
            }
            if(kapasiteDTO.Deger2 > 0){
                degerler += "<b>" + String.valueOf(kapasiteDTO.Deger2) + "</b>" + " " + kapasiteDTO.Birim2 + ", ";
            }
            if(kapasiteDTO.Deger3 > 0){
                degerler += "<b>" + String.valueOf(kapasiteDTO.Deger3) + "</b>" + " " + kapasiteDTO.Birim3 + ", ";
            }

            degerler = degerler.substring(0, degerler.lastIndexOf(" "));
            degerler = degerler.substring(0, degerler.lastIndexOf(","));
            txtDeger.setText(Html.fromHtml(degerler));

            if(StringHelper.IsStringValid(kapasiteDTO.Durum)){
                txtDurum.setText(kapasiteDTO.Durum);
                if(kapasiteDTO.DurumId == Enums.KOD_ALANLARI_KISMI_DURUM_ISLETMEDE){
                    txtDurum.setTextColor(context.getResources().getColor(R.color.colorPrimary));
                    imgKapasiteIcon.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_kapasite_primary));
                }
                else if(kapasiteDTO.DurumId == Enums.KOD_ALANLARI_KISMI_DURUM_YATIRIMDA){
                    txtDurum.setTextColor(context.getResources().getColor(R.color.colorInfoText));
                    imgKapasiteIcon.setImageDrawable(context.getResources().getDrawable(R.drawable.ic_kapasite_secondary));
                }
            }
            else{
                LinearLayout.LayoutParams params = (LinearLayout.LayoutParams) layoutDurum.getLayoutParams();
                params.weight = 0.0f;
                layoutDurum.setLayoutParams(params);
            }

        }

        public void setDataHeader(KapasiteDTO kapasiteDTO, MyViewHolder holder) {

            TextView txtKapasiteHeader = holder.itemView.findViewById(R.id.txtKapasiteHeader);
            txtKapasiteHeader.setText(ozellikStr);

        }

        @Override
        public void onClick(View v) { }

    }

}
