package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.ttbis.ttbis_mobil_uygulama.Dto.GorevDTO;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;

import java.util.List;

public class AdapterTesisListesi extends ArrayAdapter<GorevDTO> {

    Activity context;
    List<GorevDTO> gorevDTOListesi;

    TextView txtBelgeNo;
    TextView txtTesisAdi;
    TextView txtTesisIlIlce;
    TextView txtTurSinif;
    TextView txtDosyaTuru;
    TextView txtOncelikDurumu;
    TextView txtTesisKodu;

    View rowView;
    LayoutInflater inflater;

    public AdapterTesisListesi(Activity context, List<GorevDTO> gorevDTOListesi) {

        super(context, R.layout.list_layout_tesis_listesi, gorevDTOListesi);

        this.context=context;
        this.gorevDTOListesi = gorevDTOListesi;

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
            txtTesisKodu = (TextView) rowView.findViewById(R.id.txtTesisKodu);

            GorevDTO gorevDTO = gorevDTOListesi.get(position);

            txtBelgeNo.setText(gorevDTO.BelgeNo);

            if(gorevDTO.TesisKodu.length() == 9){
                txtTesisKodu.setText(gorevDTO.TesisKodu.substring(0,3) + " " + gorevDTO.TesisKodu.substring(3,6) + " " + gorevDTO.TesisKodu.substring(6,9));
            }
            else{
                txtTesisKodu.setText(gorevDTO.TesisKodu);
            }

            txtTesisAdi.setText(WordUtils.capitalizeFully(gorevDTO.TesisAdi));
            txtTurSinif.setText(WordUtils.capitalizeFully(gorevDTO.TurSinif));
            txtOncelikDurumu.setText(WordUtils.capitalizeFully(gorevDTO.getOncelikDurumu()));

            if(gorevDTO.DosyaTurId == Enums.KOD_ALANLARI_DOSYA_TURU_TIB)
                txtDosyaTuru.setText("TİB");
            else if(gorevDTO.DosyaTurId == Enums.KOD_ALANLARI_DOSYA_TURU_TYB)
                txtDosyaTuru.setText("TYB");
            else if(gorevDTO.DosyaTurId == Enums.KOD_ALANLARI_DOSYA_TURU_KTIB)
                txtDosyaTuru.setText("KTİB");

            if(StringHelper.IsStringValid(gorevDTO.Ilce))
                txtTesisIlIlce.setText(WordUtils.capitalizeFully(gorevDTO.Ilce) + " / " + WordUtils.capitalizeFully(gorevDTO.Il));
            else
                txtTesisIlIlce.setText(WordUtils.capitalizeFully(gorevDTO.Il));

            if(!gorevDTO.GorevAktifMi){
                txtBelgeNo.setTextColor(context.getResources().getColor(R.color.colorGrayBold));
                txtTesisAdi.setTextColor(context.getResources().getColor(R.color.colorGrayBold));
                txtDosyaTuru.setTextColor(context.getResources().getColor(R.color.colorGrayBold));
                txtOncelikDurumu.setTextColor(context.getResources().getColor(R.color.colorGrayBold));
                txtTurSinif.setTextColor(context.getResources().getColor(R.color.colorGrayBold));
                txtTesisIlIlce.setTextColor(context.getResources().getColor(R.color.colorGrayBold));
                txtTesisKodu.setTextColor(context.getResources().getColor(R.color.colorGrayBold));
            }

            return rowView;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

}
