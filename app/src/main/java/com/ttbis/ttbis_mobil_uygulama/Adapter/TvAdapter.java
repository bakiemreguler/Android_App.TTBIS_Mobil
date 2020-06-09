package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Build;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.RequiresApi;

import com.ttbis.ttbis_mobil_uygulama.ActivitySiniflandirma;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.List;

public class TvAdapter extends ArrayAdapter<Integer> {

    Activity context;
    List<Integer> alinacakDegerler;

    View rowView;
    LayoutInflater inflater;

    TextView txtBaslik;
    SoruDatabase soruDatabase;
    TextView currentCevapTextView = null;
    View globalView = null;
    int gorevDurumu;

    public TvAdapter(Activity context, List<Integer> alinacakDegerler, int gorevDurumu) {

        super(context, R.layout.test_layout, alinacakDegerler);

        this.context=context;
        this.alinacakDegerler = alinacakDegerler;
        this.soruDatabase = new SoruDatabase(context);
        this.gorevDurumu = gorevDurumu;

    }

    public View getView(int position, View view, ViewGroup parent) {

        inflater = context.getLayoutInflater();
        rowView = inflater.inflate(R.layout.test_layout, null, true);

        MyGridView myGridView = (MyGridView) parent;
        int sId = myGridView.getId();
        int cevapDegeri = (int) myGridView.getTag();

        txtBaslik = (TextView) rowView.findViewById(R.id.txtBaslik);
        txtBaslik.setText(String.valueOf(alinacakDegerler.get(position)));

        if(alinacakDegerler.get(position) == 0){
            RelativeLayout.LayoutParams params = (RelativeLayout.LayoutParams) txtBaslik.getLayoutParams();
            params.height = 90;
            params.width = 90;
            txtBaslik.setLayoutParams(params);

            if(cevapDegeri == 0)
                txtBaslik.setBackground(context.getResources().getDrawable(R.drawable.ic_cevap_sifir_aktif));
            else
                txtBaslik.setBackground(context.getResources().getDrawable(R.drawable.ic_cevap_sifir));

            txtBaslik.setText("");
        }

        if(alinacakDegerler.get(position) > 0 && alinacakDegerler.get(position) == cevapDegeri){
            txtBaslik.setBackground(context.getResources().getDrawable(R.drawable.background_cevap_buton_cevaplanmis));
            txtBaslik.setTextColor(context.getResources().getColor(R.color.colorWhite));

            if(gorevDurumu == Enums.durum_veriler_gonderildi){
                txtBaslik.setBackground(context.getResources().getDrawable(R.drawable.background_cevap_buton_cevaplanmis_pasif));
                txtBaslik.setTextColor(context.getResources().getColor(R.color.colorWhite));
            }

            currentCevapTextView = txtBaslik;
        }

        if(gorevDurumu != Enums.durum_veriler_gonderildi){
            txtBaslik.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ActivitySiniflandirma activitySiniflandirma = (ActivitySiniflandirma) context;
                    activitySiniflandirma.CevapKaydet(sId, alinacakDegerler.get(position));

                }
            });
        }

        return rowView;

    }

}
