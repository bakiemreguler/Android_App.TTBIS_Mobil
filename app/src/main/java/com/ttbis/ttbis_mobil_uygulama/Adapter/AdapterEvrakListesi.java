package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.ttbis.ttbis_mobil_uygulama.Dto.EvrakDTO;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class AdapterEvrakListesi extends ArrayAdapter<EvrakDTO> {

    Activity context;
    List<EvrakDTO> evrakListesi;

    TextView txtTarih;
    TextView txtSayi;
    TextView txtEvrakTipi;

    View rowView;
    LayoutInflater inflater;

    public AdapterEvrakListesi(Activity context, List<EvrakDTO> evrakListesi) {

        super(context, R.layout.list_layout_dosya_arsivi, evrakListesi);

        this.context=context;
        this.evrakListesi = evrakListesi;

    }

    public View getView(int position, View view, ViewGroup parent) {

        try{
            inflater = context.getLayoutInflater();
            rowView = inflater.inflate(R.layout.list_layout_dosya_arsivi, null, true);

            txtTarih = (TextView) rowView.findViewById(R.id.txtTarih);
            txtSayi = (TextView) rowView.findViewById(R.id.txtSayi);
            txtEvrakTipi = (TextView) rowView.findViewById(R.id.txtEvrakTipi);

            EvrakDTO evrakDTO = evrakListesi.get(position);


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

            return rowView;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }
    }

}
