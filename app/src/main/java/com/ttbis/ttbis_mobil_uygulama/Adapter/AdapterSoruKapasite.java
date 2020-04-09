package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.media.Image;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.RequiresApi;

import com.ttbis.ttbis_mobil_uygulama.Database.FormDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.KapasiteDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Entity.SoruKapasite;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class AdapterSoruKapasite extends ArrayAdapter<TesisKapasite> {

    Activity context;
    List<Soru> kapasiteSorulari;
    View rowView;
    LayoutInflater inflater;
    KodAlanlariDatabase kodAlanlariDatabase;
    Spinner spnKapasite;
    EditText edtBirim1;
    EditText edtBirim2;
    EditText edtPuan;
    ImageView imgKapasiteSil;
    String birim1;
    String birim2;
    List<TesisKapasite> kapasiteListesi;

    List<SoruKapasite> soruKapasiteListesi = new ArrayList<>();
    List<KodAlanlari> kodAlanlariKapasiteListesi = new ArrayList<>();

    @RequiresApi(api = Build.VERSION_CODES.N)
    public AdapterSoruKapasite(Activity context, List<TesisKapasite> kapasiteListesi, String birim1, String birim2, List<Soru> kapasiteSorulari) {

        super(context, R.layout.list_layout_soru_kapasite_bilgileri, kapasiteListesi);

        this.context=context;
        this.kapasiteSorulari = kapasiteSorulari;
        this.kodAlanlariDatabase = new KodAlanlariDatabase(context);
        this.birim1 = birim1;
        this.birim2 = birim2;
        this.kapasiteListesi = kapasiteListesi;

        for(Soru soru:kapasiteSorulari){
            FormDatabase formDatabase = new FormDatabase(context.getApplicationContext());
            SoruKapasite soruKapasite = formDatabase.SelectSoruKapasiteBilgileri(soru.getSoruId());
            soruKapasiteListesi.add(soruKapasite);
            kodAlanlariKapasiteListesi.add(kodAlanlariDatabase.GetKodAlanlariById(soruKapasite.getKapasiteId()));
        }

    }

    public View getView(int position, View view, ViewGroup parent) {

        inflater = context.getLayoutInflater();
        rowView = inflater.inflate(R.layout.list_layout_soru_kapasite_bilgileri, null, true);

        spnKapasite = rowView.findViewById(R.id.spnKapasite);
        edtBirim1 = rowView.findViewById(R.id.edtBirim1);
        edtBirim2 = rowView.findViewById(R.id.edtBirim2);
        edtPuan = rowView.findViewById(R.id.edtPuan);
        imgKapasiteSil = rowView.findViewById(R.id.imgKapasiteSil);

        edtBirim1.setHint(birim1);
        edtBirim2.setHint(birim2);

        TesisKapasite tk = kapasiteListesi.get(position);

        if(tk.getDeger1() > 0){
            edtBirim1.setText(String.valueOf(tk.getDeger1()));
        }
        if(tk.getDeger2() > 0){
            edtBirim2.setText(String.valueOf(tk.getDeger2()));
        }

        FillKapasiteSpinner(tk);

        imgKapasiteSil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                kapasiteListesi.remove(tk);
                notifyDataSetChanged();
                ListView lw = (ListView) parent;
                GeneralHelper.SetListViewHeight(lw);
            }
        });


        return rowView;

    }

    public void FillKapasiteSpinner(TesisKapasite tk){

        try{
            ArrayAdapter adapter = new ArrayAdapter(context, R.layout.layout_spinner_text, kodAlanlariKapasiteListesi);
            adapter.setDropDownViewResource(R.layout.layout_spinner_dropdown);
            spnKapasite.setAdapter(adapter);

            for(int i=0; i<spnKapasite.getCount(); i++){
                KodAlanlari itemKodAlanlari = (KodAlanlari) spnKapasite.getItemAtPosition(i);
                if(itemKodAlanlari.getKodAlanlariId() == tk.getKapasiteBirimId()){
                    spnKapasite.setSelection(i);
                    break;
                }
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
        }

    }

}
