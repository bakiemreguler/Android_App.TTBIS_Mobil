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
            currentCevapTextView = txtBaslik;
        }

        txtBaslik.setOnClickListener(new View.OnClickListener() {
            @RequiresApi(api = Build.VERSION_CODES.N)
            @Override
            public void onClick(View view) {

                /*globalView = view;
                modelCevap mc = new modelCevap();

                mc.pos = position;
                mc.sId = sId;

                new CevapKaydetTask().execute(mc);*/

                ActivitySiniflandirma activitySiniflandirma = (ActivitySiniflandirma) context;
                activitySiniflandirma.CevapKaydet(sId, alinacakDegerler.get(position));

            }
        });

        return rowView;

    }

    class modelCevap{
        public int sId;
        public int pos;
    }

    class CevapKaydetTask extends AsyncTask<modelCevap, Void, Void>{
        @RequiresApi(api = Build.VERSION_CODES.N)
        @Override
        protected void onPreExecute() {
            if(currentCevapTextView != null){
                currentCevapTextView.setBackground(context.getResources().getDrawable(R.drawable.background_cevap_buton));
                currentCevapTextView.setTextColor(context.getResources().getColor(R.color.colorBlack));
            }

            ((TextView)globalView).setBackground(context.getResources().getDrawable(R.drawable.background_cevap_buton_cevaplanmis));
            ((TextView)globalView).setTextColor(context.getResources().getColor(R.color.colorWhite));

            currentCevapTextView = (TextView) globalView;
        }

        @RequiresApi(api = Build.VERSION_CODES.N)
        @Override
        protected void onPostExecute(Void aVoid) {
            globalView = null;
            ActivitySiniflandirma activitySiniflandirma = (ActivitySiniflandirma) context;
            activitySiniflandirma.CevapSonrasiAciklamayiGizle();
            //activitySiniflandirma.GuncelleKategoriVerileri();
        }

        @Override
        protected Void doInBackground(modelCevap... modelCevaps) {

            modelCevap mc = modelCevaps[0];
            int puan = alinacakDegerler.get(mc.pos);

            Cevap mevcutCevap = soruDatabase.GetCevapBySoruId(mc.sId);

            if(mevcutCevap == null){
                Cevap yeniCevapBilgisi = new Cevap();
                yeniCevapBilgisi.setCevapDegeri(puan);
                yeniCevapBilgisi.setAciklama("");
                yeniCevapBilgisi.setSoruId(mc.sId);
                soruDatabase.CevapEkle(yeniCevapBilgisi);
            }
            else{
                if(mevcutCevap.getCevapDegeri() == puan){
                    if(mevcutCevap.getAciklama() == null || mevcutCevap.getAciklama().isEmpty())
                        soruDatabase.DeleteCevap(mevcutCevap);
                    else{
                        mevcutCevap.setCevapDegeri(0);
                        soruDatabase.UpdateCevap(mevcutCevap);
                    }
                }
                else{
                    mevcutCevap.setCevapDegeri(puan);
                    soruDatabase.UpdateCevap(mevcutCevap);
                }
            }

            return null;
        }
    }

}
