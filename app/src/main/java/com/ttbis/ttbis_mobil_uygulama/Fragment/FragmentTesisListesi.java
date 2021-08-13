package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.app.AlertDialog;
import android.content.Intent;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.transition.Visibility;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.ttbis.ttbis_mobil_uygulama.ActivityTesisDetayYeni;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterTesisListesi;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.FormFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.TesisFunctions;
import com.ttbis.ttbis_mobil_uygulama.AsyncMethods.GorevBilgileriSenkronizasyonu;
import com.ttbis.ttbis_mobil_uygulama.Database.FormDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.CevapTaslakDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.GorevDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormKategoriIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisAltIsletici;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisBelgeSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisEkOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKodu;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKoduKullaniciIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisMalSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisRuhsatBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ValidationHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelOzellikEklemeSonuc;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelSoruBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelTesisKodu;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelTesisKoduTesisDurumu;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.CevapTaslagiAl_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.FormBilgileri_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.FormKategori_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.GorevBilgileri_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FragmentTesisListesi extends FragmentBase {

    View view;
    TesisDatabase tesisDatabase;
    SoruDatabase soruDatabase;
    FormDatabase formDatabase;
    KodAlanlariDatabase kodAlanlariDatabase;

    RecyclerView listTesisler;

    GorevBilgileriSenkronizasyonu gorevBilgileriSenkronizasyonu;

    FloatingActionButton fabFilter;
    AlertDialog dialogFilter;
    View dialogViewFilter;

    List<KodAlanlari> ilListesi = new ArrayList<>();
    List<KodAlanlari> ilceListesi = new ArrayList<>();

    Spinner spinnerIl;
    Spinner spinnerIlce;
    Spinner spnFilterGorevDurumu;
    Button btnSonuclariListele;
    TextView txtFilterBelgeNo;
    TextView txtFilterTesisAdi;

    int gorevDurumu = 0;

    String globalFiltreTesisAdi = "";
    String globalFiltreBelgeNo = "";
    KodAlanlari globalFiltreIl = null;
    KodAlanlari globalFiltreIlce = null;
    ModelGorevDurumu globalFiltreGorevDurumu = null;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        view = inflater.inflate(R.layout.layout_fragment_tesis_listesi, container, false);

        if(getArguments() != null && getArguments().containsKey("durum"))
            gorevDurumu = getArguments().getInt("durum");
        InitializeComponents();
        GorevleriListele();

        if(gorevDurumu > 0){
            ModelGorevDurumu modelGorevDurumu = new ModelGorevDurumu();
            modelGorevDurumu.durum = gorevDurumu;
            globalFiltreGorevDurumu = modelGorevDurumu;
        }

        fabFilter.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                InitializeFilterDialog();
            }
        });

        return view;
    }

    private void InitializeComponents(){
        tesisDatabase = new TesisDatabase(getActivity().getApplicationContext());
        soruDatabase = new SoruDatabase(getActivity().getApplicationContext());
        formDatabase = new FormDatabase(getActivity().getApplicationContext());
        kodAlanlariDatabase = new KodAlanlariDatabase(getActivity().getApplicationContext());
        listTesisler = view.findViewById(R.id.listTesisler);

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getActivity());
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        listTesisler.setLayoutManager(linearLayoutManager);

        fabFilter = view.findViewById(R.id.fabFilter);

        KodAlanlari kodAlaniIlHepsi = new KodAlanlari();
        kodAlaniIlHepsi.setKodAlanlariOrderBy(0);
        kodAlaniIlHepsi.setEkKod("");
        kodAlaniIlHepsi.setEkKodAciklama("");
        kodAlaniIlHepsi.setKodAlanlariAd("Hepsi");
        kodAlaniIlHepsi.setKodAlanlariId(-1);
        kodAlaniIlHepsi.setKodAlanlariParentId(0);
        kodAlaniIlHepsi.setKodKategoriId(0);

        ilListesi.add(kodAlaniIlHepsi);

        ilListesi.addAll(kodAlanlariDatabase.GetKodAlanlariByKategoriId(Enums.KOD_KATEGORI_IL));
        ilceListesi = kodAlanlariDatabase.GetKodAlanlariByKategoriId(Enums.KOD_KATEGORI_ILCE);
    }

    private void InitializeFilterDialog(){
        dialogFilter = new AlertDialog.Builder(getActivity()).create();
        dialogViewFilter = getLayoutInflater().inflate(R.layout.layout_dialog_tesis_filtre, null);

        spinnerIl = dialogViewFilter.findViewById(R.id.spnFilterIl);
        spinnerIlce = dialogViewFilter.findViewById(R.id.spnFilterIlce);
        spnFilterGorevDurumu = dialogViewFilter.findViewById(R.id.spnFilterGorevDurumu);
        btnSonuclariListele = dialogViewFilter.findViewById(R.id.btnSonuclariListele);
        txtFilterBelgeNo = dialogViewFilter.findViewById(R.id.edtFilterBelgeNo);
        txtFilterTesisAdi = dialogViewFilter.findViewById(R.id.edtFilterTesisAdi);
        IlSpinnerDoldur();
        GorevDurumuSpinnerDoldur();

        txtFilterBelgeNo.setText(globalFiltreBelgeNo);
        txtFilterTesisAdi.setText(globalFiltreTesisAdi);

        btnSonuclariListele.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String filtreBelgeNo = txtFilterBelgeNo.getText().toString();
                String filtreTesisAdi = txtFilterTesisAdi.getText().toString();
                KodAlanlari filtreIl = (KodAlanlari) spinnerIl.getSelectedItem();
                KodAlanlari filtreIlce = (KodAlanlari) spinnerIlce.getSelectedItem();
                ModelGorevDurumu filtreGorevDurumu = (ModelGorevDurumu) spnFilterGorevDurumu.getSelectedItem();

                globalFiltreBelgeNo = filtreBelgeNo;
                globalFiltreTesisAdi = filtreTesisAdi;
                globalFiltreGorevDurumu = filtreGorevDurumu;
                globalFiltreIl = filtreIl;
                globalFiltreIlce = filtreIlce;

                GorevleriFiltrele(filtreBelgeNo, filtreTesisAdi, filtreIl, filtreIlce, filtreGorevDurumu);

                dialogFilter.hide();
            }
        });

        dialogFilter.setView(dialogViewFilter);
        dialogFilter.show();
    }

    public void IlSpinnerDoldur(){

        try{
            ArrayAdapter adapter = new ArrayAdapter(getActivity(), R.layout.layout_spinner_text, ilListesi);
            adapter.setDropDownViewResource(R.layout.layout_spinner_dropdown);
            spinnerIl.setAdapter(adapter);

            spinnerIl.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    int selectedIlId = ((KodAlanlari)spinnerIl.getItemAtPosition(i)).getKodAlanlariId();
                    IlceSpinnerDoldur(selectedIlId);
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });

            if(globalFiltreIl != null){
                for (int i = 0; i < spinnerIl.getCount(); i++) {
                    KodAlanlari kodAlanlari = (KodAlanlari) spinnerIl.getItemAtPosition(i);
                    if (globalFiltreIl.getKodAlanlariId() == kodAlanlari.getKodAlanlariId()) {
                        spinnerIl.setSelection(i);
                        break;
                    }
                }
            }

        }
        catch (Exception ex){

        }

    }

    public void IlceSpinnerDoldur(int ilKodAlaniId){

        try{
            List<KodAlanlari> listelenecekIlceler = new ArrayList<>();

            KodAlanlari kodAlaniIlceHepsi = new KodAlanlari();
            kodAlaniIlceHepsi.setKodAlanlariOrderBy(0);
            kodAlaniIlceHepsi.setEkKod("");
            kodAlaniIlceHepsi.setEkKodAciklama("");
            kodAlaniIlceHepsi.setKodAlanlariAd("Hepsi");
            kodAlaniIlceHepsi.setKodAlanlariId(-1);
            kodAlaniIlceHepsi.setKodAlanlariParentId(0);
            kodAlaniIlceHepsi.setKodKategoriId(0);

            listelenecekIlceler.add(kodAlaniIlceHepsi);

            listelenecekIlceler.addAll(ilceListesi.stream().filter(k->k.getKodAlanlariParentId() == ilKodAlaniId).collect(Collectors.toList()));
            ArrayAdapter adapter = new ArrayAdapter(getActivity(), R.layout.layout_spinner_text, listelenecekIlceler);
            adapter.setDropDownViewResource(R.layout.layout_spinner_dropdown);
            spinnerIlce.setAdapter(adapter);

            if(globalFiltreIlce != null){
                for (int i = 0; i < spinnerIlce.getCount(); i++) {
                    KodAlanlari kodAlanlari = (KodAlanlari) spinnerIlce.getItemAtPosition(i);
                    if (globalFiltreIlce.getKodAlanlariId() == kodAlanlari.getKodAlanlariId()) {
                        spinnerIlce.setSelection(i);
                        break;
                    }
                }
            }
        }
        catch (Exception ex){

        }

    }

    public void GorevDurumuSpinnerDoldur(){

        try{
            List<ModelGorevDurumu> gorevDurumuListesi = new ArrayList<>();

            ModelGorevDurumu gorevDurumu_SiniflandirmayaBaslanmadi = new ModelGorevDurumu();
            ModelGorevDurumu gorevDurumu_SiniflandirmaAsamasinda = new ModelGorevDurumu();
            ModelGorevDurumu gorevDurumu_VerilerGonderildi = new ModelGorevDurumu();
            ModelGorevDurumu gorevDurumu_RaporYazildi = new ModelGorevDurumu();

            gorevDurumu_SiniflandirmayaBaslanmadi.durum = Enums.durum_siniflandirma_baslamadi;
            gorevDurumu_SiniflandirmaAsamasinda.durum = Enums.durum_siniflandirma_asamasinda;
            gorevDurumu_VerilerGonderildi.durum = Enums.durum_veriler_gonderildi;
            gorevDurumu_RaporYazildi.durum = Enums.durum_gecmis_gorev;

            gorevDurumu_SiniflandirmayaBaslanmadi.durumAdi = "Sınıflandırmya Başlanmadı";
            gorevDurumu_SiniflandirmaAsamasinda.durumAdi = "Sınıflandırma Aşamasında";
            gorevDurumu_VerilerGonderildi.durumAdi = "Veriler Gönderildi";
            gorevDurumu_RaporYazildi.durumAdi = "Rapor Yazıldı ve Görev Tamamlandı";

            ModelGorevDurumu gorevDurumuHepsi = new ModelGorevDurumu();
            gorevDurumuHepsi.durum = -1;
            gorevDurumuHepsi.durumAdi = "Hepsi";

            gorevDurumuListesi.add(gorevDurumuHepsi);
            gorevDurumuListesi.add(gorevDurumu_SiniflandirmayaBaslanmadi);
            gorevDurumuListesi.add(gorevDurumu_SiniflandirmaAsamasinda);
            gorevDurumuListesi.add(gorevDurumu_VerilerGonderildi);
            gorevDurumuListesi.add(gorevDurumu_RaporYazildi);


            ArrayAdapter adapter = new ArrayAdapter(getActivity(), R.layout.layout_spinner_text, gorevDurumuListesi);
            adapter.setDropDownViewResource(R.layout.layout_spinner_dropdown);
            spnFilterGorevDurumu.setAdapter(adapter);

            if(globalFiltreGorevDurumu != null){
                for (int i = 0; i < spnFilterGorevDurumu.getCount(); i++) {
                    ModelGorevDurumu modelGorevDurumu = (ModelGorevDurumu) spnFilterGorevDurumu.getItemAtPosition(i);
                    if (globalFiltreGorevDurumu.durum == modelGorevDurumu.durum) {
                        spnFilterGorevDurumu.setSelection(i);
                        break;
                    }
                }
            }
        }
        catch (Exception ex){

        }

    }

    public void GorevleriListele(){
        List<GorevDTO> gorevDTOList = new ArrayList<>();

        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
            gorevDTOList = tesisDatabase.SelectGorevDTOListesi();
            if(gorevDurumu > 0)
                gorevDTOList = gorevDTOList.stream().filter(a->a.GorevDurumu == gorevDurumu).collect(Collectors.toList());
        }
        else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
            gorevDTOList = tesisDatabase.SelectGorevDTOListesi_SektorTemsilcisi();
        }

        if(gorevDTOList != null && gorevDTOList.size() > 0){
            AdapterTesisListesi adapter = new AdapterTesisListesi(getActivity(), gorevDTOList, FragmentTesisListesi.this);
            listTesisler.setAdapter(adapter);
        }
    }

    public void GorevleriFiltrele(String filtreBelgeNo, String filtreTesisAdi, KodAlanlari filtreIl, KodAlanlari filtreIlce, ModelGorevDurumu filtreGorevDurumu){
        List<GorevDTO> gorevDTOList = new ArrayList<>();

        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
            gorevDTOList = tesisDatabase.SelectGorevDTOListesi();

            if(filtreGorevDurumu.durum > 0)
                gorevDTOList = gorevDTOList.stream().filter(a->a.GorevDurumu == filtreGorevDurumu.durum).collect(Collectors.toList());

            if(filtreIl.getKodAlanlariId() > 0)
                gorevDTOList = gorevDTOList.stream().filter(a->a.Il.equals(filtreIl.getKodAlanlariAd())).collect(Collectors.toList());

            if(filtreIlce.getKodAlanlariId() > 0)
                gorevDTOList = gorevDTOList.stream().filter(a->a.Ilce.equals(filtreIlce.getKodAlanlariAd())).collect(Collectors.toList());

            if(StringHelper.IsStringValid(filtreTesisAdi))
                gorevDTOList = gorevDTOList.stream().filter(a->a.TesisAdi.toLowerCase().contains(filtreTesisAdi.toLowerCase())).collect(Collectors.toList());

            if(StringHelper.IsStringValid(filtreBelgeNo))
                gorevDTOList = gorevDTOList.stream().filter(a->a.BelgeNo.equals(filtreBelgeNo)).collect(Collectors.toList());
        }
        else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
            gorevDTOList = tesisDatabase.SelectGorevDTOListesi_SektorTemsilcisi();
        }

        if(gorevDTOList != null){
            AdapterTesisListesi adapter = new AdapterTesisListesi(getActivity(), gorevDTOList, FragmentTesisListesi.this);
            listTesisler.setAdapter(adapter);
        }
    }

    public void DetayaGit(GorevDTO selectedGorev){

        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
            if(selectedGorev.GorevDurumu != Enums.durum_gecmis_gorev){
                Intent intent = new Intent(getActivity().getApplicationContext(), ActivityTesisDetayYeni.class);
                intent.putExtra("tesisKoduId", selectedGorev.TesisKoduId);
                intent.putExtra("tesisId", selectedGorev.TesisId);
                startActivity(intent);
            }
        }
        else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
            if(!selectedGorev.SektorApiyeAktardiMi){
                Intent intent = new Intent(getActivity().getApplicationContext(), ActivityTesisDetayYeni.class);
                intent.putExtra("tesisKoduId", selectedGorev.TesisKoduId);
                intent.putExtra("tesisId", selectedGorev.TesisId);
                startActivity(intent);
            }
        }

    }

    public class ModelGorevDurumu{
        int durum;
        String durumAdi;

        @Override
        public String toString() {
            return WordUtils.capitalizeFully(durumAdi);
        }
    }

}
