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
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisRuhsatBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;

import java.util.List;

public class AdapterRuhsatBilgisi extends ArrayAdapter<TesisRuhsatBilgileri> {

    Activity context;
    List<TesisRuhsatBilgileri> ruhsatBilgileriListesi;

    TextView txtRuhsatBilgisiAda;
    TextView txtRuhsatBilgisiPafta;
    TextView txtRuhsatBilgisiParsel;
    ImageView imgSil;

    View rowView;
    LayoutInflater inflater;

    TesisDatabase tesisDatabase;

    public AdapterRuhsatBilgisi(Activity context, List<TesisRuhsatBilgileri> ruhsatBilgileriListesi) {

        super(context, R.layout.list_layout_ruhsat_bilgileri, ruhsatBilgileriListesi);

        this.context=context;
        this.ruhsatBilgileriListesi = ruhsatBilgileriListesi;

        tesisDatabase = new TesisDatabase(context);
    }

    @SuppressLint("ViewHolder")
    public View getView(int position, View view, ViewGroup parent) {

        try{
            inflater = context.getLayoutInflater();
            rowView = inflater.inflate(R.layout.list_layout_ruhsat_bilgileri, null, true);

            txtRuhsatBilgisiAda = (TextView) rowView.findViewById(R.id.txtRuhsatBilgisiAda);
            txtRuhsatBilgisiPafta = (TextView) rowView.findViewById(R.id.txtRuhsatBilgisiPafta);
            txtRuhsatBilgisiParsel = (TextView) rowView.findViewById(R.id.txtRuhsatBilgisiParsel);
            imgSil = (ImageView) rowView.findViewById(R.id.imgRuhsatBilgisiSil);

            TesisRuhsatBilgileri ruhsatBilgileri = ruhsatBilgileriListesi.get(position);

            if(StringHelper.IsStringValid(ruhsatBilgileri.getAda())){
                txtRuhsatBilgisiAda.setText(WordUtils.capitalizeFully(ruhsatBilgileri.getAda()));
            }
            else{
                txtRuhsatBilgisiAda.setText("-");
            }

            if(StringHelper.IsStringValid(ruhsatBilgileri.getPafta())){
                txtRuhsatBilgisiPafta.setText(WordUtils.capitalizeFully(ruhsatBilgileri.getPafta()));
            }
            else{
                txtRuhsatBilgisiPafta.setText("-");
            }

            if(StringHelper.IsStringValid(ruhsatBilgileri.getParsel())){
                txtRuhsatBilgisiParsel.setText(WordUtils.capitalizeFully(ruhsatBilgileri.getParsel()));
            }
            else{
                txtRuhsatBilgisiParsel.setText("-");
            }

            imgSil.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    /*tesisDatabase.TesisRuhsatBilgileriSil(ruhsatBilgileri);
                    ruhsatBilgileriListesi.remove(position);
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
