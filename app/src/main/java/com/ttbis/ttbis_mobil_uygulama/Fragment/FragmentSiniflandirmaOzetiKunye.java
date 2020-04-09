package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterSiniflandirmaOzetiKunye;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterSiniflandirmaOzetiSorular;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;
import java.util.List;

public class FragmentSiniflandirmaOzetiKunye extends Fragment {

    ListView liste;
    View view;
    ViewGroup headerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        try{
            view = inflater.inflate(R.layout.layout_fragment_siniflandirma_ozeti_kunye, container, false);
            liste = view.findViewById(R.id.listKarsilastirmaKunye);

            List<String> strings = new ArrayList<>();
            strings.add("Tesis Adı.Örnek Otel.Örnek Yeni Otel");
            strings.add("İl.Ankara.Karabük");
            strings.add("İlçe.Etimesgut.Safranbolu");
            strings.add("Adres.Şehit Osman Avcı Mah No:4.Bağlarbaşı Mahallesi No:2");

            if(headerView == null){
                headerView = (ViewGroup) getActivity().getLayoutInflater().inflate(R.layout.list_layout_siniflandirma_ozeti_kunye_header, liste, false);
                liste.addHeaderView(headerView);
            }

            AdapterSiniflandirmaOzetiKunye adapter = new AdapterSiniflandirmaOzetiKunye(getActivity(), strings);
            liste.setAdapter(adapter);

            return view;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
            return null;
        }

    }

}
