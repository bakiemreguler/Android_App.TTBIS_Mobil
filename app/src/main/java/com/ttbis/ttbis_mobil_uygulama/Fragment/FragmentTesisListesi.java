package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ListView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.ttbis.ttbis_mobil_uygulama.ActivitySiniflandirma;
import com.ttbis.ttbis_mobil_uygulama.ActivityTesisDetay;
import com.ttbis.ttbis_mobil_uygulama.ActivityTesisDetayYeni;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterTesisListesi;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.GorevDTO;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.List;

public class FragmentTesisListesi extends Fragment {

    View view;
    TesisDatabase tesisDatabase;
    ListView listTesisler;
    ViewGroup headerView;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        try{
            view = inflater.inflate(R.layout.layout_fragment_tesis_listesi, container, false);
            tesisDatabase = new TesisDatabase(getActivity().getApplicationContext());
            listTesisler = view.findViewById(R.id.listTesisler);

            TesisListele();

            listTesisler.setOnItemClickListener(new AdapterView.OnItemClickListener() {
                @Override
                public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {

                    GorevDTO selectedGorev = (GorevDTO) listTesisler.getItemAtPosition(i);
                    Intent intent = new Intent(getActivity().getApplicationContext(), ActivityTesisDetayYeni.class);
                    intent.putExtra("tesisKoduId", selectedGorev.TesisKoduId);
                    intent.putExtra("tesisId", selectedGorev.TesisId);
                    startActivity(intent);

                }
            });

            return view;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
            return null;
        }

    }

    private void TesisListele() {

        try{
            List<GorevDTO> gorevDTOList = tesisDatabase.SelectGorevDTOListesi();
            if(gorevDTOList != null && gorevDTOList.size() > 0){
                if(headerView == null){
                    headerView = (ViewGroup) getActivity().getLayoutInflater().inflate(R.layout.list_layout_tesis_listesi_header, listTesisler, false);
                    listTesisler.addHeaderView(headerView);
                }

                AdapterTesisListesi adapter = new AdapterTesisListesi(getActivity(), gorevDTOList);
                listTesisler.setAdapter(adapter);
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

}
