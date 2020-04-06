package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;

import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisMalSahibi;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;

import java.util.List;

public class AdapterMalSahibi extends ArrayAdapter<TesisMalSahibi> {

    Activity context;
    List<TesisMalSahibi> malSahibiListesi;

    TextView txtMalSahibiAdi;
    ImageView imgSil;

    View rowView;
    LayoutInflater inflater;

    TesisDatabase tesisDatabase;

    public AdapterMalSahibi(Activity context, List<TesisMalSahibi> malSahibiListesi) {

        super(context, R.layout.list_layout_mal_sahibi, malSahibiListesi);

        this.context=context;
        this.malSahibiListesi = malSahibiListesi;

        tesisDatabase = new TesisDatabase(context);

    }

    @SuppressLint("ViewHolder")
    public View getView(int position, View view, ViewGroup parent) {

        try{
            inflater = context.getLayoutInflater();
            rowView = inflater.inflate(R.layout.list_layout_mal_sahibi, null, true);

            txtMalSahibiAdi = (TextView) rowView.findViewById(R.id.txtMalSahibiAdi);
            imgSil = (ImageView) rowView.findViewById(R.id.imgMalSahibiSil);

            TesisMalSahibi malSahibi = malSahibiListesi.get(position);

            if(StringHelper.IsStringValid(malSahibi.getMalSahibiAdi())){
                txtMalSahibiAdi.setText(WordUtils.capitalizeFully(malSahibi.getMalSahibiAdi()));
            }
            else{
                txtMalSahibiAdi.setText("-");
            }

            imgSil.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    /*tesisDatabase.TesisMalSahibiSil(malSahibi);
                    malSahibiListesi.remove(position);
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
