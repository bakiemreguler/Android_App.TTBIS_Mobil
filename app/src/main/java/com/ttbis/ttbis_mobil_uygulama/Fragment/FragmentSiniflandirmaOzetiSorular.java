package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.ActivitySiniflandirmaOzeti;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterSiniflandirmaOzetiSorular;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.SoruOzetDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FragmentSiniflandirmaOzetiSorular extends Fragment {

    RecyclerView liste;
    View view;
    ViewGroup headerView;
    private List<SoruOzetDTO> sorular;
    private Map<String, List<SoruOzetDTO>> kategoriBazliSorular;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        try{
            view = inflater.inflate(R.layout.layout_fragment_siniflandirma_ozeti_sorular, container, false);
            liste = view.findViewById(R.id.listKarsilastirmaSorular);
            liste.setHasFixedSize(true);
            SorulariGetir();
            LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
            liste.setLayoutManager(layoutManager);

            AdapterSiniflandirmaOzetiSorular adapter = new AdapterSiniflandirmaOzetiSorular(getContext(), kategoriBazliSorular);
            liste.setAdapter(adapter);

            return view;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
            return null;
        }

    }

    private void SorulariGetir(){
        ActivitySiniflandirmaOzeti activity =(ActivitySiniflandirmaOzeti) getActivity();
        int tesisKoduId = activity.tesisKoduId;
        int formBilgileriId = activity.formBilgileriId;
        int ozellikId = activity.ozellikId;
        SoruDatabase soruDatabase = new SoruDatabase(getContext());
        sorular = soruDatabase.SoruOzetBilgileriGetir(SessionUser.kullaniciBilgisi.getKullaniciId(),tesisKoduId,formBilgileriId, ozellikId);
        this.kategoriBazliSorular = sorular.stream()
                .collect(Collectors.groupingBy(SoruOzetDTO::getKategori, LinkedHashMap::new, Collectors.toList()));

    }

}
