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
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisBelgeSahibi;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;

import java.util.List;

/**
 * Belge Sahiplerini Listelemek İçin Kullanılan Adaptör Sınıfıdır.
 */

public class AdapterBelgeSahibi extends ArrayAdapter<TesisBelgeSahibi> {

    //region Tanımlamalar

    Activity context;
    List<TesisBelgeSahibi> belgeSahibiListesi;

    TextView txtBelgeSahibiAdi;
    TextView txtBelgeSahibiTcVkn;
    TextView txtBelgeSahibiVergiDairesi;
    ImageView imgSil;

    View rowView;
    LayoutInflater inflater;

    TesisDatabase tesisDatabase;

    //endregion

    public AdapterBelgeSahibi(Activity context, List<TesisBelgeSahibi> belgeSahibiListesi) {

        super(context, R.layout.list_layout_belge_sahibi, belgeSahibiListesi);

        this.context=context;
        this.belgeSahibiListesi = belgeSahibiListesi;

        tesisDatabase = new TesisDatabase(context);

    }

    public void InitializeComponents(){
        inflater = context.getLayoutInflater();
        rowView = inflater.inflate(R.layout.list_layout_belge_sahibi, null, true);

        txtBelgeSahibiAdi = (TextView) rowView.findViewById(R.id.txtBelgeSahibiAdi);
        txtBelgeSahibiTcVkn = (TextView) rowView.findViewById(R.id.txtBelgeSahibiTcVkn);
        txtBelgeSahibiVergiDairesi = (TextView) rowView.findViewById(R.id.txtBelgeSahibiVergiDairesi);
        imgSil = (ImageView) rowView.findViewById(R.id.imgBelgeSahibiSil);
    }

    public void BelgeSahibiAdiDoldur(TesisBelgeSahibi belgeSahibi){
        if(StringHelper.IsStringValid(belgeSahibi.getBelgeSahibiAdi())){
            txtBelgeSahibiAdi.setText(WordUtils.capitalizeFully(belgeSahibi.getBelgeSahibiAdi()));
        }
        else{
            txtBelgeSahibiAdi.setText("-");
        }
    }

    public void BelgeSahibiKimlikBilgisiDoldur(TesisBelgeSahibi belgeSahibi){
        if(StringHelper.IsStringValid(belgeSahibi.getBelgeSahibiVkn())){
            txtBelgeSahibiTcVkn.setText(WordUtils.capitalizeFully(belgeSahibi.getBelgeSahibiVkn()));
        }
        else if(StringHelper.IsStringValid(belgeSahibi.getBelgeSahibiTc())){
            txtBelgeSahibiTcVkn.setText(WordUtils.capitalizeFully(belgeSahibi.getBelgeSahibiTc()));
        }
        else{
            txtBelgeSahibiTcVkn.setText("-");
        }
    }

    public void BelgeSahibiVergiDairesiDoldur(TesisBelgeSahibi belgeSahibi){
        if(StringHelper.IsStringValid(belgeSahibi.getVergiDairesi())){
            txtBelgeSahibiVergiDairesi.setText(WordUtils.capitalizeFully(belgeSahibi.getVergiDairesi()));
        }
        else{
            txtBelgeSahibiVergiDairesi.setText("-");
        }
    }

    @SuppressLint("ViewHolder")
    public View getView(int position, View view, ViewGroup parent) {

        try{
            InitializeComponents();

            TesisBelgeSahibi belgeSahibi = belgeSahibiListesi.get(position);

            BelgeSahibiAdiDoldur(belgeSahibi);
            BelgeSahibiKimlikBilgisiDoldur(belgeSahibi);
            BelgeSahibiVergiDairesiDoldur(belgeSahibi);

            //region Belge Sahibi Sil Butonu

            imgSil.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    /*tesisDatabase.TesisBelgeSahibiSil(belgeSahibi);
                    belgeSahibiListesi.remove(position);
                    notifyDataSetChanged();*/
                }
            });

            //endregion

            return rowView;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

}
