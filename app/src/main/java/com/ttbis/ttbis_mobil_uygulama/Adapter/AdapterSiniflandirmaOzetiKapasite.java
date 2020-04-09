package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.List;

public class AdapterSiniflandirmaOzetiKapasite extends ArrayAdapter<String> {

    Activity context;
    List<String> stringList;

    TextView txtKapasiteAdi;
    TextView txtBelgeVerisi;
    TextView txtUygulamaVerisi;

    View rowView;
    LayoutInflater inflater;

    public AdapterSiniflandirmaOzetiKapasite(Activity context, List<String> stringList) {

        super(context, R.layout.list_layout_siniflandirma_ozeti_kapasite, stringList);

        this.context=context;
        this.stringList = stringList;

    }

    @SuppressLint("ViewHolder")
    public View getView(int position, View view, ViewGroup parent) {

        try{
            inflater = context.getLayoutInflater();
            rowView = inflater.inflate(R.layout.list_layout_siniflandirma_ozeti_kapasite, null, true);

            txtKapasiteAdi = rowView.findViewById(R.id.txtKapasiteAdi);
            txtBelgeVerisi = rowView.findViewById(R.id.txtBelgeVerisi);
            txtUygulamaVerisi = rowView.findViewById(R.id.txtUygulamaVerisi);

            String stringB = stringList.get(position);

            String[] splitted = stringB.split("\\.");

            txtKapasiteAdi.setText(splitted[0]);
            txtBelgeVerisi.setText(splitted[1]);
            txtUygulamaVerisi.setText(splitted[2]);

            return rowView;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }


}
