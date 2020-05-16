package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.graphics.Color;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.util.Pair;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.ActivitySiniflandirmaOzeti;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterSiniflandirmaOzetiKapasite;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.BilesikTesisKapasiteOzetDTO;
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
    private RecyclerView recyclerView;
    private ArrayList<BilesikTesisKapasiteOzetDTO> bilesikTesisKapasiteOzetDTOList;
    private TesisDatabase tesisDatabase;
    private int tesisUygulamaDosyaTuruId;
    private int tesisBelgeDosyaTuruId;
    private KodAlanlariDatabase kodAlanlariDatabase;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        try{
            view = inflater.inflate(R.layout.layout_fragment_siniflandirma_ozeti_kapasite, container, false);
            ActivitySiniflandirmaOzeti activity = (ActivitySiniflandirmaOzeti) getActivity();
            this.tesisDatabase = new TesisDatabase(getContext());
            this.kodAlanlariDatabase = new KodAlanlariDatabase(getContext());
            this.tesisId = activity.tesisId;
            this.tesisBelgeDosyaTuruId = tesisDatabase.GetTesisDosyaTuruId(tesisId);
            this.tesisUygulamaDosyaTuruId = tesisDatabase.GetTesisUygulamaDosyaTuruId(tesisId);

            KapasiteBilgileriniGetir();
            initRecyclerView();
            return view;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
            return null;
        }

    }

    private void initRecyclerView(){
        recyclerView = view.findViewById(R.id.rvOzetKapasite);

        recyclerView.setHasFixedSize(true);
        LinearLayoutManager layoutManager = new LinearLayoutManager(getContext());
        recyclerView.setLayoutManager(layoutManager);

        AdapterSiniflandirmaOzetiKapasite adapter = new AdapterSiniflandirmaOzetiKapasite(getContext(), bilesikTesisKapasiteOzetDTOList);
        recyclerView.setAdapter(adapter);
    }


    private void  KapasiteBilgileriniGetir(){
         this.bilesikTesisKapasiteOzetDTOList = new ArrayList<>();

        List<TesisOzellik> tesisOzellikBelgedeList = tesisDatabase.GetTesisOzellikListesi(tesisId,Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
        List<TesisOzellik> tesisOzellikUygulamadaList = tesisDatabase.GetTesisOzellikListesi(tesisId,Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);

        for (TesisOzellik tesisOzellikBelge : tesisOzellikBelgedeList) {
            TesisOzellik tesisOzellikUygulamaSonuc =  tesisOzellikUygulamadaList.stream().
                    filter(tesisOzellikUygulama->tesisOzellikUygulama.getTtbisOzellikId()==tesisOzellikBelge.getTtbisOzellikId()).findFirst().orElse(null);



            if(tesisOzellikUygulamaSonuc!=null){

                tesisOzellikUygulamadaList.remove(tesisOzellikUygulamaSonuc);

                Pair<SpannableString[], SpannableString[]> kapasiteStringleri = KapasitelerArasindakiFarklariBul(tesisOzellikBelge.getTesisOzellikId(), tesisOzellikUygulamaSonuc.getTesisOzellikId());
                String tesisBelgeOzellikString = StringHelper.TesisOzellikStringAl(tesisOzellikBelge,getContext());
                String tesisUygulamaString = StringHelper.TesisOzellikStringAl(tesisOzellikUygulamaSonuc,getContext());
                String baslik = String.format("%s(Belgede) %s(Uygulamada) ",tesisBelgeOzellikString,tesisUygulamaString);
                bilesikTesisKapasiteOzetDTOList.add(new BilesikTesisKapasiteOzetDTO(baslik,kapasiteStringleri.first,kapasiteStringleri.second));
            }
            else {
                String tesisBelgeOzellikString = StringHelper.TesisOzellikStringAl(tesisOzellikBelge,getContext());
                String baslik = String.format("%s(Belgede)",tesisBelgeOzellikString);
                Pair<SpannableString[], SpannableString[]> kapasiteStringleri = KapasitelerArasindakiFarklariBul(tesisOzellikBelge.getTesisOzellikId(), tesisOzellikUygulamaSonuc.getTesisOzellikId());

                bilesikTesisKapasiteOzetDTOList.add(new BilesikTesisKapasiteOzetDTO(baslik,kapasiteStringleri.first,kapasiteStringleri.second));

            }
        }
        for (TesisOzellik tesisOzellikUygulama : tesisOzellikUygulamadaList) {
            Pair<SpannableString[], SpannableString[]> kapasiteStringleri = KapasitelerArasindakiFarklariBul(0, tesisOzellikUygulama.getTesisOzellikId());
            String tesisOzellikUygulamaString = StringHelper.TesisOzellikStringAl(tesisOzellikUygulama,getContext());
            String baslik = String.format("%s(Uygulamada)",tesisOzellikUygulamaString);

            bilesikTesisKapasiteOzetDTOList.add(new BilesikTesisKapasiteOzetDTO(baslik,kapasiteStringleri.first,kapasiteStringleri.second));

        }
    }

    private Pair<SpannableString[], SpannableString[]> KapasitelerArasindakiFarklariBul(int tesisOzellikIdBelge, int tesisOzellikIdUygulama){

        List<Pair<String, Boolean>> belgeStringList = new ArrayList<>();
        List<Pair<String, Boolean>> uygulamaStringList = new ArrayList<>();
        List<TesisKapasite> uygulamadakiKapasitelerTumu= tesisDatabase.GetKapasiteBilgisi(tesisId,tesisOzellikIdUygulama,Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        List<TesisKapasite> belgedekiKapasitelerTumu= tesisDatabase.GetKapasiteBilgisi(tesisId,tesisOzellikIdBelge,Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

        if(tesisBelgeDosyaTuruId==Enums.KOD_ALANLARI_DOSYA_TURU_KTIB || tesisUygulamaDosyaTuruId == Enums.KOD_ALANLARI_DOSYA_TURU_KTIB){
            if(tesisBelgeDosyaTuruId==Enums.KOD_ALANLARI_DOSYA_TURU_KTIB){
                int degisiklikTurIdBelge = Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE;
                belgeStringList =  KTIBKapasiteFarkStringBul(tesisOzellikIdBelge,degisiklikTurIdBelge,uygulamadakiKapasitelerTumu);
            }
            if(tesisUygulamaDosyaTuruId==Enums.KOD_ALANLARI_DOSYA_TURU_KTIB){
                int degisiklikTurIdUygulama = Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA;
                uygulamaStringList = KTIBKapasiteFarkStringBul(tesisOzellikIdUygulama,degisiklikTurIdUygulama,belgedekiKapasitelerTumu);
            }
        }
        else {


            List<Pair<TesisKapasite, Boolean>> belgeKapasiteveFarkListesi = KapasitedekiFarklariIsaretle(belgedekiKapasitelerTumu, uygulamadakiKapasitelerTumu);
            List<Pair<TesisKapasite, Boolean>> uygulamaKapasiteveFarkListesi = KapasitedekiFarklariIsaretle(uygulamadakiKapasitelerTumu, belgedekiKapasitelerTumu);


            belgeStringList = StringHelper.KapasiteStringListGetir(belgeKapasiteveFarkListesi, getContext());
            uygulamaStringList = StringHelper.KapasiteStringListGetir(uygulamaKapasiteveFarkListesi, getContext());
        }
            SpannableString[] belgeString = IsaretliStringSpanStringeCevir(belgeStringList);
            SpannableString[] uygulamaString = IsaretliStringSpanStringeCevir(uygulamaStringList);
            return new Pair<>(belgeString, uygulamaString);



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

    private List<Pair<String, Boolean>> KTIBKapasiteFarkStringBul(int tesisOzellikId,int degisiklikTurId, List<TesisKapasite> karsilastilacakKapasite){
        List<TesisKapasite> kapasitelerIsletmede= tesisDatabase.GetKapasiteBilgisi(tesisId,tesisOzellikId,degisiklikTurId,Enums.KOD_ALANLARI_KISMI_DURUM_ISLETMEDE);
        List<TesisKapasite> kapasitelerYatirimda= tesisDatabase.GetKapasiteBilgisi(tesisId,tesisOzellikId,degisiklikTurId,Enums.KOD_ALANLARI_KISMI_DURUM_YATIRIMDA);


        List<Pair<TesisKapasite,Boolean>> kapasiteveFarkListesiIsletmede =KapasitedekiFarklariIsaretle(kapasitelerIsletmede,karsilastilacakKapasite);
        List<Pair<TesisKapasite,Boolean>> kapasiteveFarkListesiYatirimda =KapasitedekiFarklariIsaretle(kapasitelerYatirimda,karsilastilacakKapasite);



        List<Pair<String, Boolean>> belgeStringListIsletmede =  StringHelper.KapasiteStringListGetir(kapasiteveFarkListesiIsletmede,getContext());
        List<Pair<String, Boolean>> belgeStringListYatirimda =  StringHelper.KapasiteStringListGetir(kapasiteveFarkListesiYatirimda,getContext());
        String isletmeKodAdi = this.kodAlanlariDatabase.GetKodAlanlariById(Enums.KOD_ALANLARI_KISMI_DURUM_ISLETMEDE).getKodAlanlariAd();
        String yatirimdaKodAdi = this.kodAlanlariDatabase.GetKodAlanlariById(Enums.KOD_ALANLARI_KISMI_DURUM_YATIRIMDA).getKodAlanlariAd();

        belgeStringListIsletmede.add(new Pair<>(String.format("(%s)",isletmeKodAdi.toUpperCase()),true));
        belgeStringListYatirimda.add(new Pair<>((String.format("(%s)",yatirimdaKodAdi.toUpperCase())),true));

        List<Pair<String, Boolean>> belgeStringList = Stream.concat(belgeStringListIsletmede.stream(), belgeStringListYatirimda.stream()).collect(Collectors.toList());
        return belgeStringList;
    }
}
