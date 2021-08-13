package com.ttbis.ttbis_mobil_uygulama.Adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;

import com.ttbis.ttbis_mobil_uygulama.Dto.KunyeFarkDTO;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;

import java.util.List;

public class AdapterSiniflandirmaOzetiKunye extends ArrayAdapter<KunyeFarkDTO> {

    Activity context;
    List<KunyeFarkDTO> farkList;

    TextView txtKunyeAdi;
    TextView txtBelgeVerisi;
    TextView txtUygulamaVerisi;

    View rowView;
    LayoutInflater inflater;

    public AdapterSiniflandirmaOzetiKunye(Activity context, List<KunyeFarkDTO> farkList) {
        super(context, R.layout.list_layout_siniflandirma_ozeti_kunye, farkList);
        this.context=context;
        this.farkList = farkList;

    }

    @SuppressLint("ViewHolder")
    public View getView(int position, View view, ViewGroup parent) {

        try{
            inflater = context.getLayoutInflater();
            rowView = inflater.inflate(R.layout.list_layout_siniflandirma_ozeti_kunye, null, true);

            txtKunyeAdi = rowView.findViewById(R.id.txtKunyeAdi);
            txtBelgeVerisi = rowView.findViewById(R.id.txtBelgeVerisi);
            txtUygulamaVerisi = rowView.findViewById(R.id.txtUygulamaVerisi);

            KunyeFarkDTO kunyeFarkDTO = farkList.get(position);



            txtKunyeAdi.setText(WordUtils.capitalizeFully(kunyeFarkDTO.getKunyeAdi().toUpperCase()));
            txtBelgeVerisi.setText(WordUtils.capitalizeFully(kunyeFarkDTO.getBelgede().toUpperCase()));
            txtUygulamaVerisi.setText(WordUtils.capitalizeFully(kunyeFarkDTO.getUygulamada().toUpperCase()));

            return rowView;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(context, ex);
            return null;
        }

    }

}
