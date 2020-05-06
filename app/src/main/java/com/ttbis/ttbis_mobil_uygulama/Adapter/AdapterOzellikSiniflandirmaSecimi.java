package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.LinearLayout;
import android.widget.TextView;

import com.ttbis.ttbis_mobil_uygulama.ActivityTesisDetayYeni;
import com.ttbis.ttbis_mobil_uygulama.Dto.KunyeFarkDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.List;

public class AdapterOzellikSiniflandirmaSecimi extends ArrayAdapter<TesisOzellik> {

    Activity context;
    List<TesisOzellik> ozellikListesi;

    TextView txtOzellikAdi;
    LinearLayout layoutOzellik;

    View rowView;
    LayoutInflater inflater;

    public AdapterOzellikSiniflandirmaSecimi(Activity context, List<TesisOzellik> ozellikListesi) {
        super(context, R.layout.list_layout_bilesik_tesis_secimi, ozellikListesi);
        this.context=context;
        this.ozellikListesi = ozellikListesi;
    }

    @SuppressLint("ViewHolder")
    public View getView(int position, View view, ViewGroup parent) {

        try{
            inflater = context.getLayoutInflater();
            rowView = inflater.inflate(R.layout.list_layout_bilesik_tesis_secimi, null, true);

            txtOzellikAdi = rowView.findViewById(R.id.txtOzellikAdi);
            layoutOzellik = rowView.findViewById(R.id.layoutOzellik);

            TesisOzellik ozellik = ozellikListesi.get(position);

            txtOzellikAdi.setText(StringHelper.TesisOzellikStringAl(ozellik, context.getApplicationContext()) + " Sınıflandırması");

            layoutOzellik.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    ActivityTesisDetayYeni activityTesisDetayYeni = (ActivityTesisDetayYeni) context;
                    activityTesisDetayYeni.SiniflandirmayaGitBilesikTesis(ozellik);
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
