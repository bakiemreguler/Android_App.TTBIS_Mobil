package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.ttbis.ttbis_mobil_uygulama.ActivitySiniflandirmaOzeti;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterSiniflandirmaOzetiKunye;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.KunyeFarkDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.TesisKunyeDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisUygulamaVerileri;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;
import java.util.List;

public class FragmentSiniflandirmaOzetiKunye extends Fragment {

    ListView liste;
    View view;
    ViewGroup headerView;
    int tesisId;
    private TesisKunyeDTO tesisBelgeKunye;
    private TesisKunyeDTO tesisUygulamaKunye;
    private List<KunyeFarkDTO> farkListesi;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        try {
            view = inflater.inflate(R.layout.layout_fragment_siniflandirma_ozeti_kunye, container, false);
            liste = view.findViewById(R.id.listKarsilastirmaKunye);
            ActivitySiniflandirmaOzeti activity = (ActivitySiniflandirmaOzeti) getActivity();

            tesisId = activity.tesisId;
            TesisKunyeBilgileriniGetir();
            farkListesi  = tesisBelgeKunye.farklariBul(tesisUygulamaKunye);

            if (headerView == null) {
                headerView = (ViewGroup) getActivity().getLayoutInflater().inflate(R.layout.list_layout_siniflandirma_ozeti_kunye_header, liste, false);
                liste.addHeaderView(headerView);
            }
            AdapterSiniflandirmaOzetiKunye adapter = new AdapterSiniflandirmaOzetiKunye(getActivity(), farkListesi);
            liste.setAdapter(adapter);

            return view;
        } catch (Exception ex) {
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
            return null;
        }

    }

    private void TesisKunyeBilgileriniGetir() {
        TesisDatabase tesisDatabase = new TesisDatabase(getContext());
        List<TesisOzellik> tesisOzellikList = tesisDatabase.GetTesisOzellikListesiByTesisId(tesisId);
        tesisOzellikList.forEach(tesisOzellik -> {
            TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO tesisBelgeKunyeBilgisi = tesisDatabase.TesisBelgeKunyeBilgileriGetir(tesisId);
            TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO tesisUygulamaKunyeBilgisi = tesisDatabase.TesisUygulamaKunyeBilgileriGetir(tesisId);

            TesisUygulamaVerileri tesisUygulamaVerileri = tesisDatabase.TesisUygulamaVerileriGetir(tesisId);

            this.tesisUygulamaKunye = new TesisKunyeDTO(tesisUygulamaVerileri,tesisUygulamaKunyeBilgisi, getContext());
            this.tesisBelgeKunye = new TesisKunyeDTO(tesisBelgeKunyeBilgisi, getContext());
        });


    }
}
