package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.List;

public class TvAdapter extends ArrayAdapter<Integer> {

    Activity context;
    List<Integer> alinacakDegerler;

    View rowView;
    LayoutInflater inflater;

    TextView txtBaslik;
    SoruDatabase soruDatabase;

    public TvAdapter(Activity context, List<Integer> alinacakDegerler) {

        super(context, R.layout.test_layout, alinacakDegerler);

        this.context=context;
        this.alinacakDegerler = alinacakDegerler;
        this.soruDatabase = new SoruDatabase(context);

    }

    public View getView(int position, View view, ViewGroup parent) {

        inflater = context.getLayoutInflater();
        rowView = inflater.inflate(R.layout.test_layout, null, true);

        MyGridView myGridView = (MyGridView) parent;
        int sId = myGridView.getId();
        Cevap cevap = soruDatabase.GetCevapBySoruId(sId);

        txtBaslik = (TextView) rowView.findViewById(R.id.txtBaslik);
        txtBaslik.setText(String.valueOf(alinacakDegerler.get(position)));

        int aaa = alinacakDegerler.get(position);
        if(alinacakDegerler.get(position) == 0){
            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) txtBaslik.getLayoutParams();
            params.height = 90;
            params.width = 90;
            txtBaslik.setLayoutParams(params);
            txtBaslik.setBackground(context.getResources().getDrawable(R.drawable.ic_cevap_sifir));
            txtBaslik.setText("");
        }

        if(cevap != null && alinacakDegerler.get(position) > 0 && alinacakDegerler.get(position) == cevap.getCevapDegeri()){
            txtBaslik.setBackground(context.getResources().getDrawable(R.drawable.background_cevap_buton_cevaplanmis));
        }

        txtBaslik.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                int puan = alinacakDegerler.get(position);

                Cevap mevcutCevap = soruDatabase.GetCevapBySoruId(sId);

                if(mevcutCevap == null){
                    Cevap yeniCevapBilgisi = new Cevap();
                    yeniCevapBilgisi.setCevapDegeri(puan);
                    yeniCevapBilgisi.setAciklama("");
                    yeniCevapBilgisi.setSoruId(sId);
                    soruDatabase.CevapEkle(yeniCevapBilgisi);
                }
                else{
                    mevcutCevap.setCevapDegeri(puan);
                    soruDatabase.UpdateCevap(mevcutCevap);
                }

                view.setBackground(context.getResources().getDrawable(R.drawable.background_cevap_buton_cevaplanmis));

            }
        });

        return rowView;

    }

}
