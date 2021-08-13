package com.ttbis.ttbis_mobil_uygulama;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import androidx.appcompat.app.ActionBar;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Intent;
import android.content.IntentSender;
import android.graphics.Color;
import android.location.Location;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.text.Editable;
import android.text.Html;
import android.text.TextWatcher;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.GridView;
import android.widget.HeaderViewListAdapter;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

import com.github.barteksc.pdfviewer.util.FitPolicy;
import com.github.clans.fab.FloatingActionButton;
import com.github.clans.fab.FloatingActionMenu;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsStatusCodes;
import com.google.android.gms.maps.CameraUpdateFactory;
import com.google.android.gms.maps.GoogleMap;
import com.google.android.gms.maps.OnMapReadyCallback;
import com.google.android.gms.maps.SupportMapFragment;
import com.google.android.gms.maps.model.CameraPosition;
import com.google.android.gms.maps.model.LatLng;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterBelgeSahibi;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterEkOzellik;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterEvrakListesi;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterIndirilebilirEvrakListesi;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterKapasiteListesi;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterMalSahibi;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterOzellik;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterOzellikSiniflandirmaSecimi;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterRuhsatBilgisi;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.EvrakFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.TesisFunctions;
import com.ttbis.ttbis_mobil_uygulama.Database.EvrakDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.FormDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.CevapDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.EvrakDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.KapasiteDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Evrak;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.SektorTemsilcisi;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisBelgeSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisEkOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisMalSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisRuhsatBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisUygulamaVerileri;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.KeyboardHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ValidationHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelOzellikEklemeSonuc;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;
import com.ttbis.ttbis_mobil_uygulama.Model.SpinnerModelTesisOzellik;

import org.apache.commons.text.WordUtils;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;

