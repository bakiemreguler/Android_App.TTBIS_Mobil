package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.TextView;

import com.ttbis.ttbis_mobil_uygulama.Dto.EvrakDTO;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;

import java.util.ArrayList;
import java.util.List;

public class AdapterIndirilebilirEvrakListesi extends ArrayAdapter<EvrakDTO> {

    Activity context;
    List<EvrakDTO> evrakListesi;

    LayoutInflater inflater;

    public AdapterIndirilebilirEvrakListesi(Activity context, List<EvrakDTO> evrakListesi) {

        super(context, R.layout.list_layout_indirilebilir_dosya_arsivi, evrakListesi);

        this.context=context;
        this.evrakListesi = evrakListesi;
        inflater = LayoutInflater.from(context);

    }

    public View getView(int position, View view, ViewGroup parent) {

        try{
            EvrakDTO evrakDTO = this.getItem(position);

            TextView txtTarih;
            TextView txtSayi;
            TextView txtEvrakTipi;
            CheckBox chkSecenek;

            if (view == null) {
                view = inflater.inflate(R.layout.list_layout_indirilebilir_dosya_arsivi, null);

                txtTarih = (TextView) view.findViewById( R.id.txtTarih );
                txtSayi = (TextView) view.findViewById( R.id.txtSayi );
                txtEvrakTipi = (TextView) view.findViewById( R.id.txtEvrakTipi );
                chkSecenek = (CheckBox) view.findViewById( R.id.chkSecenek );

                view.setTag( new EvrakViewHolder(txtTarih, txtSayi, txtEvrakTipi, chkSecenek) );

                chkSecenek.setOnClickListener( new View.OnClickListener() {
                    public void onClick(View v) {
                        CheckBox cb = (CheckBox) v ;
                        EvrakDTO evrakDTO = (EvrakDTO) cb.getTag();
                        evrakDTO.setChecked( cb.isChecked() );
                    }
                });
            }
            else {
                EvrakViewHolder viewHolder = (EvrakViewHolder) view.getTag();
                chkSecenek = viewHolder.getChkSecenek();
                txtTarih = viewHolder.getTxtTarih();
                txtSayi = viewHolder.getTxtSayi();
                txtEvrakTipi = viewHolder.getTxtEvrakTipi();
            }

            chkSecenek.setTag(evrakDTO);

            chkSecenek.setChecked(evrakDTO.isChecked());
            if(StringHelper.IsStringValid(evrakDTO.Sayi)){
                txtSayi.setText(evrakDTO.Sayi);
            }
            else{
                txtSayi.setText("Sayı Bilgisi Yok");
            }

            if(StringHelper.IsStringValid(evrakDTO.Tarih)){
                txtTarih.setText(StringHelper.FormatDateForList(evrakDTO.Tarih, context));
            }
            else{
                txtTarih.setText("Tarih Bilgisi Yok");
            }

            txtEvrakTipi.setText(evrakDTO.EvrakTipi);

            return view;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

    public static class EvrakViewHolder {
        private CheckBox chkSecenek;
        private TextView txtTarih;
        private TextView txtSayi;
        private TextView txtEvrakTipi;
        public EvrakViewHolder() {}
        public EvrakViewHolder( TextView txtTarih, TextView txtSayi, TextView txtEvrakTipi, CheckBox chkSecenek ) {
            this.chkSecenek = chkSecenek;
            this.txtTarih = txtTarih;
            this.txtSayi = txtSayi;
            this.txtEvrakTipi = txtEvrakTipi;
        }

        public CheckBox getChkSecenek() {
            return chkSecenek;
        }

        public void setChkSecenek(CheckBox chkSecenek) {
            this.chkSecenek = chkSecenek;
        }

        public TextView getTxtTarih() {
            return txtTarih;
        }

        public void setTxtTarih(TextView txtTarih) {
            this.txtTarih = txtTarih;
        }

        public TextView getTxtSayi() {
            return txtSayi;
        }

        public void setTxtSayi(TextView txtSayi) {
            this.txtSayi = txtSayi;
        }

        public TextView getTxtEvrakTipi() {
            return txtEvrakTipi;
        }

        public void setTxtEvrakTipi(TextView txtEvrakTipi) {
            this.txtEvrakTipi = txtEvrakTipi;
        }
    }

    public Object onRetainCustomNonConfigurationInstance () {
        return evrakListesi;
    }

}
