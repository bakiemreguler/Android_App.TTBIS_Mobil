package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterSiniflandirmaOzetiKapasite;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterSiniflandirmaOzetiSorular;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;

import java.util.ArrayList;
import java.util.List;

public class FragmentSiniflandirmaOzetiKapasite extends Fragment {

    ListView liste;
    View view;
    ViewGroup headerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        try{
            view = inflater.inflate(R.layout.layout_fragment_siniflandirma_ozeti_kapasite, container, false);
            liste = view.findViewById(R.id.listKarsilastirmaKapasite);

            List<String> strings = new ArrayList<>();
            strings.add("Standart Oda.4 Adet (5 Yatak).6 Adet (4 Yatak)");
            strings.add("Süit Oda.5 Adet (5 Yatak).4 Adet (5 Yatak)");
            strings.add("Açık Yemek Alanı.2 Adet (125 Kişilik).1 Adet (140 Kişilik)");
            strings.add("Bar Salonu.3 Adet (115 Kişilik).2 Adet (130 Kişilik)");
            strings.add("Çocuk Oyun Havuzu.2 Adet.1 Adet");

            if(headerView == null){
                headerView = (ViewGroup) getActivity().getLayoutInflater().inflate(R.layout.list_layout_siniflandirma_ozeti_kapasite_header, liste, false);
                liste.addHeaderView(headerView);
            }

            AdapterSiniflandirmaOzetiKapasite adapter = new AdapterSiniflandirmaOzetiKapasite(getActivity(), strings);
            liste.setAdapter(adapter);

            return view;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
            return null;
        }

    }

}
