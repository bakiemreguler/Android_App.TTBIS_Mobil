package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisBelgeSahibi;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.List;

public class AdapterSiniflandirmaOzetiSorular extends ArrayAdapter<String> {

    Activity context;
    List<String> stringList;

    TextView txtKategoriAdi;
    TextView txtSoruNo;
    TextView txtTebligNo;
    TextView txtPuan;

    View rowView;
    LayoutInflater inflater;

    public AdapterSiniflandirmaOzetiSorular(Activity context, List<String> stringList) {

        super(context, R.layout.list_layout_siniflandirma_ozeti_sorular, stringList);

        this.context=context;
        this.stringList = stringList;

    }

    @SuppressLint("ViewHolder")
    public View getView(int position, View view, ViewGroup parent) {

        try{
            inflater = context.getLayoutInflater();
            rowView = inflater.inflate(R.layout.list_layout_siniflandirma_ozeti_sorular, null, true);

            txtKategoriAdi = rowView.findViewById(R.id.txtKategoriAdi);
            txtSoruNo = rowView.findViewById(R.id.txtSoruNo);
            txtTebligNo = rowView.findViewById(R.id.txtTebligNo);
            txtPuan = rowView.findViewById(R.id.txtPuan);

            String stringB = stringList.get(position);

            String[] splitted = stringB.split("\\.");

            txtKategoriAdi.setText(splitted[0]);
            txtSoruNo.setText(splitted[1]);
            txtTebligNo.setText(splitted[2]);
            txtPuan.setText(splitted[3]);

            return rowView;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

}
