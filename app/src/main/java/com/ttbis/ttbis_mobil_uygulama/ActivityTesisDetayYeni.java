package com.ttbis.ttbis_mobil_uygulama;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;

import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.TextView;

import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisUygulamaVerileri;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;

import org.apache.commons.text.WordUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ActivityTesisDetayYeni extends ActivityBase {

    LinearLayout layoutTabKunyeBilgileri;
    LinearLayout layoutTabKapasiteBilgileri;
    LinearLayout layoutTabDosyaArsivi;
    LinearLayout currentTab;
    Tesis tesisBilgisi;
    TesisUygulamaVerileri tesisUygulamaVerileri;
    TesisDatabase tesisDatabase;
    KodAlanlariDatabase kodAlanlariDatabase;
    EditText edtAd;
    EditText edtAdres;
    EditText edtIsletmeci;
    EditText edtYatirimTamamlanmaSuresi;
    Spinner spnDosyaTuru;
    Spinner spnIl;
    Spinner spnIlce;
    List<KodAlanlari> ilListesi = new ArrayList<>();
    List<KodAlanlari> ilceListesi = new ArrayList<>();
    List<KodAlanlari> dosyaTuruListesi = new ArrayList<>();
    TextView iconDegisimTesisAdi;
    TextView iconDegisimDosyaTuru;
    TextView iconDegisimIl;
    TextView iconDegisimIlce;
    TextView iconDegisimAdres;
    TextView iconDegisimIsletmeci;
    TextView iconDegisimYatirimTamamlanmaSuresi;
    LinearLayout layoutIsletmeci;
    LinearLayout layoutYatiriminTamamlanmaSuresi;
    boolean isOnCreate = true;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tesis_detay_yeni);

        new LoadPage().execute();
    }

    class LoadPage extends AsyncTask<Void, Void, Void>{

        @Override
        protected void onPreExecute() {
            LoadingStart("Yükleniyor..");
            ShowActionBar();
            InitializeComponents();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            tesisBilgisi = tesisDatabase.GetTesisBilgisi(getIntent().getIntExtra("tesisId", 0));
            InitializeTesisUygulamaBilgileri();
            ilListesi = kodAlanlariDatabase.GetKodAlanlariByKategoriId(Enums.KOD_KATEGORI_IL);
            ilceListesi = kodAlanlariDatabase.GetKodAlanlariByKategoriId(Enums.KOD_KATEGORI_ILCE);
            dosyaTuruListesi = kodAlanlariDatabase.GetKodAlanlariByKategoriId(Enums.KOD_KATEGORI_DOSYA_TURLERI);
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            IlSpinnerDoldur();
            DosyaTuruSpinnerDoldur();
            IkonlariAta(null);
            DegerleriAta();
            InitializeKunyeBilgileriDegisiklikIslemleri();

            Handler handler = new Handler();
            handler.postDelayed(new Runnable(){
                @Override
                public void run(){
                    LoadingEnd();
                    isOnCreate = false;
                }
            }, 1000);
        }
    }

    private void ShowActionBar() {
        View v = getLayoutInflater().inflate(R.layout.menu_siniflandirma, null);
        ActionBar actionBar = getSupportActionBar();
        actionBar.setDisplayHomeAsUpEnabled(false);
        actionBar.setDisplayShowHomeEnabled (false);
        actionBar.setDisplayShowCustomEnabled(true);
        actionBar.setDisplayShowTitleEnabled(false);
        actionBar.setCustomView(v);

        androidx.appcompat.widget.Toolbar parent = (androidx.appcompat.widget.Toolbar) v.getParent();
        parent.setPadding(0,0,0,0);
        parent.setContentInsetsAbsolute(0,0);

        ImageView btnKategoriAcKapat = v.findViewById(R.id.btnKategoriAcKapat);
        btnKategoriAcKapat.setVisibility(View.GONE);

        ImageView btnFiltreAcKapat = v.findViewById(R.id.btnFiltreAcKapat);
        btnFiltreAcKapat.setVisibility(View.GONE);
    }

    private void InitializeComponents(){
        layoutTabKunyeBilgileri = findViewById(R.id.layoutTabKunyeBilgileri);
        layoutTabKapasiteBilgileri = findViewById(R.id.layoutTabKapasiteBilgileri);
        layoutTabDosyaArsivi = findViewById(R.id.layoutTabDosyaArsivi);
        layoutIsletmeci = findViewById(R.id.layoutIsletmeci);
        layoutYatiriminTamamlanmaSuresi = findViewById(R.id.layoutYatiriminTamamlanmaSuresi);
        currentTab = layoutTabKunyeBilgileri;
        edtAd = findViewById(R.id.edtAd);
        edtAdres = findViewById(R.id.edtAdres);
        edtIsletmeci = findViewById(R.id.edtIsletmeci);
        edtYatirimTamamlanmaSuresi = findViewById(R.id.edtYatirimTamamlanmaSuresi);
        spnDosyaTuru = findViewById(R.id.spnDosyaTuru);
        spnIl = findViewById(R.id.spnIl);
        spnIlce = findViewById(R.id.spnIlce);
        iconDegisimTesisAdi = findViewById(R.id.iconDegisimTesisAdi);
        iconDegisimDosyaTuru = findViewById(R.id.iconDegisimDosyaTuru);
        iconDegisimIl = findViewById(R.id.iconDegisimIl);
        iconDegisimIlce = findViewById(R.id.iconDegisimIlce);
        iconDegisimAdres = findViewById(R.id.iconDegisimAdres);
        iconDegisimIsletmeci = findViewById(R.id.iconDegisimIsletmeci);
        iconDegisimYatirimTamamlanmaSuresi = findViewById(R.id.iconDegisimYatirimTamamlanmaSuresi);
        tesisDatabase = new TesisDatabase(getApplicationContext());
        kodAlanlariDatabase = new KodAlanlariDatabase(getApplicationContext());
    }

    private void InitializeTesisUygulamaBilgileri(){
        tesisUygulamaVerileri = tesisDatabase.TesisUygulamaVerileriGetir(tesisBilgisi.getTesisId());
        if(tesisUygulamaVerileri == null){

            TesisUygulamaVerileri eklenecekTesisUygulamaVerileri = new TesisUygulamaVerileri();

            eklenecekTesisUygulamaVerileri.setTesisId(tesisBilgisi.getTesisId());
            eklenecekTesisUygulamaVerileri.setAdres(tesisBilgisi.getAdres());
            eklenecekTesisUygulamaVerileri.setBoylam(tesisBilgisi.getBoylam());
            eklenecekTesisUygulamaVerileri.setDosyaTurId(tesisBilgisi.getDosyaTurId());
            eklenecekTesisUygulamaVerileri.setEnlem(tesisBilgisi.getEnlem());
            eklenecekTesisUygulamaVerileri.setIlAdi(tesisBilgisi.getIlAdi());
            eklenecekTesisUygulamaVerileri.setIlceAdi(tesisBilgisi.getIlceAdi());
            eklenecekTesisUygulamaVerileri.setIlceKodu(tesisBilgisi.getIlceKodu());
            eklenecekTesisUygulamaVerileri.setIlKodu(tesisBilgisi.getIlKodu());
            eklenecekTesisUygulamaVerileri.setSureYil(tesisBilgisi.getSureYil());
            eklenecekTesisUygulamaVerileri.setTesisAdi(tesisBilgisi.getTesisAdi());
            eklenecekTesisUygulamaVerileri.setTesisIsletmeci(tesisBilgisi.getTesisIsletmeci());

            tesisUygulamaVerileri = tesisDatabase.TesisUygulamaBilgileriEkle(eklenecekTesisUygulamaVerileri);

        }
    }

    private void DegerleriAta(){

        if(StringHelper.IsStringValid(tesisUygulamaVerileri.getTesisAdi()))
            edtAd.setText(WordUtils.capitalizeFully(tesisUygulamaVerileri.getTesisAdi()));

        if(StringHelper.IsStringValid(tesisUygulamaVerileri.getAdres()))
            edtAdres.setText(WordUtils.capitalizeFully(tesisUygulamaVerileri.getAdres()));

        if(StringHelper.IsStringValid(tesisUygulamaVerileri.getTesisIsletmeci()))
            edtIsletmeci.setText(WordUtils.capitalizeFully(tesisUygulamaVerileri.getTesisIsletmeci()));

        if(StringHelper.IsStringValid(String.valueOf(tesisUygulamaVerileri.getSureYil())) && tesisUygulamaVerileri.getSureYil() > 0)
            edtYatirimTamamlanmaSuresi.setText(WordUtils.capitalizeFully(String.valueOf(tesisUygulamaVerileri.getSureYil())));

        for (int i = 0; i < spnDosyaTuru.getCount(); i++) {
            KodAlanlari kodAlanlari = (KodAlanlari) spnDosyaTuru.getItemAtPosition(i);
            if (kodAlanlari.getKodAlanlariId() == tesisUygulamaVerileri.getDosyaTurId()) {
                spnDosyaTuru.setSelection(i);
                break;
            }
        }

        for (int i = 0; i < spnIl.getCount(); i++) {
            KodAlanlari kodAlanlari = (KodAlanlari) spnIl.getItemAtPosition(i);
            if (kodAlanlari.getEkKod().equals(tesisUygulamaVerileri.getIlKodu())) {
                spnIl.setSelection(i);
                break;
            }
        }

    }

    private void IkonlariAta(TextView textViewBakilacak){

        List<TextView> textViewIcons = new ArrayList<>();

        if(textViewBakilacak == null){
            textViewIcons.add(iconDegisimTesisAdi);
            textViewIcons.add(iconDegisimAdres);
            textViewIcons.add(iconDegisimYatirimTamamlanmaSuresi);
            textViewIcons.add(iconDegisimIsletmeci);
            textViewIcons.add(iconDegisimIl);
            textViewIcons.add(iconDegisimIlce);
            textViewIcons.add(iconDegisimDosyaTuru);
        }
        else
            textViewIcons.add(textViewBakilacak);

        for(TextView textView : textViewIcons){
            boolean degisimVarMi = false;
            String belgeVerisi = "";
            String uygulamaVerisi = "";

            if(textView == iconDegisimTesisAdi){
                belgeVerisi = tesisBilgisi.getTesisAdi();
                uygulamaVerisi = tesisUygulamaVerileri.getTesisAdi();
            }
            else if(textView == iconDegisimAdres){
                belgeVerisi = tesisBilgisi.getAdres();
                uygulamaVerisi = tesisUygulamaVerileri.getAdres();
            }
            else if(textView == iconDegisimIsletmeci){
                belgeVerisi = tesisBilgisi.getTesisIsletmeci();
                uygulamaVerisi = tesisUygulamaVerileri.getTesisIsletmeci();
            }
            else if(textView == iconDegisimYatirimTamamlanmaSuresi){
                belgeVerisi = String.valueOf(tesisBilgisi.getSureYil());
                uygulamaVerisi = String.valueOf(tesisUygulamaVerileri.getSureYil());
            }
            else if(textView == iconDegisimIl){
                belgeVerisi = String.valueOf(tesisBilgisi.getIlKodu());
                uygulamaVerisi = String.valueOf(tesisUygulamaVerileri.getIlKodu());
            }
            else if(textView == iconDegisimIlce){
                belgeVerisi = String.valueOf(tesisBilgisi.getIlceKodu());
                uygulamaVerisi = String.valueOf(tesisUygulamaVerileri.getIlceKodu());
            }
            else if(textView == iconDegisimDosyaTuru){
                belgeVerisi = String.valueOf(tesisBilgisi.getDosyaTurId());
                uygulamaVerisi = String.valueOf(tesisUygulamaVerileri.getDosyaTurId());
            }

            if(!StringHelper.IsStringValid(belgeVerisi))
                belgeVerisi = "";
            if(!StringHelper.IsStringValid(uygulamaVerisi))
                uygulamaVerisi = "";

            if(!belgeVerisi.toLowerCase().trim().equals(uygulamaVerisi.toLowerCase().trim())){
                degisimVarMi = true;
            }

            if(degisimVarMi){
                textView.setBackground(getResources().getDrawable(R.drawable.textview_kunye_uygulamada));
                textView.setTextColor(getResources().getColor(R.color.cevaplanmisSoruBaslik));
                textView.setText("U");
            }
            else{
                textView.setBackground(getResources().getDrawable(R.drawable.textview_kunye_belgede));
                textView.setTextColor(getResources().getColor(R.color.colorRedBold));
                textView.setText("B");
            }
        }

    }

    private void InitializeKunyeBilgileriDegisiklikIslemleri(){

        //region Ad Değişikliği

        edtAd.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence girilenDeger, int i, int i1, int i2) {
                tesisUygulamaVerileri.setTesisAdi(girilenDeger.toString());
                tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);
                IkonlariAta(iconDegisimTesisAdi);
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        //endregion

        //region Adres Değişikliği

        edtAdres.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence girilenDeger, int i, int i1, int i2) {
                tesisUygulamaVerileri.setAdres(girilenDeger.toString());
                tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);
                IkonlariAta(iconDegisimAdres);
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        //endregion

        //region İşletmeci Değişikliği

        edtIsletmeci.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence girilenDeger, int i, int i1, int i2) {
                tesisUygulamaVerileri.setTesisIsletmeci(girilenDeger.toString());
                tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);
                IkonlariAta(iconDegisimIsletmeci);
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        //endregion

        //region Süre Yıl Değişikliği

        edtYatirimTamamlanmaSuresi.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence girilenDeger, int i, int i1, int i2) {
                tesisUygulamaVerileri.setSureYil(Integer.parseInt(girilenDeger.toString()));
                tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);
                IkonlariAta(iconDegisimYatirimTamamlanmaSuresi);
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        //endregion

    }

    public void IlSpinnerDoldur(){

        try{
            ArrayAdapter adapter = new ArrayAdapter(this, R.layout.layout_spinner_text, ilListesi);
            adapter.setDropDownViewResource(R.layout.layout_spinner_dropdown);
            spnIl.setAdapter(adapter);

            spnIl.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {

                    if(!isOnCreate){
                        tesisUygulamaVerileri.setIlAdi(((KodAlanlari)spnIl.getSelectedItem()).getKodAlanlariAd());
                        tesisUygulamaVerileri.setIlKodu(((KodAlanlari)spnIl.getSelectedItem()).getEkKod());
                        tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);
                        IkonlariAta(iconDegisimIl);
                    }

                    int selectedIlId = ((KodAlanlari)spnIl.getItemAtPosition(i)).getKodAlanlariId();
                    IlceSpinnerDoldur(selectedIlId);
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getApplicationContext(), ex);
        }

    }

    public void IlceSpinnerDoldur(int ilKodAlaniId){

        try{
            List<KodAlanlari> listelenecekIlceler = ilceListesi.stream().filter(k->k.getKodAlanlariParentId() == ilKodAlaniId).collect(Collectors.toList());
            ArrayAdapter adapter = new ArrayAdapter(this, R.layout.layout_spinner_text, listelenecekIlceler);
            adapter.setDropDownViewResource(R.layout.layout_spinner_dropdown);
            spnIlce.setAdapter(adapter);

            spnIlce.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    if(!isOnCreate){
                        tesisUygulamaVerileri.setIlceAdi(((KodAlanlari)spnIlce.getSelectedItem()).getKodAlanlariAd());
                        tesisUygulamaVerileri.setIlceKodu(((KodAlanlari)spnIlce.getSelectedItem()).getEkKod());
                        tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);
                        IkonlariAta(iconDegisimIlce);
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });

            if(isOnCreate){
                for (int i = 0; i < spnIlce.getCount(); i++) {
                    KodAlanlari kodAlanlari = (KodAlanlari) spnIlce.getItemAtPosition(i);
                    if (kodAlanlari.getEkKod().equals(tesisUygulamaVerileri.getIlceKodu())) {
                        spnIlce.setSelection(i);
                        IkonlariAta(iconDegisimIlce);
                        break;
                    }
                }
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getApplicationContext(), ex);
        }

    }

    public void DosyaTuruSpinnerDoldur(){

        try{
            ArrayAdapter adapter = new ArrayAdapter(this, R.layout.layout_spinner_text, dosyaTuruListesi);
            adapter.setDropDownViewResource(R.layout.layout_spinner_dropdown);
            spnDosyaTuru.setAdapter(adapter);

            spnDosyaTuru.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    if(!isOnCreate){
                        tesisUygulamaVerileri.setDosyaTurId(((KodAlanlari)spnDosyaTuru.getSelectedItem()).getKodAlanlariId());
                        tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);
                        IkonlariAta(iconDegisimDosyaTuru);
                    }

                    if(((KodAlanlari)spnDosyaTuru.getSelectedItem()).getKodAlanlariId() == Enums.KOD_ALANLARI_DOSYA_TURU_TIB){
                        layoutIsletmeci.setVisibility(View.VISIBLE);
                        layoutYatiriminTamamlanmaSuresi.setVisibility(View.GONE);
                    }
                    else if(((KodAlanlari)spnDosyaTuru.getSelectedItem()).getKodAlanlariId() == Enums.KOD_ALANLARI_DOSYA_TURU_TYB){
                        layoutIsletmeci.setVisibility(View.GONE);
                        layoutYatiriminTamamlanmaSuresi.setVisibility(View.VISIBLE);
                    }
                    else if(((KodAlanlari)spnDosyaTuru.getSelectedItem()).getKodAlanlariId() == Enums.KOD_ALANLARI_DOSYA_TURU_KTIB){
                        layoutIsletmeci.setVisibility(View.VISIBLE);
                        layoutYatiriminTamamlanmaSuresi.setVisibility(View.VISIBLE);
                    }
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getApplicationContext(), ex);
        }

    }

    public void TabDegistir(View view) {
        LinearLayout clickedLayout = (LinearLayout) view;
        if(clickedLayout != currentTab){
            currentTab = clickedLayout;
            layoutTabKunyeBilgileri.setBackgroundColor(getResources().getColor(R.color.colorPrimary));
            layoutTabKapasiteBilgileri.setBackgroundColor(getResources().getColor(R.color.colorPrimary));
            layoutTabDosyaArsivi.setBackgroundColor(getResources().getColor(R.color.colorPrimary));
            view.setBackgroundColor(getResources().getColor(R.color.colorSecondary));
        }
    }
}
