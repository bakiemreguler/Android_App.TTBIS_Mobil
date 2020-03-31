package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.KapasiteDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.List;

public class AdapterSoruKapasite extends ArrayAdapter<TesisKapasite> {

    Activity context;
    List<TesisKapasite> kapasiteListesi;
    View rowView;
    LayoutInflater inflater;
    KodAlanlariDatabase kodAlanlariDatabase;
    Spinner spnKapasite;
    EditText edtBirim1;
    EditText edtBirim2;
    EditText edtPuan;

    public AdapterSoruKapasite(Activity context, List<TesisKapasite> kapasiteListesi) {

        super(context, R.layout.list_layout_soru_kapasite_bilgileri, kapasiteListesi);

        this.context=context;
        this.kapasiteListesi = kapasiteListesi;
        this.kodAlanlariDatabase = new KodAlanlariDatabase(context);

    }

    public View getView(int position, View view, ViewGroup parent) {

        inflater = context.getLayoutInflater();
        rowView = inflater.inflate(R.layout.list_layout_soru_kapasite_bilgileri, null, true);

        spnKapasite = rowView.findViewById(R.id.spnKapasite);
        edtBirim1 = rowView.findViewById(R.id.edtBirim1);
        edtBirim2 = rowView.findViewById(R.id.edtBirim2);
        edtPuan = rowView.findViewById(R.id.edtPuan);

        FillKapasiteSpinner();

        return rowView;

    }

    public void FillKapasiteSpinner(){

        try{
            List<KodAlanlari> kodAlanlariListesi = kodAlanlariDatabase.GetKodAlanlariByKategoriId(Enums.KOD_KATEGORI_KAPASITE_TURLERI);

            ArrayAdapter adapter = new ArrayAdapter(context, R.layout.layout_spinner_text, kodAlanlariListesi);
            adapter.setDropDownViewResource(R.layout.layout_spinner_dropdown);
            spnKapasite.setAdapter(adapter);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
        }

    }

}
