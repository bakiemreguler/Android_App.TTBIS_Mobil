package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.KapasiteDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;

import java.util.List;

public class AdapterKapasiteListesi extends ArrayAdapter<KapasiteDTO > {

    Activity context;
    List<KapasiteDTO> kapasiteListesi;

    TextView txtKapasite;
    TextView txtDeger;
    TextView txtDurum;
    ImageView imgKapasiteIcon;

    LinearLayout layoutDurum;

    View rowView;
    LayoutInflater inflater;

    public AdapterKapasiteListesi(Activity context, List<KapasiteDTO> kapasiteListesi) {

        super(context, R.layout.list_layout_kapasite_listesi, kapasiteListesi);

        this.context=context;
        this.kapasiteListesi = kapasiteListesi;

    }

    public View getView(int position, View view, ViewGroup parent) {

        try{
            inflater = context.getLayoutInflater();
            rowView = inflater.inflate(R.layout.list_layout_kapasite_listesi, null, true);

            txtKapasite = (TextView) rowView.findViewById(R.id.txtKapasite);
            txtDeger = (TextView) rowView.findViewById(R.id.txtDeger);
            txtDurum = (TextView) rowView.findViewById(R.id.txtDurum);
            imgKapasiteIcon = (ImageView) rowView.findViewById(R.id.imgKapasiteIcon);
            layoutDurum = (LinearLayout) rowView.findViewById(R.id.layoutDurum);

            KapasiteDTO kapasiteDTO = kapasiteListesi.get(position);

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

            return rowView;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

}