import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ActivityTesisDetayYeni extends ActivityBase implements GoogleApiClient.ConnectionCallbacks, OnMapReadyCallback {

    //region Tanımlamalar

    GoogleMap myMap;

    AlertDialog dialogKonum;
    View dialogViewKonum;
    Button konumuAyarla;

    AlertDialog dialogBelgeSahibiIslemleri;
    View dialogViewBelgeSahibiIslemleri;

    AlertDialog dialogOzellikIslemleri;
    View dialogViewOzellikIslemleri;

    AlertDialog dialogMalSahibiIslemleri;
    View dialogViewMalSahibiIslemleri;

    AlertDialog dialogRuhsatBilgisiIslemleri;
    View dialogViewRuhsatBilgisiIslemleri;

    AlertDialog dialogEkOzellikIslemleri;
    View dialogViewEkOzellikIslemleri;

    LinearLayout layoutTabKunyeBilgileri;
    LinearLayout layoutTabKapasiteBilgileri;
    LinearLayout layoutTabDosyaArsivi;
    LinearLayout layoutContainer;
    LinearLayout currentTab;
    int tesisKoduId = 0;
    Tesis tesisBilgisi;
    TesisUygulamaVerileri tesisUygulamaVerileri;
    TesisDatabase tesisDatabase;
    KodAlanlariDatabase kodAlanlariDatabase;
    EvrakDatabase evrakDatabase;
    Button btnSiniflandirmayaGit;
    EditText edtAd;
    EditText edtAdres;
    EditText edtIsletmeci;
    EditText edtYatirimTamamlanmaSuresi;
    EditText edtTesisOzellik;
    EditText edtBelgeSahibi;
    EditText edtMalSahibi;
    EditText edtRuhsatBilgisi;
    EditText edtEkOzellikBilgisi;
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
    TextView iconDegisimTesisOzellik;
    TextView iconDegisimBelgeSahibi;
    TextView iconDegisimMalSahibi;
    TextView iconDegisimRuhsatBilgileri;
    TextView iconDegisimEkOzellikBilgileri;
    RelativeLayout layoutIsletmeci;
    RelativeLayout layoutYatiriminTamamlanmaSuresi;
    RelativeLayout layoutYatiriminTamamlanmaSuresiBaslik;
    RelativeLayout layoutIsletmeciBaslik;
    boolean isOnCreate = true;

    List<TesisOzellik> belgedeOzellikVerileri = new ArrayList<>();
    List<TesisBelgeSahibi> belgedeBelgeSahibiVerileri = new ArrayList<>();
    List<TesisMalSahibi> belgedeMalSahibiVerileri = new ArrayList<>();
    List<TesisRuhsatBilgileri> belgedeRuhsatBilgisiVerileri = new ArrayList<>();
    List<TesisEkOzellik> belgedeEkOzellikVerileri = new ArrayList<>();

    List<TesisOzellik> uygulamadaOzellikVerileri = new ArrayList<>();
    List<TesisBelgeSahibi> uygulamadaBelgeSahibiVerileri = new ArrayList<>();
    List<TesisMalSahibi> uygulamadaMalSahibiVerileri = new ArrayList<>();
    List<TesisRuhsatBilgileri> uygulamadaRuhsatBilgisiVerileri = new ArrayList<>();
    List<TesisEkOzellik> uygulamadaEkOzellikVerileri = new ArrayList<>();

    RecyclerView listOzellikBilgileri;
    RecyclerView listBelgeSahibiBilgileri;
    RecyclerView listMalSahibiBilgileri;
    RecyclerView listRuhsatBilgileri;
    RecyclerView listEkOzellikBilgileri;

    AlertDialog dialogSilmeIslemi;
    View dialogViewSilmeIslemi;

    AlertDialog dialogBilesikTesisSecimIslemi;
    View dialogViewBilesikTesisSecimIslemi;
    ListView listBilesikTesisSecimi;

    ViewGroup listKapasiteHeader;

    ListView listDosyalar;
    ViewGroup listDosyalarHeader;
    ListView listIndirilebilirDosyalar;
    ViewGroup listIndirilebilirDosyalarHeader;
    TextView txtDosyaAciklama;
    TextView txtDosyaArsiviAciklamasi;
    com.github.barteksc.pdfviewer.PDFView pdfOnizleme;

    LinearLayout layoutKunyeBilgileri;
    LinearLayout layoutKapasiteBilgileri;
    LinearLayout layoutDosyaArsivi;
    LinearLayout layoutOnizleme;
    LinearLayout layoutIndirilebilirDosyalar;

    List<KapasiteDTO> kapasiteDTOList;
    List<EvrakDTO> evrakDTOList;

    TextView belgeVerisineDonTesisAdi;
    TextView belgeVerisineDonAdres;
    TextView belgeVerisineDonBelgeSahibi;
    TextView belgeVerisineDonDosyaTuru;
    TextView belgeVerisineDonEkOzellik;
    TextView belgeVerisineDonIl;
    TextView belgeVerisineDonIlce;
    TextView belgeVerisineDonIsletmeci;
    TextView belgeVerisineDonMalSahibi;
    TextView belgeVerisineDonOzellik;
    TextView belgeVerisineDonRuhsatBilgisi;
    TextView belgeVerisineDonSureYil;

    FloatingActionMenu islemlerMenu;
    FloatingActionButton fabSenkronizeEt, fabSiniflandirmayaGit;

    RelativeLayout layoutPasif;

    ImageView imgTabKunyeBilgileri;
    ImageView imgTabKapasiteBilgileri;
    ImageView imgTabDosya;

    TextView txtTabKunyeBilgileri;
    TextView txtTabKapasiteBilgileri;
    TextView txtTabDosya;

    //endregion

    //region Sayfa Açılırken Çalışacak Metotlar

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tesis_detay_yeni);

        new LoadPage().execute();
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

        belgeVerisineDonTesisAdi = findViewById(R.id.belgeVerisineDonTesisAdi);
        belgeVerisineDonAdres = findViewById(R.id.belgeVerisineDonAdres);
        belgeVerisineDonBelgeSahibi = findViewById(R.id.belgeVerisineDonBelgeSahibi);
        belgeVerisineDonDosyaTuru = findViewById(R.id.belgeVerisineDonDosyaTuru);
        belgeVerisineDonEkOzellik = findViewById(R.id.belgeVerisineDonEkOzellik);
        belgeVerisineDonIl = findViewById(R.id.belgeVerisineDonIl);
        belgeVerisineDonIlce = findViewById(R.id.belgeVerisineDonIlce);
        belgeVerisineDonIsletmeci = findViewById(R.id.belgeVerisineDonIsletmeci);
        belgeVerisineDonMalSahibi = findViewById(R.id.belgeVerisineDonMalSahibi);
        belgeVerisineDonOzellik = findViewById(R.id.belgeVerisineDonOzellik);
        belgeVerisineDonRuhsatBilgisi = findViewById(R.id.belgeVerisineDonRuhsatBilgisi);
        belgeVerisineDonSureYil = findViewById(R.id.belgeVerisineDonSureYil);

        layoutTabKunyeBilgileri = findViewById(R.id.layoutTabKunyeBilgileri);
        layoutTabKapasiteBilgileri = findViewById(R.id.layoutTabKapasiteBilgileri);
        layoutTabDosyaArsivi = findViewById(R.id.layoutTabDosyaArsivi);
        layoutIsletmeci = findViewById(R.id.layoutIsletmeci);
        layoutYatiriminTamamlanmaSuresi = findViewById(R.id.layoutYatiriminTamamlanmaSuresi);
        layoutYatiriminTamamlanmaSuresiBaslik = findViewById(R.id.layoutYatiriminTamamlanmaSuresiBaslik);
        layoutIsletmeciBaslik = findViewById(R.id.layoutIsletmeciBaslik);
       // currentTab = layoutTabKunyeBilgileri;
        edtAd = findViewById(R.id.edtAd);
        edtAdres = findViewById(R.id.edtAdres);
        edtIsletmeci = findViewById(R.id.edtIsletmeci);
        edtYatirimTamamlanmaSuresi = findViewById(R.id.edtYatirimTamamlanmaSuresi);
        edtTesisOzellik = findViewById(R.id.edtTesisOzellik);
        edtBelgeSahibi = findViewById(R.id.edtBelgeSahibi);
        edtMalSahibi = findViewById(R.id.edtMalSahibi);
        edtRuhsatBilgisi = findViewById(R.id.edtRuhsatBilgisi);
        edtEkOzellikBilgisi = findViewById(R.id.edtEkOzellikBilgisi);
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
        iconDegisimTesisOzellik = findViewById(R.id.iconDegisimTesisOzellik);
        iconDegisimBelgeSahibi = findViewById(R.id.iconDegisimBelgeSahibi);
        iconDegisimMalSahibi = findViewById(R.id.iconDegisimMalSahibi);
        iconDegisimRuhsatBilgileri = findViewById(R.id.iconDegisimRuhsatBilgileri);
        iconDegisimEkOzellikBilgileri = findViewById(R.id.iconDegisimEkOzellikBilgileri);
        listDosyalar = findViewById(R.id.listDosyalar);
        listIndirilebilirDosyalar = findViewById(R.id.listIndirilebilirDosyalar);
        layoutKunyeBilgileri = findViewById(R.id.layoutKunyeBilgileri);
        layoutKapasiteBilgileri = findViewById(R.id.layoutKapasiteBilgileri);
        layoutDosyaArsivi = findViewById(R.id.layoutDosyaArsivi);
        layoutOnizleme = findViewById(R.id.layoutOnizleme);
        layoutIndirilebilirDosyalar = findViewById(R.id.layoutIndirilebilirDosyalar);
        txtDosyaAciklama = findViewById(R.id.txtDosyaAciklama);
        txtDosyaArsiviAciklamasi = findViewById(R.id.txtDosyaArsiviAciklamasi);
        pdfOnizleme = findViewById(R.id.pdfOnizleme);
        tesisDatabase = new TesisDatabase(getApplicationContext());
        kodAlanlariDatabase = new KodAlanlariDatabase(getApplicationContext());
        evrakDatabase = new EvrakDatabase(getApplicationContext());
        btnSiniflandirmayaGit = findViewById(R.id.btnSiniflandirmayaGit);
        layoutContainer = findViewById(R.id.layoutContainer);
        layoutPasif = findViewById(R.id.layoutPasif);

        imgTabKunyeBilgileri = findViewById(R.id.imgTabKunyeBilgileri);
        imgTabKapasiteBilgileri = findViewById(R.id.imgTabKapasiteBilgileri);
        imgTabDosya = findViewById(R.id.imgTabDosya);
        txtTabKunyeBilgileri = findViewById(R.id.txtTabKunyeBilgileri);
        txtTabKapasiteBilgileri = findViewById(R.id.txtTabKapasiteBilgileri);
        txtTabDosya = findViewById(R.id.txtTabDosya);

        txtTabKunyeBilgileri.setZ(10);
        txtTabKapasiteBilgileri.setZ(10);
        txtTabDosya.setZ(10);

        fabSiniflandirmayaGit = (FloatingActionButton) findViewById(R.id.fabSiniflandirmayaGit);
        fabSenkronizeEt = (FloatingActionButton) findViewById(R.id.fabSenkronizeEt);
        islemlerMenu = (FloatingActionMenu) findViewById(R.id.islemlerMenu);

        islemlerMenu.setAnimated(false);
        islemlerMenu.setIconAnimated(false);
        islemlerMenu.setAnimationDelayPerItem(0);
        islemlerMenu.getMenuIconView().setImageResource(R.drawable.ic_fab_islemler);

        islemlerMenu.setOnMenuToggleListener(new FloatingActionMenu.OnMenuToggleListener() {
            @Override
            public void onMenuToggle(boolean opened) {
                if (opened){
                    fabSenkronizeEt.setLabelText("Senkronize Et");
                    fabSiniflandirmayaGit.setLabelText("Sınıflandırmaya Git");
                    layoutPasif.setVisibility(View.VISIBLE);
                }
                else{
                    fabSenkronizeEt.setLabelText(" ");
                    fabSiniflandirmayaGit.setLabelText(" ");
                    layoutPasif.setVisibility(View.GONE);
                }
            }
        });

        layoutPasif.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (islemlerMenu.isOpened()) {
                    islemlerMenu.close(false);
                    fabSenkronizeEt.setLabelText(" ");
                    fabSiniflandirmayaGit.setLabelText(" ");
                    layoutPasif.setVisibility(View.GONE);
                }
            }
        });

        fabSiniflandirmayaGit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                islemlerMenu.close(false);
                fabSenkronizeEt.setLabelText(" ");
                fabSiniflandirmayaGit.setLabelText(" ");
                layoutPasif.setVisibility(View.GONE);
                SiniflandirmayaGit();
            }
        });

        fabSenkronizeEt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                //KonumDialogAc();
            }
        });

    }

    class LoadPage extends AsyncTask<Void, Void, Void>{

        @Override
        protected void onPreExecute() {
            LoadingStart("Yükleniyor..");
            ShowActionBar();
            InitializeComponents();
            InitializeListDosyalar();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            tesisBilgisi = tesisDatabase.GetTesisBilgisi(getIntent().getIntExtra("tesisId", 0));
            tesisKoduId = getIntent().getIntExtra("tesisKoduId", 0);
            InitializeTesisUygulamaBilgileri();
            ilListesi = kodAlanlariDatabase.GetKodAlanlariByKategoriId(Enums.KOD_KATEGORI_IL);
            ilceListesi = kodAlanlariDatabase.GetKodAlanlariByKategoriId(Enums.KOD_KATEGORI_ILCE);
            dosyaTuruListesi = kodAlanlariDatabase.GetKodAlanlariByKategoriId(Enums.KOD_KATEGORI_DOSYA_TURLERI);
            kapasiteDTOList = tesisDatabase.GetKapasiteDTOByTesisId(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
            evrakDTOList = evrakDatabase.SelectEvrakListesiByTesisId(tesisBilgisi.getTesisId());

            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            IlSpinnerDoldur();
            DosyaTuruSpinnerDoldur();
            IlgiliButonlariAta();
            DegerleriAta();
            InitializeKunyeBilgileriDegisiklikIslemleri();
            KapasiteListele();
            EvrakListele();
            if(getIntent().getIntExtra("baslangic", 0) == 3){
                TabDegistir(layoutTabDosyaArsivi);
            }
            else{
                TabDegistir(layoutTabKunyeBilgileri);
            }
            SektorTemsilcisiIcinKisitla();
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

    private void SektorTemsilcisiIcinKisitla() {
        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
            layoutTabDosyaArsivi.setVisibility(View.GONE);

            LinearLayout.LayoutParams paramsDosyaArsivi = (LinearLayout.LayoutParams) layoutTabDosyaArsivi.getLayoutParams();
            paramsDosyaArsivi.weight = 0.0f;
            layoutTabDosyaArsivi.setLayoutParams(paramsDosyaArsivi);

            LinearLayout.LayoutParams paramsKapasite = (LinearLayout.LayoutParams) layoutTabKapasiteBilgileri.getLayoutParams();
            paramsKapasite.weight = 1.5f;
            layoutTabKapasiteBilgileri.setLayoutParams(paramsKapasite);

            LinearLayout.LayoutParams paramsKunye = (LinearLayout.LayoutParams) layoutTabKunyeBilgileri.getLayoutParams();
            paramsKunye.weight = 1.5f;
            layoutTabKunyeBilgileri.setLayoutParams(paramsKunye);

            fabSenkronizeEt.setVisibility(View.GONE);
        }
    }

    //endregion

    //region Belge-Uygulama Verilerini Karşılaştıran Metotlar

    private void IlgiliButonlariAta(){
        TesisAdiDurumKontrol();
        DosyaTuruDurumKontrol();
        IlDurumKontrol();
        IlceDurumKontrol();
        AdresDurumKontrol();
        IsletmeciDurumKontrol();
        SureYilDurumKontrol();
        TurSinifDurumKontrol();
        BelgeSahibiDurumKontrol();
        MalSahibiDurumKontrol();
        RuhsatDurumKontrol();
        EkOzellikDurumKontrol();
    }

    private void TesisAdiDurumKontrol() {
        if(tesisUygulamaVerileri.getTesisAdi().trim().toLowerCase().equals(tesisBilgisi.getTesisAdi().trim().toLowerCase())){
            belgeVerisineDonTesisAdi.setVisibility(View.INVISIBLE);
            iconDegisimTesisAdi.setText("B");
            iconDegisimTesisAdi.setTextColor(getResources().getColor(R.color.colorRedBold));
            iconDegisimTesisAdi.setBackground(getResources().getDrawable(R.drawable.textview_belgede_ikon));
        }
        else{
            belgeVerisineDonTesisAdi.setVisibility(View.VISIBLE);
            iconDegisimTesisAdi.setText("U");
            iconDegisimTesisAdi.setTextColor(getResources().getColor(R.color.cevaplanmisSoruBaslik));
            iconDegisimTesisAdi.setBackground(getResources().getDrawable(R.drawable.textview_uygulamada_ikon));
        }
    }

    private void DosyaTuruDurumKontrol() {
        if(tesisUygulamaVerileri.getDosyaTurId() == tesisBilgisi.getDosyaTurId()){
            belgeVerisineDonDosyaTuru.setVisibility(View.INVISIBLE);
            iconDegisimDosyaTuru.setText("B");
            iconDegisimDosyaTuru.setTextColor(getResources().getColor(R.color.colorRedBold));
            iconDegisimDosyaTuru.setBackground(getResources().getDrawable(R.drawable.textview_belgede_ikon));
        }
        else{
            belgeVerisineDonDosyaTuru.setVisibility(View.VISIBLE);
            iconDegisimDosyaTuru.setText("U");
            iconDegisimDosyaTuru.setTextColor(getResources().getColor(R.color.cevaplanmisSoruBaslik));
            iconDegisimDosyaTuru.setBackground(getResources().getDrawable(R.drawable.textview_uygulamada_ikon));
        }
    }

    private void IlDurumKontrol() {
        if(tesisUygulamaVerileri.getIlKodu().equals(tesisBilgisi.getIlKodu())){
            belgeVerisineDonIl.setVisibility(View.INVISIBLE);
            iconDegisimIl.setText("B");
            iconDegisimIl.setTextColor(getResources().getColor(R.color.colorRedBold));
            iconDegisimIl.setBackground(getResources().getDrawable(R.drawable.textview_belgede_ikon));
        }
        else{
            belgeVerisineDonIl.setVisibility(View.VISIBLE);
            iconDegisimIl.setText("U");
            iconDegisimIl.setTextColor(getResources().getColor(R.color.cevaplanmisSoruBaslik));
            iconDegisimIl.setBackground(getResources().getDrawable(R.drawable.textview_uygulamada_ikon));
        }
    }

    private void IlceDurumKontrol() {
        if(tesisUygulamaVerileri.getIlceKodu().equals(tesisBilgisi.getIlceKodu())){
            belgeVerisineDonIlce.setVisibility(View.INVISIBLE);
            iconDegisimIlce.setText("B");
            iconDegisimIlce.setTextColor(getResources().getColor(R.color.colorRedBold));
            iconDegisimIlce.setBackground(getResources().getDrawable(R.drawable.textview_belgede_ikon));
        }
        else{
            belgeVerisineDonIlce.setVisibility(View.VISIBLE);
            iconDegisimIlce.setText("U");
            iconDegisimIlce.setTextColor(getResources().getColor(R.color.cevaplanmisSoruBaslik));
            iconDegisimIlce.setBackground(getResources().getDrawable(R.drawable.textview_uygulamada_ikon));
        }
    }

    private void AdresDurumKontrol() {
        if(tesisUygulamaVerileri.getAdres().trim().toLowerCase().equals(tesisBilgisi.getAdres().trim().toLowerCase())){
            belgeVerisineDonAdres.setVisibility(View.INVISIBLE);
            iconDegisimAdres.setText("B");
            iconDegisimAdres.setTextColor(getResources().getColor(R.color.colorRedBold));
            iconDegisimAdres.setBackground(getResources().getDrawable(R.drawable.textview_belgede_ikon));
        }
        else {
            belgeVerisineDonAdres.setVisibility(View.VISIBLE);
            iconDegisimAdres.setText("U");
            iconDegisimAdres.setTextColor(getResources().getColor(R.color.cevaplanmisSoruBaslik));
            iconDegisimAdres.setBackground(getResources().getDrawable(R.drawable.textview_uygulamada_ikon));
        }
    }

    private void IsletmeciDurumKontrol() {
        if(tesisUygulamaVerileri.getTesisIsletmeci().trim().toLowerCase().equals(tesisBilgisi.getTesisIsletmeci().trim().toLowerCase())){
            belgeVerisineDonIsletmeci.setVisibility(View.INVISIBLE);
            iconDegisimIsletmeci.setText("B");
            iconDegisimIsletmeci.setTextColor(getResources().getColor(R.color.colorRedBold));
            iconDegisimIsletmeci.setBackground(getResources().getDrawable(R.drawable.textview_belgede_ikon));
        }
        else{
            belgeVerisineDonIsletmeci.setVisibility(View.VISIBLE);
            iconDegisimIsletmeci.setText("U");
            iconDegisimIsletmeci.setTextColor(getResources().getColor(R.color.cevaplanmisSoruBaslik));
            iconDegisimIsletmeci.setBackground(getResources().getDrawable(R.drawable.textview_uygulamada_ikon));
        }
    }

    private void SureYilDurumKontrol() {
        if(tesisUygulamaVerileri.getSureYil() == tesisBilgisi.getSureYil()) {
            belgeVerisineDonSureYil.setVisibility(View.INVISIBLE);
            iconDegisimYatirimTamamlanmaSuresi.setText("B");
            iconDegisimYatirimTamamlanmaSuresi.setTextColor(getResources().getColor(R.color.colorRedBold));
            iconDegisimYatirimTamamlanmaSuresi.setBackground(getResources().getDrawable(R.drawable.textview_belgede_ikon));
        }
        else {
            belgeVerisineDonSureYil.setVisibility(View.VISIBLE);
            iconDegisimYatirimTamamlanmaSuresi.setText("U");
            iconDegisimYatirimTamamlanmaSuresi.setTextColor(getResources().getColor(R.color.cevaplanmisSoruBaslik));
            iconDegisimYatirimTamamlanmaSuresi.setBackground(getResources().getDrawable(R.drawable.textview_uygulamada_ikon));
        }
    }

    private void TurSinifDurumKontrol() {
        String belgeVerisi = StringHelper.TesisOzellikStringAl(belgedeOzellikVerileri, getApplicationContext());
        String uygulamaVerisi = StringHelper.TesisOzellikStringAl(uygulamadaOzellikVerileri, getApplicationContext());

        if(belgeVerisi.toLowerCase().trim().equals(uygulamaVerisi.toLowerCase().trim())){
            belgeVerisineDonOzellik.setVisibility(View.INVISIBLE);
            iconDegisimTesisOzellik.setText("B");
            iconDegisimTesisOzellik.setTextColor(getResources().getColor(R.color.colorRedBold));
            iconDegisimTesisOzellik.setBackground(getResources().getDrawable(R.drawable.textview_belgede_ikon));
        }
        else{
            belgeVerisineDonOzellik.setVisibility(View.VISIBLE);
            iconDegisimTesisOzellik.setText("U");
            iconDegisimTesisOzellik.setTextColor(getResources().getColor(R.color.cevaplanmisSoruBaslik));
            iconDegisimTesisOzellik.setBackground(getResources().getDrawable(R.drawable.textview_uygulamada_ikon));
        }
    }

    private void BelgeSahibiDurumKontrol() {
        String belgeVerisi = StringHelper.TesisBelgeSahibiStringAl(belgedeBelgeSahibiVerileri, getApplicationContext());
        String uygulamaVerisi = StringHelper.TesisBelgeSahibiStringAl(uygulamadaBelgeSahibiVerileri, getApplicationContext());

        if(belgeVerisi.toLowerCase().trim().equals(uygulamaVerisi.toLowerCase().trim())){
            belgeVerisineDonBelgeSahibi.setVisibility(View.INVISIBLE);
            iconDegisimBelgeSahibi.setText("B");
            iconDegisimBelgeSahibi.setTextColor(getResources().getColor(R.color.colorRedBold));
            iconDegisimBelgeSahibi.setBackground(getResources().getDrawable(R.drawable.textview_belgede_ikon));
        }
        else{
            belgeVerisineDonBelgeSahibi.setVisibility(View.VISIBLE);
            iconDegisimBelgeSahibi.setText("U");
            iconDegisimBelgeSahibi.setTextColor(getResources().getColor(R.color.cevaplanmisSoruBaslik));
            iconDegisimBelgeSahibi.setBackground(getResources().getDrawable(R.drawable.textview_uygulamada_ikon));
        }
    }

    private void MalSahibiDurumKontrol() {
        String belgeVerisi = StringHelper.TesisMalSahibiStringAl(belgedeMalSahibiVerileri, getApplicationContext());
        String uygulamaVerisi = StringHelper.TesisMalSahibiStringAl(uygulamadaMalSahibiVerileri, getApplicationContext());

        if(belgeVerisi.toLowerCase().trim().equals(uygulamaVerisi.toLowerCase().trim())){
            belgeVerisineDonMalSahibi.setVisibility(View.INVISIBLE);
            iconDegisimMalSahibi.setText("B");
            iconDegisimMalSahibi.setTextColor(getResources().getColor(R.color.colorRedBold));
            iconDegisimMalSahibi.setBackground(getResources().getDrawable(R.drawable.textview_belgede_ikon));
        }
        else{
            belgeVerisineDonMalSahibi.setVisibility(View.VISIBLE);
            iconDegisimMalSahibi.setText("U");
            iconDegisimMalSahibi.setTextColor(getResources().getColor(R.color.cevaplanmisSoruBaslik));
            iconDegisimMalSahibi.setBackground(getResources().getDrawable(R.drawable.textview_uygulamada_ikon));
        }
    }

    private void RuhsatDurumKontrol() {
        String belgeVerisi = StringHelper.TesisRuhsatBilgisiStringAl(belgedeRuhsatBilgisiVerileri, getApplicationContext());
        String uygulamaVerisi = StringHelper.TesisRuhsatBilgisiStringAl(uygulamadaRuhsatBilgisiVerileri, getApplicationContext());

        if(belgeVerisi.toLowerCase().trim().equals(uygulamaVerisi.toLowerCase().trim())){
            belgeVerisineDonRuhsatBilgisi.setVisibility(View.INVISIBLE);
            iconDegisimRuhsatBilgileri.setText("B");
            iconDegisimRuhsatBilgileri.setTextColor(getResources().getColor(R.color.colorRedBold));
            iconDegisimRuhsatBilgileri.setBackground(getResources().getDrawable(R.drawable.textview_belgede_ikon));
        }
        else{
            belgeVerisineDonRuhsatBilgisi.setVisibility(View.VISIBLE);
            iconDegisimRuhsatBilgileri.setText("U");
            iconDegisimRuhsatBilgileri.setTextColor(getResources().getColor(R.color.cevaplanmisSoruBaslik));
            iconDegisimRuhsatBilgileri.setBackground(getResources().getDrawable(R.drawable.textview_uygulamada_ikon));
        }
    }

    private void EkOzellikDurumKontrol() {
        String belgeVerisi = StringHelper.TesisEkOzellikBilgisiStringAl(belgedeEkOzellikVerileri, getApplicationContext());
        String uygulamaVerisi = StringHelper.TesisEkOzellikBilgisiStringAl(uygulamadaEkOzellikVerileri, getApplicationContext());

        if(belgeVerisi.toLowerCase().trim().equals(uygulamaVerisi.toLowerCase().trim())){
            belgeVerisineDonEkOzellik.setVisibility(View.INVISIBLE);
            iconDegisimEkOzellikBilgileri.setText("B");
            iconDegisimEkOzellikBilgileri.setTextColor(getResources().getColor(R.color.colorRedBold));
            iconDegisimEkOzellikBilgileri.setBackground(getResources().getDrawable(R.drawable.textview_belgede_ikon));
        }
        else{
            belgeVerisineDonEkOzellik.setVisibility(View.VISIBLE);
            iconDegisimEkOzellikBilgileri.setText("U");
            iconDegisimEkOzellikBilgileri.setTextColor(getResources().getColor(R.color.cevaplanmisSoruBaslik));
            iconDegisimEkOzellikBilgileri.setBackground(getResources().getDrawable(R.drawable.textview_uygulamada_ikon));
        }
    }

    //endregion

    //region Dosya Arşivi İle İlgili Metotlar

    private void EvrakListele(){
        if(evrakDTOList != null && evrakDTOList.size() > 0){
            if(listDosyalarHeader == null){
                listDosyalarHeader = (ViewGroup) getLayoutInflater().inflate(R.layout.list_layout_dosya_arsivi_header, listDosyalar, false);
                listDosyalar.addHeaderView(listDosyalarHeader);
            }

            AdapterEvrakListesi adapter = new AdapterEvrakListesi(this, evrakDTOList);
            listDosyalar.setAdapter(adapter);

            txtDosyaArsiviAciklamasi.setText("Tesise Ait " + String.valueOf(evrakDTOList.size()) + " Adet Evrak Bulundu.");
        }
        else{
            txtDosyaArsiviAciklamasi.setText("Tesise Ait Evrak Bulunamadı.");
        }
    }

    private void InitializeListDosyalar(){
        listDosyalar.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long l) {
                EvrakDTO selectedEvrakBilgisi = (EvrakDTO) adapterView.getItemAtPosition(i);
                DosyaOnizleme(selectedEvrakBilgisi);
            }
        });

        listIndirilebilirDosyalar.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View item,int position, long id) {

                EvrakDTO evrakDTO = (EvrakDTO) listIndirilebilirDosyalar.getItemAtPosition(position);
                evrakDTO.toggleChecked();
                AdapterIndirilebilirEvrakListesi.EvrakViewHolder viewHolder = (AdapterIndirilebilirEvrakListesi.EvrakViewHolder) item.getTag();
                viewHolder.getChkSecenek().setChecked(evrakDTO.isChecked());

            }
        });
    }

    public void DosyaOnizleme(EvrakDTO evrakDTO){

        try{
            byte[] bytes = new byte[evrakDTO.Boyut];

            String folder = getApplicationContext().getFilesDir() + File.separator + Enums.EVRAK_FILE_PATH;
            File subFolder = new File(folder);

            FileInputStream outputStream = new FileInputStream(new File(subFolder, evrakDTO.DosyaYolu));

            outputStream.read(bytes);
            outputStream.close();

            pdfOnizleme.fromBytes(bytes)
                    .enableSwipe(true)
                    .swipeHorizontal(false)
                    .enableDoubletap(true)
                    .defaultPage(0)
                    .spacing(0)
                    .pageFitPolicy(FitPolicy.WIDTH)
                    .load();

            txtDosyaAciklama.setText(Html.fromHtml("<b>" + evrakDTO.EvrakTipi + "</b> | " + evrakDTO.TesisAdi));

            layoutDosyaArsivi.setVisibility(View.GONE);
            layoutOnizleme.setVisibility(View.VISIBLE);
            layoutIndirilebilirDosyalar.setVisibility(View.INVISIBLE);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getApplicationContext(), ex);
        }

    }

    public void SecilenEvraklariIndir(View view){
        if(!ValidationHelper.IsInternetConnectionExist(getApplicationContext())){
            GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.no_internet_connection), ActivityTesisDetayYeni.this);
        }
        else{
            List<Integer> checkedItems = GetCheckedItems();
            if(checkedItems != null && checkedItems.size() > 0)
                new SecilenDosyalariIndir().execute();
            else
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.WARNING, "En Az 1 Adet Dosya Seçmelisiniz!", ActivityTesisDetayYeni.this);
        }
    }

    public void IndirilebilirDosyalariGoruntule(View view){
        if(!ValidationHelper.IsInternetConnectionExist(getApplicationContext())){
            GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.no_internet_connection), ActivityTesisDetayYeni.this);
        }
        else
            new GetIceriksizDosyaListesi().execute();
    }

    public void DosyaListesineDon(View view){
        layoutDosyaArsivi.setVisibility(View.VISIBLE);
        layoutOnizleme.setVisibility(View.GONE);
        layoutIndirilebilirDosyalar.setVisibility(View.GONE);
    }

    public List<Integer> GetCheckedItems(){

        try{
            HeaderViewListAdapter Hadapter = (HeaderViewListAdapter) listIndirilebilirDosyalar.getAdapter();
            AdapterIndirilebilirEvrakListesi Myadapter = (AdapterIndirilebilirEvrakListesi) Hadapter.getWrappedAdapter();
            List<EvrakDTO> evrakDTOList = (List<EvrakDTO>) Myadapter.onRetainCustomNonConfigurationInstance();
            List<Integer> evrakIds = new ArrayList<>();

            for(int i=0; i<evrakDTOList.size(); i++){
                if(evrakDTOList.get(i).isChecked())
                    evrakIds.add(evrakDTOList.get(i).EvrakId);
            }

            return evrakIds;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getApplicationContext(), ex);
            return null;
        }

    }

    //endregion

    //region Belge-Uygulama Verilerini Değiştiren Metotlar

    private void InitializeKunyeBilgileriDegisiklikIslemleri(){

        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){

            //region Ad Değişikliği

            edtAd.addTextChangedListener(new TextWatcher() {
                @Override
                public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                }

                @Override
                public void onTextChanged(CharSequence girilenDeger, int i, int i1, int i2) {
                    tesisUygulamaVerileri.setTesisAdi(girilenDeger.toString());
                    tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);

                    TesisAdiDurumKontrol();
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
                    AdresDurumKontrol();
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
                    IsletmeciDurumKontrol();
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
                    if(!girilenDeger.toString().isEmpty() && StringHelper.IsInteger(girilenDeger.toString())){
                        tesisUygulamaVerileri.setSureYil(Integer.parseInt(girilenDeger.toString()));
                        tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);
                        SureYilDurumKontrol();
                    }
                }

                @Override
                public void afterTextChanged(Editable editable) {

                }
            });

            //endregion

            //region Tür ve Sınıf Değişikliği

            edtTesisOzellik.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    dialogOzellikIslemleri = new AlertDialog.Builder(ActivityTesisDetayYeni.this).create();
                    dialogViewOzellikIslemleri = getLayoutInflater().inflate(R.layout.layout_dialog_ozellik_yonetimi, null);
                    listOzellikBilgileri = dialogViewOzellikIslemleri.findViewById(R.id.listOzellikBilgileri);

                    listOzellikBilgileri.setItemViewCacheSize(20);
                    listOzellikBilgileri.setHasFixedSize(true);
                    listOzellikBilgileri.setDrawingCacheEnabled(true);
                    listOzellikBilgileri.setDrawingCacheQuality(View.DRAWING_CACHE_QUALITY_HIGH);
                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(ActivityTesisDetayYeni.this);
                    linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
                    listOzellikBilgileri.setLayoutManager(linearLayoutManager);

                    AdapterOzellik adapter = new AdapterOzellik(ActivityTesisDetayYeni.this, uygulamadaOzellikVerileri);
                    listOzellikBilgileri.setAdapter(adapter);

                    dialogOzellikIslemleri.setView(dialogViewOzellikIslemleri);
                    dialogOzellikIslemleri.show();

                    GeneralHelper.SetAlertDialogWidth(ActivityTesisDetayYeni.this, 0.9f, dialogOzellikIslemleri);

                }
            });

            //endregion

            //region Belge Sahibi Değişikliği

            edtBelgeSahibi.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    dialogBelgeSahibiIslemleri = new AlertDialog.Builder(ActivityTesisDetayYeni.this).create();
                    dialogViewBelgeSahibiIslemleri = getLayoutInflater().inflate(R.layout.layout_dialog_belge_sahibi_yonetimi, null);
                    listBelgeSahibiBilgileri = dialogViewBelgeSahibiIslemleri.findViewById(R.id.listBelgeSahibiBilgileri);

                    listBelgeSahibiBilgileri.setItemViewCacheSize(20);
                    listBelgeSahibiBilgileri.setHasFixedSize(true);
                    listBelgeSahibiBilgileri.setDrawingCacheEnabled(true);
                    listBelgeSahibiBilgileri.setDrawingCacheQuality(View.DRAWING_CACHE_QUALITY_HIGH);
                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(ActivityTesisDetayYeni.this);
                    linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
                    listBelgeSahibiBilgileri.setLayoutManager(linearLayoutManager);

                    AdapterBelgeSahibi adapter = new AdapterBelgeSahibi(ActivityTesisDetayYeni.this, uygulamadaBelgeSahibiVerileri);
                    listBelgeSahibiBilgileri.setAdapter(adapter);

                    dialogBelgeSahibiIslemleri.setView(dialogViewBelgeSahibiIslemleri);
                    dialogBelgeSahibiIslemleri.show();

                    GeneralHelper.SetAlertDialogWidth(ActivityTesisDetayYeni.this, 0.9f, dialogBelgeSahibiIslemleri);

                }
            });

            //endregion

            //region Mal Sahibi Değişikliği

            edtMalSahibi.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    dialogMalSahibiIslemleri = new AlertDialog.Builder(ActivityTesisDetayYeni.this).create();
                    dialogViewMalSahibiIslemleri = getLayoutInflater().inflate(R.layout.layout_dialog_mal_sahibi_yonetimi, null);
                    listMalSahibiBilgileri = dialogViewMalSahibiIslemleri.findViewById(R.id.listMalSahibiBilgileri);

                    listMalSahibiBilgileri.setItemViewCacheSize(20);
                    listMalSahibiBilgileri.setHasFixedSize(true);
                    listMalSahibiBilgileri.setDrawingCacheEnabled(true);
                    listMalSahibiBilgileri.setDrawingCacheQuality(View.DRAWING_CACHE_QUALITY_HIGH);
                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(ActivityTesisDetayYeni.this);
                    linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
                    listMalSahibiBilgileri.setLayoutManager(linearLayoutManager);

                    AdapterMalSahibi adapter = new AdapterMalSahibi(ActivityTesisDetayYeni.this, uygulamadaMalSahibiVerileri);
                    listMalSahibiBilgileri.setAdapter(adapter);

                    dialogMalSahibiIslemleri.setView(dialogViewMalSahibiIslemleri);
                    dialogMalSahibiIslemleri.show();

                    GeneralHelper.SetAlertDialogWidth(ActivityTesisDetayYeni.this, 0.9f, dialogMalSahibiIslemleri);

                }
            });

            //endregion

            //region Ruhsat Değişikliği

            edtRuhsatBilgisi.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    dialogRuhsatBilgisiIslemleri = new AlertDialog.Builder(ActivityTesisDetayYeni.this).create();
                    dialogViewRuhsatBilgisiIslemleri = getLayoutInflater().inflate(R.layout.layout_dialog_ruhsat_bilgisi_yonetimi, null);
                    listRuhsatBilgileri = dialogViewRuhsatBilgisiIslemleri.findViewById(R.id.listRuhsatBilgileri);

                    listRuhsatBilgileri.setItemViewCacheSize(20);
                    listRuhsatBilgileri.setHasFixedSize(true);
                    listRuhsatBilgileri.setDrawingCacheEnabled(true);
                    listRuhsatBilgileri.setDrawingCacheQuality(View.DRAWING_CACHE_QUALITY_HIGH);
                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(ActivityTesisDetayYeni.this);
                    linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
                    listRuhsatBilgileri.setLayoutManager(linearLayoutManager);

                    AdapterRuhsatBilgisi adapter = new AdapterRuhsatBilgisi(ActivityTesisDetayYeni.this, uygulamadaRuhsatBilgisiVerileri);
                    listRuhsatBilgileri.setAdapter(adapter);

                    dialogRuhsatBilgisiIslemleri.setView(dialogViewRuhsatBilgisiIslemleri);
                    dialogRuhsatBilgisiIslemleri.show();

                    GeneralHelper.SetAlertDialogWidth(ActivityTesisDetayYeni.this, 0.9f, dialogRuhsatBilgisiIslemleri);

                }
            });

            //endregion

            //region Ek Özellik Değişikliği

            edtEkOzellikBilgisi.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    dialogEkOzellikIslemleri = new AlertDialog.Builder(ActivityTesisDetayYeni.this).create();
                    dialogViewEkOzellikIslemleri = getLayoutInflater().inflate(R.layout.layout_dialog_ek_ozellik_yonetimi, null);
                    listEkOzellikBilgileri = dialogViewEkOzellikIslemleri.findViewById(R.id.listEkOzellikBilgileri);

                    listEkOzellikBilgileri.setItemViewCacheSize(20);
                    listEkOzellikBilgileri.setHasFixedSize(true);
                    listEkOzellikBilgileri.setDrawingCacheEnabled(true);
                    listEkOzellikBilgileri.setDrawingCacheQuality(View.DRAWING_CACHE_QUALITY_HIGH);
                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(ActivityTesisDetayYeni.this);
                    linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
                    listEkOzellikBilgileri.setLayoutManager(linearLayoutManager);

                    List<SpinnerModelTesisOzellik> spinnerModelTesisOzelliks = new ArrayList<>();
                    for(TesisOzellik tesisOzellik : uygulamadaOzellikVerileri){
                        SpinnerModelTesisOzellik spinnerModelTesisOzellik = new SpinnerModelTesisOzellik();
                        spinnerModelTesisOzellik.tesisOzellikId = tesisOzellik.getTesisOzellikId();
                        spinnerModelTesisOzellik.tesisOzellikString = StringHelper.TesisOzellikStringAl(tesisOzellik, getApplicationContext());

                        spinnerModelTesisOzelliks.add(spinnerModelTesisOzellik);
                    }

                    AdapterEkOzellik adapter = new AdapterEkOzellik(ActivityTesisDetayYeni.this, uygulamadaEkOzellikVerileri, spinnerModelTesisOzelliks);
                    listEkOzellikBilgileri.setAdapter(adapter);

                    dialogEkOzellikIslemleri.setView(dialogViewEkOzellikIslemleri);
                    dialogEkOzellikIslemleri.show();

                    GeneralHelper.SetAlertDialogWidth(ActivityTesisDetayYeni.this, 0.9f, dialogEkOzellikIslemleri);

                }
            });

            //endregion

            edtBelgeSahibi.setEnabled(false);

        }
        else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
            edtAd.setEnabled(false);
            edtAdres.setEnabled(false);
            edtIsletmeci.setEnabled(false);
            edtYatirimTamamlanmaSuresi.setEnabled(false);
            spnDosyaTuru.setEnabled(false);
            spnIl.setEnabled(false);
            spnIlce.setEnabled(false);
            edtBelgeSahibi.setEnabled(false);
            edtTesisOzellik.setEnabled(false);
            edtMalSahibi.setEnabled(false);
            edtRuhsatBilgisi.setEnabled(false);
            edtEkOzellikBilgisi.setEnabled(false);
        }

    }

    //region Özellik CRUD Metotları

    public void UygulamadaOzellikEkle(AdapterOzellik adapterOzellik, List<TesisOzellik> ozellikListesi){

        TesisOzellik tesisOzellik = new TesisOzellik();
        tesisOzellik.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        tesisOzellik.setTesisId(tesisBilgisi.getTesisId());

        int eklenenId = tesisDatabase.TesisOzellikEkle(tesisOzellik);
        tesisOzellik.setTesisOzellikId(eklenenId);

        uygulamadaOzellikVerileri.add(tesisOzellik);
        ozellikListesi.add(tesisOzellik);

        adapterOzellik.notifyDataSetChanged();

        TurSinifDurumKontrol();

    }

    public void UygulamadaOzellikGuncelle(TesisOzellik ozellik){

        tesisDatabase.TesisOzellikGuncelle(ozellik);
        edtTesisOzellik.setText(WordUtils.capitalizeFully(StringHelper.TesisOzellikStringAl(uygulamadaOzellikVerileri, getApplicationContext())));
        TurSinifDurumKontrol();

    }

    public void UygulamadaOzellikSil(TesisOzellik ozellik, AdapterOzellik adapterOzellik, List<TesisOzellik> ozellikListesi){

        if(ozellik.getTurId() > 0
                || ozellik.getAltTurId() > 0
                || ozellik.getSinifId() > 0){

            dialogSilmeIslemi = new AlertDialog.Builder(this).create();
            dialogViewSilmeIslemi = getLayoutInflater().inflate(R.layout.layout_dialog_delete_swal, null);

            TextView textViewBaslikDialog = dialogViewSilmeIslemi.findViewById(R.id.textViewBaslikDialog);
            TextView txtUyari = dialogViewSilmeIslemi.findViewById(R.id.txtUyari);
            Button btnAction = dialogViewSilmeIslemi.findViewById(R.id.btnAction);
            Button btnIptal = dialogViewSilmeIslemi.findViewById(R.id.btnIptal);

            btnAction.setText("Tür/Sınıf Bilgisini Sil");
            textViewBaslikDialog.setText("Silme İşlemini Onayla");
            txtUyari.setText("Tür/Sınıf verisini silmek istediğinize emin misiniz?");

            btnAction.setOnClickListener(new View.OnClickListener() {
                @RequiresApi(api = Build.VERSION_CODES.N)
                @Override
                public void onClick(View view) {

                    tesisDatabase.TesisOzellikSil(ozellik);
                    ozellikListesi.remove(ozellik);
                    uygulamadaOzellikVerileri.remove(ozellik);
                    adapterOzellik.notifyDataSetChanged();
                    dialogSilmeIslemi.dismiss();
                    edtTesisOzellik.setText(WordUtils.capitalizeFully(StringHelper.TesisOzellikStringAl(uygulamadaOzellikVerileri, getApplicationContext())));
                    TurSinifDurumKontrol();

                }
            });

            btnIptal.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialogSilmeIslemi.dismiss();
                }
            });

            dialogSilmeIslemi.setView(dialogViewSilmeIslemi);
            dialogSilmeIslemi.show();

        }
        else{
            tesisDatabase.TesisOzellikSil(ozellik);
            ozellikListesi.remove(ozellik);
            uygulamadaOzellikVerileri.remove(ozellik);
            adapterOzellik.notifyDataSetChanged();
            edtTesisOzellik.setText(WordUtils.capitalizeFully(StringHelper.TesisOzellikStringAl(uygulamadaOzellikVerileri, getApplicationContext())));
            TurSinifDurumKontrol();
        }

    }

    //endregion

    //region Ek Özellik CRUD Metotları

    public void UygulamadaEkOzellikEkle(AdapterEkOzellik adapterEkOzellik, List<TesisEkOzellik> ekOzellikListesi){

        TesisEkOzellik tesisEkOzellik = new TesisEkOzellik();
        tesisEkOzellik.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        tesisEkOzellik.setTesisId(tesisBilgisi.getTesisId());

        int eklenenId = tesisDatabase.TesisEkOzellikEkle(tesisEkOzellik);
        tesisEkOzellik.setTesisEkOzellikId(eklenenId);

        uygulamadaEkOzellikVerileri.add(tesisEkOzellik);
        ekOzellikListesi.add(tesisEkOzellik);

        adapterEkOzellik.notifyDataSetChanged();

        EkOzellikDurumKontrol();

    }

    public void UygulamadaEkOzellikGuncelle(TesisEkOzellik ekOzellik){

        tesisDatabase.TesisEkOzellikGuncelle(ekOzellik);
        edtEkOzellikBilgisi.setText(WordUtils.capitalizeFully(StringHelper.TesisEkOzellikBilgisiStringAl(uygulamadaEkOzellikVerileri, getApplicationContext())));
        EkOzellikDurumKontrol();

    }

    public void UygulamadaEkOzellikSil(TesisEkOzellik ekOzellik, AdapterEkOzellik adapterEkOzellik, List<TesisEkOzellik> ekOzellikListesi){

        if(ekOzellik.getTesisOzellikId() > 0
                || ekOzellik.getTesisEkOzellikId() > 0){

            dialogSilmeIslemi = new AlertDialog.Builder(this).create();
            dialogViewSilmeIslemi = getLayoutInflater().inflate(R.layout.layout_dialog_delete_swal, null);

            TextView textViewBaslikDialog = dialogViewSilmeIslemi.findViewById(R.id.textViewBaslikDialog);
            TextView txtUyari = dialogViewSilmeIslemi.findViewById(R.id.txtUyari);
            Button btnAction = dialogViewSilmeIslemi.findViewById(R.id.btnAction);
            Button btnIptal = dialogViewSilmeIslemi.findViewById(R.id.btnIptal);

            btnAction.setText("Ek Özellik Bilgisini Sil");
            textViewBaslikDialog.setText("Silme İşlemini Onayla");
            txtUyari.setText("Ek Özellik verisini silmek istediğinize emin misiniz?");

            btnAction.setOnClickListener(new View.OnClickListener() {
                @RequiresApi(api = Build.VERSION_CODES.N)
                @Override
                public void onClick(View view) {

                    tesisDatabase.TesisEkOzellikSil(ekOzellik);
                    ekOzellikListesi.remove(ekOzellik);
                    uygulamadaEkOzellikVerileri.remove(ekOzellik);
                    adapterEkOzellik.notifyDataSetChanged();
                    dialogSilmeIslemi.dismiss();
                    edtEkOzellikBilgisi.setText(WordUtils.capitalizeFully(StringHelper.TesisEkOzellikBilgisiStringAl(uygulamadaEkOzellikVerileri, getApplicationContext())));
                    EkOzellikDurumKontrol();

                }
            });

            btnIptal.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialogSilmeIslemi.dismiss();
                }
            });

            dialogSilmeIslemi.setView(dialogViewSilmeIslemi);
            dialogSilmeIslemi.show();

        }
        else{
            tesisDatabase.TesisEkOzellikSil(ekOzellik);
            ekOzellikListesi.remove(ekOzellik);
            uygulamadaEkOzellikVerileri.remove(ekOzellik);
            adapterEkOzellik.notifyDataSetChanged();
            edtEkOzellikBilgisi.setText(WordUtils.capitalizeFully(StringHelper.TesisEkOzellikBilgisiStringAl(uygulamadaEkOzellikVerileri, getApplicationContext())));
            EkOzellikDurumKontrol();
        }

    }

    //endregion

    //region Belge Sahibi CRUD Metotları

    public void UygulamadaBelgeSahibiEkle(AdapterBelgeSahibi adapterBelgeSahibi, List<TesisBelgeSahibi> belgeSahibiListesi){

        TesisBelgeSahibi tesisBelgeSahibi = new TesisBelgeSahibi();
        tesisBelgeSahibi.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        tesisBelgeSahibi.setTesisId(tesisBilgisi.getTesisId());

        int eklenenId = tesisDatabase.TesisBelgeSahibiEkle(tesisBelgeSahibi);
        tesisBelgeSahibi.setTesisBelgeSahibiId(eklenenId);

        uygulamadaBelgeSahibiVerileri.add(tesisBelgeSahibi);
        belgeSahibiListesi.add(tesisBelgeSahibi);

        adapterBelgeSahibi.notifyDataSetChanged();

        BelgeSahibiDurumKontrol();

    }

    public void UygulamadaBelgeSahibiGuncelle(TesisBelgeSahibi belgeSahibi){

        tesisDatabase.TesisBelgeSahibiGuncelle(belgeSahibi);
        edtBelgeSahibi.setText(WordUtils.capitalizeFully(StringHelper.TesisBelgeSahibiStringAl(uygulamadaBelgeSahibiVerileri, getApplicationContext())));
        BelgeSahibiDurumKontrol();

    }

    public void UygulamadaBelgeSahibiSil(TesisBelgeSahibi tesisBelgeSahibi, AdapterBelgeSahibi adapterBelgeSahibi, List<TesisBelgeSahibi> belgeSahibiListesi){

        if(StringHelper.IsStringValid(tesisBelgeSahibi.getBelgeSahibiAdi())
                || StringHelper.IsStringValid(tesisBelgeSahibi.getBelgeSahibiTc())
                || StringHelper.IsStringValid(tesisBelgeSahibi.getBelgeSahibiVkn())
                || StringHelper.IsStringValid(tesisBelgeSahibi.getVergiDairesi())){

            dialogSilmeIslemi = new AlertDialog.Builder(this).create();
            dialogViewSilmeIslemi = getLayoutInflater().inflate(R.layout.layout_dialog_delete_swal, null);

            TextView textViewBaslikDialog = dialogViewSilmeIslemi.findViewById(R.id.textViewBaslikDialog);
            TextView txtUyari = dialogViewSilmeIslemi.findViewById(R.id.txtUyari);
            Button btnAction = dialogViewSilmeIslemi.findViewById(R.id.btnAction);
            Button btnIptal = dialogViewSilmeIslemi.findViewById(R.id.btnIptal);

            btnAction.setText("Belge Sahibini Sil");
            textViewBaslikDialog.setText("Silme İşlemini Onayla");
            txtUyari.setText("Belge sahibi verisini silmek istediğinize emin misiniz?");

            btnAction.setOnClickListener(new View.OnClickListener() {
                @RequiresApi(api = Build.VERSION_CODES.N)
                @Override
                public void onClick(View view) {

                    tesisDatabase.TesisBelgeSahibiSil(tesisBelgeSahibi);
                    belgeSahibiListesi.remove(tesisBelgeSahibi);
                    uygulamadaBelgeSahibiVerileri.remove(tesisBelgeSahibi);
                    adapterBelgeSahibi.notifyDataSetChanged();
                    dialogSilmeIslemi.dismiss();
                    edtBelgeSahibi.setText(WordUtils.capitalizeFully(StringHelper.TesisBelgeSahibiStringAl(uygulamadaBelgeSahibiVerileri, getApplicationContext())));
                    BelgeSahibiDurumKontrol();

                }
            });

            btnIptal.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialogSilmeIslemi.dismiss();
                }
            });

            dialogSilmeIslemi.setView(dialogViewSilmeIslemi);
            dialogSilmeIslemi.show();

        }
        else{
            tesisDatabase.TesisBelgeSahibiSil(tesisBelgeSahibi);
            belgeSahibiListesi.remove(tesisBelgeSahibi);
            uygulamadaBelgeSahibiVerileri.remove(tesisBelgeSahibi);
            adapterBelgeSahibi.notifyDataSetChanged();
            edtBelgeSahibi.setText(WordUtils.capitalizeFully(StringHelper.TesisBelgeSahibiStringAl(uygulamadaBelgeSahibiVerileri, getApplicationContext())));
            BelgeSahibiDurumKontrol();
        }

    }

    //endregion

    //region Mal Sahibi CRUD Metotları

    public void UygulamadaMalSahibiEkle(AdapterMalSahibi adapterMalSahibi, List<TesisMalSahibi> malSahibiListesi){

        TesisMalSahibi tesisMalSahibi = new TesisMalSahibi();
        tesisMalSahibi.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        tesisMalSahibi.setTesisId(tesisBilgisi.getTesisId());

        int eklenenId = tesisDatabase.TesisMalSahibiEkle(tesisMalSahibi);
        tesisMalSahibi.setTesisMalSahibiId(eklenenId);

        uygulamadaMalSahibiVerileri.add(tesisMalSahibi);
        malSahibiListesi.add(tesisMalSahibi);

        adapterMalSahibi.notifyDataSetChanged();

        MalSahibiDurumKontrol();

    }

    public void UygulamadaMalSahibiGuncelle(TesisMalSahibi malSahibi){

        tesisDatabase.TesisMalSahibiGuncelle(malSahibi);
        edtMalSahibi.setText(WordUtils.capitalizeFully(StringHelper.TesisMalSahibiStringAl(uygulamadaMalSahibiVerileri, getApplicationContext())));
        MalSahibiDurumKontrol();

    }

    public void UygulamadaMalSahibiSil(TesisMalSahibi tesisMalSahibi, AdapterMalSahibi adapterMalSahibi, List<TesisMalSahibi> malSahibiListesi){

        if(StringHelper.IsStringValid(tesisMalSahibi.getMalSahibiAdi())){

            dialogSilmeIslemi = new AlertDialog.Builder(this).create();
            dialogViewSilmeIslemi = getLayoutInflater().inflate(R.layout.layout_dialog_delete_swal, null);

            TextView textViewBaslikDialog = dialogViewSilmeIslemi.findViewById(R.id.textViewBaslikDialog);
            TextView txtUyari = dialogViewSilmeIslemi.findViewById(R.id.txtUyari);
            Button btnAction = dialogViewSilmeIslemi.findViewById(R.id.btnAction);
            Button btnIptal = dialogViewSilmeIslemi.findViewById(R.id.btnIptal);

            btnAction.setText("Mal Sahibini Sil");
            textViewBaslikDialog.setText("Silme İşlemini Onayla");
            txtUyari.setText("Mal sahibi verisini silmek istediğinize emin misiniz?");

            btnAction.setOnClickListener(new View.OnClickListener() {
                @RequiresApi(api = Build.VERSION_CODES.N)
                @Override
                public void onClick(View view) {

                    tesisDatabase.TesisMalSahibiSil(tesisMalSahibi);
                    malSahibiListesi.remove(tesisMalSahibi);
                    uygulamadaMalSahibiVerileri.remove(tesisMalSahibi);
                    adapterMalSahibi.notifyDataSetChanged();
                    dialogSilmeIslemi.dismiss();
                    edtMalSahibi.setText(WordUtils.capitalizeFully(StringHelper.TesisMalSahibiStringAl(uygulamadaMalSahibiVerileri, getApplicationContext())));
                    MalSahibiDurumKontrol();

                }
            });

            btnIptal.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialogSilmeIslemi.dismiss();
                }
            });

            dialogSilmeIslemi.setView(dialogViewSilmeIslemi);
            dialogSilmeIslemi.show();

        }
        else{
            tesisDatabase.TesisMalSahibiSil(tesisMalSahibi);
            malSahibiListesi.remove(tesisMalSahibi);
            uygulamadaMalSahibiVerileri.remove(tesisMalSahibi);
            adapterMalSahibi.notifyDataSetChanged();
            edtMalSahibi.setText(WordUtils.capitalizeFully(StringHelper.TesisMalSahibiStringAl(uygulamadaMalSahibiVerileri, getApplicationContext())));
            MalSahibiDurumKontrol();
        }

    }

    //endregion

    //region Ruhsat Bilgileri CRUD Metotları

    public void UygulamadaRuhsatBilgisiEkle(AdapterRuhsatBilgisi adapterRuhsatBilgisi, List<TesisRuhsatBilgileri> ruhsatBilgileriListesi){

        TesisRuhsatBilgileri tesisRuhsatBilgileri = new TesisRuhsatBilgileri();
        tesisRuhsatBilgileri.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        tesisRuhsatBilgileri.setTesisId(tesisBilgisi.getTesisId());

        int eklenenId = tesisDatabase.TesisRuhsatBilgileriEkle(tesisRuhsatBilgileri);
        tesisRuhsatBilgileri.setTesisRuhsatBilgileriId(eklenenId);

        uygulamadaRuhsatBilgisiVerileri.add(tesisRuhsatBilgileri);
        ruhsatBilgileriListesi.add(tesisRuhsatBilgileri);

        adapterRuhsatBilgisi.notifyDataSetChanged();

        RuhsatDurumKontrol();

    }

    public void UygulamadaRuhsatBilgisiGuncelle(TesisRuhsatBilgileri tesisRuhsatBilgileri){

        tesisDatabase.TesisRuhsatBilgileriGuncelle(tesisRuhsatBilgileri);
        edtRuhsatBilgisi.setText(WordUtils.capitalizeFully(StringHelper.TesisRuhsatBilgisiStringAl(uygulamadaRuhsatBilgisiVerileri, getApplicationContext())));
        RuhsatDurumKontrol();

    }

    public void UygulamadaRuhsatBilgisiSil(TesisRuhsatBilgileri tesisRuhsatBilgileri, AdapterRuhsatBilgisi adapterRuhsatBilgisi, List<TesisRuhsatBilgileri> tesisRuhsatBilgileriListesi){

        if(StringHelper.IsStringValid(tesisRuhsatBilgileri.getAda())
                || StringHelper.IsStringValid(tesisRuhsatBilgileri.getPafta())
                || StringHelper.IsStringValid(tesisRuhsatBilgileri.getParsel())){

            dialogSilmeIslemi = new AlertDialog.Builder(this).create();
            dialogViewSilmeIslemi = getLayoutInflater().inflate(R.layout.layout_dialog_delete_swal, null);

            TextView textViewBaslikDialog = dialogViewSilmeIslemi.findViewById(R.id.textViewBaslikDialog);
            TextView txtUyari = dialogViewSilmeIslemi.findViewById(R.id.txtUyari);
            Button btnAction = dialogViewSilmeIslemi.findViewById(R.id.btnAction);
            Button btnIptal = dialogViewSilmeIslemi.findViewById(R.id.btnIptal);

            btnAction.setText("Ruhsat Bilgisini Sil");
            textViewBaslikDialog.setText("Silme İşlemini Onayla");
            txtUyari.setText("Ruhsat bilgisi verisini silmek istediğinize emin misiniz?");

            btnAction.setOnClickListener(new View.OnClickListener() {
                @RequiresApi(api = Build.VERSION_CODES.N)
                @Override
                public void onClick(View view) {

                    tesisDatabase.TesisRuhsatBilgisiSil(tesisRuhsatBilgileri);
                    tesisRuhsatBilgileriListesi.remove(tesisRuhsatBilgileri);
                    uygulamadaRuhsatBilgisiVerileri.remove(tesisRuhsatBilgileri);
                    adapterRuhsatBilgisi.notifyDataSetChanged();
                    dialogSilmeIslemi.dismiss();
                    edtRuhsatBilgisi.setText(WordUtils.capitalizeFully(StringHelper.TesisRuhsatBilgisiStringAl(uygulamadaRuhsatBilgisiVerileri, getApplicationContext())));
                    RuhsatDurumKontrol();

                }
            });

            btnIptal.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    dialogSilmeIslemi.dismiss();
                }
            });

            dialogSilmeIslemi.setView(dialogViewSilmeIslemi);
            dialogSilmeIslemi.show();

        }
        else{
            tesisDatabase.TesisRuhsatBilgisiSil(tesisRuhsatBilgileri);
            tesisRuhsatBilgileriListesi.remove(tesisRuhsatBilgileri);
            uygulamadaBelgeSahibiVerileri.remove(tesisRuhsatBilgileri);
            adapterRuhsatBilgisi.notifyDataSetChanged();
            edtRuhsatBilgisi.setText(WordUtils.capitalizeFully(StringHelper.TesisRuhsatBilgisiStringAl(uygulamadaRuhsatBilgisiVerileri, getApplicationContext())));
            RuhsatDurumKontrol();
        }

    }

    //endregion

    //endregion

    //region Async Api Metotları

    class GetIceriksizDosyaListesi extends AsyncTask<Void, Void, AdapterIndirilebilirEvrakListesi> {

        @Override
        protected void onPreExecute() {
            LoadingStart("Evraklar Alınıyor...");
        }

        @RequiresApi(api = Build.VERSION_CODES.N)
        @Override
        protected AdapterIndirilebilirEvrakListesi doInBackground(Void... voids) {

            try{

                List<NameValuePair> params = new ArrayList<>();
                params.add(new BasicNameValuePair("otelId", String.valueOf(tesisBilgisi.getTesisId())));
                ApiResult apiResult = ApiFunctions.DoHttpGet(getApplicationContext(), Enums.VARAKA_GET_EVRAK_LISTESI_ICERIKSIZ_URL, params);

                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){

                    List<Evrak> evrakList = EvrakFunctions.GetEvrakListFromJson(getApplicationContext(), apiResult.jsonObject);
                    List<EvrakDTO> evrakDtoList =  evrakDatabase.GetIndirilebilirEvraklarDto(evrakList);
                    AdapterIndirilebilirEvrakListesi adapterEvrakListesi = new AdapterIndirilebilirEvrakListesi(ActivityTesisDetayYeni.this, evrakDtoList);
                    return adapterEvrakListesi;

                }
                else{
                    return null;
                }

            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getApplicationContext(), ex);
                return null;
            }

        }

        @Override
        protected void onPostExecute(AdapterIndirilebilirEvrakListesi adapterEvrakListesi) {

            if(adapterEvrakListesi != null){

                if(listIndirilebilirDosyalarHeader == null){
                    listIndirilebilirDosyalarHeader = (ViewGroup) getLayoutInflater().inflate(R.layout.list_layout_indirilebilir_dosya_arsivi_header, listIndirilebilirDosyalar, false);
                    listIndirilebilirDosyalar.addHeaderView(listIndirilebilirDosyalarHeader);
                }
                listIndirilebilirDosyalar.setAdapter(adapterEvrakListesi);

                layoutDosyaArsivi.setVisibility(View.GONE);
                layoutOnizleme.setVisibility(View.GONE);
                layoutIndirilebilirDosyalar.setVisibility(View.VISIBLE);
            }
            else{

            }

            LoadingEnd();
            KontrolSession();

        }

    }

    class SecilenDosyalariIndir extends AsyncTask<Void, Void, ApiResult> {

        List<Integer> evrakIds = new ArrayList<>();

        @Override
        protected void onPreExecute() {
            LoadingStart("Evraklar Aktarılıyor...");
            evrakIds = GetCheckedItems();
        }

        @RequiresApi(api = Build.VERSION_CODES.N)
        @Override
        protected ApiResult doInBackground(Void... voids) {

            return ApiFunctions.DoHttpPost(getApplicationContext(), Enums.VARAKA_POST_EVRAK_LISTESI_URL, evrakIds);

        }

        @Override
        protected void onPostExecute(ApiResult result) {

            try {

                if(result.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){

                    List<Evrak> evrakList = EvrakFunctions.GetEvrakListFromJson(getApplicationContext(), result.jsonObject);
                    if(evrakDatabase.EvrakEkle(evrakList)){

                        String evrakIdsLog = "";
                        for(Integer evrakId : evrakIds){
                            evrakIdsLog = evrakIdsLog + " " + String.valueOf(evrakId);
                        }
                        LogHelper.WriteLog_Information(getApplicationContext(), "Sunucudan evrak indirildi. Evraklar: " + evrakIdsLog);

                        evrakDTOList = evrakDatabase.SelectEvrakListesiByTesisId(tesisBilgisi.getTesisId());

                        layoutDosyaArsivi.setVisibility(View.VISIBLE);
                        layoutOnizleme.setVisibility(View.GONE);
                        layoutIndirilebilirDosyalar.setVisibility(View.GONE);

                        EvrakListele();

                    }
                    else {
                        GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.aktarim_hatasi), ActivityTesisDetayYeni.this);
                    }

                }
                else{
                    if(!KontrolSession())
                        GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.aktarim_hatasi), ActivityTesisDetayYeni.this);
                }

            }
            catch (Exception ex){
                if(!KontrolSession()){
                    LogHelper.WriteLog_Exception(getApplicationContext(), ex);
                    GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.aktarim_hatasi), ActivityTesisDetayYeni.this);
                }
            }
            finally {
                LoadingEnd();
            }

        }

    }

    class GetTesisBilgileriTask extends AsyncTask<Void, Void, Boolean> {

        @Override
        protected void onPreExecute() {
            LoadingStart("Senkronize Ediliyor..");
        }

        @Override
        protected Boolean doInBackground(Void... voids) {

            try{
                boolean isSuccess = true;
                List<Integer> senkronizeEdilecekTesisler = new ArrayList<>();
                senkronizeEdilecekTesisler.add(tesisBilgisi.getTesisId());

                for(int i=0; i<senkronizeEdilecekTesisler.size(); i++){
                    List<NameValuePair> params = new ArrayList<>();
                    params.add(new BasicNameValuePair("otelId", String.valueOf(senkronizeEdilecekTesisler.get(i))));
                    ApiResult apiResult = ApiFunctions.DoHttpGet(getApplicationContext(), Enums.OTEL_GET_TESIS_BILGILERI_URL, params);

                    if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){

                        Tesis tesisYeniBilgiler = TesisFunctions.GetTesisFromJson(getApplicationContext(), apiResult.jsonObject);

                        //region Tesis ve Tesis Uygulama Verileri Tablosunun Güncellenmesi

                        if((!StringHelper.DegerlerAyniMi(tesisBilgisi.getTesisAdi(), tesisYeniBilgiler.getTesisAdi()))
                                && (StringHelper.DegerlerAyniMi(tesisBilgisi.getTesisAdi(), tesisUygulamaVerileri.getTesisAdi()))){
                            tesisUygulamaVerileri.setTesisAdi(tesisYeniBilgiler.getTesisAdi());
                        }

                        if((!StringHelper.DegerlerAyniMi(tesisBilgisi.getAdres(), tesisYeniBilgiler.getAdres()))
                                && (StringHelper.DegerlerAyniMi(tesisBilgisi.getAdres(), tesisUygulamaVerileri.getAdres()))){
                            tesisUygulamaVerileri.setAdres(tesisYeniBilgiler.getAdres());
                        }

                        if((!StringHelper.DegerlerAyniMi(tesisBilgisi.getIlAdi(), tesisYeniBilgiler.getIlAdi()))
                                && (StringHelper.DegerlerAyniMi(tesisBilgisi.getIlAdi(), tesisUygulamaVerileri.getIlAdi()))){
                            tesisUygulamaVerileri.setIlAdi(tesisYeniBilgiler.getIlAdi());
                        }

                        if((!StringHelper.DegerlerAyniMi(tesisBilgisi.getIlKodu(), tesisYeniBilgiler.getIlKodu()))
                                && (StringHelper.DegerlerAyniMi(tesisBilgisi.getIlKodu(), tesisUygulamaVerileri.getIlKodu()))){
                            tesisUygulamaVerileri.setIlKodu(tesisYeniBilgiler.getIlKodu());
                        }

                        if((!StringHelper.DegerlerAyniMi(tesisBilgisi.getIlceAdi(), tesisYeniBilgiler.getIlceAdi()))
                                && (StringHelper.DegerlerAyniMi(tesisBilgisi.getIlceAdi(), tesisUygulamaVerileri.getIlceAdi()))){
                            tesisUygulamaVerileri.setIlceAdi(tesisYeniBilgiler.getIlceAdi());
                        }

                        if((!StringHelper.DegerlerAyniMi(tesisBilgisi.getIlceKodu(), tesisYeniBilgiler.getIlceKodu()))
                                && (StringHelper.DegerlerAyniMi(tesisBilgisi.getIlceKodu(), tesisUygulamaVerileri.getIlceKodu()))){
                            tesisUygulamaVerileri.setIlceKodu(tesisYeniBilgiler.getIlceKodu());
                        }

                        if((!StringHelper.DegerlerAyniMi(tesisBilgisi.getTesisIsletmeci(), tesisYeniBilgiler.getTesisIsletmeci()))
                                && (StringHelper.DegerlerAyniMi(tesisBilgisi.getTesisIsletmeci(), tesisUygulamaVerileri.getTesisIsletmeci()))){
                            tesisUygulamaVerileri.setTesisIsletmeci(tesisYeniBilgiler.getTesisIsletmeci());
                        }

                        if((!StringHelper.DegerlerAyniMi(tesisBilgisi.getEnlem(), tesisYeniBilgiler.getEnlem()))
                                && (StringHelper.DegerlerAyniMi(tesisBilgisi.getEnlem(), tesisUygulamaVerileri.getEnlem()))){
                            tesisUygulamaVerileri.setEnlem(tesisYeniBilgiler.getEnlem());
                        }

                        if((!StringHelper.DegerlerAyniMi(tesisBilgisi.getBoylam(), tesisYeniBilgiler.getBoylam()))
                                && (StringHelper.DegerlerAyniMi(tesisBilgisi.getBoylam(), tesisUygulamaVerileri.getBoylam()))){
                            tesisUygulamaVerileri.setBoylam(tesisYeniBilgiler.getBoylam());
                        }

                        if(tesisBilgisi.getDosyaTurId() != tesisYeniBilgiler.getDosyaTurId()
                                && tesisBilgisi.getDosyaTurId() == tesisUygulamaVerileri.getDosyaTurId()){
                            tesisUygulamaVerileri.setDosyaTurId(tesisYeniBilgiler.getDosyaTurId());
                        }

                        if(tesisBilgisi.getSureYil() != tesisYeniBilgiler.getSureYil()
                                && tesisBilgisi.getSureYil() == tesisUygulamaVerileri.getSureYil()){
                            tesisUygulamaVerileri.setSureYil(tesisYeniBilgiler.getSureYil());
                        }

                        tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);
                        tesisDatabase.TesisBelgeBilgileriGuncelle(tesisYeniBilgiler);
                        tesisBilgisi = tesisYeniBilgiler;

                        //endregion

                        //region Tesis Ruhsat Bilgileri Tablosunun Güncellenmesi

                        List<TesisRuhsatBilgileri> tesisRuhsatBilgileriYeni = TesisFunctions.GetRuhsatBilgileriListFromJson(getApplicationContext(), apiResult.jsonObject);
                        tesisDatabase.TesisRuhsatBilgisiSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
                        tesisDatabase.TesisRuhsatBilgisiSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                        tesisDatabase.TesisRuhsatBilgileriEkle(tesisRuhsatBilgileriYeni);
                        belgedeRuhsatBilgisiVerileri = tesisRuhsatBilgileriYeni;

                        for(TesisRuhsatBilgileri tesisRuhsatBilgileri : tesisRuhsatBilgileriYeni){
                            tesisRuhsatBilgileri.setTesisRuhsatBilgileriId(0);
                            tesisRuhsatBilgileri.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                            tesisDatabase.TesisRuhsatBilgileriEkle(tesisRuhsatBilgileri);
                        }
                        uygulamadaRuhsatBilgisiVerileri = tesisDatabase.GetRuhsatBilgileriListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);

                        //endregion

                        //region Tesis Belge Sahipleri Tablosunun Güncellenmesi

                        List<TesisBelgeSahibi> tesisBelgeSahipleriYeni = TesisFunctions.GetTesisBelgeSahibiListFromJson(getApplicationContext(), apiResult.jsonObject);
                        tesisDatabase.TesisBelgeSahibiSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
                        tesisDatabase.TesisBelgeSahibiSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                        tesisDatabase.TesisBelgeSahibiEkle(tesisBelgeSahipleriYeni);
                        belgedeBelgeSahibiVerileri = tesisBelgeSahipleriYeni;

                        for(TesisBelgeSahibi tesisBelgeSahibi : tesisBelgeSahipleriYeni){
                            tesisBelgeSahibi.setTesisBelgeSahibiId(0);
                            tesisBelgeSahibi.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                            tesisDatabase.TesisBelgeSahibiEkle(tesisBelgeSahibi);
                        }
                        uygulamadaBelgeSahibiVerileri = tesisDatabase.GetBelgeSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);

                        //endregion

                        //region Tesis Mal Sahipleri Tablosunun Güncellenmesi

                        List<TesisMalSahibi> tesisMalSahipleriYeni = TesisFunctions.GetMalSahibiListFromJson(getApplicationContext(), apiResult.jsonObject);
                        tesisDatabase.TesisMalSahibiSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
                        tesisDatabase.TesisMalSahibiSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                        tesisDatabase.TesisMalSahibiEkle(tesisMalSahipleriYeni);
                        belgedeMalSahibiVerileri = tesisMalSahipleriYeni;

                        for(TesisMalSahibi tesisMalSahibi : tesisMalSahipleriYeni){
                            tesisMalSahibi.setTesisMalSahibiId(0);
                            tesisMalSahibi.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                            tesisDatabase.TesisMalSahibiEkle(tesisMalSahibi);
                        }
                        uygulamadaMalSahibiVerileri = tesisDatabase.GetMalSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);

                        //endregion

                        //region Tesis Özellik, Ek Özellik ve Kapasite Tablosunun Güncellenmesi

                        List<TesisOzellik> tesisOzellikleriYeni = TesisFunctions.GetTesisOzellikListFromJson(getApplicationContext(), apiResult.jsonObject);
                        List<TesisKapasite> tesisKapasiteBilgileriYeni = TesisFunctions.GetTesisKapasiteListFromJson(getApplicationContext(), apiResult.jsonObject);
                        List<TesisEkOzellik> tesisEkOzellikleriYeni = TesisFunctions.GetEkOzellikListFromJson(getApplicationContext(), apiResult.jsonObject);

                        if(tesisOzellikleriYeni.size() == belgedeOzellikVerileri.size() && tesisOzellikleriYeni.size() > 0){

                            tesisDatabase.TesisOzellikSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
                            tesisDatabase.TesisOzellikSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                            tesisDatabase.TesisEkOzellikSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                            tesisDatabase.TesisEkOzellikSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                            tesisDatabase.TesisKapasiteSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

                            List<ModelOzellikEklemeSonuc> ozellikEklemeSonuclari = tesisDatabase.TesisOzellikEkle(tesisOzellikleriYeni);
                            for(ModelOzellikEklemeSonuc ozellikSonuc : ozellikEklemeSonuclari){
                                List<TesisKapasite> eklenecekKapasiteler = tesisKapasiteBilgileriYeni.stream().filter(k->k.getTesisOzellikId() == ozellikSonuc.mevcutOzellikId).collect(Collectors.toList());
                                List<TesisEkOzellik> eklenecekEkOzellikler = tesisEkOzellikleriYeni.stream().filter(k->k.getTesisOzellikId() == ozellikSonuc.mevcutOzellikId).collect(Collectors.toList());

                                for(int j=0; j<eklenecekKapasiteler.size(); j++){
                                    eklenecekKapasiteler.get(j).setTesisOzellikId(ozellikSonuc.yeniOzellikId);
                                }

                                for(int j=0; j<eklenecekEkOzellikler.size(); j++){
                                    eklenecekEkOzellikler.get(j).setTesisOzellikId(ozellikSonuc.yeniOzellikId);
                                }

                                tesisDatabase.TesisEkOzellikEkle(eklenecekEkOzellikler);
                                tesisDatabase.TesisKapasiteEkle(eklenecekKapasiteler);
                            }

                            for(int j=0; j<tesisOzellikleriYeni.size(); j++){

                                TesisOzellik tesisOzellikEski = uygulamadaOzellikVerileri.get(j);
                                TesisOzellik tesisOzellik = tesisOzellikleriYeni.get(j);
                                int mevcutOzellikId = tesisOzellik.getTesisOzellikId();

                                tesisOzellik.setTesisOzellikId(0);
                                tesisOzellik.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                                int eklenenOzellikId = tesisDatabase.TesisOzellikEkle(tesisOzellik);

                                //region Ek Özellik Tablosu

                                List<TesisEkOzellik> belgedeEkOzelliks = tesisDatabase.GetTesisEkOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

                                List<TesisEkOzellik> uygulamadaEkOzelliks = new ArrayList<>();
                                for(TesisEkOzellik ekOzellik : belgedeEkOzelliks.stream().filter(k->k.getTesisOzellikId() == mevcutOzellikId).collect(Collectors.toList())){
                                    TesisEkOzellik uygulamaBilgisi = new TesisEkOzellik();

                                    uygulamaBilgisi.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                                    uygulamaBilgisi.setEkOzellikKodAlanlariId(ekOzellik.getEkOzellikKodAlanlariId());

                                    if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                                        uygulamaBilgisi.setOlusturanKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
                                    else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
                                        uygulamaBilgisi.setOlusturanSektorTemsilcisiId(SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId());

                                    uygulamaBilgisi.setTesisId(tesisBilgisi.getTesisId());
                                    uygulamaBilgisi.setTesisOzellikId(eklenenOzellikId);

                                    uygulamadaEkOzelliks.add(uygulamaBilgisi);
                                }
                                tesisDatabase.TesisEkOzellikEkle(uygulamadaEkOzelliks);

                                //endregion

                                //region Uygulama Kapasite ve Cevap Verilerinin Güncellenmesi

                                tesisDatabase.TesisKapasiteGuncelle(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA, tesisOzellikEski.getTesisOzellikId(), eklenenOzellikId);

                                SoruDatabase soruDatabase = new SoruDatabase(getApplicationContext());
                                soruDatabase.UpdateCevapSenkronizasyonSonrasi(tesisKoduId, tesisOzellikEski.getTesisOzellikId(), eklenenOzellikId);

                                //endregion

                            }

                        }

                        belgedeOzellikVerileri = tesisOzellikleriYeni;
                        belgedeEkOzellikVerileri = tesisEkOzellikleriYeni;
                        uygulamadaOzellikVerileri = tesisDatabase.GetTesisOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                        uygulamadaEkOzellikVerileri = tesisDatabase.GetTesisEkOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                        kapasiteDTOList = tesisDatabase.GetKapasiteDTOByTesisId(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

                        //endregion

                    }
                    else{
                        isSuccess = false;
                        break;
                    }
                }

                return isSuccess;
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getApplicationContext(), ex);
                return false;
            }

        }

        @Override
        protected void onPostExecute(Boolean isSuccess) {

            KontrolSession();

            if(isSuccess){
                DegerleriAta();
                IlgiliButonlariAta();
                KapasiteListele();
                Handler handler = new Handler();
                handler.postDelayed(new Runnable(){
                    @Override
                    public void run(){
                        LoadingEnd();
                    }
                }, 1000);
            }
            else{
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.aktarim_hatasi), ActivityTesisDetayYeni.this);
                LoadingEnd();
            }

        }

    }

    //endregion

    //region Spinner Dolduran Metotlar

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

                        IlDurumKontrol();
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
                        IlceDurumKontrol();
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
                        IlceDurumKontrol();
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
                        DosyaTuruDurumKontrol();
                    }

                    if(((KodAlanlari)spnDosyaTuru.getSelectedItem()).getKodAlanlariId() == Enums.KOD_ALANLARI_DOSYA_TURU_TIB){
                        layoutIsletmeci.setVisibility(View.VISIBLE);
                        layoutYatiriminTamamlanmaSuresi.setVisibility(View.GONE);
                        layoutIsletmeciBaslik.setVisibility(View.VISIBLE);
                        layoutYatiriminTamamlanmaSuresiBaslik.setVisibility(View.GONE);
                    }
                    else if(((KodAlanlari)spnDosyaTuru.getSelectedItem()).getKodAlanlariId() == Enums.KOD_ALANLARI_DOSYA_TURU_TYB){
                        layoutIsletmeci.setVisibility(View.GONE);
                        layoutYatiriminTamamlanmaSuresi.setVisibility(View.VISIBLE);
                        layoutIsletmeciBaslik.setVisibility(View.GONE);
                        layoutYatiriminTamamlanmaSuresiBaslik.setVisibility(View.VISIBLE);
                    }
                    else if(((KodAlanlari)spnDosyaTuru.getSelectedItem()).getKodAlanlariId() == Enums.KOD_ALANLARI_DOSYA_TURU_KTIB){
                        layoutIsletmeci.setVisibility(View.VISIBLE);
                        layoutYatiriminTamamlanmaSuresi.setVisibility(View.VISIBLE);
                        layoutIsletmeciBaslik.setVisibility(View.VISIBLE);
                        layoutYatiriminTamamlanmaSuresiBaslik.setVisibility(View.VISIBLE);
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

    //endregion

    @Override
    public void onMapReady(final GoogleMap googleMap) {
        googleMap.setMyLocationEnabled(true);
        googleMap.getUiSettings().setMyLocationButtonEnabled(true);
        myMap = googleMap;
    }

    @Override
    public void onConnected(@Nullable Bundle bundle) {

    }

    @Override
    public void onConnectionSuspended(int i) {

    }

    public void SetLocationOfMap(){
        Location location = myMap.getMyLocation();
        if(location != null){
            CameraPosition cameraPosition = new CameraPosition.Builder()
                    .target(new LatLng(location.getLatitude(), location.getLongitude()))      // Sets the center of the map to location user
                    .zoom(17)                   // Sets the zoom
                    .build();                   // Creates a CameraPosition from the builder
            myMap.animateCamera(CameraUpdateFactory.newCameraPosition(cameraPosition));
        }
    }

    public void KonumAcmakIcinSor() {
        GoogleApiClient googleApiClient = new GoogleApiClient.Builder(getApplicationContext())
                .addConnectionCallbacks(this)
                .addApi(LocationServices.API).build();
        googleApiClient.connect();

        LocationRequest locationRequest = LocationRequest.create();
        locationRequest.setPriority(LocationRequest.PRIORITY_HIGH_ACCURACY);
        locationRequest.setInterval(30 * 1000);
        locationRequest.setFastestInterval(5 * 1000);

        LocationSettingsRequest.Builder builder = new LocationSettingsRequest.Builder().addLocationRequest(locationRequest);

        builder.setAlwaysShow(true);

        PendingResult result = LocationServices.SettingsApi.checkLocationSettings(googleApiClient, builder.build());
        result.setResultCallback(new ResultCallback() {
            @Override
            public void onResult(@NonNull Result result) {
                final Status status = result.getStatus();
                switch (status.getStatusCode()){
                    case LocationSettingsStatusCodes.SUCCESS:
                        break;
                    case LocationSettingsStatusCodes.RESOLUTION_REQUIRED:
                        try {
                            status.startResolutionForResult(ActivityTesisDetayYeni.this, Enums.REQUEST_LOCATION);
                        }
                        catch (IntentSender.SendIntentException ex){

                        }
                        break;
                    case LocationSettingsStatusCodes.SETTINGS_CHANGE_UNAVAILABLE:
                        break;
                }
            }
        });
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if(requestCode == Enums.REQUEST_LOCATION){
            switch (resultCode) {
                case Activity.RESULT_OK:

                    LoadingStart("Konumunuz Aktif Ediliyor..");

                    Handler handler = new Handler();
                    handler.postDelayed(new Runnable(){
                        @Override
                        public void run(){

                            LoadingEnd();
                            SetLocationOfMap();

                        }
                    }, 4000);

                    break;

                case Activity.RESULT_CANCELED:
                    break;
                default:
                    break;
            }
        }
    }

    public void KonumDialogAc(){
        /*dialogKonum = new AlertDialog.Builder(ActivityTesisDetayYeni.this).create();
        dialogViewKonum = getLayoutInflater().inflate(R.layout.layout_dialog_konum, null);
        konumuAyarla = dialogViewKonum.findViewById(R.id.btnKonumuAl);

        SupportMapFragment mapFragment = (SupportMapFragment) getActivity().getSupportFragmentManager().findFragmentById(R.id.map);
        mapFragment.getMapAsync(ActivityTesisDetayYeni.this);

        if(!ValidationHelper.IsLocationEnabled(getApplicationContext())){
            KonumAcmakIcinSor();
        }
        else{


            Handler handler = new Handler();
            handler.postDelayed(new Runnable(){
                @Override
                public void run(){
                    SetLocationOfMap();
                }
            }, 1000);
        }

        konumuAyarla.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Location location = myMap.getMyLocation();
                if(location != null){
                    String lat = String.valueOf(myMap.getMyLocation().getLatitude());
                    String lon = String.valueOf(myMap.getMyLocation().getLongitude());
                    Toast.makeText(getApplicationContext(), lat + " / " + lon, Toast.LENGTH_LONG).show();
                }
                else{
                    Toast.makeText(getApplicationContext(), "Konum Bulunamadı.", Toast.LENGTH_LONG).show();
                }
            }
        });

        dialogKonum.setView(dialogViewKonum);
        dialogKonum.show();*/
    }

    public void SiniflandirmayaGitBilesikTesis(TesisOzellik ozellik){

        if(dialogBilesikTesisSecimIslemi != null)
            dialogBilesikTesisSecimIslemi.dismiss();

        FormBilgileri acilacakFormBilgisi = OzelligeGoreFormBilgisiAl(ozellik);
        if(acilacakFormBilgisi == null || acilacakFormBilgisi.getFormBilgileriId() <= 0){
            GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.WARNING, "Uygulamada Girdiğiniz Tür/Sınıf Verisine Karşılık Gelen Sınıflandırma Formu Mevcut Değil!", ActivityTesisDetayYeni.this);
        }
        else{
            Intent intent = new Intent(ActivityTesisDetayYeni.this, ActivitySiniflandirmaGecis.class);
            intent.putExtra("tesisId", tesisBilgisi.getTesisId());
            intent.putExtra("tesisKoduId", tesisKoduId);
            intent.putExtra("ozellikId", ozellik.getTesisOzellikId());
            intent.putExtra("formBilgileriId", acilacakFormBilgisi.getFormBilgileriId());
            startActivity(intent);
        }

    }

    public void SiniflandirmayaGit() {

        List<TesisOzellik> uygulamadaOzellikBilgileri = tesisDatabase.GetTesisOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        if(uygulamadaOzellikBilgileri == null || uygulamadaOzellikBilgileri.size() == 0){
            GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.WARNING, "Lütfen Uygulamada Tür/Sınıf Verisi Giriniz!", ActivityTesisDetayYeni.this);
        }
        else if(uygulamadaOzellikBilgileri.size() > 1){
            dialogBilesikTesisSecimIslemi = new AlertDialog.Builder(this).create();
            dialogViewBilesikTesisSecimIslemi = getLayoutInflater().inflate(R.layout.layout_dialog_bilesik_tesis_secimi, null);
            listBilesikTesisSecimi = dialogViewBilesikTesisSecimIslemi.findViewById(R.id.listBilesikTesisSecimi);

            AdapterOzellikSiniflandirmaSecimi adapterOzellikSiniflandirmaSecimi = new AdapterOzellikSiniflandirmaSecimi(ActivityTesisDetayYeni.this, uygulamadaOzellikBilgileri);
            listBilesikTesisSecimi.setAdapter(adapterOzellikSiniflandirmaSecimi);

            dialogBilesikTesisSecimIslemi.setView(dialogViewBilesikTesisSecimIslemi);
            dialogBilesikTesisSecimIslemi.show();
        }
        else{
            FormBilgileri acilacakFormBilgisi = OzelligeGoreFormBilgisiAl(uygulamadaOzellikBilgileri.get(0));
            if(acilacakFormBilgisi == null || acilacakFormBilgisi.getFormBilgileriId() <= 0){
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.WARNING, "Uygulamada Girdiğiniz Tür/Sınıf Verisine Karşılık Gelen Sınıflandırma Formu Mevcut Değil!", ActivityTesisDetayYeni.this);
            }
            else{
                Intent intent = new Intent(ActivityTesisDetayYeni.this, ActivitySiniflandirmaGecis.class);
                intent.putExtra("tesisId", tesisBilgisi.getTesisId());
                intent.putExtra("tesisKoduId", tesisKoduId);
                intent.putExtra("ozellikId", uygulamadaOzellikBilgileri.get(0).getTesisOzellikId());
                intent.putExtra("formBilgileriId", acilacakFormBilgisi.getFormBilgileriId());
                startActivity(intent);
            }
        }

    }

    private FormBilgileri OzelligeGoreFormBilgisiAl(TesisOzellik uygulamaOzellik){

        FormBilgileri formBilgileri = null;

        try{
            SoruDatabase soruDatabase = new SoruDatabase(getApplicationContext());
            FormDatabase formDatabase = new FormDatabase(getApplicationContext());

            List<CevapDTO> kullanicininVerdigiCevaplar = soruDatabase.KullaniciyaAitCevaplariGetir(tesisKoduId, uygulamaOzellik.getTesisOzellikId());
            kullanicininVerdigiCevaplar = kullanicininVerdigiCevaplar.stream().filter(a->a.soruTipiId == Enums.KOD_ALANLARI_SORU_TIPI_COKTAN_SECMELI).collect(Collectors.toList());
            int cevapladigiFormId = 0;
            if(kullanicininVerdigiCevaplar.size() > 0){
                cevapladigiFormId = soruDatabase.GetFormBilgileriIdBySoruId(kullanicininVerdigiCevaplar.get(0).soruId);
                formBilgileri = formDatabase.SelectFormBilgileri(cevapladigiFormId);
            }

            if(formBilgileri == null){
                formBilgileri = formDatabase.SelectFormBilgileriByTesisTurId(uygulamaOzellik.getAltTurId());
            }

            return formBilgileri;
        }
        catch (Exception ex){
            return null;
        }

    }

    private void InitializeTesisUygulamaBilgileri(){

        //region Tesis Uygulama Verileri Tablosu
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

        //endregion

        //region Tesis Özellik Tablosu

        uygulamadaOzellikVerileri = tesisDatabase.GetTesisOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        belgedeOzellikVerileri = tesisDatabase.GetTesisOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

        if(uygulamadaOzellikVerileri.size() == 0){
            for(TesisOzellik tesisOzellik : belgedeOzellikVerileri){
                int mevcutOzellikId = tesisOzellik.getTesisOzellikId();

                tesisOzellik.setTesisOzellikId(0);
                tesisOzellik.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                int eklenenOzellikId = tesisDatabase.TesisOzellikEkle(tesisOzellik);

                //region Kapasite Tablosu

                List<TesisKapasite> belgedeKapasiteVerileri = tesisDatabase.GetKapasiteBilgisi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
                List<TesisKapasite> uygulamadaKapasiteVerileri = tesisDatabase.GetKapasiteBilgisi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);

                List<TesisKapasite> uygulamadaKapasiteListesi = new ArrayList<>();
                for(TesisKapasite kapasite : belgedeKapasiteVerileri.stream().filter(k->k.getTesisOzellikId() == mevcutOzellikId).collect(Collectors.toList())){
                    TesisKapasite uygulamaKapasitesi = new TesisKapasite();

                    uygulamaKapasitesi.setDeger1(kapasite.getDeger1());
                    uygulamaKapasitesi.setDeger2(kapasite.getDeger2());
                    uygulamaKapasitesi.setDeger3(kapasite.getDeger3());
                    uygulamaKapasitesi.setBirim1(kapasite.getBirim1());
                    uygulamaKapasitesi.setBirim2(kapasite.getBirim2());
                    uygulamaKapasitesi.setBirim3(kapasite.getBirim3());
                    uygulamaKapasitesi.setTesisOzellikId(eklenenOzellikId);
                    uygulamaKapasitesi.setTesisId(kapasite.getTesisId());
                    uygulamaKapasitesi.setKismiDurumId(kapasite.getKismiDurumId());
                    uygulamaKapasitesi.setKapasiteTurId(kapasite.getKapasiteTurId());
                    uygulamaKapasitesi.setKapasiteBirimId(kapasite.getKapasiteBirimId());
                    uygulamaKapasitesi.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);

                    if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                        uygulamaKapasitesi.setOlusturanKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
                    else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
                        uygulamaKapasitesi.setOlusturanSektorTemsilcisiId(SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId());

                    uygulamadaKapasiteListesi.add(uygulamaKapasitesi);
                }
                tesisDatabase.TesisKapasiteEkle(uygulamadaKapasiteListesi);

                //endregion

                //region Ek Özellik Tablosu

                List<TesisEkOzellik> belgedeEkOzelliks = tesisDatabase.GetTesisEkOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

                List<TesisEkOzellik> uygulamadaEkOzelliks = new ArrayList<>();
                for(TesisEkOzellik ekOzellik : belgedeEkOzelliks.stream().filter(k->k.getTesisOzellikId() == mevcutOzellikId).collect(Collectors.toList())){
                    TesisEkOzellik uygulamaBilgisi = new TesisEkOzellik();

                    uygulamaBilgisi.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                    uygulamaBilgisi.setEkOzellikKodAlanlariId(ekOzellik.getEkOzellikKodAlanlariId());

                    if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                        uygulamaBilgisi.setOlusturanKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
                    else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
                        uygulamaBilgisi.setOlusturanSektorTemsilcisiId(SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId());

                    uygulamaBilgisi.setTesisId(tesisBilgisi.getTesisId());
                    uygulamaBilgisi.setTesisOzellikId(eklenenOzellikId);

                    uygulamadaEkOzelliks.add(uygulamaBilgisi);
                }
                tesisDatabase.TesisEkOzellikEkle(uygulamadaEkOzelliks);

                //endregion

            }
            uygulamadaOzellikVerileri = tesisDatabase.GetTesisOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        }
        else{
            for(TesisOzellik tesisOzellik : uygulamadaOzellikVerileri){

                int turId = tesisOzellik.getTurId();
                int altTurId = tesisOzellik.getAltTurId();
                int sinifId = tesisOzellik.getSinifId();

                if(turId == 0 && altTurId == 0 && sinifId == 0){
                    tesisDatabase.TesisOzellikSil(tesisOzellik);
                }
            }
            uygulamadaOzellikVerileri = tesisDatabase.GetTesisOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        }

        //endregion

        //region Tesis Belge Sahibi Tablosu

        uygulamadaBelgeSahibiVerileri = tesisDatabase.GetBelgeSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        belgedeBelgeSahibiVerileri = tesisDatabase.GetBelgeSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

        if(uygulamadaBelgeSahibiVerileri.size() == 0){
            for(TesisBelgeSahibi tesisBelgeSahibi : belgedeBelgeSahibiVerileri){
                tesisBelgeSahibi.setTesisBelgeSahibiId(0);
                tesisBelgeSahibi.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                tesisDatabase.TesisBelgeSahibiEkle(tesisBelgeSahibi);
            }
            uygulamadaBelgeSahibiVerileri = tesisDatabase.GetBelgeSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        }
        else{
            for(TesisBelgeSahibi tesisBelgeSahibi : uygulamadaBelgeSahibiVerileri){

                boolean vergiDairesi = StringHelper.IsStringValid(tesisBelgeSahibi.getVergiDairesi());
                boolean vkn = StringHelper.IsStringValid(tesisBelgeSahibi.getBelgeSahibiVkn());
                boolean tc = StringHelper.IsStringValid(tesisBelgeSahibi.getBelgeSahibiTc());
                boolean ad = StringHelper.IsStringValid(tesisBelgeSahibi.getBelgeSahibiAdi());

                if(!vergiDairesi && !vkn && !tc && !ad){
                    tesisDatabase.TesisBelgeSahibiSil(tesisBelgeSahibi);
                }
            }
            uygulamadaBelgeSahibiVerileri = tesisDatabase.GetBelgeSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        }

        //endregion

        //region Tesis Mal Sahibi Tablosu

        uygulamadaMalSahibiVerileri = tesisDatabase.GetMalSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        belgedeMalSahibiVerileri = tesisDatabase.GetMalSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

        if(uygulamadaMalSahibiVerileri.size() == 0){
            for(TesisMalSahibi tesisMalSahibi : belgedeMalSahibiVerileri){
                tesisMalSahibi.setTesisMalSahibiId(0);
                tesisMalSahibi.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                tesisDatabase.TesisMalSahibiEkle(tesisMalSahibi);
            }
            uygulamadaMalSahibiVerileri = tesisDatabase.GetMalSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        }
        else{
            for(TesisMalSahibi tesisMalSahibi : uygulamadaMalSahibiVerileri){

                boolean ad = StringHelper.IsStringValid(tesisMalSahibi.getMalSahibiAdi());

                if(!ad){
                    tesisDatabase.TesisMalSahibiSil(tesisMalSahibi);
                }
            }
            uygulamadaMalSahibiVerileri = tesisDatabase.GetMalSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        }

        //endregion

        //region Tesis Ruhsat Bilgisi Tablosu

        uygulamadaRuhsatBilgisiVerileri = tesisDatabase.GetRuhsatBilgileriListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        belgedeRuhsatBilgisiVerileri = tesisDatabase.GetRuhsatBilgileriListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

        if(uygulamadaRuhsatBilgisiVerileri.size() == 0){
            for(TesisRuhsatBilgileri tesisRuhsatBilgileri : belgedeRuhsatBilgisiVerileri){
                tesisRuhsatBilgileri.setTesisRuhsatBilgileriId(0);
                tesisRuhsatBilgileri.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                tesisDatabase.TesisRuhsatBilgileriEkle(tesisRuhsatBilgileri);
            }
            uygulamadaRuhsatBilgisiVerileri = tesisDatabase.GetRuhsatBilgileriListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        }
        else{
            for(TesisRuhsatBilgileri tesisRuhsatBilgileri : uygulamadaRuhsatBilgisiVerileri){

                boolean ada = StringHelper.IsStringValid(tesisRuhsatBilgileri.getAda());
                boolean pafta = StringHelper.IsStringValid(tesisRuhsatBilgileri.getPafta());
                boolean parsel = StringHelper.IsStringValid(tesisRuhsatBilgileri.getParsel());

                if(!ada && !pafta && !parsel){
                    tesisDatabase.TesisRuhsatBilgisiSil(tesisRuhsatBilgileri);
                }
            }
            uygulamadaRuhsatBilgisiVerileri = tesisDatabase.GetRuhsatBilgileriListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        }

        //endregion

        uygulamadaEkOzellikVerileri = tesisDatabase.GetTesisEkOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        belgedeEkOzellikVerileri = tesisDatabase.GetTesisEkOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

    }

    private void DegerleriAta(){

        edtAd.setText(tesisUygulamaVerileri.getTesisAdi());
        edtAdres.setText(tesisUygulamaVerileri.getAdres());
        edtIsletmeci.setText(tesisUygulamaVerileri.getTesisIsletmeci());

        if(StringHelper.IsStringValid(String.valueOf(tesisUygulamaVerileri.getSureYil())) && tesisUygulamaVerileri.getSureYil() > 0)
            edtYatirimTamamlanmaSuresi.setText(String.valueOf(tesisUygulamaVerileri.getSureYil()));
        else
            edtYatirimTamamlanmaSuresi.setText("");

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

        for (int i = 0; i < spnIlce.getCount(); i++) {
            KodAlanlari kodAlanlari = (KodAlanlari) spnIlce.getItemAtPosition(i);
            if (kodAlanlari.getEkKod().equals(tesisUygulamaVerileri.getIlceKodu())) {
                spnIlce.setSelection(i);
                break;
            }
        }

        edtTesisOzellik.setText(StringHelper.TesisOzellikStringAl(uygulamadaOzellikVerileri, getApplicationContext()));
        edtBelgeSahibi.setText(StringHelper.TesisBelgeSahibiStringAl(uygulamadaBelgeSahibiVerileri, getApplicationContext()));
        edtMalSahibi.setText(StringHelper.TesisMalSahibiStringAl(uygulamadaMalSahibiVerileri, getApplicationContext()));
        edtRuhsatBilgisi.setText(StringHelper.TesisRuhsatBilgisiStringAl(uygulamadaRuhsatBilgisiVerileri, getApplicationContext()));
        edtEkOzellikBilgisi.setText(StringHelper.TesisEkOzellikBilgisiStringAl(uygulamadaEkOzellikVerileri, getApplicationContext()));

    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        if (getCurrentFocus() != null) {
            KeyboardHelper.HideKeyboard(ActivityTesisDetayYeni.this);
        }
        return super.dispatchTouchEvent(ev);
    }

    private void KapasiteListele(){

        if(kapasiteDTOList != null && kapasiteDTOList.size() > 0){

            layoutKapasiteBilgileri.removeAllViews();
            belgedeOzellikVerileri = tesisDatabase.GetTesisOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

            for(TesisOzellik ozellikBilgisi : belgedeOzellikVerileri){
                LinearLayout.LayoutParams paramsListView = new LinearLayout.LayoutParams(
                        LinearLayout.LayoutParams.MATCH_PARENT,
                        LinearLayout.LayoutParams.WRAP_CONTENT);

                RecyclerView listBelgeKapasite = new RecyclerView(getApplicationContext());
                listBelgeKapasite.setLayoutParams(new GridView.LayoutParams(paramsListView));

                listBelgeKapasite.setItemViewCacheSize(20);
                listBelgeKapasite.setHasFixedSize(true);
                listBelgeKapasite.setDrawingCacheEnabled(true);
                listBelgeKapasite.setDrawingCacheQuality(View.DRAWING_CACHE_QUALITY_HIGH);

                LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
                linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
                listBelgeKapasite.setLayoutManager(linearLayoutManager);

                List<KapasiteDTO> goruntulenecekKapasiteler = kapasiteDTOList.stream().filter(a->a.OzellikId == ozellikBilgisi.getTesisOzellikId()).collect(Collectors.toList());
                AdapterKapasiteListesi adapter = new AdapterKapasiteListesi(this, goruntulenecekKapasiteler, StringHelper.TesisOzellikStringAl(ozellikBilgisi, getApplicationContext()));
                adapter.setHasStableIds(true);
                listBelgeKapasite.setAdapter(adapter);

                layoutKapasiteBilgileri.addView(listBelgeKapasite);

            }

        }
    }

    public void TabDegistir(View view) {
        LinearLayout clickedLayout = (LinearLayout) view;
        if(clickedLayout != currentTab){
            currentTab = clickedLayout;

            layoutKunyeBilgileri.setVisibility(View.GONE);
            layoutKapasiteBilgileri.setVisibility(View.GONE);
            layoutDosyaArsivi.setVisibility(View.GONE);
            layoutOnizleme.setVisibility(View.GONE);
            layoutIndirilebilirDosyalar.setVisibility(View.GONE);

            if(view.getId() == R.id.layoutTabKunyeBilgileri)
                layoutKunyeBilgileri.setVisibility(View.VISIBLE);
            else if(view.getId() == R.id.layoutTabKapasiteBilgileri)
                layoutKapasiteBilgileri.setVisibility(View.VISIBLE);
            else if(view.getId() == R.id.layoutTabDosyaArsivi)
                layoutDosyaArsivi.setVisibility(View.VISIBLE);

            if (clickedLayout == layoutTabKunyeBilgileri) {
                imgTabKunyeBilgileri.setZ(3);
                imgTabDosya.setZ(2);
                imgTabKapasiteBilgileri.setZ(1);

                layoutTabKunyeBilgileri.setZ(3);
                layoutTabKapasiteBilgileri.setZ(2);
                layoutTabDosyaArsivi.setZ(1);

                imgTabKunyeBilgileri.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.cevaplanmamisSoruTopMenuYeni), android.graphics.PorterDuff.Mode.SRC_IN);
                imgTabDosya.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGraySoft), android.graphics.PorterDuff.Mode.SRC_IN);
                imgTabKapasiteBilgileri.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGrayC), android.graphics.PorterDuff.Mode.SRC_IN);

                txtTabKunyeBilgileri.setTextColor(Color.parseColor("#7f7f7f"));
                txtTabKapasiteBilgileri.setTextColor(Color.parseColor("#7f7f7f"));
                txtTabDosya.setTextColor(Color.parseColor("#7f7f7f"));

                txtTabKunyeBilgileri.setTextColor(getResources().getColor(R.color.colorWhite));
            }
            else if (clickedLayout == layoutTabKapasiteBilgileri) {
                imgTabKunyeBilgileri.setZ(1);
                imgTabKapasiteBilgileri.setZ(3);
                imgTabDosya.setZ(2);

                layoutTabKunyeBilgileri.setZ(1);
                layoutTabKapasiteBilgileri.setZ(3);
                layoutTabDosyaArsivi.setZ(2);

                imgTabKapasiteBilgileri.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.cevaplanmamisSoruTopMenuYeni), android.graphics.PorterDuff.Mode.SRC_IN);
                imgTabDosya.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGraySoft), android.graphics.PorterDuff.Mode.SRC_IN);
                imgTabKunyeBilgileri.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGrayC), android.graphics.PorterDuff.Mode.SRC_IN);

                txtTabKunyeBilgileri.setTextColor(Color.parseColor("#7f7f7f"));
                txtTabKapasiteBilgileri.setTextColor(Color.parseColor("#7f7f7f"));
                txtTabDosya.setTextColor(Color.parseColor("#7f7f7f"));

                txtTabKapasiteBilgileri.setTextColor(getResources().getColor(R.color.colorWhite));
            }
            else if (clickedLayout == layoutTabDosyaArsivi) {
                imgTabKunyeBilgileri.setZ(1);
                imgTabKapasiteBilgileri.setZ(2);
                imgTabDosya.setZ(3);

                layoutTabKunyeBilgileri.setZ(1);
                layoutTabKapasiteBilgileri.setZ(2);
                layoutTabDosyaArsivi.setZ(3);

                imgTabDosya.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.cevaplanmamisSoruTopMenuYeni), android.graphics.PorterDuff.Mode.SRC_IN);
                imgTabKapasiteBilgileri.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGraySoft), android.graphics.PorterDuff.Mode.SRC_IN);
                imgTabKunyeBilgileri.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGrayC), android.graphics.PorterDuff.Mode.SRC_IN);

                txtTabKunyeBilgileri.setTextColor(Color.parseColor("#7f7f7f"));
                txtTabKapasiteBilgileri.setTextColor(Color.parseColor("#7f7f7f"));
                txtTabDosya.setTextColor(Color.parseColor("#7f7f7f"));

                txtTabDosya.setTextColor(getResources().getColor(R.color.colorWhite));
            }
        }
    }

    public void BilgileriSenkronizeEt(View view){
        if(!ValidationHelper.IsInternetConnectionExist(getApplicationContext())){
            GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.no_internet_connection), ActivityTesisDetayYeni.this);
        }
        else{
            new GetTesisBilgileriTask().execute();
        }
    }

    public void BelgeVerisineDon(View v){

        switch (v.getId()){
            case R.id.belgeVerisineDonTesisAdi:
                tesisUygulamaVerileri.setTesisAdi(tesisBilgisi.getTesisAdi());
                tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);
                DegerleriAta();
                TesisAdiDurumKontrol();
                break;

            case R.id.belgeVerisineDonAdres:
                tesisUygulamaVerileri.setAdres(tesisBilgisi.getAdres());
                tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);
                DegerleriAta();
                AdresDurumKontrol();
                break;

            case R.id.belgeVerisineDonBelgeSahibi:
                for(TesisBelgeSahibi belgeSahibi : uygulamadaBelgeSahibiVerileri){
                    tesisDatabase.TesisBelgeSahibiSil(belgeSahibi);
                }
                uygulamadaBelgeSahibiVerileri = tesisDatabase.GetBelgeSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                if(uygulamadaBelgeSahibiVerileri.size() == 0){
                    for(TesisBelgeSahibi tesisBelgeSahibi : belgedeBelgeSahibiVerileri){
                        tesisBelgeSahibi.setTesisBelgeSahibiId(0);
                        tesisBelgeSahibi.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                        tesisDatabase.TesisBelgeSahibiEkle(tesisBelgeSahibi);
                    }
                    uygulamadaBelgeSahibiVerileri = tesisDatabase.GetBelgeSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                }
                DegerleriAta();
                BelgeSahibiDurumKontrol();
                break;

            case R.id.belgeVerisineDonOzellik:
                if(belgedeOzellikVerileri.size() == 1){
                    uygulamadaOzellikVerileri.get(0).setTurId(belgedeOzellikVerileri.get(0).getTurId());
                    uygulamadaOzellikVerileri.get(0).setAltTurId(belgedeOzellikVerileri.get(0).getAltTurId());
                    uygulamadaOzellikVerileri.get(0).setSinifId(belgedeOzellikVerileri.get(0).getSinifId());

                    tesisDatabase.TesisOzellikGuncelle(uygulamadaOzellikVerileri.get(0));
                }

                DegerleriAta();
                TurSinifDurumKontrol();
                break;

            case R.id.belgeVerisineDonEkOzellik:
                for(TesisEkOzellik ekOzellik : uygulamadaEkOzellikVerileri){
                    tesisDatabase.TesisEkOzellikSil(ekOzellik);
                }
                uygulamadaEkOzellikVerileri = tesisDatabase.GetTesisEkOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                if(uygulamadaEkOzellikVerileri.size() == 0){
                    for(TesisEkOzellik tesisEkOzellik : belgedeEkOzellikVerileri){
                        tesisEkOzellik.setTesisEkOzellikId(0);
                        tesisEkOzellik.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);

                        int ttbisOzellikId = tesisDatabase.SelectTesisOzellikByTesisOzellikId(tesisEkOzellik.getTesisOzellikId()).getTtbisOzellikId();

                        tesisEkOzellik.setTesisOzellikId(uygulamadaOzellikVerileri.stream().filter(a->a.getTtbisOzellikId() == ttbisOzellikId).collect(Collectors.toList()).get(0).getTesisOzellikId());
                        tesisDatabase.TesisEkOzellikEkle(tesisEkOzellik);
                    }
                    uygulamadaEkOzellikVerileri = tesisDatabase.GetTesisEkOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                }
                DegerleriAta();
                EkOzellikDurumKontrol();
                break;

            case R.id.belgeVerisineDonDosyaTuru:
                tesisUygulamaVerileri.setDosyaTurId(tesisBilgisi.getDosyaTurId());
                tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);
                DegerleriAta();
                DosyaTuruDurumKontrol();
                break;

            case R.id.belgeVerisineDonIl:
                tesisUygulamaVerileri.setIlAdi(tesisBilgisi.getIlAdi());
                tesisUygulamaVerileri.setIlKodu(tesisBilgisi.getIlKodu());
                tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);
                DegerleriAta();
                IlDurumKontrol();
                break;

            case R.id.belgeVerisineDonIlce:
                tesisUygulamaVerileri.setIlceAdi(tesisBilgisi.getIlceAdi());
                tesisUygulamaVerileri.setIlceKodu(tesisBilgisi.getIlceKodu());
                tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);
                DegerleriAta();
                IlceDurumKontrol();
                break;

            case R.id.belgeVerisineDonIsletmeci:
                tesisUygulamaVerileri.setTesisIsletmeci(tesisBilgisi.getTesisIsletmeci());
                tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);
                DegerleriAta();
                IsletmeciDurumKontrol();
                break;

            case R.id.belgeVerisineDonMalSahibi:
                for(TesisMalSahibi malSahibi : uygulamadaMalSahibiVerileri){
                    tesisDatabase.TesisMalSahibiSil(malSahibi);
                }
                uygulamadaMalSahibiVerileri = tesisDatabase.GetMalSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);

                if(uygulamadaMalSahibiVerileri.size() == 0){
                    for(TesisMalSahibi tesisMalSahibi : belgedeMalSahibiVerileri){
                        tesisMalSahibi.setTesisMalSahibiId(0);
                        tesisMalSahibi.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                        tesisDatabase.TesisMalSahibiEkle(tesisMalSahibi);
                    }
                    uygulamadaMalSahibiVerileri = tesisDatabase.GetMalSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                }
                DegerleriAta();
                MalSahibiDurumKontrol();
                break;

            case R.id.belgeVerisineDonRuhsatBilgisi:
                for(TesisRuhsatBilgileri ruhsatBilgileri : uygulamadaRuhsatBilgisiVerileri){
                    tesisDatabase.TesisRuhsatBilgisiSil(ruhsatBilgileri);
                }
                uygulamadaRuhsatBilgisiVerileri = tesisDatabase.GetRuhsatBilgileriListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);

                if(uygulamadaRuhsatBilgisiVerileri.size() == 0){
                    for(TesisRuhsatBilgileri tesisRuhsatBilgileri : belgedeRuhsatBilgisiVerileri){
                        tesisRuhsatBilgileri.setTesisRuhsatBilgileriId(0);
                        tesisRuhsatBilgileri.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                        tesisDatabase.TesisRuhsatBilgileriEkle(tesisRuhsatBilgileri);
                    }
                    uygulamadaRuhsatBilgisiVerileri = tesisDatabase.GetRuhsatBilgileriListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                }
                DegerleriAta();
                RuhsatDurumKontrol();
                break;

            case R.id.belgeVerisineDonSureYil:
                tesisUygulamaVerileri.setSureYil(tesisBilgisi.getSureYil());
                tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);
                DegerleriAta();
                SureYilDurumKontrol();
                break;
        }

    }
}
