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
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.ttbis.ttbis_mobil_uygulama.ActivitySiniflandirmaOzeti;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.R;

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class FragmentSiniflandirmaOzetiKapasite extends Fragment {

    View view;
    private  int tesisId;
    TextView tvBelgeKapasite;
    TextView tvUygulamaKapasite;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        try{
            view = inflater.inflate(R.layout.layout_fragment_siniflandirma_ozeti_kapasite, container, false);
            ActivitySiniflandirmaOzeti activity = (ActivitySiniflandirmaOzeti) getActivity();
            this.tesisId = activity.tesisId;
            tvBelgeKapasite = view.findViewById(R.id.tvBelgeKapasite);
            tvUygulamaKapasite  =view.findViewById(R.id.tvUygulamaKapasite);
            KapasiteBilgileriniGetir();




            return view;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
            return null;
        }

    }
    private void  KapasiteBilgileriniGetir(){

        TesisDatabase tesisDatabase = new TesisDatabase(getContext());
        List<TesisKapasite> belgedekiKapasiteler= tesisDatabase.GetKapasiteBilgisi(tesisId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
        List<TesisKapasite> uygulamadakiKapasiteler= tesisDatabase.GetKapasiteBilgisi(tesisId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);



        List<Pair<TesisKapasite,Boolean>> uygulamaKapasiteveFarkListesi = new ArrayList<Pair<TesisKapasite, Boolean>>();
        uygulamadakiKapasiteler.forEach(t->{
            TesisKapasite fark =   belgedekiKapasiteler.stream().filter(x->x.equals(t)).findFirst().orElse(null);
            if(fark!=null){
                uygulamaKapasiteveFarkListesi.add(new Pair<>(t,false));
            }
            else {
                uygulamaKapasiteveFarkListesi.add(new Pair<>(t,true));
            }


        });
        String belgeString =  StringHelper.KapasiteYazisiGetir(belgedekiKapasiteler,getContext());

        List<Pair<String, Boolean>> uygulamaStringList =  StringHelper.KapasiteStringListGetir(uygulamaKapasiteveFarkListesi,getContext());
        SpannableString[] uygulamaString = new SpannableString[uygulamaStringList.size()];



        int i = 0;

        for (Iterator<Pair<String,Boolean>> it = uygulamaStringList.iterator(); it.hasNext(); i++) {
            Pair<String,Boolean> item = it.next();
            SpannableString kapasite = new SpannableString(item.first+",");

            if(item.second){
                new ForegroundColorSpan(Color.YELLOW);
                BackgroundColorSpan fcsYellow = new BackgroundColorSpan(Color.YELLOW);
                kapasite.setSpan(fcsYellow,0,item.first.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            }
            uygulamaString[i]=(kapasite);

        }




        tvBelgeKapasite.setText(belgeString);

        tvUygulamaKapasite.setText(TextUtils.concat(uygulamaString));

    }




}
