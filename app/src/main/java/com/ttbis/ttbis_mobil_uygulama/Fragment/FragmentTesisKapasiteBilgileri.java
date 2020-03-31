package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.os.Bundle;
import android.text.Html;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.ttbis.ttbis_mobil_uygulama.ActivityTesisDetay;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterKapasiteListesi;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.KapasiteDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;

import java.util.List;

public class FragmentTesisKapasiteBilgileri extends Fragment {

    //region Tanımlamalar

    TesisDatabase tesisDatabase;
    ListView listKapasite;
    View view;
    ViewGroup headerView;
    TextView txtTesisAdiBaslik;
    Tesis tesisBilgisi;

    //endregion

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        try{
            view = inflater.inflate(R.layout.layout_fragment_tesis_kapasite_bilgileri, container, false);

            InitializeComponents();
            KapasiteListele();
            txtTesisAdiBaslik.setText(WordUtils.capitalizeFully(tesisBilgisi.getTesisAdi()) + " (" + tesisBilgisi.getBelgeNo() + ")");

            return view;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
            return null;
        }

    }

    private void InitializeComponents(){

        try{
            tesisDatabase = new TesisDatabase(getActivity().getApplicationContext());
            listKapasite = view.findViewById(R.id.listKapasite);
            txtTesisAdiBaslik = view.findViewById(R.id.txtTesisAdiBaslik);

            ActivityTesisDetay activityTesisDetay = (ActivityTesisDetay) getActivity();
            tesisBilgisi = activityTesisDetay.tesisBilgisi;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    private void KapasiteListele() {

        try{
            List<KapasiteDTO> kapasiteDTOList = tesisDatabase.GetKapasiteDTOByTesisId(tesisBilgisi.getTesisId());
            if(kapasiteDTOList != null && kapasiteDTOList.size() > 0){
                if(headerView == null){
                    headerView = (ViewGroup) getActivity().getLayoutInflater().inflate(R.layout.list_layout_kapasite_listesi_header, listKapasite, false);
                    listKapasite.addHeaderView(headerView);

                    if(tesisBilgisi.getDosyaTurId() != Enums.KOD_ALANLARI_DOSYA_TURU_KTIB){
                        TextView txtDurumHeader = headerView.findViewById(R.id.txtDurumHeader);
                        txtDurumHeader.setText("");
                    }
                }

                AdapterKapasiteListesi adapter = new AdapterKapasiteListesi(getActivity(), kapasiteDTOList);

                listKapasite.setAdapter(adapter);
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

}
