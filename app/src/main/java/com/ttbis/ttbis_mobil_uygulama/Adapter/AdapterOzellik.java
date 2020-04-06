package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;

import java.util.List;

public class AdapterOzellik extends ArrayAdapter<TesisOzellik> {

    Activity context;
    List<TesisOzellik> ozellikListesi;

    TextView txtOzellikTur;
    TextView txtOzellikAltTur;
    TextView txtOzellikSinif;
    ImageView imgOzellikSil;

    View rowView;
    LayoutInflater inflater;

    KodAlanlariDatabase kodAlanlariDatabase;
    TesisDatabase tesisDatabase;

    public AdapterOzellik(Activity context, List<TesisOzellik> ozellikListesi) {

        super(context, R.layout.list_layout_ozellik, ozellikListesi);

        this.context=context;
        this.ozellikListesi = ozellikListesi;

        kodAlanlariDatabase = new KodAlanlariDatabase(context);
        tesisDatabase = new TesisDatabase(context);

    }

    @SuppressLint("ViewHolder")
    public View getView(int position, View view, ViewGroup parent) {

        try{
            inflater = context.getLayoutInflater();
            rowView = inflater.inflate(R.layout.list_layout_ozellik, null, true);

            txtOzellikTur = (TextView) rowView.findViewById(R.id.txtOzellikTur);
            txtOzellikAltTur = (TextView) rowView.findViewById(R.id.txtOzellikAltTur);
            txtOzellikSinif = (TextView) rowView.findViewById(R.id.txtOzellikSinif);
            imgOzellikSil = (ImageView) rowView.findViewById(R.id.imgOzellikSil);

            TesisOzellik ozellik = ozellikListesi.get(position);

            if(ozellik.getTurId() > 0){
                txtOzellikTur.setText(WordUtils.capitalizeFully(kodAlanlariDatabase.GetKodAlanlariById(ozellik.getTurId()).getKodAlanlariAd()));
            }
            else{
                txtOzellikTur.setText("-");
            }

            if(ozellik.getAltTurId() > 0){
                txtOzellikAltTur.setText(WordUtils.capitalizeFully(kodAlanlariDatabase.GetKodAlanlariById(ozellik.getAltTurId()).getKodAlanlariAd()));
            }
            else{
                txtOzellikAltTur.setText("-");
            }

            if(ozellik.getSinifId() > 0){
                txtOzellikSinif.setText(WordUtils.capitalizeFully(kodAlanlariDatabase.GetKodAlanlariById(ozellik.getSinifId()).getKodAlanlariAd()));
            }
            else{
                txtOzellikSinif.setText("-");
            }

            imgOzellikSil.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    /*tesisDatabase.TesisOzellikSil(ozellik);
                    ozellikListesi.remove(position);
                    notifyDataSetChanged();*/
                }
            });

            return rowView;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

}
