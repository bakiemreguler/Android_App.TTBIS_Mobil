package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterButunNotlar;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.GorevDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.NotDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Model;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FragmentButunNotlar extends FragmentBase {
    RecyclerView rvList;
    AdapterButunNotlar adapter;

    private List<GorevDTO> tesisList;
    private Map<Integer, List<NotDTO>> notlar;
    private TesisDatabase tesisDatabase;


    @Override
    public void onCreate(@Nullable Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);


    }

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.layout_fragment_notlar, container, false);

        rvList = view.findViewById(R.id.list);
        adapter = new AdapterButunNotlar(getActivity());
        SoruDatabase soruDatabase = new SoruDatabase(getContext());
        this.tesisDatabase = new TesisDatabase(getContext());
        this.tesisList = tesisDatabase.SelectGorevDTOListesi();


        this.notlar = soruDatabase.GetNotlarByOlusturanKullaniciId()
                .stream().collect(Collectors.groupingBy(NotDTO::getTesisOzellikId));
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity(), LinearLayoutManager.VERTICAL, false);
        DividerItemDecoration dividerItemDecoration = new DividerItemDecoration(rvList.getContext(),
                linearLayoutManager.getOrientation());
        rvList.addItemDecoration(dividerItemDecoration);
        rvList.setLayoutManager(linearLayoutManager);
        rvList.setAdapter(adapter);
        adapter.setData(ConvertNotlarToAdapterModel());
        return view;
    }


    private ArrayList<Model> ConvertNotlarToAdapterModel(){
        ArrayList<Model> modelArrayList = new ArrayList<>();
        tesisList.forEach(t->{
            List<TesisOzellik> tesisOzellikList = tesisDatabase.GetTesisOzellikListesiByTesisId(t.TesisId);
            Model tesis  = new Model(t.TesisId,t.TesisAdi,1,"", Model.TYPE.TESISLER);
            tesis.models = new ArrayList<>();

            if(tesisOzellikList.size()>1){
                tesisOzellikList.forEach(to-> {
                    String tesisOzellikString = StringHelper.TesisOzellikStringAl(to, getContext());
                    Model tesisOzellik = new Model(to.getTesisOzellikId(), tesisOzellikString, 2, "", Model.TYPE.TESISLER);
                    List<NotDTO> notlarModel=  notlar.get(to.getTesisOzellikId());
                    if(notlarModel!=null&&notlarModel.size()>0){
                        tesisOzellik.models = new ArrayList<>();
                        Model.TYPE type = Model.TYPE.NOTLAR;
                        notlarModel.forEach(n->tesisOzellik.models.add(new Model(n.getSoruNo(),n.getAciklama(),3,String.valueOf(n.getSoruTipId()), type)));
                        tesis.models.add(tesisOzellik);
                    }

                });
            }
            else if(tesisOzellikList.size()==1){
                TesisOzellik tesisOzellik = tesisOzellikList.get(0);
                List<NotDTO> notlarModel=  notlar.get(tesisOzellik.getTesisOzellikId());
                if(notlarModel!=null&&notlarModel.size()>0){
                    Model.TYPE type = Model.TYPE.NOTLAR;
                    notlarModel.forEach(n->{
                        String designations = n.getTebligNo() +","+ n.getSoruTipId();
                        tesis.models.add(new Model(n.getSoruNo(),n.getAciklama(),2,designations,type));

                    });

                }

            }
            if(tesis.models.size()>0)
                modelArrayList.add(tesis);
        });
        return modelArrayList;
    }

}
