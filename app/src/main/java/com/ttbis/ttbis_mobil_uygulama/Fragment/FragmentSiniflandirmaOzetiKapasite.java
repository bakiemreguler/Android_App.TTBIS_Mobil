package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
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
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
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
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class FragmentSiniflandirmaOzetiKapasite extends Fragment {

    View view;
    private  int tesisId;
    TextView tvBelgeKapasite;
    TextView tvUygulamaKapasite;
    private TesisDatabase tesisDatabase;
    private int tesisBelgeDosyaTuruId;
    private KodAlanlariDatabase kodAlanlariDatabase;
    private int tesisUygulamaDosyaTuruId;
    private int tesisOzellikId;


    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        try{
            view = inflater.inflate(R.layout.layout_fragment_siniflandirma_ozeti_kapasite, container, false);
            ActivitySiniflandirmaOzeti activity = (ActivitySiniflandirmaOzeti) getActivity();
            this.tesisId = activity.tesisId;
            this.tesisOzellikId = activity.ozellikId;
            tvBelgeKapasite = view.findViewById(R.id.tvBelgeKapasite);
            tvUygulamaKapasite  =view.findViewById(R.id.tvUygulamaKapasite);
            this.tesisDatabase = new TesisDatabase(getContext());
            this.kodAlanlariDatabase = new KodAlanlariDatabase(getContext());
            this.tesisBelgeDosyaTuruId = tesisDatabase.GetTesisDosyaTuruId(tesisId);
            this.tesisUygulamaDosyaTuruId = tesisDatabase.GetTesisUygulamaDosyaTuruId(tesisId);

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
        int ttbisOzellikId = tesisDatabase.SelectTesisOzellikByTesisOzellikId(tesisOzellikId).getTtbisOzellikId();
        List<TesisOzellik> belgedekiOzellikler = tesisDatabase.GetTesisOzellikListesi(tesisId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
        TesisOzellik belgedekiOzellik = belgedekiOzellikler.stream().filter(a->a.getTtbisOzellikId() == ttbisOzellikId).collect(Collectors.toList()).get(0);



        List<TesisKapasite> belgedekiKapasiteler= tesisDatabase.GetKapasiteBilgisi(tesisId,belgedekiOzellik.getTesisOzellikId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);


        List<TesisKapasite> uygulamadakiKapasiteler= tesisDatabase.GetKapasiteBilgisi(tesisId,tesisOzellikId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        List<Pair<String, Boolean>> belgeStringList;
        List<Pair<String, Boolean>> uygulamaStringList;
        if(tesisBelgeDosyaTuruId==Enums.KOD_ALANLARI_DOSYA_TURU_KTIB){
            belgeStringList = KTIBKapasiteFarkStringBul(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE,belgedekiOzellik.getTesisOzellikId(), uygulamadakiKapasiteler);
        }
        else {
            belgeStringList = KTIBOlmayanFarkStringBul(belgedekiKapasiteler,uygulamadakiKapasiteler);
        }
        if(tesisUygulamaDosyaTuruId==Enums.KOD_ALANLARI_DOSYA_TURU_KTIB){
            uygulamaStringList = KTIBKapasiteFarkStringBul(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA,tesisOzellikId,belgedekiKapasiteler);
        }
        else {
            uygulamaStringList = KTIBOlmayanFarkStringBul(uygulamadakiKapasiteler,belgedekiKapasiteler);

        }
        SpannableString[] belgeString = IsaretliStringSpanStringeCevir(belgeStringList);
        SpannableString[] uygulamaString = IsaretliStringSpanStringeCevir(uygulamaStringList);

        tvBelgeKapasite.setText(TextUtils.concat(belgeString));
        tvUygulamaKapasite.setText(TextUtils.concat(uygulamaString));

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
        int satirBasiIndisi = -1;
        for (Iterator<Pair<String,Boolean>> it = liste.iterator(); it.hasNext(); i++) {
            Pair<String,Boolean> item = it.next();
            SpannableString kapasite;
            if(item.first.contains("\n")){
                satirBasiIndisi = i+1;
            }
            if(i==satirBasiIndisi){
                kapasite = new SpannableString(item.first);
            }
            if(i==0){
                 kapasite = new SpannableString(item.first);
            }
            else {
                 kapasite = new SpannableString(","+item.first);
            }
            if(item.second){
                new ForegroundColorSpan(Color.YELLOW);
                BackgroundColorSpan fcsYellow = new BackgroundColorSpan(Color.YELLOW);
                kapasite.setSpan(fcsYellow,0,item.first.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
            }
            sonuc[i]=(kapasite);

        }
        return sonuc;
    }

    private List<Pair<String, Boolean>> KTIBKapasiteFarkStringBul(int degisiklikTurId,int tesisOzellikId, List<TesisKapasite> karsilastilacakKapasite){
        List<TesisKapasite> kapasitelerIsletmede= tesisDatabase.GetKapasiteBilgisi(tesisId,tesisOzellikId,degisiklikTurId,Enums.KOD_ALANLARI_KISMI_DURUM_ISLETMEDE);
        List<TesisKapasite> kapasitelerYatirimda= tesisDatabase.GetKapasiteBilgisi(tesisId,tesisOzellikId,degisiklikTurId,Enums.KOD_ALANLARI_KISMI_DURUM_YATIRIMDA);


        List<Pair<TesisKapasite,Boolean>> kapasiteveFarkListesiIsletmede =KapasitedekiFarklariIsaretle(kapasitelerIsletmede,karsilastilacakKapasite);
        List<Pair<TesisKapasite,Boolean>> kapasiteveFarkListesiYatirimda =KapasitedekiFarklariIsaretle(kapasitelerYatirimda,karsilastilacakKapasite);



        List<Pair<String, Boolean>> belgeStringListIsletmede =  StringHelper.KapasiteStringListGetir(kapasiteveFarkListesiIsletmede,getContext());
        List<Pair<String, Boolean>> belgeStringListYatirimda =  StringHelper.KapasiteStringListGetir(kapasiteveFarkListesiYatirimda,getContext());

        String isletmeKodAdi = this.kodAlanlariDatabase.GetKodAlanlariById(Enums.KOD_ALANLARI_KISMI_DURUM_ISLETMEDE).getKodAlanlariAd();
        String yatirimdaKodAdi = this.kodAlanlariDatabase.GetKodAlanlariById(Enums.KOD_ALANLARI_KISMI_DURUM_YATIRIMDA).getKodAlanlariAd();
        if(belgeStringListIsletmede.size()>0){
            belgeStringListIsletmede.add(new Pair<>(String.format("(%s)\n",isletmeKodAdi.toUpperCase()),false));
        }
        if(belgeStringListYatirimda.size()>0){
            belgeStringListYatirimda.add(new Pair<>((String.format("(%s)",yatirimdaKodAdi.toUpperCase())),false));

        }
        List<Pair<String, Boolean>> belgeStringList = Stream.concat(belgeStringListIsletmede.stream(), belgeStringListYatirimda.stream()).collect(Collectors.toList());
        return belgeStringList;
    }

    private List<Pair<String,Boolean>> KTIBOlmayanFarkStringBul(List<TesisKapasite> kaynakKapasite,List<TesisKapasite> karsilastirilacakKapasiteler){
        List<Pair<TesisKapasite,Boolean>> belgeKapasiteveFarkListesi =KapasitedekiFarklariIsaretle(kaynakKapasite,karsilastirilacakKapasiteler);
        return StringHelper.KapasiteStringListGetir(belgeKapasiteveFarkListesi,getContext());
    }


}
