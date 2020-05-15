package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.ActivitySiniflandirmaOzeti;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterSiniflandirmaOzetiKapasite;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.BilesikTesisKapasiteOzetDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FragmentSiniflandirmaOzetiKapasite extends Fragment {

    View view;
    private  int tesisId;
    private RecyclerView recyclerView;
    private ArrayList<BilesikTesisKapasiteOzetDTO> bilesikTesisKapasiteOzetDTOList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        try{
            view = inflater.inflate(R.layout.layout_fragment_siniflandirma_ozeti_kapasite, container, false);
            ActivitySiniflandirmaOzeti activity = (ActivitySiniflandirmaOzeti) getActivity();
            this.tesisId = activity.tesisId;
            recyclerView = view.findViewById(R.id.rvOzetKapasite);

            KapasiteBilgileriniGetir();


            recyclerView.setHasFixedSize(true);

            LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
            recyclerView.setLayoutManager(layoutManager);

            AdapterSiniflandirmaOzetiKapasite adapter = new AdapterSiniflandirmaOzetiKapasite(getContext(), bilesikTesisKapasiteOzetDTOList);
            recyclerView.setAdapter(adapter);

            return view;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
            return null;
        }

    }
    private void  KapasiteBilgileriniGetir(){
         this.bilesikTesisKapasiteOzetDTOList = new ArrayList<BilesikTesisKapasiteOzetDTO>();
        TesisDatabase tesisDatabase = new TesisDatabase(getContext());

        List<TesisOzellik> tesisOzellikList = tesisDatabase.GetTesisOzellikListesiByTesisId(tesisId);
        tesisOzellikList.forEach(tesisOzellik -> {
            List<TesisKapasite> belgedekiKapasiteler= tesisDatabase.GetKapasiteBilgisi(tesisId,Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
            Map<Integer, List<TesisKapasite>> sonuc = belgedekiKapasiteler.stream().collect(Collectors.groupingBy(TesisKapasite::getTesisOzellikId));
            List<TesisKapasite> uygulamadakiKapasiteler= tesisDatabase.GetKapasiteBilgisi(tesisId,tesisOzellik.getTesisOzellikId() ,Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);


            List<Pair<TesisKapasite,Boolean>> belgeKapasiteveFarkListesi =KapasitedekiFarklariIsaretle(belgedekiKapasiteler,uygulamadakiKapasiteler);
            List<Pair<TesisKapasite,Boolean>> uygulamaKapasiteveFarkListesi = KapasitedekiFarklariIsaretle(uygulamadakiKapasiteler,belgedekiKapasiteler);


            List<Pair<String, Boolean>> belgeStringList =  StringHelper.KapasiteStringListGetir(belgeKapasiteveFarkListesi,getContext());
            List<Pair<String, Boolean>> uygulamaStringList =  StringHelper.KapasiteStringListGetir(uygulamaKapasiteveFarkListesi,getContext());

            SpannableString[] belgeString = IsaretliStringSpanStringeCevir(belgeStringList);
            SpannableString[] uygulamaString = IsaretliStringSpanStringeCevir(uygulamaStringList);
            String tesisOzellikAdi = "";

            if(tesisOzellikList.size()>1){
                tesisOzellikAdi = StringHelper.TesisOzellikStringAl(tesisOzellik,getContext());

            }
            bilesikTesisKapasiteOzetDTOList.add(new BilesikTesisKapasiteOzetDTO(tesisOzellikAdi,belgeString,uygulamaString));
        });


        //tvBelgeKapasite.setText(TextUtils.concat(belgeString));
        //tvUygulamaKapasite.setText(TextUtils.concat(uygulamaString));

    }


    private List<Pair<TesisKapasite, Boolean>> KapasitedekiFarklariIsaretle(List<TesisKapasite> kaynak, List<TesisKapasite> hedef){
        List<Pair<TesisKapasite,Boolean>> isaretliListe = new ArrayList<Pair<TesisKapasite, Boolean>>();
        kaynak.forEach(t->{
            TesisKapasite fark =   hedef.stream().filter(x->x.equals(t)).findFirst().orElse(null);
            if(fark!=null){
                isaretliListe.add(new Pair<>(t,false));
            }
            else {
                isaretliListe.add(new Pair<>(t,true));
            }


        });
        return isaretliListe;
    }

    private SpannableString[] IsaretliStringSpanStringeCevir(List<Pair<String,Boolean>> liste){
        SpannableString[] sonuc = new SpannableString[liste.size()];
        int i = 0;
        for (Iterator<Pair<String,Boolean>> it = liste.iterator(); it.hasNext(); i++) {
            Pair<String,Boolean> item = it.next();
            SpannableString kapasite = new SpannableString(item.first+",");

            if(item.second){
                new ForegroundColorSpan(Color.YELLOW);
                BackgroundColorSpan fcsYellow = new BackgroundColorSpan(Color.YELLOW);
                kapasite.setSpan(fcsYellow,0,item.first.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            }
            sonuc[i]=(kapasite);

        }
        return sonuc;
    }

}
