package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterSiniflandirmaOzetiSorular;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;
import java.util.List;

public class FragmentSiniflandirmaOzetiSorular extends Fragment {

    ListView liste;
    View view;
    ViewGroup headerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        try{
            view = inflater.inflate(R.layout.layout_fragment_siniflandirma_ozeti_sorular, container, false);
            liste = view.findViewById(R.id.listKarsilastirmaSorular);

            List<String> strings = new ArrayList<>();
            strings.add("Barlar.1.101.4");
            strings.add("Barlar.2.102.2");
            strings.add("Banyolar.3.103.3");
            strings.add("Banyolar.4.104.5");
            strings.add("Yatak Odaları.5.105.1");
            strings.add("Yatak Odaları.6.106.2");
            strings.add("Yatak Odaları.7.107.4");
            strings.add("Yatak Odaları.8.108.4");
            strings.add("Genel Tuvaletler.9.109.6");
            strings.add("Genel Tuvaletler.10.110.8");
            strings.add("Genel Tuvaletler.11.111.3");

            if(headerView == null){
                headerView = (ViewGroup) getActivity().getLayoutInflater().inflate(R.layout.list_layout_siniflandirma_ozeti_sorular_header, liste, false);
                liste.addHeaderView(headerView);
            }

            AdapterSiniflandirmaOzetiSorular adapter = new AdapterSiniflandirmaOzetiSorular(getActivity(), strings);
            liste.setAdapter(adapter);

            return view;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
            return null;
        }

    }

}
