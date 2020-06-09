package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterBildirimler;
import com.ttbis.ttbis_mobil_uygulama.Database.BildirimDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Bildirim;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.List;

public class FragmentBildirimler extends FragmentBase {

    View view;
    BildirimDatabase bildirimDatabase;
    RecyclerView listBildirimler;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.layout_fragment_bildirimler, container, false);
        bildirimDatabase = new BildirimDatabase(getContext());
        listBildirimler = view.findViewById(R.id.listBildirimler);

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        listBildirimler.setLayoutManager(linearLayoutManager);

        BildirimleriListele();

        return view;

    }

    private void BildirimleriListele() {
        List<Bildirim> bildirimListesi = bildirimDatabase.SelectBildirimByKullaniciId();
        if(bildirimListesi != null && bildirimListesi.size() > 0){
            AdapterBildirimler adapterBildirimler = new AdapterBildirimler(getActivity(), bildirimListesi);
            listBildirimler.setAdapter(adapterBildirimler);
        }
    }

}
