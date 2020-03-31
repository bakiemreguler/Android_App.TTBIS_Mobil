package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.ttbis.ttbis_mobil_uygulama.Dto.TesisDTO;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;

import java.util.List;

public class AdapterTesisListesi extends ArrayAdapter<TesisDTO> {

    Activity context;
    List<TesisDTO> tesisListesi;

    TextView txtBelgeNo;
    TextView txtTesisAdi;
    TextView txtTesisIlIlce;
    TextView txtTurSinif;
    TextView txtDosyaTuru;
    TextView txtOncelikDurumu;

    View rowView;
    LayoutInflater inflater;

    public AdapterTesisListesi(Activity context, List<TesisDTO> tesisListesi) {

        super(context, R.layout.list_layout_tesis_listesi, tesisListesi);

        this.context=context;
        this.tesisListesi = tesisListesi;

    }

    public View getView(int position, View view, ViewGroup parent) {

        try{
            inflater = context.getLayoutInflater();
            rowView = inflater.inflate(R.layout.list_layout_tesis_listesi, null, true);

            txtBelgeNo = (TextView) rowView.findViewById(R.id.txtBelgeNo);
            txtTesisAdi = (TextView) rowView.findViewById(R.id.txtTesisAdi);
            txtTesisIlIlce = (TextView) rowView.findViewById(R.id.txtTesisIlIlce);
            txtTurSinif = (TextView) rowView.findViewById(R.id.txtTurSinif);
            txtDosyaTuru = (TextView) rowView.findViewById(R.id.txtDosyaTuru);
            txtOncelikDurumu = (TextView) rowView.findViewById(R.id.txtOncelikDurumu);

            TesisDTO tesisDTO = tesisListesi.get(position);

            txtBelgeNo.setText(tesisDTO.BelgeNo);
            txtTesisAdi.setText(WordUtils.capitalizeFully(tesisDTO.TesisAdi));
            txtTurSinif.setText(WordUtils.capitalizeFully(tesisDTO.TurSinif));

            if(tesisDTO.DosyaTurId == Enums.KOD_ALANLARI_DOSYA_TURU_TIB)
                txtDosyaTuru.setText("TİB");
            else if(tesisDTO.DosyaTurId == Enums.KOD_ALANLARI_DOSYA_TURU_TYB)
                txtDosyaTuru.setText("TYB");
            else if(tesisDTO.DosyaTurId == Enums.KOD_ALANLARI_DOSYA_TURU_KTIB)
                txtDosyaTuru.setText("KTİB");

            if(StringHelper.IsStringValid(tesisDTO.Ilce))
                txtTesisIlIlce.setText(WordUtils.capitalizeFully(tesisDTO.Ilce) + " / " + WordUtils.capitalizeFully(tesisDTO.Il));
            else
                txtTesisIlIlce.setText(WordUtils.capitalizeFully(tesisDTO.Il));

            return rowView;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

}
