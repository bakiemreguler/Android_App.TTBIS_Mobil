package com.ttbis.ttbis_mobil_uygulama;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.DividerItemDecoration;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.StrictMode;
import android.provider.MediaStore;
import android.text.Editable;
import android.text.Html;
import android.text.TextWatcher;
import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.Adapter;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.DatePicker;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.GridView;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import android.widget.Toast;

import com.google.android.material.floatingactionbutton.FloatingActionButton;
import com.google.gson.Gson;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterKategori;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterKategoriIkon;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterSoru;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterSoruKapasite;
import com.ttbis.ttbis_mobil_uygulama.Adapter.MyGridView;
import com.ttbis.ttbis_mobil_uygulama.Adapter.TvAdapter;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.FormFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.TesisFunctions;
import com.ttbis.ttbis_mobil_uygulama.Database.FormDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KullaniciDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.CevapDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.CevapTaslakDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.FotografDto;
import com.ttbis.ttbis_mobil_uygulama.Dto.KapasiteDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.KategoriDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.SoruDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.CevapFotografIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormIsaretliSorular;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormKategoriIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.KategoriVarsayilanSira;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.KullaniciNot;
import com.ttbis.ttbis_mobil_uygulama.Entity.SektorTemsilcisiTesisIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.SinifPuanIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Entity.SoruKapasite;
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
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisUygulamaVerileri;
import com.ttbis.ttbis_mobil_uygulama.Helper.BitmapHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.DateHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.FileHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ItemMoveCallback;
import com.ttbis.ttbis_mobil_uygulama.Helper.KeyboardHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.RecyclerTouchListener;
import com.ttbis.ttbis_mobil_uygulama.Helper.RecyclerTouchListenerKategori;
import com.ttbis.ttbis_mobil_uygulama.Helper.SharedPreferencesHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ValidationHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiAktarimModelleri.BelgeSahibiModel;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiAktarimModelleri.CevapModel;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiAktarimModelleri.MalSahibiModel;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiAktarimModelleri.OzellikModel;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiAktarimModelleri.RuhsatBilgileriModel;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiAktarimModelleri.TesisBilgileriModel;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiAktarimModelleri.TesisFormCevapBilgileriModel;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiAktarimModelleri.TesisKapasiteBilgileriModel;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiAktarimModelleri.TesisKunyeBilgileriModel;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelAramaSonucu;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelOzellikEklemeSonuc;
import com.ttbis.ttbis_mobil_uygulama.Model.PostModel.CevapTaslagiAl_PostModel;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import org.apache.commons.text.WordUtils;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;
import org.json.JSONObject;

import java.io.File;
import java.io.FileInputStream;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Calendar;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.stream.Collectors;

public class ActivitySiniflandirma extends ActivityBase implements View.OnTouchListener {

    //region Tanımlamalar

    int aktifOzellikId = 0;
    EditText edtKategoriArama;

    Date dateSiniflandirma;

    List<SoruDTO> goruntulenenSoruListesi = new ArrayList<>();
    List<SoruDTO> tempGoruntulenenSoruListesi = new ArrayList<>();

    /*TextView lblToplamSorular;
    TextView lblCevaplananSorular;
    TextView lblCevaplanmayanSorular;*/
    Button btnFotograflar;
    TextView txtToplamSoruSayisi;
    TextView txtCevaplananSoruSayisi;
    TextView txtCevaplanmayanSoruSayisi;
    ImageView imgToplamSorular;
    ImageView imgCevaplananSorular;
    ImageView imgCevaplanmayanSorular;
    TextView txtKategoriBasligi;
    LinearLayout linkToplamSorular;
    LinearLayout linkCevaplananSorular;
    LinearLayout linkCevaplanmayanSorular;
    RelativeLayout layoutKategori;
    ScrollView layoutFilter;
    LinearLayout layoutDefter;
    EditText edtDefter;
    RelativeLayout layoutWhileLoading;
    FrameLayout arkaPlanLayout;
    RelativeLayout arkaPlanLayoutRelative;
    RelativeLayout layoutKategoriIkonlari;
    RelativeLayout layoutSoru;
    RelativeLayout layoutIstatistik;
    RecyclerView listeKategori;
    RecyclerView listeKategoriIkon;
    RecyclerView listSorular;
    RecyclerView.SmoothScroller smoothScroller;

    KodAlanlariDatabase kodAlanlariDatabase;
    SoruDatabase soruDatabase;
    TesisDatabase tesisDatabase;
    FormDatabase formDatabase;
    KullaniciDatabase kullaniciDatabase;

    AlertDialog dialogNotEkle;
    View dialogViewNotEkle;

    AlertDialog dialogFotografSecimi;
    View dialogViewFotografSecimi;

    AlertDialog dialogSilmeIslemi;
    View dialogViewSilmeIslemi;

    AlertDialog dialogSiniflandirmaBitimi;
    View dialogViewSiniflandirmaBitimi;

    public int currentKategoriId = 0;
    public Tesis tesisBilgisi;
    public TesisKodu tesisKoduBilgisi;
    public FormBilgileri formBilgileri;
    List<KategoriDTO> kategoriListesi = new ArrayList<>();

    Uri uploadPhotoUri = null;
    SoruDTO aktifSoru = null;

    EditText edtAraSoruNo;
    EditText edtAraTebligNo;
    EditText edtAraKelime;
    Button btnAramaYap;
    TextView txtFiltreAnlikAlinanPuan;
    TextView txtFiltreCevaplananToplamSoruSayisi;
    TextView txtFiltreTesisAdi;
    TextView txtFiltreTesisBelgeNo;
    TextView txtFiltreTesisOzellik;
    LinearLayout layoutFiltreTesisOzellikYildiz;
    TextView star1txt;
    TextView star2txt;
    TextView star3txt;
    TextView star4txt;
    TextView star5txt;
    ImageView star1;
    ImageView star2;
    ImageView star3;
    ImageView star4;
    ImageView star5;

    int aciklamasiAktifOlanPosition = 0;

    public List<Integer> kaydirilmayacakSorular = new ArrayList<>();

    List<Soru> isaretlenenSoruListesi = null;
    List<Soru> aramaSonucuSoruListesi = null;
    String arananKelime = "";

    RecyclerTouchListener touchListener;
    RecyclerTouchListenerKategori touchListenerKategori;
    LinearLayout currentClickedLink;

    List<SinifPuanIliski> sinifPuanIliskiListesi;
    List<SoruKapasite> soruKapasiteListesi = new ArrayList<>();
    List<SoruKapasite> soruKapasiteListesi_IsaretliKategori = new ArrayList<>();

    AdapterSoruKapasite soruKapasiteAdapter;
    int birim1IdGlobal = 0;
    int birim2IdGlobal = 0;

    Button btnSiniflandirmayiTamamla;
    LinearLayout layoutButtons1;
    LinearLayout layoutButtons2;

    FloatingActionButton fabDefterAcKapat;

    LinearLayout layoutTab;
    View separator;

    //endregion

    class LoadPage extends AsyncTask<Void, Void, Void>{

        @Override
        protected void onPreExecute() {
            LoadingStart("Form Yükleniyor..");
            ShowActionBar();
            InitializeComponents();
            InitializeListSorular();
            InitializeSoruArama();
            InitializeKategoriArama();
        }

        @Override
        protected Void doInBackground(Void... voids) {
            SetValues();
            InitializeUygulamaKapasitesi();
            return null;
        }

        @Override
        protected void onPostExecute(Void aVoid) {
            KategoriListele();
            KategoriIkonlariListele();
            InitializeFiltreAlani();
            GorevDurumuGuncelle();
            KullaniciNotGetir();
            FotograflarButonDuzenle();
            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR && ValidationHelper.IsInternetConnectionExist(getApplicationContext())){
                new CevapTaslagiAl().execute();
            }
            else{
                //GenerateDummyCevap();
                //GenerateIsaretliSoru();

                boolean cevaplanmayanlarMiAcilacak = getIntent().getBooleanExtra("cevaplanmayanlarMiAcilacak", false);

                if(cevaplanmayanlarMiAcilacak)
                    KategoriyeGoreSoruGetir(kategoriListesi.get(kategoriListesi.size() - 1), true);
                else
                    KategoriyeGoreSoruGetir(kategoriListesi.get(0), true);

                Handler handler = new Handler();
                handler.postDelayed(new Runnable(){
                    @Override
                    public void run(){

                        LoadingEnd();
                        layoutWhileLoading.setVisibility(View.GONE);

                        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                            InitializeNotButton();

                    }
                }, 1000);
            }
            KontrolSession();
        }
    }

    private void FotograflarButonDuzenle() {
        try{
            List<FotografDto> fotografListesi = soruDatabase.GetSorularVeFotograflari(tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
            int maxFotoSiniri = formBilgileri.getMaxFotografSayisi();
            btnFotograflar.setText("Fotoğraflar (" + String.valueOf(fotografListesi.size()) + "/" + String.valueOf(maxFotoSiniri) + ")");
        }
        catch (Exception ex){
            btnFotograflar.setText("Fotoğraflar");
        }
    }

    private void KullaniciNotGetir() {

        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
            KullaniciNot not = kullaniciDatabase.GetKullaniciNot(tesisKoduBilgisi.getTesisKoduId());
            if(not != null)
                edtDefter.setText(not.getMetin());
        }

    }

    private void InitializeNotButton(){

        if(!SharedPreferencesHelper.GetBooleanSharedPreferences(getApplicationContext(), "not_defteri_preference")){
            fabDefterAcKapat.setVisibility(View.GONE);
        }
        else{
            float fabDefterX = SharedPreferencesHelper.GetFloatSharedPreferences(getApplicationContext(), "defterButtonX");
            float fabDefterY = SharedPreferencesHelper.GetFloatSharedPreferences(getApplicationContext(), "defterButtonY");

            if(fabDefterX != 0f && fabDefterY != 0f){
                fabDefterAcKapat.setX(fabDefterX);
                fabDefterAcKapat.setY(fabDefterY);
            }
            fabDefterAcKapat.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {
                    DefterAcKapat();
                }
            });
            fabDefterAcKapat.setOnTouchListener(ActivitySiniflandirma.this);
        }

    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_siniflandirma);

        new LoadPage().execute();
    }

    @Override
    protected void onResume() {
        FotograflarButonDuzenle();
        super.onResume();
    }

    public void RefreshOrderBy(View view) {
        new RefreshOrderByTask().execute();
    }

    public void GorevDurumuGuncelle(){
        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
            TesisKoduKullaniciIliski tesisKoduKullaniciIliski = tesisDatabase.SelectTesisKoduKullaniciIliski(tesisKoduBilgisi.getTesisKoduId(), SessionUser.kullaniciBilgisi.getKullaniciId());
            if(tesisKoduKullaniciIliski.getGorevDurumu() == Enums.durum_siniflandirma_baslamadi){
                tesisKoduKullaniciIliski.setGorevDurumu(Enums.durum_siniflandirma_asamasinda);
                tesisDatabase.UpdateTesisKoduKullaniciIliski(tesisKoduKullaniciIliski);
            }
        }
    }

    public void GorevDurumuGuncelle_VerilerGonderildi(){
        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
            TesisKoduKullaniciIliski tesisKoduKullaniciIliski = tesisDatabase.SelectTesisKoduKullaniciIliski(tesisKoduBilgisi.getTesisKoduId(), SessionUser.kullaniciBilgisi.getKullaniciId());
            tesisKoduKullaniciIliski.setGorevDurumu(Enums.durum_veriler_gonderildi);
            tesisDatabase.UpdateTesisKoduKullaniciIliski(tesisKoduKullaniciIliski);
        }
        else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
            KullaniciDatabase kullaniciDatabase = new KullaniciDatabase(getApplicationContext());
            SektorTemsilcisiTesisIliski sektorTemsilcisiTesisIliski = kullaniciDatabase.SelectSektorTemsilcisiTesisIliski(SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId(), tesisKoduBilgisi.getTesisKoduId()).get(0);
            sektorTemsilcisiTesisIliski.setApiyeAktarildiMi(true);
            kullaniciDatabase.SektorTemsilcisiTesisIliskiGuncelle(sektorTemsilcisiTesisIliski);
        }
    }

    public void GorevDurumuGuncelle_SiniflandirmaAsamasinda(){
        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
            TesisKoduKullaniciIliski tesisKoduKullaniciIliski = tesisDatabase.SelectTesisKoduKullaniciIliski(tesisKoduBilgisi.getTesisKoduId(), SessionUser.kullaniciBilgisi.getKullaniciId());
            if(tesisKoduKullaniciIliski.getGorevDurumu() == Enums.durum_veriler_gonderildi){
                tesisKoduKullaniciIliski.setGorevDurumu(Enums.durum_siniflandirma_asamasinda);
                tesisDatabase.UpdateTesisKoduKullaniciIliski(tesisKoduKullaniciIliski);
            }
        }
    }

    private void InitializeUygulamaKapasitesi() {

        //region Kapasite Soruları Cevap Tablosuna Aktarılıyor

        List<Integer> cevapVerilenKapasiteSorulari = soruDatabase.KullaniciyaAitCevaplariGetir(tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId).stream().filter(c->c.kapasiteId > 0).map(CevapDTO::getSoruId).collect(Collectors.toList());
        List<Integer> formdakiKapasiteSorulari = soruDatabase.SoruTipineGoreSorulariGetir(Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE, formBilgileri.getFormBilgileriId()).stream().filter(s->!cevapVerilenKapasiteSorulari.contains(s.getSoruId())).map(Soru::getSoruId).collect(Collectors.toList());

        for(Integer kapasiteSorusu : formdakiKapasiteSorulari){
            Cevap cevap = new Cevap();
            cevap.setAciklama("");
            cevap.setCevapDegeri(0);

            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                cevap.setOlusturanKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
            else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
                cevap.setOlusturanSektorTemsilcisiId(SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId());

            cevap.setSoruId(kapasiteSorusu);
            cevap.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());
            cevap.setTesisOzellikId(aktifOzellikId);

            soruDatabase.CevapEkle(cevap);
        }

        //endregion

    }

    public int SilinenCevapIdAl(TesisKapasite tesisKapasite){
        try {
            List<Integer> soruKapasiteBirimIds = soruKapasiteListesi.stream().map(SoruKapasite::getKapasiteId).collect(Collectors.toList());
            List<TesisKapasite> uygulamaKapasitesi = tesisDatabase.GetKapasiteBilgisi(tesisBilgisi.getTesisId(), aktifOzellikId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
            uygulamaKapasitesi = uygulamaKapasitesi.stream().filter(a->soruKapasiteBirimIds.contains(a.getKapasiteBirimId())).collect(Collectors.toList());
            if(uygulamaKapasitesi.size() > 0){
                TesisKapasite ilkSiraKapasite = uygulamaKapasitesi.get(0);
                if(ilkSiraKapasite.getTesisKapasiteId() == tesisKapasite.getTesisKapasiteId()){
                    int silinenSoruId = soruKapasiteListesi.stream().filter(a->a.getKapasiteId() == ilkSiraKapasite.getKapasiteBirimId()).collect(Collectors.toList()).get(0).getSoruId();
                    Cevap silinenCevap = soruDatabase.GetCevapBySoruId(silinenSoruId, tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                    if(silinenCevap != null){
                        return silinenCevap.getCevapId();
                    }
                }
            }

            return 0;
        }
        catch (Exception ex){
            return 0;
        }
    }

    public String SilinenKapasiteyeAitAciklamaAl(TesisKapasite tesisKapasite){
        try {
            String tempAciklama = "";
            List<Integer> soruKapasiteBirimIds = soruKapasiteListesi.stream().map(SoruKapasite::getKapasiteId).collect(Collectors.toList());
            List<TesisKapasite> uygulamaKapasitesi = tesisDatabase.GetKapasiteBilgisi(tesisBilgisi.getTesisId(), aktifOzellikId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
            uygulamaKapasitesi = uygulamaKapasitesi.stream().filter(a->soruKapasiteBirimIds.contains(a.getKapasiteBirimId())).collect(Collectors.toList());
            if(uygulamaKapasitesi.size() > 0){
                TesisKapasite ilkSiraKapasite = uygulamaKapasitesi.get(0);
                if(ilkSiraKapasite.getTesisKapasiteId() == tesisKapasite.getTesisKapasiteId()){
                    int silinenSoruId = soruKapasiteListesi.stream().filter(a->a.getKapasiteId() == ilkSiraKapasite.getKapasiteBirimId()).collect(Collectors.toList()).get(0).getSoruId();
                    Cevap silinenCevap = soruDatabase.GetCevapBySoruId(silinenSoruId, tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                    if(silinenCevap != null && StringHelper.IsStringValid(silinenCevap.getAciklama())){
                        tempAciklama = silinenCevap.getAciklama();
                        silinenCevap.setAciklama("");
                        soruDatabase.UpdateCevap(silinenCevap);
                    }
                }
            }

            return tempAciklama;
        }
        catch (Exception ex){
            return "";
        }
    }

    public void KapasiteAciklamasiniSonrakiSoruyaKaydir(String aciklama){
        try{
            List<Integer> soruKapasiteBirimIds = soruKapasiteListesi.stream().map(SoruKapasite::getKapasiteId).collect(Collectors.toList());
            List<TesisKapasite> uygulamaKapasitesi = tesisDatabase.GetKapasiteBilgisi(tesisBilgisi.getTesisId(), aktifOzellikId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
            uygulamaKapasitesi = uygulamaKapasitesi.stream().filter(a->soruKapasiteBirimIds.contains(a.getKapasiteBirimId())).collect(Collectors.toList());
            if(uygulamaKapasitesi.size() > 0){
                TesisKapasite ilkSiraKapasite = uygulamaKapasitesi.get(0);
                int kaydirilacakSoruId = soruKapasiteListesi.stream().filter(a->a.getKapasiteId() == ilkSiraKapasite.getKapasiteBirimId()).collect(Collectors.toList()).get(0).getSoruId();
                Cevap cevap = soruDatabase.GetCevapBySoruId(kaydirilacakSoruId, tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                if(cevap != null){
                    cevap.setAciklama(aciklama);
                    soruDatabase.UpdateCevap(cevap);
                }
            }
        }
        catch (Exception ex){

        }
    }

    public void KapasiteFotograflariniSonrakiSoruyaKaydir(int silinenCevapId){
        try{
            List<Integer> soruKapasiteBirimIds = soruKapasiteListesi.stream().map(SoruKapasite::getKapasiteId).collect(Collectors.toList());
            List<TesisKapasite> uygulamaKapasitesi = tesisDatabase.GetKapasiteBilgisi(tesisBilgisi.getTesisId(), aktifOzellikId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
            uygulamaKapasitesi = uygulamaKapasitesi.stream().filter(a->soruKapasiteBirimIds.contains(a.getKapasiteBirimId())).collect(Collectors.toList());
            if(uygulamaKapasitesi.size() > 0){
                TesisKapasite ilkSiraKapasite = uygulamaKapasitesi.get(0);
                int kaydirilacakSoruId = soruKapasiteListesi.stream().filter(a->a.getKapasiteId() == ilkSiraKapasite.getKapasiteBirimId()).collect(Collectors.toList()).get(0).getSoruId();
                Cevap cevap = soruDatabase.GetCevapBySoruId(kaydirilacakSoruId, tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                if(cevap != null){
                    int kaydirilacakCevapId = cevap.getCevapId();
                    soruDatabase.UpdateFotograflar_KapasiteSilmeSonrasi(kaydirilacakCevapId, silinenCevapId);
                }
            }
            else{
                soruDatabase.DeleteFotografByCevapId(silinenCevapId);
            }
        }
        catch (Exception ex){

        }
    }

    public void UygulamaKapasitesiSil(TesisKapasite tesisKapasite, AdapterSoruKapasite adapterSoruKapasite, List<TesisKapasite> kapasiteListesi){

        if(tesisKapasite.getKapasiteBirimId() > 0){
            dialogSilmeIslemi = new AlertDialog.Builder(this).create();
            dialogViewSilmeIslemi = getLayoutInflater().inflate(R.layout.layout_dialog_delete_swal, null);

            TextView textViewBaslikDialog = dialogViewSilmeIslemi.findViewById(R.id.textViewBaslikDialog);
            TextView txtUyari = dialogViewSilmeIslemi.findViewById(R.id.txtUyari);
            Button btnAction = dialogViewSilmeIslemi.findViewById(R.id.btnAction);
            Button btnIptal = dialogViewSilmeIslemi.findViewById(R.id.btnIptal);

            textViewBaslikDialog.setText("Silme İşlemini Onayla");
            txtUyari.setText(Html.fromHtml("Tesise ait <b>" + kodAlanlariDatabase.GetKodAlanlariById(tesisKapasite.getKapasiteBirimId()).getKodAlanlariAd().toLowerCase() + "</b> kapasitesini silmek istiyor musunuz?"));

            btnAction.setOnClickListener(new View.OnClickListener() {
                @RequiresApi(api = Build.VERSION_CODES.N)
                @Override
                public void onClick(View view) {

                    String silinenKapasiteyeAitAciklama = SilinenKapasiteyeAitAciklamaAl(tesisKapasite);
                    int silinenCevapId = SilinenCevapIdAl(tesisKapasite);

                    tesisDatabase.TesisKapasiteSil(tesisKapasite);
                    kapasiteListesi.remove(tesisKapasite);
                    if(StringHelper.IsStringValid(silinenKapasiteyeAitAciklama))
                        KapasiteAciklamasiniSonrakiSoruyaKaydir(silinenKapasiteyeAitAciklama);

                    if(silinenCevapId > 0)
                        KapasiteFotograflariniSonrakiSoruyaKaydir(silinenCevapId);

                    adapterSoruKapasite.notifyDataSetChanged();
                    dialogSilmeIslemi.dismiss();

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
            tesisDatabase.TesisKapasiteSil(tesisKapasite);
            kapasiteListesi.remove(tesisKapasite);
            adapterSoruKapasite.notifyDataSetChanged();
        }

    }

    public void UygulamaKapasitesiEkle(AdapterSoruKapasite adapterSoruKapasite, List<TesisKapasite> kapasiteListesi, KodAlanlari defaultValue, int birim1Id, int birim2Id){

        TesisKapasite tesisKapasite = new TesisKapasite();
        tesisKapasite.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        tesisKapasite.setKapasiteBirimId(defaultValue.getKodAlanlariId());
        tesisKapasite.setKapasiteTurId(defaultValue.getKodAlanlariParentId());
        tesisKapasite.setKismiDurumId(0);
        tesisKapasite.setTesisId(tesisBilgisi.getTesisId());
        tesisKapasite.setTesisOzellikId(aktifOzellikId);
        tesisKapasite.setBirim1(birim1Id);
        tesisKapasite.setBirim2(birim2Id);
        int eklenenId = tesisDatabase.TesisKapasiteEkle(tesisKapasite);
        tesisKapasite.setTesisKapasiteId(eklenenId);
        kapasiteListesi.add(tesisKapasite);
        adapterSoruKapasite.notifyDataSetChanged();

    }

    public void UygulamaKapasitesiGuncelle(TesisKapasite kapasiteBilgisi){

        tesisDatabase.TesisKapasiteGuncelle(kapasiteBilgisi);

    }

    @SuppressLint("SetTextI18n")
    private void InitializeFiltreAlani() {
        int alinanToplamPuan = soruDatabase.ToplamAlinanPuaniGetir(formBilgileri.getFormBilgileriId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
        int toplamSoruSayisi = soruDatabase.ToplamSoruSayisiniGetir(formBilgileri.getFormBilgileriId());
        int cevaplananSoruSayisi = soruDatabase.ToplamCevaplananSoruSayisiGetir(formBilgileri.getFormBilgileriId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);

        txtFiltreAnlikAlinanPuan.setText(String.valueOf(alinanToplamPuan));
        txtFiltreCevaplananToplamSoruSayisi.setText(String.valueOf(cevaplananSoruSayisi) + "/" + String.valueOf(toplamSoruSayisi));

        txtFiltreTesisAdi.setText(WordUtils.capitalizeFully(tesisBilgisi.getTesisAdi()));
        txtFiltreTesisBelgeNo.setText(tesisBilgisi.getBelgeNo());

        List<TesisOzellik> belgedekiOzellikListesi = tesisDatabase.GetTesisOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
        String turAdi = "";
        int yildizSayisi = 0;
        for(TesisOzellik tesisOzellik:belgedekiOzellikListesi){
            if(tesisOzellik.getAltTurId() > 0){
                turAdi = turAdi + kodAlanlariDatabase.GetKodAlanlariById(tesisOzellik.getAltTurId()).getKodAlanlariAd() + ",";
            }
            switch (tesisOzellik.getSinifId()){
                case 7160:
                    yildizSayisi = 1;
                    break;
                case 7161:
                    yildizSayisi = 2;
                    break;
                case 7162:
                    yildizSayisi = 3;
                    break;
                case 7163:
                    yildizSayisi = 4;
                    break;
                case 7164:
                    yildizSayisi = 5;
                    break;
                default:
                    yildizSayisi = 0;
                    break;
            }
        }
        txtFiltreTesisOzellik.setText(WordUtils.capitalizeFully(turAdi.replaceAll(",$", "")));

        if(yildizSayisi > 0){

            for(int i=0; i<yildizSayisi; i++){
                RelativeLayout.LayoutParams paramsStar = new RelativeLayout.LayoutParams(50,50);

                ImageView imageStar = new ImageView(getApplicationContext());
                imageStar.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_dolu));
                imageStar.setAdjustViewBounds(true);

                layoutFiltreTesisOzellikYildiz.addView(imageStar, paramsStar);
            }

            /*for(int i=0; i<5-yildizSayisi; i++){
                RelativeLayout.LayoutParams paramsStar = new RelativeLayout.LayoutParams(50,50);

                ImageView imageStar = new ImageView(getApplicationContext());
                imageStar.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_bos));
                imageStar.setAdjustViewBounds(true);

                layoutFiltreTesisOzellikYildiz.addView(imageStar, paramsStar);
            }*/

        }

        try{

            List<SinifPuanIliski> sinifPuan_1_Yildizli = sinifPuanIliskiListesi.stream().filter(a->a.getSinifId() == Enums.KOD_ALANLARI_SINIF_1_YILDIZLI).collect(Collectors.toList());
            List<SinifPuanIliski> sinifPuan_2_Yildizli = sinifPuanIliskiListesi.stream().filter(a->a.getSinifId() == Enums.KOD_ALANLARI_SINIF_2_YILDIZLI).collect(Collectors.toList());
            List<SinifPuanIliski> sinifPuan_3_Yildizli = sinifPuanIliskiListesi.stream().filter(a->a.getSinifId() == Enums.KOD_ALANLARI_SINIF_3_YILDIZLI).collect(Collectors.toList());
            List<SinifPuanIliski> sinifPuan_4_Yildizli = sinifPuanIliskiListesi.stream().filter(a->a.getSinifId() == Enums.KOD_ALANLARI_SINIF_4_YILDIZLI).collect(Collectors.toList());
            List<SinifPuanIliski> sinifPuan_5_Yildizli = sinifPuanIliskiListesi.stream().filter(a->a.getSinifId() == Enums.KOD_ALANLARI_SINIF_5_YILDIZLI).collect(Collectors.toList());

            int minPuan_1_Yildizli = 0;
            int minPuan_2_Yildizli = 0;
            int minPuan_3_Yildizli = 0;
            int minPuan_4_Yildizli = 0;
            int minPuan_5_Yildizli = 0;

            if(sinifPuan_1_Yildizli.size() > 0)
                minPuan_1_Yildizli = sinifPuan_1_Yildizli.get(0).getMinPuan();
            if(sinifPuan_2_Yildizli.size() > 0)
                minPuan_2_Yildizli = sinifPuan_2_Yildizli.get(0).getMinPuan();
            if(sinifPuan_3_Yildizli.size() > 0)
                minPuan_3_Yildizli = sinifPuan_3_Yildizli.get(0).getMinPuan();
            if(sinifPuan_4_Yildizli.size() > 0)
                minPuan_4_Yildizli = sinifPuan_4_Yildizli.get(0).getMinPuan();
            if(sinifPuan_5_Yildizli.size() > 0)
                minPuan_5_Yildizli = sinifPuan_5_Yildizli.get(0).getMinPuan();

            star1txt.setText("(" + String.valueOf(minPuan_1_Yildizli) + ")");
            star2txt.setText("(" + String.valueOf(minPuan_2_Yildizli) + ")");
            star3txt.setText("(" + String.valueOf(minPuan_3_Yildizli) + ")");
            star4txt.setText("(" + String.valueOf(minPuan_4_Yildizli) + ")");
            star5txt.setText("(" + String.valueOf(minPuan_5_Yildizli) + ")");

            AnlikYildizlariAyarla(alinanToplamPuan);
        }
        catch (Exception ex){

        }
    }

    private void InitializeSoruArama() {

        edtAraSoruNo.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                if(!charSequence.toString().isEmpty()){
                    edtAraKelime.setText("");
                    edtAraTebligNo.setText("");
                }

            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        edtAraTebligNo.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                if(!charSequence.toString().isEmpty()){
                    edtAraSoruNo.setText("");
                    edtAraKelime.setText("");
                }

            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        edtAraKelime.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                if(!charSequence.toString().isEmpty()){
                    edtAraSoruNo.setText("");
                    edtAraTebligNo.setText("");
                }

            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        btnAramaYap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(KapasiteDegerKontrolu()) {
                    ModelAramaSonucu modelAramaSonucu = null;
                    List<Soru> kelimeIleAramaSoruListesi = new ArrayList<>();

                    if (!edtAraSoruNo.getText().toString().isEmpty())
                        modelAramaSonucu = soruDatabase.SoruGetirBySiraNo(Integer.parseInt(edtAraSoruNo.getText().toString()), formBilgileri.getFormBilgileriId());
                    else if (!edtAraTebligNo.getText().toString().isEmpty())
                        modelAramaSonucu = soruDatabase.SoruGetirByTebligNo(edtAraTebligNo.getText().toString(), formBilgileri.getFormBilgileriId());
                    else if (!edtAraKelime.getText().toString().isEmpty())
                        kelimeIleAramaSoruListesi = soruDatabase.SorulariGetirByKelime(edtAraKelime.getText().toString(), formBilgileri.getFormBilgileriId());

                    if (modelAramaSonucu != null) {
                        if (soruDatabase.KapasiteSorulariniGetirByKategoriId(modelAramaSonucu.kategoriId, formBilgileri.getFormBilgileriId()).size() > 0) {
                            modelAramaSonucu.positionSoru = modelAramaSonucu.positionSoru + 1;
                        }
                        ScrollToTopAramaSonucu(modelAramaSonucu);
                        edtAraSoruNo.setText("");
                        edtAraTebligNo.setText("");
                        edtAraKelime.setText("");
                    } else if (kelimeIleAramaSoruListesi.size() > 0) {
                        aramaSonucuSoruListesi = kelimeIleAramaSoruListesi;
                        arananKelime = edtAraKelime.getText().toString();
                        KategoriyeGoreSoruGetir(null, false);
                        edtAraSoruNo.setText("");
                        edtAraTebligNo.setText("");
                        edtAraKelime.setText("");
                    } else {
                        GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.INFO, "Soru Bulunamadı!", ActivitySiniflandirma.this);
                    }

                    KeyboardHelper.HideKeyboard(ActivitySiniflandirma.this);
                }

            }
        });

        edtDefter.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
                    KullaniciNot kullaniciNot = kullaniciDatabase.GetKullaniciNot(tesisKoduBilgisi.getTesisKoduId());
                    if(kullaniciNot != null){
                        kullaniciNot.setMetin(charSequence.toString());
                        kullaniciDatabase.KullaniciNotEkleGuncelle(kullaniciNot);
                    }
                    else{
                        kullaniciNot = new KullaniciNot();
                        kullaniciNot.setMetin(charSequence.toString());
                        kullaniciNot.setKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
                        kullaniciNot.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());
                        kullaniciDatabase.KullaniciNotEkleGuncelle(kullaniciNot);
                    }
                }

            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

    }

    private void InitializeKategoriArama() {

        edtKategoriArama.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {

                if(charSequence.toString().isEmpty()){
                    ((AdapterKategori) listeKategori.getAdapter()).kategoriListesi = kategoriListesi;
                    ((AdapterKategori) listeKategori.getAdapter()).notifyDataSetChanged();
                }
                else{
                    List<KategoriDTO> filtreSonucuKategoriListesi = new ArrayList<>();
                    filtreSonucuKategoriListesi = kategoriListesi.stream().filter(a->a.kategoriAd.trim().toLowerCase().contains(charSequence.toString().trim().toLowerCase())).collect(Collectors.toList());
                    ((AdapterKategori) listeKategori.getAdapter()).kategoriListesi = filtreSonucuKategoriListesi;
                    ((AdapterKategori) listeKategori.getAdapter()).notifyDataSetChanged();
                }

            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

    }

    public void KategoriyeGoreSoruGetir(KategoriDTO kategoriDTO, boolean isOnCreate){

        if(KapasiteDegerKontrolu())
        {
            int gorevDurumu = Enums.durum_siniflandirma_baslamadi;
            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
                TesisKoduKullaniciIliski tesisKoduKullaniciIliski = tesisDatabase.SelectTesisKoduKullaniciIliski(tesisKoduBilgisi.getTesisKoduId(), SessionUser.kullaniciBilgisi.getKullaniciId());
                gorevDurumu = tesisKoduKullaniciIliski.getGorevDurumu();

                if(gorevDurumu == Enums.durum_veriler_gonderildi){
                    btnSiniflandirmayiTamamla.setVisibility(View.GONE);
                }
                else
                    btnSiniflandirmayiTamamla.setVisibility(View.VISIBLE);
            }

            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
                layoutButtons1.setVisibility(View.GONE);
                layoutButtons2.setVisibility(View.GONE);
            }
            else{
                layoutButtons1.setVisibility(View.VISIBLE);
                layoutButtons2.setVisibility(View.VISIBLE);
            }

            if(kategoriDTO == null){

                List<Cevap> listeCevaplar = new ArrayList<>();

                for(Soru soru : aramaSonucuSoruListesi){
                    Cevap cevap = soruDatabase.GetCevapBySoruId(soru.getSoruId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                    if(cevap != null)
                        listeCevaplar.add(cevap);
                }

                goruntulenenSoruListesi = new ArrayList<>();

                for(Soru soru : aramaSonucuSoruListesi){

                    SoruDTO soruDTO = new SoruDTO();
                    List<Integer> alinabilecekDegerler = new ArrayList<>();
                    List<CevapFotografIliski> fotograflar = new ArrayList<>();

                    int maxDeger, minDeger, artisMiktari;
                    maxDeger = soru.getMaxDeger();
                    minDeger = soru.getMinDeger();
                    artisMiktari = soru.getArtisMiktari();

                    soruDTO.soruId = soru.getSoruId();
                    soruDTO.soruAdi = soru.getSoruAdi();
                    soruDTO.soruTipiId = soru.getSoruTipiId();
                    soruDTO.aciklama = soru.getAciklama();
                    soruDTO.sira = soru.getSira();
                    soruDTO.tebligNo = soru.getTebligNo();
                    soruDTO.kaydirilabilirMi = true;
                    soruDTO.soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMAMIS;

                    Cevap cevapBilgisi = soruDatabase.GetCevapBySoruId(soru.getSoruId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                    if(cevapBilgisi != null){
                        fotograflar = soruDatabase.GetFotografByCevapId(cevapBilgisi.getCevapId());
                        soruDTO.soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMIS;
                        if(cevapBilgisi.getCevapDegeri() > -1){
                            soruDTO.kaydirilabilirMi = false;
                        }
                    }

                    if(maxDeger > minDeger && artisMiktari > 0){
                        for(int i=minDeger; i<=maxDeger; i=i+artisMiktari){
                            alinabilecekDegerler.add(i);
                        }
                    }
                    else if(maxDeger == minDeger && artisMiktari == 1){
                        alinabilecekDegerler.add(minDeger);
                    }
                    else if(maxDeger == minDeger && artisMiktari == minDeger){
                        alinabilecekDegerler.add(minDeger);
                    }
                    else if(artisMiktari == 0){
                        alinabilecekDegerler.add(minDeger);
                        alinabilecekDegerler.add(maxDeger);
                    }

                    soruDTO.cevapBilgisi = cevapBilgisi;
                    soruDTO.fotograflar = fotograflar;
                    soruDTO.alinabilecekDegerler = alinabilecekDegerler;

                    RelativeLayout.LayoutParams paramsGridView = new RelativeLayout.LayoutParams(
                            RelativeLayout.LayoutParams.MATCH_PARENT,
                            RelativeLayout.LayoutParams.WRAP_CONTENT);

                    MyGridView gridView = new MyGridView(getApplicationContext());
                    gridView.setId(soru.getSoruId());
                    gridView.setLayoutParams(new GridView.LayoutParams(paramsGridView));
                    gridView.setNumColumns(GridView.AUTO_FIT);
                    gridView.setColumnWidth(100);
                    gridView.setHorizontalSpacing(10);
                    gridView.setStretchMode(GridView.STRETCH_COLUMN_WIDTH);
                    if(cevapBilgisi != null)
                        gridView.setTag(cevapBilgisi.getCevapDegeri());
                    else
                        gridView.setTag(0);

                    int secenek = SharedPreferencesHelper.GetTextSizePreference(getApplicationContext());
                    Enums.YAZI_BOYUTLARI yaziBoyutu = Enums.YAZI_BOYUTLARI.valueOf(secenek);
                    float scale = yaziBoyutu.getFontSize();
                    gridView.setColumnWidth((int)(100 * scale));

                    TvAdapter adapter = new TvAdapter(ActivitySiniflandirma.this, soruDTO.alinabilecekDegerler, gorevDurumu);
                    gridView.setAdapter(adapter);

                    soruDTO.gridCevapTablosu = gridView;

                    goruntulenenSoruListesi.add(soruDTO);
                }

                AdapterSoru soruAdapter = new AdapterSoru(ActivitySiniflandirma.this, goruntulenenSoruListesi);
                soruAdapter.setHasStableIds(true);
                listSorular.setAdapter(soruAdapter);

                txtToplamSoruSayisi.setText("Tüm Sorular: " + String.valueOf(aramaSonucuSoruListesi.size()));
                txtKategoriBasligi.setText(Html.fromHtml("<b>'" + arananKelime + "'</b>") + " İçeren " + String.valueOf(aramaSonucuSoruListesi.size()) + " Adet Soru Bulundu.");

                KaydirilmayacakSorulariAyarla();
                KaydirilmayacakKategorileriAyarla();

                txtCevaplananSoruSayisi.setText("Cevaplanan: " + String.valueOf(listeCevaplar.size()));
                txtCevaplanmayanSoruSayisi.setText("Cevaplanmayan: " + String.valueOf(aramaSonucuSoruListesi.size() - listeCevaplar.size()));

                layoutFilter.setVisibility(View.GONE);
                layoutDefter.setVisibility(View.GONE);
                arkaPlanLayout.setBackgroundColor(Color.TRANSPARENT);
                arkaPlanLayout.setVisibility(View.GONE);

                imgToplamSorular.setZ(3);
                imgCevaplanmayanSorular.setZ(2);
                imgCevaplananSorular.setZ(1);

                linkToplamSorular.setZ(3);
                linkCevaplananSorular.setZ(2);
                linkCevaplanmayanSorular.setZ(1);

                imgToplamSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.cevaplanmamisSoruTopMenuYeni), android.graphics.PorterDuff.Mode.SRC_IN);
                imgCevaplanmayanSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGraySoft), android.graphics.PorterDuff.Mode.SRC_IN);
                imgCevaplananSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGrayC), android.graphics.PorterDuff.Mode.SRC_IN);

                txtToplamSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));
                txtCevaplananSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));
                txtCevaplanmayanSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));

                txtToplamSoruSayisi.setTextColor(getResources().getColor(R.color.colorWhite));

                currentKategoriId = -1;

                layoutTab.setVisibility(View.VISIBLE);
                separator.setVisibility(View.VISIBLE);

            }
            else if(kategoriDTO.kategoriId == -2){
                List<Cevap> listeCevaplar = new ArrayList<>();

                List<Soru> isaretlenenKapasiteSorulari = isaretlenenSoruListesi.stream().filter(a->a.getSoruTipiId() == Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE).collect(Collectors.toList());
                List<Soru> isaretlenenNormalSorular = isaretlenenSoruListesi.stream().filter(a->a.getSoruTipiId() != Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE).collect(Collectors.toList());

                for(Soru soru : isaretlenenNormalSorular){
                    Cevap cevap = soruDatabase.GetCevapBySoruId(soru.getSoruId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                    if(cevap != null)
                        listeCevaplar.add(cevap);
                }

                goruntulenenSoruListesi = new ArrayList<>();

                List<Integer> kapasiteKategoriIds = new ArrayList<>();
                for(Soru soru : isaretlenenKapasiteSorulari){
                    kapasiteKategoriIds.add(soruDatabase.GetKategoriIdBySoruId(soru.getSoruId()));
                }
                kapasiteKategoriIds = kapasiteKategoriIds.stream().distinct().collect(Collectors.toList());

                if(isaretlenenKapasiteSorulari.size() > 0){
                    for(int kategoriId : kapasiteKategoriIds){
                        FormKategoriIliski formKategoriIliski = formDatabase.SelectFormKategoriBilgileriByKategoriId(formBilgileri.getFormBilgileriId(), kategoriId).get(0);
                        List<Soru> ilgiliKapasiteSorulari = isaretlenenKapasiteSorulari.stream().filter(a->a.getFormKategoriIliskiId() == formKategoriIliski.getFormKategoriIliskiId()).collect(Collectors.toList());

                        SoruDTO kapasiteSorusu = new SoruDTO();
                        kapasiteSorusu.sira = 0;
                        kapasiteSorusu.soruTipiId = Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE;
                        kapasiteSorusu.soruId = 0;
                        kapasiteSorusu.soruAdi = kodAlanlariDatabase.GetKodAlanlariById(kategoriId).getKodAlanlariAd();

                        RelativeLayout.LayoutParams paramsListView = new RelativeLayout.LayoutParams(
                                RelativeLayout.LayoutParams.MATCH_PARENT,
                                0);

                        RecyclerView listView = new RecyclerView(getApplicationContext());
                        listView.setId(0);
                        listView.setLayoutParams(new GridView.LayoutParams(paramsListView));
                        listView.setBackgroundColor(Color.WHITE);

                        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
                        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
                        listView.setLayoutManager(linearLayoutManager);

                        soruKapasiteListesi = new ArrayList<>();
                        for(Soru soru: ilgiliKapasiteSorulari){
                            SoruKapasite soruKapasite = formDatabase.SelectSoruKapasiteBilgileri(soru.getSoruId());
                            soruKapasiteListesi.add(soruKapasite);
                        }

                        List<Integer> soruKapasiteBirimIds = soruKapasiteListesi.stream().map(SoruKapasite::getKapasiteId).collect(Collectors.toList());
                        List<TesisKapasite> kapasiteListesi = tesisDatabase.GetKapasiteBilgisiByOzellikId(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA, aktifOzellikId).stream().filter(k-> soruKapasiteBirimIds.contains(k.getKapasiteBirimId())).collect(Collectors.toList());

                        String birim1 = "";
                        String birim2 = "";
                        int birim1Id = 0;
                        int birim2Id = 0;

                        if(soruKapasiteBirimIds.size() > 0){
                            String ekKod = kodAlanlariDatabase.GetKodAlanlariById(soruKapasiteBirimIds).get(0).getEkKod();
                            String[] splittedEkKod = ekKod.split(",");
                            if(splittedEkKod.length == 2){
                                KodAlanlari kodAlaniBirim1 = kodAlanlariDatabase.GetKodAlanlariById(Integer.parseInt(splittedEkKod[0]));
                                KodAlanlari kodAlaniBirim2 = kodAlanlariDatabase.GetKodAlanlariById(Integer.parseInt(splittedEkKod[1]));
                                birim1 = kodAlaniBirim1.getKodAlanlariAd();
                                birim2 = kodAlaniBirim2.getKodAlanlariAd();
                                birim1Id = kodAlaniBirim1.getKodAlanlariId();
                                birim2Id = kodAlaniBirim2.getKodAlanlariId();
                            }
                            else if(splittedEkKod.length == 1){
                                KodAlanlari kodAlaniBirim1 = kodAlanlariDatabase.GetKodAlanlariById(Integer.parseInt(splittedEkKod[0]));
                                birim1 = kodAlaniBirim1.getKodAlanlariAd();
                                birim1Id = kodAlaniBirim1.getKodAlanlariId();
                            }

                            birim1IdGlobal = birim1Id;
                            birim2IdGlobal = birim2Id;
                        }

                        int aktifTtbisOzellikId = tesisDatabase.SelectTesisOzellikByTesisOzellikId(aktifOzellikId).getTtbisOzellikId();
                        int aktifTesisOzellikId_Belgede = tesisDatabase.SelectTesisOzellikByTtbisOzellikId(aktifTtbisOzellikId).getTesisOzellikId();

                        List<TesisKapasite> belgekapasiteListesi = tesisDatabase.GetKapasiteBilgisiByOzellikId(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE, aktifTesisOzellikId_Belgede).stream().filter(k-> soruKapasiteBirimIds.contains(k.getKapasiteBirimId())).collect(Collectors.toList());
                        String belgeKapasitesi = StringHelper.KapasiteYazisiGetir(belgekapasiteListesi, getApplicationContext());

                        TesisUygulamaVerileri tesisUygulamaVerileri = tesisDatabase.TesisUygulamaVerileriGetir(tesisBilgisi.getTesisId());
                        soruKapasiteAdapter = new AdapterSoruKapasite(ActivitySiniflandirma.this, kapasiteListesi, ilgiliKapasiteSorulari, tesisUygulamaVerileri.getDosyaTurId(), birim1, birim2, birim1Id, birim2Id);

                        listView.setAdapter(soruKapasiteAdapter);

                        kapasiteSorusu.belgeKapasitesi = belgeKapasitesi;
                        kapasiteSorusu.listKapasiteTablosu = listView;
                        kapasiteSorusu.kaydirilabilirMi = false;
                        kapasiteSorusu.soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMAMIS;
                        //GeneralHelper.SetListViewHeight(listView);
                        goruntulenenSoruListesi.add(kapasiteSorusu);
                        soruKapasiteListesi_IsaretliKategori.addAll(soruKapasiteListesi);
                    }
                }

                for(Soru soru : isaretlenenNormalSorular){

                    SoruDTO soruDTO = new SoruDTO();
                    List<Integer> alinabilecekDegerler = new ArrayList<>();
                    List<CevapFotografIliski> fotograflar = new ArrayList<>();

                    int maxDeger, minDeger, artisMiktari;
                    maxDeger = soru.getMaxDeger();
                    minDeger = soru.getMinDeger();
                    artisMiktari = soru.getArtisMiktari();

                    soruDTO.soruId = soru.getSoruId();
                    soruDTO.soruAdi = soru.getSoruAdi();
                    soruDTO.soruTipiId = soru.getSoruTipiId();
                    soruDTO.aciklama = soru.getAciklama();
                    soruDTO.sira = soru.getSira();
                    soruDTO.tebligNo = soru.getTebligNo();
                    soruDTO.kaydirilabilirMi = true;
                    soruDTO.soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMAMIS;

                    Cevap cevapBilgisi = soruDatabase.GetCevapBySoruId(soru.getSoruId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                    if(cevapBilgisi != null){
                        fotograflar = soruDatabase.GetFotografByCevapId(cevapBilgisi.getCevapId());
                        soruDTO.soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMIS;
                        if(cevapBilgisi.getCevapDegeri() > -1){
                            soruDTO.kaydirilabilirMi = false;
                        }
                    }

                    if(maxDeger > minDeger && artisMiktari > 0){
                        for(int i=minDeger; i<=maxDeger; i=i+artisMiktari){
                            alinabilecekDegerler.add(i);
                        }
                    }
                    else if(maxDeger == minDeger && artisMiktari == 1){
                        alinabilecekDegerler.add(minDeger);
                    }
                    else if(maxDeger == minDeger && artisMiktari == minDeger){
                        alinabilecekDegerler.add(minDeger);
                    }
                    else if(artisMiktari == 0){
                        alinabilecekDegerler.add(minDeger);
                        alinabilecekDegerler.add(maxDeger);
                    }

                    soruDTO.cevapBilgisi = cevapBilgisi;
                    soruDTO.fotograflar = fotograflar;
                    soruDTO.alinabilecekDegerler = alinabilecekDegerler;

                    RelativeLayout.LayoutParams paramsGridView = new RelativeLayout.LayoutParams(
                            RelativeLayout.LayoutParams.MATCH_PARENT,
                            RelativeLayout.LayoutParams.WRAP_CONTENT);

                    MyGridView gridView = new MyGridView(getApplicationContext());
                    gridView.setId(soru.getSoruId());
                    gridView.setLayoutParams(new GridView.LayoutParams(paramsGridView));
                    gridView.setNumColumns(GridView.AUTO_FIT);
                    gridView.setColumnWidth(100);
                    gridView.setHorizontalSpacing(10);
                    gridView.setStretchMode(GridView.STRETCH_COLUMN_WIDTH);
                    if(cevapBilgisi != null)
                        gridView.setTag(cevapBilgisi.getCevapDegeri());
                    else
                        gridView.setTag(0);

                    int secenek = SharedPreferencesHelper.GetTextSizePreference(getApplicationContext());
                    Enums.YAZI_BOYUTLARI yaziBoyutu = Enums.YAZI_BOYUTLARI.valueOf(secenek);
                    float scale = yaziBoyutu.getFontSize();
                    gridView.setColumnWidth((int)(100 * scale));

                    TvAdapter adapter = new TvAdapter(ActivitySiniflandirma.this, soruDTO.alinabilecekDegerler, gorevDurumu);
                    gridView.setAdapter(adapter);

                    soruDTO.gridCevapTablosu = gridView;

                    goruntulenenSoruListesi.add(soruDTO);
                }

                AdapterSoru soruAdapter = new AdapterSoru(ActivitySiniflandirma.this, goruntulenenSoruListesi);
                soruAdapter.setHasStableIds(true);
                listSorular.setAdapter(soruAdapter);

                txtToplamSoruSayisi.setText("Tüm Sorular: " + String.valueOf(isaretlenenSoruListesi.size()));
                txtKategoriBasligi.setText("İşaretlediğiniz " + String.valueOf(isaretlenenSoruListesi.size()) + " Adet Soru Bulundu.");

                KaydirilmayacakSorulariAyarla();
                KaydirilmayacakKategorileriAyarla();

                txtCevaplananSoruSayisi.setText("Cevaplanan: " + String.valueOf(listeCevaplar.size()));
                txtCevaplanmayanSoruSayisi.setText("Cevaplanmayan: " + String.valueOf(isaretlenenSoruListesi.size() - listeCevaplar.size()));

                if(!isOnCreate)
                    KategoriAcKapat();

                layoutFilter.setVisibility(View.GONE);
                layoutDefter.setVisibility(View.GONE);
                arkaPlanLayout.setBackgroundColor(Color.TRANSPARENT);
                arkaPlanLayout.setVisibility(View.GONE);

                /*linkCevaplananSorular.setBackground(getResources().getDrawable(R.drawable.background_tab_cevaplananlar_passive));
                linkCevaplanmayanSorular.setBackground(getResources().getDrawable(R.drawable.background_tab_cevaplanmayanlar_passive));
                linkToplamSorular.setBackground(getResources().getDrawable(R.drawable.background_tab_tum_sorular_passive));
                lblToplamSorular.setTextColor(getResources().getColor(R.color.colorGrayBold));
                txtToplamSoruSayisi.setTextColor(getResources().getColor(R.color.colorGrayBold));
                lblCevaplananSorular.setTextColor(getResources().getColor(R.color.colorGrayBold));
                txtCevaplananSoruSayisi.setTextColor(getResources().getColor(R.color.colorGrayBold));
                lblCevaplanmayanSorular.setTextColor(getResources().getColor(R.color.colorGrayBold));
                txtCevaplanmayanSoruSayisi.setTextColor(getResources().getColor(R.color.colorGrayBold));

                lblToplamSorular.setTextColor(getResources().getColor(R.color.colorWhite));
                txtToplamSoruSayisi.setTextColor(getResources().getColor(R.color.colorWhite));
                linkToplamSorular.setBackground(getResources().getDrawable(R.drawable.background_tab_tum_sorular_active));*/

                imgToplamSorular.setZ(3);
                imgCevaplanmayanSorular.setZ(2);
                imgCevaplananSorular.setZ(1);

                linkToplamSorular.setZ(3);
                linkCevaplananSorular.setZ(2);
                linkCevaplanmayanSorular.setZ(1);

                imgToplamSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.cevaplanmamisSoruTopMenuYeni), android.graphics.PorterDuff.Mode.SRC_IN);
                imgCevaplanmayanSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGraySoft), android.graphics.PorterDuff.Mode.SRC_IN);
                imgCevaplananSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGrayC), android.graphics.PorterDuff.Mode.SRC_IN);

                txtToplamSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));
                txtCevaplananSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));
                txtCevaplanmayanSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));

                txtToplamSoruSayisi.setTextColor(getResources().getColor(R.color.colorWhite));

                currentKategoriId = -2;

                layoutTab.setVisibility(View.VISIBLE);
                separator.setVisibility(View.VISIBLE);

            }
            else if(kategoriDTO.kategoriId == -3){

                List<Cevap> listeCevaplar = new ArrayList<>();
                List<Soru> cevaplanmayanTumSorular = soruDatabase.CevaplanmayanTumSorulariGetir(formBilgileri.getFormBilgileriId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);

                for(Soru soru : cevaplanmayanTumSorular){
                    Cevap cevap = soruDatabase.GetCevapBySoruId(soru.getSoruId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                    if(cevap != null)
                        listeCevaplar.add(cevap);
                }

                goruntulenenSoruListesi = new ArrayList<>();

                for(Soru soru : cevaplanmayanTumSorular){

                    SoruDTO soruDTO = new SoruDTO();
                    List<Integer> alinabilecekDegerler = new ArrayList<>();
                    List<CevapFotografIliski> fotograflar = new ArrayList<>();

                    int maxDeger, minDeger, artisMiktari;
                    maxDeger = soru.getMaxDeger();
                    minDeger = soru.getMinDeger();
                    artisMiktari = soru.getArtisMiktari();

                    soruDTO.soruId = soru.getSoruId();
                    soruDTO.soruAdi = soru.getSoruAdi();
                    soruDTO.soruTipiId = soru.getSoruTipiId();
                    soruDTO.aciklama = soru.getAciklama();
                    soruDTO.sira = soru.getSira();
                    soruDTO.tebligNo = soru.getTebligNo();
                    soruDTO.kaydirilabilirMi = true;
                    soruDTO.soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMAMIS;

                    Cevap cevapBilgisi = soruDatabase.GetCevapBySoruId(soru.getSoruId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                    if(cevapBilgisi != null){
                        fotograflar = soruDatabase.GetFotografByCevapId(cevapBilgisi.getCevapId());
                        soruDTO.soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMIS;
                        if(cevapBilgisi.getCevapDegeri() > -1){
                            soruDTO.kaydirilabilirMi = false;
                        }
                    }

                    if(maxDeger > minDeger && artisMiktari > 0){
                        for(int i=minDeger; i<=maxDeger; i=i+artisMiktari){
                            alinabilecekDegerler.add(i);
                        }
                    }
                    else if(maxDeger == minDeger && artisMiktari == 1){
                        alinabilecekDegerler.add(minDeger);
                    }
                    else if(maxDeger == minDeger && artisMiktari == minDeger){
                        alinabilecekDegerler.add(minDeger);
                    }
                    else if(artisMiktari == 0){
                        alinabilecekDegerler.add(minDeger);
                        alinabilecekDegerler.add(maxDeger);
                    }

                    soruDTO.cevapBilgisi = cevapBilgisi;
                    soruDTO.fotograflar = fotograflar;
                    soruDTO.alinabilecekDegerler = alinabilecekDegerler;

                    RelativeLayout.LayoutParams paramsGridView = new RelativeLayout.LayoutParams(
                            RelativeLayout.LayoutParams.MATCH_PARENT,
                            RelativeLayout.LayoutParams.WRAP_CONTENT);

                    MyGridView gridView = new MyGridView(getApplicationContext());
                    gridView.setId(soru.getSoruId());
                    gridView.setLayoutParams(new GridView.LayoutParams(paramsGridView));
                    gridView.setNumColumns(GridView.AUTO_FIT);
                    gridView.setColumnWidth(100);
                    gridView.setHorizontalSpacing(10);
                    gridView.setStretchMode(GridView.STRETCH_COLUMN_WIDTH);
                    if(cevapBilgisi != null)
                        gridView.setTag(cevapBilgisi.getCevapDegeri());
                    else
                        gridView.setTag(0);

                    int secenek = SharedPreferencesHelper.GetTextSizePreference(getApplicationContext());
                    Enums.YAZI_BOYUTLARI yaziBoyutu = Enums.YAZI_BOYUTLARI.valueOf(secenek);
                    float scale = yaziBoyutu.getFontSize();
                    gridView.setColumnWidth((int)(100 * scale));

                    TvAdapter adapter = new TvAdapter(ActivitySiniflandirma.this, soruDTO.alinabilecekDegerler, gorevDurumu);
                    gridView.setAdapter(adapter);

                    soruDTO.gridCevapTablosu = gridView;

                    goruntulenenSoruListesi.add(soruDTO);
                }

                AdapterSoru soruAdapter = new AdapterSoru(ActivitySiniflandirma.this, goruntulenenSoruListesi);
                soruAdapter.setHasStableIds(true);
                listSorular.setAdapter(soruAdapter);

                txtToplamSoruSayisi.setText("Tüm Sorular: " + String.valueOf(cevaplanmayanTumSorular.size()));
                txtKategoriBasligi.setText("Cevaplanmayan " + String.valueOf(cevaplanmayanTumSorular.size()) + " Adet Soru Bulundu.");

                KaydirilmayacakSorulariAyarla();
                KaydirilmayacakKategorileriAyarla();

                txtCevaplananSoruSayisi.setText("Cevaplanan: " + String.valueOf(listeCevaplar.size()));
                txtCevaplanmayanSoruSayisi.setText("Cevaplanmayan: " + String.valueOf(cevaplanmayanTumSorular.size() - listeCevaplar.size()));

                if(!isOnCreate)
                    KategoriAcKapat();

                layoutFilter.setVisibility(View.GONE);
                layoutDefter.setVisibility(View.GONE);
                arkaPlanLayout.setBackgroundColor(Color.TRANSPARENT);
                arkaPlanLayout.setVisibility(View.GONE);

                imgToplamSorular.setZ(3);
                imgCevaplanmayanSorular.setZ(2);
                imgCevaplananSorular.setZ(1);

                linkToplamSorular.setZ(3);
                linkCevaplananSorular.setZ(2);
                linkCevaplanmayanSorular.setZ(1);

                imgToplamSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.cevaplanmamisSoruTopMenuYeni), android.graphics.PorterDuff.Mode.SRC_IN);
                imgCevaplanmayanSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGraySoft), android.graphics.PorterDuff.Mode.SRC_IN);
                imgCevaplananSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGrayC), android.graphics.PorterDuff.Mode.SRC_IN);

                txtToplamSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));
                txtCevaplananSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));
                txtCevaplanmayanSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));

                txtToplamSoruSayisi.setTextColor(getResources().getColor(R.color.colorWhite));

                currentKategoriId = -3;

                layoutTab.setVisibility(View.GONE);
                separator.setVisibility(View.GONE);

            }
            else{

                currentKategoriId = kategoriDTO.kategoriId;

                List<Cevap> listeCevaplar = soruDatabase.GetAllCevaplarByKategoriId(currentKategoriId, tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);

                List<Soru> sorular = soruDatabase.SorulariGetirByKategoriId(currentKategoriId, formBilgileri.getFormBilgileriId());
                List<Soru> kapasiteSorulari = soruDatabase.KapasiteSorulariniGetirByKategoriId(currentKategoriId, formBilgileri.getFormBilgileriId());

                goruntulenenSoruListesi = new ArrayList<>();

                if(kapasiteSorulari.size() > 0){
                    SoruDTO kapasiteSorusu = new SoruDTO();
                    kapasiteSorusu.sira = 0;
                    kapasiteSorusu.soruTipiId = Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE;
                    kapasiteSorusu.soruId = 0;
                    kapasiteSorusu.soruAdi = "";

                    RelativeLayout.LayoutParams paramsListView = new RelativeLayout.LayoutParams(
                            RelativeLayout.LayoutParams.MATCH_PARENT,
                            0);

                    RecyclerView listView = new RecyclerView(getApplicationContext());
                    listView.setId(0);
                    listView.setLayoutParams(new GridView.LayoutParams(paramsListView));
                    listView.setBackgroundColor(Color.WHITE);

                    /*listView.setItemViewCacheSize(20);
                    listView.setHasFixedSize(true);
                    listView.setDrawingCacheEnabled(true);
                    listView.setDrawingCacheQuality(View.DRAWING_CACHE_QUALITY_HIGH);*/

                    LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
                    linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
                    listView.setLayoutManager(linearLayoutManager);

                    soruKapasiteListesi = new ArrayList<>();
                    for(Soru soru:kapasiteSorulari){
                        SoruKapasite soruKapasite = formDatabase.SelectSoruKapasiteBilgileri(soru.getSoruId());
                        soruKapasiteListesi.add(soruKapasite);
                    }

                    List<Integer> soruKapasiteBirimIds = soruKapasiteListesi.stream().map(SoruKapasite::getKapasiteId).collect(Collectors.toList());
                    List<TesisKapasite> kapasiteListesi = tesisDatabase.GetKapasiteBilgisiByOzellikId(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA, aktifOzellikId).stream().filter(k-> soruKapasiteBirimIds.contains(k.getKapasiteBirimId())).collect(Collectors.toList());

                    String birim1 = "";
                    String birim2 = "";
                    int birim1Id = 0;
                    int birim2Id = 0;

                    if(soruKapasiteBirimIds.size() > 0){
                        String ekKod = kodAlanlariDatabase.GetKodAlanlariById(soruKapasiteBirimIds).get(0).getEkKod();
                        String[] splittedEkKod = ekKod.split(",");
                        if(splittedEkKod.length == 2){
                            KodAlanlari kodAlaniBirim1 = kodAlanlariDatabase.GetKodAlanlariById(Integer.parseInt(splittedEkKod[0]));
                            KodAlanlari kodAlaniBirim2 = kodAlanlariDatabase.GetKodAlanlariById(Integer.parseInt(splittedEkKod[1]));
                            birim1 = kodAlaniBirim1.getKodAlanlariAd();
                            birim2 = kodAlaniBirim2.getKodAlanlariAd();
                            birim1Id = kodAlaniBirim1.getKodAlanlariId();
                            birim2Id = kodAlaniBirim2.getKodAlanlariId();
                        }
                        else if(splittedEkKod.length == 1){
                            KodAlanlari kodAlaniBirim1 = kodAlanlariDatabase.GetKodAlanlariById(Integer.parseInt(splittedEkKod[0]));
                            birim1 = kodAlaniBirim1.getKodAlanlariAd();
                            birim1Id = kodAlaniBirim1.getKodAlanlariId();
                        }

                        birim1IdGlobal = birim1Id;
                        birim2IdGlobal = birim2Id;
                    }

                    int aktifTtbisOzellikId = tesisDatabase.SelectTesisOzellikByTesisOzellikId(aktifOzellikId).getTtbisOzellikId();
                    int aktifTesisOzellikId_Belgede = tesisDatabase.SelectTesisOzellikByTtbisOzellikId(aktifTtbisOzellikId).getTesisOzellikId();

                    List<TesisKapasite> belgekapasiteListesi = tesisDatabase.GetKapasiteBilgisiByOzellikId(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE, aktifTesisOzellikId_Belgede).stream().filter(k-> soruKapasiteBirimIds.contains(k.getKapasiteBirimId())).collect(Collectors.toList());
                    String belgeKapasitesi = StringHelper.KapasiteYazisiGetir(belgekapasiteListesi, getApplicationContext());

                    TesisUygulamaVerileri tesisUygulamaVerileri = tesisDatabase.TesisUygulamaVerileriGetir(tesisBilgisi.getTesisId());
                    soruKapasiteAdapter = new AdapterSoruKapasite(ActivitySiniflandirma.this, kapasiteListesi, kapasiteSorulari, tesisUygulamaVerileri.getDosyaTurId(), birim1, birim2, birim1Id, birim2Id);
                    /*soruKapasiteAdapter.setHasStableIds(true);
                    listView.getItemAnimator().setChangeDuration(0);*/

                    listView.setAdapter(soruKapasiteAdapter);

                    kapasiteSorusu.belgeKapasitesi = belgeKapasitesi;
                    kapasiteSorusu.listKapasiteTablosu = listView;
                    kapasiteSorusu.kaydirilabilirMi = false;
                    kapasiteSorusu.soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMAMIS;

                    List<TesisKapasite> uygulamaKapasitesi = tesisDatabase.GetKapasiteBilgisi(tesisBilgisi.getTesisId(), aktifOzellikId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                    uygulamaKapasitesi = uygulamaKapasitesi.stream().filter(a->soruKapasiteBirimIds.contains(a.getKapasiteBirimId())).collect(Collectors.toList());
                    if(uygulamaKapasitesi.size() > 0){
                        TesisKapasite ilkSiraKapasite = uygulamaKapasitesi.get(0);
                        int ilkSoruId = soruKapasiteListesi.stream().filter(a->a.getKapasiteId() == ilkSiraKapasite.getKapasiteBirimId()).collect(Collectors.toList()).get(0).getSoruId();
                        Cevap ilkCevap = soruDatabase.GetCevapBySoruId(ilkSoruId, tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                        if(ilkCevap != null){
                            List<CevapFotografIliski> ilkCevapFotograflari = soruDatabase.GetFotografByCevapId(ilkCevap.getCevapId());
                            kapasiteSorusu.fotograflar = ilkCevapFotograflari;
                            kapasiteSorusu.cevapBilgisi = ilkCevap;

                            if((ilkCevapFotograflari != null && ilkCevapFotograflari.size() > 0) || StringHelper.IsStringValid(ilkCevap.getAciklama()))
                                kapasiteSorusu.soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMIS;
                        }
                    }

                    //GeneralHelper.SetListViewHeight(listView);

                    if(gorevDurumu == Enums.durum_veriler_gonderildi){
                        kapasiteSorusu.kaydirilabilirMi = false;
                        kapasiteSorusu.soruGorunumu = Enums.SORU_GORUNUMLERI.PASIF;
                    }

                    goruntulenenSoruListesi.add(kapasiteSorusu);
                }

                for(Soru soru : sorular){

                    SoruDTO soruDTO = new SoruDTO();
                    List<Integer> alinabilecekDegerler = new ArrayList<>();
                    List<CevapFotografIliski> fotograflar = new ArrayList<>();

                    int maxDeger, minDeger, artisMiktari;
                    maxDeger = soru.getMaxDeger();
                    minDeger = soru.getMinDeger();
                    artisMiktari = soru.getArtisMiktari();

                    soruDTO.soruId = soru.getSoruId();
                    soruDTO.soruAdi = soru.getSoruAdi();
                    soruDTO.soruTipiId = soru.getSoruTipiId();
                    soruDTO.aciklama = soru.getAciklama();
                    soruDTO.sira = soru.getSira();
                    soruDTO.tebligNo = soru.getTebligNo();
                    soruDTO.kaydirilabilirMi = true;
                    soruDTO.soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMAMIS;

                    Cevap cevapBilgisi = soruDatabase.GetCevapBySoruId(soru.getSoruId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                    if(cevapBilgisi != null){
                        fotograflar = soruDatabase.GetFotografByCevapId(cevapBilgisi.getCevapId());
                        soruDTO.soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMIS;
                        if(cevapBilgisi.getCevapDegeri() > -1){
                            soruDTO.kaydirilabilirMi = false;
                        }
                    }

                    if(maxDeger > minDeger && artisMiktari > 0){
                        for(int i=minDeger; i<=maxDeger; i=i+artisMiktari){
                            alinabilecekDegerler.add(i);
                        }
                    }
                    else if(maxDeger == minDeger && artisMiktari == 1){
                        alinabilecekDegerler.add(minDeger);
                    }
                    else if(maxDeger == minDeger && artisMiktari == minDeger){
                        alinabilecekDegerler.add(minDeger);
                    }
                    else if(artisMiktari == 0){
                        alinabilecekDegerler.add(minDeger);
                        alinabilecekDegerler.add(maxDeger);
                    }

                    soruDTO.cevapBilgisi = cevapBilgisi;
                    soruDTO.fotograflar = fotograflar;
                    soruDTO.alinabilecekDegerler = alinabilecekDegerler;

                    RelativeLayout.LayoutParams paramsGridView = new RelativeLayout.LayoutParams(
                            RelativeLayout.LayoutParams.MATCH_PARENT,
                            RelativeLayout.LayoutParams.WRAP_CONTENT);

                    MyGridView gridView = new MyGridView(getApplicationContext());
                    gridView.setId(soru.getSoruId());
                    gridView.setLayoutParams(new GridView.LayoutParams(paramsGridView));
                    gridView.setNumColumns(GridView.AUTO_FIT);
                    gridView.setColumnWidth(100);
                    gridView.setHorizontalSpacing(10);
                    gridView.setStretchMode(GridView.STRETCH_COLUMN_WIDTH);
                    if(cevapBilgisi != null)
                        gridView.setTag(cevapBilgisi.getCevapDegeri());
                    else
                        gridView.setTag(0);

                    int secenek = SharedPreferencesHelper.GetTextSizePreference(getApplicationContext());
                    Enums.YAZI_BOYUTLARI yaziBoyutu = Enums.YAZI_BOYUTLARI.valueOf(secenek);
                    float scale = yaziBoyutu.getFontSize();
                    gridView.setColumnWidth((int)(100 * scale));

                    TvAdapter adapter = new TvAdapter(ActivitySiniflandirma.this, soruDTO.alinabilecekDegerler, gorevDurumu);
                    gridView.setAdapter(adapter);

                    soruDTO.gridCevapTablosu = gridView;

                    if(gorevDurumu == Enums.durum_veriler_gonderildi){
                        soruDTO.kaydirilabilirMi = false;
                        soruDTO.soruGorunumu = Enums.SORU_GORUNUMLERI.PASIF;
                    }

                    goruntulenenSoruListesi.add(soruDTO);
                }

                AdapterSoru soruAdapter = new AdapterSoru(ActivitySiniflandirma.this, goruntulenenSoruListesi);
                soruAdapter.setHasStableIds(true);
                listSorular.setAdapter(soruAdapter);

                txtToplamSoruSayisi.setText("Tüm Sorular: " + String.valueOf(sorular.size()));
                txtKategoriBasligi.setText(WordUtils.capitalizeFully(kategoriDTO.kategoriAd));

                KaydirilmayacakSorulariAyarla();
                KaydirilmayacakKategorileriAyarla();

                txtCevaplananSoruSayisi.setText("Cevaplanan: " + String.valueOf(listeCevaplar.size()));
                txtCevaplanmayanSoruSayisi.setText("Cevaplanmayan: " + String.valueOf(sorular.size() - listeCevaplar.size()));
                if(!isOnCreate)
                    KategoriAcKapat();

                aramaSonucuSoruListesi = null;
                arananKelime = "";
                tempGoruntulenenSoruListesi = new ArrayList<>();

                /*linkCevaplananSorular.setBackground(getResources().getDrawable(R.drawable.background_tab_cevaplananlar_passive));
                linkCevaplanmayanSorular.setBackground(getResources().getDrawable(R.drawable.background_tab_cevaplanmayanlar_passive));
                linkToplamSorular.setBackground(getResources().getDrawable(R.drawable.background_tab_tum_sorular_passive));
                lblToplamSorular.setTextColor(getResources().getColor(R.color.colorGrayBold));
                txtToplamSoruSayisi.setTextColor(getResources().getColor(R.color.colorGrayBold));
                lblCevaplananSorular.setTextColor(getResources().getColor(R.color.colorGrayBold));
                txtCevaplananSoruSayisi.setTextColor(getResources().getColor(R.color.colorGrayBold));
                lblCevaplanmayanSorular.setTextColor(getResources().getColor(R.color.colorGrayBold));
                txtCevaplanmayanSoruSayisi.setTextColor(getResources().getColor(R.color.colorGrayBold));

                lblToplamSorular.setTextColor(getResources().getColor(R.color.colorWhite));
                txtToplamSoruSayisi.setTextColor(getResources().getColor(R.color.colorWhite));
                linkToplamSorular.setBackground(getResources().getDrawable(R.drawable.background_tab_tum_sorular_active));*/

                imgToplamSorular.setZ(3);
                imgCevaplanmayanSorular.setZ(2);
                imgCevaplananSorular.setZ(1);

                linkToplamSorular.setZ(3);
                linkCevaplananSorular.setZ(2);
                linkCevaplanmayanSorular.setZ(1);

                imgToplamSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.cevaplanmamisSoruTopMenuYeni), android.graphics.PorterDuff.Mode.SRC_IN);
                imgCevaplanmayanSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGraySoft), android.graphics.PorterDuff.Mode.SRC_IN);
                imgCevaplananSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGrayC), android.graphics.PorterDuff.Mode.SRC_IN);

                txtToplamSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));
                txtCevaplananSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));
                txtCevaplanmayanSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));

                txtToplamSoruSayisi.setTextColor(getResources().getColor(R.color.colorWhite));

                layoutTab.setVisibility(View.VISIBLE);
                separator.setVisibility(View.VISIBLE);

            }

            tempGoruntulenenSoruListesi = new ArrayList<>();
            currentClickedLink = linkToplamSorular;
            KeyboardHelper.HideKeyboard(ActivitySiniflandirma.this);
        }

    }

    public boolean KapasiteDegerKontrolu(){

        if(currentKategoriId == -2){
            List<Integer> soruKapasiteBirimIds = soruKapasiteListesi_IsaretliKategori.stream().map(SoruKapasite::getKapasiteId).collect(Collectors.toList());
            List<TesisKapasite> uygulamaKapasitesi = tesisDatabase.GetKapasiteBilgisi(tesisBilgisi.getTesisId(), aktifOzellikId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
            uygulamaKapasitesi = uygulamaKapasitesi.stream().filter(a->soruKapasiteBirimIds.contains(a.getKapasiteBirimId())).collect(Collectors.toList());
            uygulamaKapasitesi = uygulamaKapasitesi.stream().filter(a->(a.getBirim1() > 0 && a.getDeger1() <= 0) || (a.getBirim2() > 0 && a.getDeger2() <= 0)).collect(Collectors.toList());
            if(uygulamaKapasitesi.size() > 0){
                AdapterSoru adapterSoru = (AdapterSoru) listSorular.getAdapter();
                adapterSoru.KapasiteSorulariniGoster(goruntulenenSoruListesi.get(0));
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.WARNING, "Değer Girmediğiniz Kapasiteler Mevcut! Kapasite Değerleri 0 dan büyük olmalıdır.", ActivitySiniflandirma.this);
                return false;
            }
        }
        else{
            List<Integer> soruKapasiteBirimIds = soruKapasiteListesi.stream().map(SoruKapasite::getKapasiteId).collect(Collectors.toList());
            List<TesisKapasite> uygulamaKapasitesi = tesisDatabase.GetKapasiteBilgisi(tesisBilgisi.getTesisId(), aktifOzellikId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
            uygulamaKapasitesi = uygulamaKapasitesi.stream().filter(a->soruKapasiteBirimIds.contains(a.getKapasiteBirimId())).collect(Collectors.toList());
            uygulamaKapasitesi = uygulamaKapasitesi.stream().filter(a->(birim1IdGlobal > 0 && a.getDeger1() <= 0) || (birim2IdGlobal > 0 && a.getDeger2() <= 0)).collect(Collectors.toList());
            if(uygulamaKapasitesi.size() > 0){
                AdapterSoru adapterSoru = (AdapterSoru) listSorular.getAdapter();
                adapterSoru.KapasiteSorulariniGoster(goruntulenenSoruListesi.get(0));
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.WARNING, "Değer Girmediğiniz Kapasiteler Mevcut! Kapasite Değerleri 0 dan büyük olmalıdır.", ActivitySiniflandirma.this);
                return false;
            }
        }

        return true;

    }

    @Override
    public boolean dispatchTouchEvent(MotionEvent ev) {
        if (getCurrentFocus() != null) {
            KeyboardHelper.HideKeyboard(ActivitySiniflandirma.this);
        }
        return super.dispatchTouchEvent(ev);
    }

    public void KamerayaBaglan(){

        StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
        StrictMode.setVmPolicy(builder.build());

        Intent cameraIntent = new Intent(android.provider.MediaStore.ACTION_IMAGE_CAPTURE);
        uploadPhotoUri = Uri.fromFile(StringHelper.YeniResimYoluAl());
        cameraIntent.putExtra(MediaStore.EXTRA_OUTPUT, uploadPhotoUri);
        startActivityForResult(cameraIntent, Enums.INTENT_REQUEST_CAMERA);

    }

    public void GaleriyeBaglan(){
        Intent intent=new Intent(Intent.ACTION_PICK);
        intent.setType("image/*");
        String[] mimeTypes = {"image/jpeg", "image/png"};
        intent.putExtra(Intent.EXTRA_MIME_TYPES,mimeTypes);
        startActivityForResult(intent, Enums.INTENT_REQUEST_GALLERY);
    }

    public void ScrollToTopAramaSonucu(ModelAramaSonucu modelAramaSonucu){

        if(modelAramaSonucu.kategoriId != currentKategoriId){
            KategoriDTO kategoriDTO = new KategoriDTO();
            kategoriDTO.kategoriId = modelAramaSonucu.kategoriId;
            kategoriDTO.kategoriAd = kodAlanlariDatabase.GetKodAlanlariById(modelAramaSonucu.kategoriId).getKodAlanlariAd();
            KategoriyeGoreSoruGetir(kategoriDTO, true);
        }

        smoothScroller = new LinearSmoothScroller(getApplicationContext()) {
            @Override protected int getVerticalSnapPreference() {
                return LinearSmoothScroller.SNAP_TO_START;
            }

            @Override
            protected void onStop() {
                super.onStop();

                layoutFilter.setVisibility(View.GONE);
                layoutDefter.setVisibility(View.GONE);
                arkaPlanLayout.setBackgroundColor(Color.TRANSPARENT);
                arkaPlanLayout.setVisibility(View.GONE);

                Handler handler = new Handler();
                handler.postDelayed(new Runnable(){
                    @Override
                    public void run(){
                        AdapterSoru.MyViewHolder holder = (AdapterSoru.MyViewHolder) listSorular.findViewHolderForAdapterPosition(modelAramaSonucu.positionSoru);
                        if(holder != null){
                            RelativeLayout layoutTop = holder.itemView.findViewById(R.id.layoutTop);
                            RelativeLayout layoutAciklama = holder.itemView.findViewById(R.id.layoutAciklama);
                            RelativeLayout layoutCevap = holder.itemView.findViewById(R.id.layoutCevap);
                            RelativeLayout layoutSoru = holder.itemView.findViewById(R.id.layoutSoru);
                            TextView txtSoruNumarasi = holder.itemView.findViewById(R.id.txtSoruNumarasi);

                            layoutAciklama.setBackgroundColor(getResources().getColor(R.color.aramaSoruTopMenuYeni));
                            txtSoruNumarasi.setBackground(getResources().getDrawable(R.drawable.background_soru_numarasi_cevaplanmis));
                            txtSoruNumarasi.setTextColor(getResources().getColor(R.color.aramaSoruBaslikYeni));
                            holder.itemView.setBackgroundColor(getResources().getColor(R.color.aramaSoruBaslikYeni));
                            layoutCevap.setBackgroundColor(getResources().getColor(R.color.aramaSoruArkaplanYeni));
                            layoutSoru.setBackgroundColor(getResources().getColor(R.color.aramaSoruArkaplanYeni));
                            layoutTop.setBackgroundColor(getResources().getColor(R.color.aramaSoruTopMenuYeni));
                        }
                    }
                }, 400);

            }
        };

        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) listSorular.getLayoutManager();
        smoothScroller.setTargetPosition(modelAramaSonucu.positionSoru);
        linearLayoutManager.startSmoothScroll(smoothScroller);
    }

    private void InitializeListSorular() {

        listSorular.setItemViewCacheSize(20);
        listSorular.setHasFixedSize(true);
        listSorular.setDrawingCacheEnabled(true);
        listSorular.setDrawingCacheQuality(View.DRAWING_CACHE_QUALITY_HIGH);

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        listSorular.setLayoutManager(linearLayoutManager);

        listSorular.addItemDecoration(new DividerItemDecoration(this, DividerItemDecoration.VERTICAL));

        listSorular.setNestedScrollingEnabled(false);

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
        parent.setPadding(0,0,0,0);//for tab otherwise give space in tab
        parent.setContentInsetsAbsolute(0,0);

        ImageView btnKategoriAcKapat = v.findViewById(R.id.btnKategoriAcKapat);
        btnKategoriAcKapat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                KategoriAcKapat();
            }
        });

        ImageView btnFiltreAcKapat = v.findViewById(R.id.btnFiltreAcKapat);
        btnFiltreAcKapat.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                FiltreAcKapat();
            }
        });

    }

    private void KategoriListele() {
        AdapterKategori kategoriAdapter = new AdapterKategori(ActivitySiniflandirma.this, kategoriListesi);
        ItemTouchHelper.Callback callback = new ItemMoveCallback(kategoriAdapter);
        ItemTouchHelper touchHelper = new ItemTouchHelper(callback);
        touchHelper.attachToRecyclerView(listeKategori);
        listeKategori.setAdapter(kategoriAdapter);

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        listeKategori.setLayoutManager(linearLayoutManager);
    }

    private void KategoriIkonlariListele() {

        if(SharedPreferencesHelper.GetBooleanSharedPreferences(getApplicationContext(), "appear_preference")){
            AdapterKategoriIkon kategoriIkonAdapter = new AdapterKategoriIkon(ActivitySiniflandirma.this, kategoriListesi);
            listeKategoriIkon.setAdapter(kategoriIkonAdapter);

            LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
            linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
            listeKategoriIkon.setLayoutManager(linearLayoutManager);
        }
        else{
            layoutKategoriIkonlari.setVisibility(View.GONE);
            layoutSoru.setPadding(0,0,0,0);
        }

    }

    private void InitializeComponents() {

        fabDefterAcKapat = findViewById(R.id.fabDefterAcKapat);
        btnSiniflandirmayiTamamla = findViewById(R.id.btnSiniflandirmayiTamamla);
        layoutButtons1 = findViewById(R.id.layoutButtons1);
        layoutButtons2 = findViewById(R.id.layoutButtons2);
        edtKategoriArama = findViewById(R.id.edtKategoriArama);
        /*lblToplamSorular = findViewById(R.id.lblToplamSorular);
        lblCevaplananSorular = findViewById(R.id.lblCevaplananSorular);
        lblCevaplanmayanSorular = findViewById(R.id.lblCevaplanmayanSorular);*/
        txtToplamSoruSayisi = findViewById(R.id.txtToplamSoruSayisi);
        txtCevaplananSoruSayisi = findViewById(R.id.txtCevaplananSoruSayisi);
        txtCevaplanmayanSoruSayisi = findViewById(R.id.txtCevaplanmayanSoruSayisi);
        btnFotograflar = findViewById(R.id.btnFotograflar);

        txtToplamSoruSayisi.setZ(10);
        txtCevaplananSoruSayisi.setZ(10);
        txtCevaplanmayanSoruSayisi.setZ(10);

        imgCevaplananSorular = findViewById(R.id.imgCevaplananSorular);
        imgCevaplanmayanSorular = findViewById(R.id.imgCevaplanmayanSorular);
        imgToplamSorular = findViewById(R.id.imgToplamSorular);
        linkToplamSorular = findViewById(R.id.linkToplamSorular);
        linkCevaplananSorular = findViewById(R.id.linkCevaplananSorular);
        linkCevaplanmayanSorular = findViewById(R.id.linkCevaplanmayanSorular);
        layoutKategori = findViewById(R.id.layoutKategori);
        layoutFilter = findViewById(R.id.layoutFilter);
        layoutDefter = findViewById(R.id.layoutDefter);
        edtDefter = findViewById(R.id.edtDefter);
        layoutWhileLoading = findViewById(R.id.layoutWhileLoading);
        arkaPlanLayout = findViewById(R.id.arkaPlanLayout);
        arkaPlanLayoutRelative = findViewById(R.id.arkaPlanLayoutRelative);
        layoutKategoriIkonlari = findViewById(R.id.layoutKategoriIkonlari);
        layoutSoru = findViewById(R.id.layoutSoru);
        listeKategori = findViewById(R.id.listeKategori);
        listeKategoriIkon = findViewById(R.id.listeKategoriIkon);
        listSorular = findViewById(R.id.listSorular);
        edtAraSoruNo = findViewById(R.id.edtAraSoruNo);
        edtAraTebligNo = findViewById(R.id.edtAraTebligNo);
        edtAraKelime = findViewById(R.id.edtAraKelime);
        btnAramaYap = findViewById(R.id.btnAramaYap);
        layoutIstatistik = findViewById(R.id.layoutIstatistik);
        txtKategoriBasligi = findViewById(R.id.txtKategoriBasligi);
        txtFiltreTesisAdi = findViewById(R.id.txtFiltreTesisAdi);
        txtFiltreTesisBelgeNo = findViewById(R.id.txtFiltreTesisBelgeNo);
        txtFiltreAnlikAlinanPuan = findViewById(R.id.txtFiltreAnlikAlinanPuan);
        txtFiltreCevaplananToplamSoruSayisi = findViewById(R.id.txtFiltreCevaplananToplamSoruSayisi);
        txtFiltreTesisOzellik = findViewById(R.id.txtFiltreTesisOzellik);
        star1txt = findViewById(R.id.star1txt);
        star2txt = findViewById(R.id.star2txt);
        star3txt = findViewById(R.id.star3txt);
        star4txt = findViewById(R.id.star4txt);
        star5txt = findViewById(R.id.star5txt);
        star1 = findViewById(R.id.star1);
        star2 = findViewById(R.id.star2);
        star3 = findViewById(R.id.star3);
        star4 = findViewById(R.id.star4);
        star5 = findViewById(R.id.star5);
        layoutFiltreTesisOzellikYildiz = findViewById(R.id.layoutFiltreTesisOzellikYildiz);
        kodAlanlariDatabase = new KodAlanlariDatabase(getApplicationContext());
        soruDatabase = new SoruDatabase(getApplicationContext());
        tesisDatabase = new TesisDatabase(getApplicationContext());
        formDatabase = new FormDatabase(getApplicationContext());
        kullaniciDatabase = new KullaniciDatabase(getApplicationContext());

        arkaPlanLayoutRelative.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(layoutKategori.getVisibility() == View.VISIBLE){
                    layoutKategori.setVisibility(View.GONE);
                    listeKategoriIkon.setVisibility(View.VISIBLE);
                    arkaPlanLayout.setBackgroundColor(Color.TRANSPARENT);
                    arkaPlanLayout.setVisibility(View.GONE);
                }

                if(layoutFilter.getVisibility() == View.VISIBLE){
                    layoutFilter.setVisibility(View.GONE);
                    arkaPlanLayout.setBackgroundColor(Color.TRANSPARENT);
                    arkaPlanLayout.setVisibility(View.GONE);
                }

                if(layoutDefter.getVisibility() == View.VISIBLE){
                    layoutDefter.setVisibility(View.GONE);
                    arkaPlanLayout.setBackgroundColor(Color.TRANSPARENT);
                    arkaPlanLayout.setVisibility(View.GONE);
                }

            }
        });

        layoutTab = findViewById(R.id.layoutTab);
        separator = findViewById(R.id.separator);

        //fabDefterAcKapat.hide();

    }

    public void SetValues(){
        int tesisId = getIntent().getIntExtra("tesisId", 0);
        int tesisKoduId = getIntent().getIntExtra("tesisKoduId", 0);
        aktifOzellikId = getIntent().getIntExtra("ozellikId", 0);
        int formBilgileriId = getIntent().getIntExtra("formBilgileriId", 0);

        if(tesisId > 0)
            tesisBilgisi = tesisDatabase.GetTesisBilgisi(tesisId);

        if(tesisKoduId > 0)
            tesisKoduBilgisi = tesisDatabase.GetTesisKoduBilgisi(tesisKoduId);


        formBilgileri = formDatabase.SelectFormBilgileri(formBilgileriId);

        List<FormKategoriIliski> kategoriIliskiListesi = formDatabase.SelectFormKategoriBilgileri(formBilgileri.getFormBilgileriId());

        for(FormKategoriIliski formKategoriIliski:kategoriIliskiListesi){

            KodAlanlari kodAlanlari = kodAlanlariDatabase.GetKodAlanlariById(formKategoriIliski.getKodAlanlariId());
            KategoriDTO kategoriDTO = new KategoriDTO();

            kategoriDTO.kategoriId = kodAlanlari.getKodAlanlariId();
            kategoriDTO.ikon = getResources().getDrawable(R.drawable.ic_dot_black);
            kategoriDTO.cevaplananSoruSayisi = soruDatabase.ToplamCevaplananSoruSayisiGetirByKategoriId(kodAlanlari.getKodAlanlariId(), formBilgileri.getFormBilgileriId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
            kategoriDTO.kategoriAd = kodAlanlari.getKodAlanlariAd();
            kategoriDTO.puan = soruDatabase.ToplamAlinanPuaniGetirByKategoriId(kodAlanlari.getKodAlanlariId(), formBilgileri.getFormBilgileriId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
            kategoriDTO.renk = kodAlanlari.getEkKod();
            kategoriDTO.toplamSoruSayisi = soruDatabase.ToplamSoruSayisiniGetirByKategoriId(kodAlanlari.getKodAlanlariId(), formBilgileri.getFormBilgileriId());
            kategoriDTO.sira = 1000;

            if(kodAlanlari.getKodAlanlariOrderBy() > 0)
                kategoriDTO.sira = kodAlanlari.getKodAlanlariOrderBy();

            Drawable drawableIkon = GeneralHelper.GetDrawableByName(getApplicationContext(), kodAlanlari.getEkKodAciklama().trim());
            if(drawableIkon != null)
                kategoriDTO.ikon = drawableIkon;

            kategoriListesi.add(kategoriDTO);

        }

        List<FormIsaretliSorular> isaretliSoruListesi = soruDatabase.IsaretliSorulariGetir(tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
        if(isaretliSoruListesi.size() > 0){
            KategoriDTO kategoriIsaretliSorular = new KategoriDTO();

            kategoriIsaretliSorular.kategoriId = -2;
            kategoriIsaretliSorular.ikon = getResources().getDrawable(R.drawable.icon_kategori_isaretlenen_sorular);
            kategoriIsaretliSorular.cevaplananSoruSayisi = 0;
            kategoriIsaretliSorular.kategoriAd = "İşaretlenen Sorular";
            kategoriIsaretliSorular.puan = 0;
            kategoriIsaretliSorular.renk = "#2192f7";
            kategoriIsaretliSorular.toplamSoruSayisi = isaretliSoruListesi.size();
            kategoriIsaretliSorular.sira = -2;

            kategoriListesi.add(kategoriIsaretliSorular);

            isaretlenenSoruListesi = soruDatabase.SorulariGetirBySoruId(isaretliSoruListesi.stream().map(FormIsaretliSorular::getSoruId).collect(Collectors.toList()), formBilgileri.getFormBilgileriId());
        }

        List<Soru> cevaplanmayanTumSorular = soruDatabase.CevaplanmayanTumSorulariGetir(formBilgileri.getFormBilgileriId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);

        KategoriDTO kategoriCevaplanmayanSorular = new KategoriDTO();

        kategoriCevaplanmayanSorular.kategoriId = -3;
        kategoriCevaplanmayanSorular.ikon = getResources().getDrawable(R.drawable.icon_kategori_cevaplanmayan_sorular);
        kategoriCevaplanmayanSorular.cevaplananSoruSayisi = 0;
        kategoriCevaplanmayanSorular.kategoriAd = "Cevaplanmayan Sorular";
        kategoriCevaplanmayanSorular.puan = 0;
        kategoriCevaplanmayanSorular.renk = "#2192f7";
        kategoriCevaplanmayanSorular.toplamSoruSayisi = cevaplanmayanTumSorular.size();
        kategoriCevaplanmayanSorular.sira = 999;

        kategoriListesi.add(kategoriCevaplanmayanSorular);

        Collections.sort(kategoriListesi);

        TesisOzellik ozellikBilgisi = tesisDatabase.SelectTesisOzellikByTesisOzellikId(aktifOzellikId);
        sinifPuanIliskiListesi = kodAlanlariDatabase.GetAllSinifPuanIliski(ozellikBilgisi.getTurId(), ozellikBilgisi.getAltTurId());
    }

    public void SorulariAyir(View view) {
        if(KapasiteDegerKontrolu()) {
            LinearLayout clickedLink = (LinearLayout) view;

            if (currentClickedLink != clickedLink) {
                currentClickedLink = clickedLink;

                if (tempGoruntulenenSoruListesi.size() > 0)
                    goruntulenenSoruListesi = tempGoruntulenenSoruListesi;

                if (clickedLink == linkToplamSorular) {

                    imgToplamSorular.setZ(3);
                    imgCevaplanmayanSorular.setZ(2);
                    imgCevaplananSorular.setZ(1);

                    linkToplamSorular.setZ(3);
                    linkCevaplananSorular.setZ(2);
                    linkCevaplanmayanSorular.setZ(1);

                    imgToplamSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.cevaplanmamisSoruTopMenuYeni), android.graphics.PorterDuff.Mode.SRC_IN);
                    imgCevaplanmayanSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGraySoft), android.graphics.PorterDuff.Mode.SRC_IN);
                    imgCevaplananSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGrayC), android.graphics.PorterDuff.Mode.SRC_IN);

                    txtToplamSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));
                    txtCevaplananSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));
                    txtCevaplanmayanSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));

                    txtToplamSoruSayisi.setTextColor(getResources().getColor(R.color.colorWhite));

                    goruntulenenSoruListesi = tempGoruntulenenSoruListesi;
                    tempGoruntulenenSoruListesi = new ArrayList<>();
                }
                else if (clickedLink == linkCevaplananSorular) {

                    imgToplamSorular.setZ(1);
                    imgCevaplananSorular.setZ(3);
                    imgCevaplanmayanSorular.setZ(2);

                    linkToplamSorular.setZ(1);
                    linkCevaplananSorular.setZ(3);
                    linkCevaplanmayanSorular.setZ(2);

                    imgCevaplananSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.cevaplanmamisSoruTopMenuYeni), android.graphics.PorterDuff.Mode.SRC_IN);
                    imgCevaplanmayanSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGraySoft), android.graphics.PorterDuff.Mode.SRC_IN);
                    imgToplamSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGrayC), android.graphics.PorterDuff.Mode.SRC_IN);

                    txtToplamSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));
                    txtCevaplananSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));
                    txtCevaplanmayanSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));

                    txtCevaplananSoruSayisi.setTextColor(getResources().getColor(R.color.colorWhite));

                    List<SoruDTO> soruListesi = new ArrayList<>();
                    for (SoruDTO soru : goruntulenenSoruListesi) {
                        if (soru.cevapBilgisi != null)
                            soruListesi.add(soru);
                    }

                    tempGoruntulenenSoruListesi = goruntulenenSoruListesi;
                    goruntulenenSoruListesi = soruListesi;
                }
                else if (clickedLink == linkCevaplanmayanSorular) {

                    imgToplamSorular.setZ(1);
                    imgCevaplananSorular.setZ(2);
                    imgCevaplanmayanSorular.setZ(3);

                    linkToplamSorular.setZ(1);
                    linkCevaplananSorular.setZ(2);
                    linkCevaplanmayanSorular.setZ(3);

                    imgCevaplanmayanSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.cevaplanmamisSoruTopMenuYeni), android.graphics.PorterDuff.Mode.SRC_IN);
                    imgCevaplananSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGraySoft), android.graphics.PorterDuff.Mode.SRC_IN);
                    imgToplamSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGrayC), android.graphics.PorterDuff.Mode.SRC_IN);

                    txtToplamSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));
                    txtCevaplananSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));
                    txtCevaplanmayanSoruSayisi.setTextColor(Color.parseColor("#7f7f7f"));

                    txtCevaplanmayanSoruSayisi.setTextColor(getResources().getColor(R.color.colorWhite));

                    List<SoruDTO> soruListesi = new ArrayList<>();
                    for (SoruDTO soru : goruntulenenSoruListesi) {
                        if (soru.cevapBilgisi == null)
                            soruListesi.add(soru);
                    }

                    tempGoruntulenenSoruListesi = goruntulenenSoruListesi;
                    goruntulenenSoruListesi = soruListesi;
                }

                AdapterSoru soruAdapter = new AdapterSoru(ActivitySiniflandirma.this, goruntulenenSoruListesi);
                soruAdapter.setHasStableIds(true);
                listSorular.setAdapter(soruAdapter);

                KaydirilmayacakSorulariAyarla();
                KaydirilmayacakKategorileriAyarla();
            }
        }
    }

    public void KategoriAcKapat() {

        if(layoutKategori.getVisibility() == View.VISIBLE)
            layoutKategori.setVisibility(View.GONE);
        else
            layoutKategori.setVisibility(View.VISIBLE);

        if(layoutKategori.getVisibility() == View.GONE){
            listeKategoriIkon.setVisibility(View.VISIBLE);
            arkaPlanLayout.setVisibility(View.GONE);
            arkaPlanLayout.setBackgroundColor(Color.TRANSPARENT);
        }
        else{
            listeKategoriIkon.setVisibility(View.GONE);
            arkaPlanLayout.setVisibility(View.VISIBLE);
            arkaPlanLayout.setBackgroundColor(Color.parseColor("#99000000"));

            if(layoutFilter.getVisibility() == View.VISIBLE){
                layoutFilter.setVisibility(View.GONE);
            }

            if(layoutDefter.getVisibility() == View.VISIBLE){
                layoutDefter.setVisibility(View.GONE);
            }
        }

    }

    public void FiltreAcKapat() {

        if(layoutFilter.getVisibility() == View.VISIBLE)
            layoutFilter.setVisibility(View.GONE);
        else
            layoutFilter.setVisibility(View.VISIBLE);

        if(layoutKategori.getVisibility() == View.VISIBLE){
            layoutKategori.setVisibility(View.GONE);
            listeKategoriIkon.setVisibility(View.VISIBLE);
        }

        if(layoutDefter.getVisibility() == View.VISIBLE){
            layoutDefter.setVisibility(View.GONE);
        }

        if(layoutFilter.getVisibility() == View.GONE){
            arkaPlanLayout.setVisibility(View.GONE);
            arkaPlanLayout.setBackgroundColor(Color.TRANSPARENT);
        }
        else{
            arkaPlanLayout.setVisibility(View.VISIBLE);
            arkaPlanLayout.setBackgroundColor(Color.parseColor("#99000000"));
        }

    }

    public void DefterAcKapat() {

        if(layoutDefter.getVisibility() == View.VISIBLE)
            layoutDefter.setVisibility(View.GONE);
        else{
            layoutDefter.setVisibility(View.VISIBLE);
            edtDefter.requestFocus();
        }

        if(layoutKategori.getVisibility() == View.VISIBLE){
            layoutKategori.setVisibility(View.GONE);
            listeKategoriIkon.setVisibility(View.VISIBLE);
        }

        if(layoutFilter.getVisibility() == View.VISIBLE){
            layoutFilter.setVisibility(View.GONE);
        }

        if(layoutDefter.getVisibility() == View.GONE){
            arkaPlanLayout.setVisibility(View.GONE);
            arkaPlanLayout.setBackgroundColor(Color.TRANSPARENT);
        }
        else{
            arkaPlanLayout.setVisibility(View.VISIBLE);
            arkaPlanLayout.setBackgroundColor(Color.parseColor("#99000000"));
        }

    }

    public void SiniflandirmaOzeti(View view) {
        if(KapasiteDegerKontrolu()) {
            Intent intent = new Intent(ActivitySiniflandirma.this, ActivitySiniflandirmaOzetiYeni.class);
            intent.putExtra("tesisId", tesisBilgisi.getTesisId());
            intent.putExtra("tesisKoduId", tesisKoduBilgisi.getTesisKoduId());
            intent.putExtra("formBilgileriId", formBilgileri.getFormBilgileriId());
            intent.putExtra("ozellikId", aktifOzellikId);

            startActivity(intent);
        }
    }

    public void VerileriAktar(View view) {

        if(KapasiteDegerKontrolu()) {

            if(tesisBilgisi.getTesisId() == 1){
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, "Test Tesisi İle Veri Gönderemezsiniz.", ActivitySiniflandirma.this);
            }
            else{
                if (!ValidationHelper.IsInternetConnectionExist(getApplicationContext()))
                    GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.no_internet_connection), ActivitySiniflandirma.this);
                else {
                    boolean tumOzelliklereAitCevapVarMi = TumOzelliklereAitCevapVarMi();
                    if (tumOzelliklereAitCevapVarMi) {
                        SiniflandirmaBitirDialogAc();
                    } else {
                        GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, "Her Tür/Sınıf Bilgisi İçin En Az 1 Adet Soru Cevaplamalısınız!", ActivitySiniflandirma.this);
                    }
                }
            }

        }

    }

    public boolean TumOzelliklereAitCevapVarMi(){
        boolean tumOzelliklereAitCevapVarMi = true;
        List<TesisOzellik> uygulamadaOzellikListesi = tesisDatabase.GetTesisOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        for(TesisOzellik tesisOzellik : uygulamadaOzellikListesi){

            FormBilgileri acilacakFormBilgisi = OzelligeGoreFormBilgisiAl(tesisOzellik);

            if(acilacakFormBilgisi != null && acilacakFormBilgisi.getFormBilgileriId() > 0){
                List<CevapDTO> cevapListesi = soruDatabase.KullaniciyaAitCevaplariGetir(tesisKoduBilgisi.getTesisKoduId(), tesisOzellik.getTesisOzellikId());
                cevapListesi = cevapListesi.stream().filter(a->a.soruTipiId != Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE).collect(Collectors.toList());

                if(cevapListesi.size() == 0){
                    tumOzelliklereAitCevapVarMi = false;
                    break;
                }
            }
        }

        return tumOzelliklereAitCevapVarMi;
    }

    private FormBilgileri OzelligeGoreFormBilgisiAl(TesisOzellik uygulamaOzellik){

        FormBilgileri formBilgileri = null;

        try{
            SoruDatabase soruDatabase = new SoruDatabase(getApplicationContext());
            FormDatabase formDatabase = new FormDatabase(getApplicationContext());

            List<CevapDTO> kullanicininVerdigiCevaplar = soruDatabase.KullaniciyaAitCevaplariGetir(tesisKoduBilgisi.getTesisKoduId(), uygulamaOzellik.getTesisOzellikId());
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

    public void NotlaraGit(View view) {
        if(KapasiteDegerKontrolu()) {
            Intent intent = new Intent(ActivitySiniflandirma.this, ActivityNotlar.class);
            intent.putExtra("tesisKoduId", tesisKoduBilgisi.getTesisKoduId());
            intent.putExtra("aktifOzellikId", aktifOzellikId);
            startActivity(intent);
        }
    }

    public void FotograflaraGit(View view) {
        if(KapasiteDegerKontrolu()) {
            Intent intent = new Intent(ActivitySiniflandirma.this, ActivitySoruFotograflari.class);
            intent.putExtra("tesisKoduId", tesisKoduBilgisi.getTesisKoduId());
            intent.putExtra("aktifOzellikId", aktifOzellikId);
            intent.putExtra("formBilgileriId", formBilgileri.getFormBilgileriId());
            startActivity(intent);
        }
    }

    public void KapasiteyeGit(View view) {
        if(KapasiteDegerKontrolu()) {
            Intent intent = new Intent(ActivitySiniflandirma.this, ActivitySiniflandirmaOzetiYeni.class);
            intent.putExtra("tesisKoduId", tesisKoduBilgisi.getTesisKoduId());
            intent.putExtra("tesisId", tesisBilgisi.getTesisId());
            intent.putExtra("formBilgileriId", formBilgileri.getFormBilgileriId());
            intent.putExtra("ozellikId", aktifOzellikId);
            intent.putExtra("baslangic", 3);
            startActivity(intent);
        }
    }

    public void TesislereGit(View view) {

        if(KapasiteDegerKontrolu()){
            Intent intent = new Intent(ActivitySiniflandirma.this, ActivityMainNavigator.class);
            intent.putExtra("siniflandirma", true);
            startActivity(intent);
        }

    }

    public void DosyayaGit(View view) {

        if(KapasiteDegerKontrolu()){
            Intent intent = new Intent(ActivitySiniflandirma.this, ActivityTesisDetayYeni.class);
            intent.putExtra("tesisKoduId", tesisKoduBilgisi.getTesisKoduId());
            intent.putExtra("tesisId", tesisBilgisi.getTesisId());
            intent.putExtra("baslangic", 3);
            startActivity(intent);
        }

    }

    public void KunyeyeGit(View view) {
        if(KapasiteDegerKontrolu()) {
            Intent intent = new Intent(ActivitySiniflandirma.this, ActivityTesisDetayYeni.class);
            intent.putExtra("tesisKoduId", tesisKoduBilgisi.getTesisKoduId());
            intent.putExtra("tesisId", tesisBilgisi.getTesisId());
            //intent.putExtra("siniflandirmadanGeldi", true);
            startActivity(intent);
        }
    }

    public void SetAktifAciklamaPosition(int position){
        aciklamasiAktifOlanPosition = position;
    }

    public void AciklamayiGizle(int yeniPosition){

        try{
            if(aciklamasiAktifOlanPosition > 0 && aciklamasiAktifOlanPosition != yeniPosition){
                View viewHolder = listSorular.getLayoutManager().findViewByPosition(aciklamasiAktifOlanPosition);
                RelativeLayout layoutAciklama = viewHolder.findViewById(R.id.layoutAciklama);
                if(layoutAciklama.getVisibility() == View.VISIBLE){
                    layoutAciklama.setVisibility(View.GONE);
                    aciklamasiAktifOlanPosition = 0;
                }
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getApplicationContext(), ex);
        }

    }

    public void CevapSonrasiAciklamayiGizle(){

        try{
            if(aciklamasiAktifOlanPosition > 0){
                View viewHolder = listSorular.getLayoutManager().findViewByPosition(aciklamasiAktifOlanPosition);
                RelativeLayout layoutAciklama = viewHolder.findViewById(R.id.layoutAciklama);
                if(layoutAciklama.getVisibility() == View.VISIBLE){
                    layoutAciklama.setVisibility(View.GONE);
                    aciklamasiAktifOlanPosition = 0;
                }
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getApplicationContext(), ex);
        }

    }

    public void KategoriSiraGuncelle(int fromPosition, int toPosition){

        KategoriDTO fromKategori = ((AdapterKategori) listeKategori.getAdapter()).getItemAtPosition(fromPosition);
        KategoriDTO toKategori = ((AdapterKategori) listeKategori.getAdapter()).getItemAtPosition(toPosition);

        int fromKategoriId = fromKategori.kategoriId;
        int toKategoriId = toKategori.kategoriId;

        kodAlanlariDatabase.KategoriSirasiDegistir(fromKategoriId, toKategoriId);

        if(SharedPreferencesHelper.GetBooleanSharedPreferences(getApplicationContext(), "appear_preference"))
            ((AdapterKategoriIkon) listeKategoriIkon.getAdapter()).notifyItemMoved(fromPosition, toPosition);
    }

    //region Cevap Tablosuna Kayıt / Güncelleme İşlemleri

    public void CevapKaydet(int soruId, int cevapDegeri){

        Cevap mevcutCevap = soruDatabase.GetCevapBySoruId(soruId, tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);

        if(mevcutCevap == null){
            Cevap yeniCevapBilgisi = new Cevap();
            yeniCevapBilgisi.setCevapDegeri(cevapDegeri);
            yeniCevapBilgisi.setAciklama("");
            yeniCevapBilgisi.setSoruId(soruId);
            yeniCevapBilgisi.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());

            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                yeniCevapBilgisi.setOlusturanKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
            else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
                yeniCevapBilgisi.setOlusturanSektorTemsilcisiId(SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId());

            yeniCevapBilgisi.setTesisOzellikId(aktifOzellikId);
            soruDatabase.CevapEkle(yeniCevapBilgisi);
        }
        else{
            if(mevcutCevap.getCevapDegeri() == cevapDegeri){
                if(mevcutCevap.getAciklama() == null || mevcutCevap.getAciklama().isEmpty())
                    soruDatabase.DeleteCevap(mevcutCevap);
                else{
                    mevcutCevap.setCevapDegeri(0);
                    soruDatabase.UpdateCevap(mevcutCevap);
                }
            }
            else{
                mevcutCevap.setCevapDegeri(cevapDegeri);
                soruDatabase.UpdateCevap(mevcutCevap);
            }
        }

        VerilenPuanSonrasiVerileriGuncelle(soruId);

    }

    public void KaydirmaIslemiYap(int position){

        AdapterSoru adapterSoru = (AdapterSoru) listSorular.getAdapter();
        SoruDTO soru = adapterSoru.getItem(position);

        Cevap mevcutCevap = soruDatabase.GetCevapBySoruId(soru.soruId, tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);

        if(mevcutCevap == null){
            Cevap cevap = new Cevap();

            cevap.setCevapDegeri(-1);
            cevap.setAciklama("");
            cevap.setSoruId(soru.soruId);
            cevap.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());

            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                cevap.setOlusturanKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
            else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
                cevap.setOlusturanSektorTemsilcisiId(SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId());

            cevap.setTesisOzellikId(aktifOzellikId);

            soruDatabase.CevapEkle(cevap);
        }
        else if(mevcutCevap.getCevapDegeri() == -1){
            soruDatabase.DeleteCevap(mevcutCevap);
        }

        KaydirmaIslemiSonrasiVerileriGuncelle(soru.soruId);

    }

    public void KaydirmaIslemiYapKategori(int position){

        AdapterKategori adapterKategori = (AdapterKategori) listeKategori.getAdapter();
        KategoriDTO kategoriDTO = adapterKategori.getItem(position);

        List<Soru> kategoriyeAitSorular = soruDatabase.SorulariGetirByKategoriId(kategoriDTO.kategoriId, formBilgileri.getFormBilgileriId());

        for(Soru soru : kategoriyeAitSorular){
            Cevap mevcutCevap = soruDatabase.GetCevapBySoruId(soru.getSoruId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
            if(mevcutCevap == null){
                Cevap cevap = new Cevap();

                cevap.setCevapDegeri(-1);
                cevap.setAciklama("");
                cevap.setSoruId(soru.getSoruId());
                cevap.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());

                if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                    cevap.setOlusturanKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
                else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
                    cevap.setOlusturanSektorTemsilcisiId(SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId());

                cevap.setTesisOzellikId(aktifOzellikId);

                soruDatabase.CevapEkle(cevap);
            }
            else if(mevcutCevap.getCevapDegeri() == -1){
                soruDatabase.DeleteCevap(mevcutCevap);
            }
        }

        KaydirmaIslemiSonrasiVerileriGuncelleKategori(kategoriDTO.kategoriId, kategoriyeAitSorular);

    }

    public void SoruyaNotGirisi(SoruDTO selectedSoru){

        if(selectedSoru.soruTipiId == Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE){
            List<Integer> soruKapasiteBirimIds = soruKapasiteListesi.stream().map(SoruKapasite::getKapasiteId).collect(Collectors.toList());
            List<TesisKapasite> uygulamaKapasitesi = tesisDatabase.GetKapasiteBilgisi(tesisBilgisi.getTesisId(), aktifOzellikId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
            uygulamaKapasitesi = uygulamaKapasitesi.stream().filter(a->soruKapasiteBirimIds.contains(a.getKapasiteBirimId())).collect(Collectors.toList());
            if(uygulamaKapasitesi == null || uygulamaKapasitesi.size() == 0){
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.WARNING, "Kapasite sorusuna not girebilmeniz için en az 1 tane uygulama kapasitesi mevcut olmalıdır!", ActivitySiniflandirma.this);
                return;
            }
            TesisKapasite ilkSiraKapasite = uygulamaKapasitesi.get(0);
            selectedSoru.soruId = soruKapasiteListesi.stream().filter(a->a.getKapasiteId() == ilkSiraKapasite.getKapasiteBirimId()).collect(Collectors.toList()).get(0).getSoruId();
        }

        Cevap verilenCevap = soruDatabase.GetCevapBySoruId(selectedSoru.soruId, tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);

        dialogNotEkle = new AlertDialog.Builder(this).create();
        dialogViewNotEkle = getLayoutInflater().inflate(R.layout.layout_dialog_soru_not_girisi, null);

        TextView textViewBaslikDialog = dialogViewNotEkle.findViewById(R.id.textViewBaslikDialog);
        EditText edtNot = dialogViewNotEkle.findViewById(R.id.edtNot);
        Button btnKaydet = dialogViewNotEkle.findViewById(R.id.btnKaydet);
        Button btnSil = dialogViewNotEkle.findViewById(R.id.btnSil);

        if(verilenCevap != null && StringHelper.IsStringValid(verilenCevap.getAciklama())){
            edtNot.setText(verilenCevap.getAciklama());
            btnSil.setVisibility(View.VISIBLE);
        }

        if(selectedSoru.soruTipiId == Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE)
            textViewBaslikDialog.setText("Kapasite Sorusu İçin Not Girişi");
        else
            textViewBaslikDialog.setText(String.valueOf(selectedSoru.sira) + ". Soru İçin Not Girişi");

        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                String girilenAciklama = edtNot.getText().toString();

                if(girilenAciklama.isEmpty()){
                    if(verilenCevap != null){
                        if(verilenCevap.getCevapDegeri() == 0){
                            List<CevapFotografIliski> fotografListesi = soruDatabase.GetFotografByCevapId(verilenCevap.getCevapId());
                            if(fotografListesi == null || fotografListesi.size() == 0){
                                if(selectedSoru.soruTipiId != Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE)
                                    soruDatabase.DeleteCevap(verilenCevap);
                            }
                            else{
                                verilenCevap.setAciklama(girilenAciklama);
                                soruDatabase.UpdateCevap(verilenCevap);
                            }
                        }
                        else if(verilenCevap.getCevapDegeri() > 0){
                            verilenCevap.setAciklama(girilenAciklama);
                            soruDatabase.UpdateCevap(verilenCevap);
                        }
                    }
                }
                else{
                    if(verilenCevap == null){
                        Cevap cevap = new Cevap();
                        cevap.setSoruId(selectedSoru.soruId);
                        cevap.setAciklama(girilenAciklama);
                        cevap.setCevapDegeri(0);
                        cevap.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());

                        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                            cevap.setOlusturanKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
                        else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
                            cevap.setOlusturanSektorTemsilcisiId(SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId());

                        cevap.setTesisOzellikId(aktifOzellikId);
                        soruDatabase.CevapEkle(cevap);
                    }
                    else{
                        if(verilenCevap.getCevapDegeri() == -1)
                            verilenCevap.setCevapDegeri(0);

                        verilenCevap.setAciklama(girilenAciklama);
                        soruDatabase.UpdateCevap(verilenCevap);
                    }
                }

                GirilenAciklamaSonrasiVerileriGuncelle(selectedSoru.soruId);

                dialogNotEkle.dismiss();

            }
        });

        btnSil.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(verilenCevap != null){
                    if(verilenCevap.getCevapDegeri() == 0){
                        List<CevapFotografIliski> fotografListesi = soruDatabase.GetFotografByCevapId(verilenCevap.getCevapId());
                        if(fotografListesi == null || fotografListesi.size() == 0){
                            if(selectedSoru.soruTipiId != Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE)
                                soruDatabase.DeleteCevap(verilenCevap);
                            else{
                                verilenCevap.setAciklama("");
                                soruDatabase.UpdateCevap(verilenCevap);
                            }
                        }
                        else{
                            verilenCevap.setAciklama("");
                            soruDatabase.UpdateCevap(verilenCevap);
                        }
                    }
                    else if(verilenCevap.getCevapDegeri() > 0){
                        verilenCevap.setAciklama("");
                        soruDatabase.UpdateCevap(verilenCevap);
                    }
                }

                GirilenAciklamaSonrasiVerileriGuncelle(selectedSoru.soruId);

                dialogNotEkle.dismiss();

            }
        });

        dialogNotEkle.setView(dialogViewNotEkle);
        dialogNotEkle.show();

    }

    public void SoruyaFotografGirisi(SoruDTO selectedSoru){

        if(selectedSoru.soruTipiId == Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE){
            List<Integer> soruKapasiteBirimIds = soruKapasiteListesi.stream().map(SoruKapasite::getKapasiteId).collect(Collectors.toList());
            List<TesisKapasite> uygulamaKapasitesi = tesisDatabase.GetKapasiteBilgisi(tesisBilgisi.getTesisId(), aktifOzellikId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
            uygulamaKapasitesi = uygulamaKapasitesi.stream().filter(a->soruKapasiteBirimIds.contains(a.getKapasiteBirimId())).collect(Collectors.toList());
            if(uygulamaKapasitesi == null || uygulamaKapasitesi.size() == 0){
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.WARNING, "Kapasite sorusuna not girebilmeniz için en az 1 tane uygulama kapasitesi mevcut olmalıdır!", ActivitySiniflandirma.this);
                return;
            }
            TesisKapasite ilkSiraKapasite = uygulamaKapasitesi.get(0);
            selectedSoru.soruId = soruKapasiteListesi.stream().filter(a->a.getKapasiteId() == ilkSiraKapasite.getKapasiteBirimId()).collect(Collectors.toList()).get(0).getSoruId();
        }

        aktifSoru = selectedSoru;

        dialogFotografSecimi = new AlertDialog.Builder(this).create();
        dialogViewFotografSecimi = getLayoutInflater().inflate(R.layout.layout_dialog_kamera_secimi, null);

        LinearLayout layoutSecimKamera = dialogViewFotografSecimi.findViewById(R.id.layoutSecimKamera);
        LinearLayout layoutSecimGaleri = dialogViewFotografSecimi.findViewById(R.id.layoutSecimGaleri);

        List<FotografDto> fotografListesi = soruDatabase.GetSorularVeFotograflari(tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
        int maxFotoSiniri = formBilgileri.getMaxFotografSayisi();

        layoutSecimKamera.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(maxFotoSiniri > 0 && fotografListesi.size() < maxFotoSiniri)
                    KamerayaBaglan();
                else
                    GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.WARNING, "En Fazla " + String.valueOf(maxFotoSiniri) + " Fotoğraf Yükleyebilirsiniz.", ActivitySiniflandirma.this);

                dialogFotografSecimi.dismiss();
            }
        });

        layoutSecimGaleri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if(maxFotoSiniri > 0 && fotografListesi.size() < maxFotoSiniri)
                    GaleriyeBaglan();
                else
                    GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.WARNING, "En Fazla " + String.valueOf(maxFotoSiniri) + " Fotoğraf Yükleyebilirsiniz.", ActivitySiniflandirma.this);

                dialogFotografSecimi.dismiss();
            }
        });

        dialogFotografSecimi.setView(dialogViewFotografSecimi);
        dialogFotografSecimi.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialogFotografSecimi.show();

    }

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data){

        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == Enums.INTENT_REQUEST_CAMERA && resultCode == RESULT_OK)
        {
            Bitmap photo = null;
            try {
                photo = MediaStore.Images.Media.getBitmap(getContentResolver(), uploadPhotoUri);
                photo = BitmapHelper.CompressPhoto(photo, getApplicationContext());
                photo = BitmapHelper.SetOriantationFixedAndResize(uploadPhotoUri.toString(), photo);

                String path = FileHelper.FotografYukle(getApplicationContext(), photo);
                if(!path.isEmpty() && aktifSoru != null){
                    Cevap verilenCevap = soruDatabase.GetCevapBySoruId(aktifSoru.soruId, tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                    if(verilenCevap == null){
                        Cevap cevap = new Cevap();
                        cevap.setSoruId(aktifSoru.soruId);
                        cevap.setCevapDegeri(0);
                        cevap.setAciklama("");
                        cevap.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());
                        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                            cevap.setOlusturanKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
                        else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
                            cevap.setOlusturanSektorTemsilcisiId(SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId());
                        cevap.setTesisOzellikId(aktifOzellikId);
                        soruDatabase.CevapEkle(cevap);

                        verilenCevap = soruDatabase.GetCevapBySoruId(aktifSoru.soruId, tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                    }
                    else if(verilenCevap.getCevapDegeri() == -1){
                        verilenCevap.setCevapDegeri(0);
                        soruDatabase.UpdateCevap(verilenCevap);
                    }
                    CevapFotografIliski cevapFotografIliski = new CevapFotografIliski();
                    cevapFotografIliski.setCevapId(verilenCevap.getCevapId());
                    cevapFotografIliski.setDosyaYolu(path);
                    soruDatabase.FotografEkle(cevapFotografIliski);

                    GirilenFotografSonrasiVerileriGuncelle(aktifSoru.soruId);
                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        else if (requestCode == Enums.INTENT_REQUEST_GALLERY && resultCode == RESULT_OK)
        {
            Bitmap photo = null;
            try {
                Uri selectedImage = data.getData();
                photo = MediaStore.Images.Media.getBitmap(getContentResolver(), selectedImage);
                photo = BitmapHelper.CompressPhoto(photo, getApplicationContext());
                photo = BitmapHelper.SetOriantationFixedAndResize(selectedImage.toString(), photo);

                String path = FileHelper.FotografYukle(getApplicationContext(), photo);
                if(!path.isEmpty() && aktifSoru != null){

                    Cevap verilenCevap = soruDatabase.GetCevapBySoruId(aktifSoru.soruId, tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                    if(verilenCevap == null){
                        Cevap cevap = new Cevap();
                        cevap.setSoruId(aktifSoru.soruId);
                        cevap.setCevapDegeri(0);
                        cevap.setAciklama("");
                        cevap.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());
                        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                            cevap.setOlusturanKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
                        else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
                            cevap.setOlusturanSektorTemsilcisiId(SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId());
                        cevap.setTesisOzellikId(aktifOzellikId);
                        soruDatabase.CevapEkle(cevap);

                        verilenCevap = soruDatabase.GetCevapBySoruId(aktifSoru.soruId, tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                    }
                    else if(verilenCevap.getCevapDegeri() == -1){
                        verilenCevap.setCevapDegeri(0);
                        soruDatabase.UpdateCevap(verilenCevap);
                    }

                    CevapFotografIliski cevapFotografIliski = new CevapFotografIliski();
                    cevapFotografIliski.setCevapId(verilenCevap.getCevapId());
                    cevapFotografIliski.setDosyaYolu(path);
                    soruDatabase.FotografEkle(cevapFotografIliski);

                    GirilenFotografSonrasiVerileriGuncelle(aktifSoru.soruId);

                }

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }

    //endregion

    //region Cevap Tablosundaki Değişikliklerden Sonra Yapılacaklar

    public void VerilenPuanSonrasiVerileriGuncelle(int soruId){
        for(int i=0; i<goruntulenenSoruListesi.size(); i++){
            if(goruntulenenSoruListesi.get(i).soruId == soruId){
                Cevap yeniCevap = soruDatabase.GetCevapBySoruId(soruId, tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                goruntulenenSoruListesi.get(i).cevapBilgisi = yeniCevap;
                if(yeniCevap != null){
                    goruntulenenSoruListesi.get(i).soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMIS;
                    if(yeniCevap.getCevapDegeri() > -1){
                        goruntulenenSoruListesi.get(i).kaydirilabilirMi = false;
                    }

                    goruntulenenSoruListesi.get(i).gridCevapTablosu.setTag(yeniCevap.getCevapDegeri());

                    /*TvAdapter adapter = new TvAdapter(ActivitySiniflandirma.this, soruDTO.alinabilecekDegerler);
                    gridView.setAdapter(adapter);

                    soruDTO.gridCevapTablosu = gridView;*/
                }
                else{
                    goruntulenenSoruListesi.get(i).soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMAMIS;
                    goruntulenenSoruListesi.get(i).kaydirilabilirMi = true;
                    goruntulenenSoruListesi.get(i).gridCevapTablosu.setTag(0);
                }

                break;
            }
        }

        ((AdapterSoru) listSorular.getAdapter()).soruListesi = goruntulenenSoruListesi;
        listSorular.getAdapter().notifyDataSetChanged();

        UstIstatistikGuncelle();
        FiltreIstatistikGuncelle();
        KaydirilmayacakSorulariAyarla();
        KaydirilmayacakKategorileriAyarla();
        KategoriIstatistikGuncelle(soruId);
    }

    public void GirilenAciklamaSonrasiVerileriGuncelle(int soruId){
        for(int i=0; i<goruntulenenSoruListesi.size(); i++){
            if(goruntulenenSoruListesi.get(i).soruId == soruId){
                Cevap yeniCevap = soruDatabase.GetCevapBySoruId(soruId, tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                goruntulenenSoruListesi.get(i).cevapBilgisi = yeniCevap;
                if(yeniCevap != null){
                    goruntulenenSoruListesi.get(i).soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMIS;
                    if(yeniCevap.getCevapDegeri() > -1){
                        goruntulenenSoruListesi.get(i).kaydirilabilirMi = false;
                    }
                }
                else{
                    goruntulenenSoruListesi.get(i).soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMAMIS;
                    goruntulenenSoruListesi.get(i).kaydirilabilirMi = true;
                }

                break;
            }
        }

        ((AdapterSoru) listSorular.getAdapter()).soruListesi = goruntulenenSoruListesi;
        listSorular.getAdapter().notifyDataSetChanged();

        UstIstatistikGuncelle();
        FiltreIstatistikGuncelle();
        KaydirilmayacakSorulariAyarla();
        KaydirilmayacakKategorileriAyarla();
        KategoriIstatistikGuncelle(soruId);
    }

    public void GirilenFotografSonrasiVerileriGuncelle(int soruId){
        for(int i=0; i<goruntulenenSoruListesi.size(); i++){
            if(goruntulenenSoruListesi.get(i).soruId == soruId){
                Cevap yeniCevap = soruDatabase.GetCevapBySoruId(soruId, tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                goruntulenenSoruListesi.get(i).cevapBilgisi = yeniCevap;
                if(yeniCevap != null){
                    goruntulenenSoruListesi.get(i).soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMIS;
                    if(yeniCevap.getCevapDegeri() > -1){
                        goruntulenenSoruListesi.get(i).kaydirilabilirMi = false;
                    }

                    goruntulenenSoruListesi.get(i).fotograflar = soruDatabase.GetFotografByCevapId(yeniCevap.getCevapId());
                }
                else{
                    goruntulenenSoruListesi.get(i).soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMAMIS;
                    goruntulenenSoruListesi.get(i).kaydirilabilirMi = true;
                }

                break;
            }
        }

        ((AdapterSoru) listSorular.getAdapter()).soruListesi = goruntulenenSoruListesi;
        listSorular.getAdapter().notifyDataSetChanged();

        UstIstatistikGuncelle();
        FiltreIstatistikGuncelle();
        KaydirilmayacakSorulariAyarla();
        KaydirilmayacakKategorileriAyarla();
        KategoriIstatistikGuncelle(soruId);
        FotograflarButonDuzenle();
    }

    public void KaydirmaIslemiSonrasiVerileriGuncelle(int soruId){
        for(int i=0; i<goruntulenenSoruListesi.size(); i++){
            if(goruntulenenSoruListesi.get(i).soruId == soruId){
                Cevap yeniCevap = soruDatabase.GetCevapBySoruId(soruId, tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                goruntulenenSoruListesi.get(i).cevapBilgisi = yeniCevap;
                if(yeniCevap != null){
                    goruntulenenSoruListesi.get(i).soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMIS;
                    if(yeniCevap.getCevapDegeri() > -1){
                        goruntulenenSoruListesi.get(i).kaydirilabilirMi = false;
                    }
                }
                else{
                    goruntulenenSoruListesi.get(i).soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMAMIS;
                    goruntulenenSoruListesi.get(i).kaydirilabilirMi = true;
                }

                break;
            }
        }

        ((AdapterSoru) listSorular.getAdapter()).soruListesi = goruntulenenSoruListesi;
        listSorular.getAdapter().notifyDataSetChanged();

        UstIstatistikGuncelle();
        FiltreIstatistikGuncelle();
        KaydirilmayacakSorulariAyarla();
        KaydirilmayacakKategorileriAyarla();
        KategoriIstatistikGuncelle(soruId);
    }

    public void KaydirmaIslemiSonrasiVerileriGuncelleKategori(int kategoriId, List<Soru> sorular){

        for(Soru soru : sorular){
            for(int i=0; i<goruntulenenSoruListesi.size(); i++){
                if(goruntulenenSoruListesi.get(i).soruId == soru.getSoruId()){
                    Cevap yeniCevap = soruDatabase.GetCevapBySoruId(soru.getSoruId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                    goruntulenenSoruListesi.get(i).cevapBilgisi = yeniCevap;
                    if(yeniCevap != null){
                        goruntulenenSoruListesi.get(i).soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMIS;
                        if(yeniCevap.getCevapDegeri() > -1){
                            goruntulenenSoruListesi.get(i).kaydirilabilirMi = false;
                        }
                    }
                    else{
                        goruntulenenSoruListesi.get(i).soruGorunumu = Enums.SORU_GORUNUMLERI.CEVAPLANMAMIS;
                        goruntulenenSoruListesi.get(i).kaydirilabilirMi = true;
                    }

                    break;
                }
            }
        }

        ((AdapterSoru) listSorular.getAdapter()).soruListesi = goruntulenenSoruListesi;
        listSorular.getAdapter().notifyDataSetChanged();

        UstIstatistikGuncelle();
        FiltreIstatistikGuncelle();
        KaydirilmayacakSorulariAyarla();
        KaydirilmayacakKategorileriAyarla();
        KategoriIstatistikGuncelle_Kategori(kategoriId);

    }

    public void UstIstatistikGuncelle(){

        int cevaplananSoruSayisi = 0;
        List<SoruDTO> islemYapilacakSoruListesi = goruntulenenSoruListesi;

        if(tempGoruntulenenSoruListesi.size() > 0)
            islemYapilacakSoruListesi = tempGoruntulenenSoruListesi;

        for(SoruDTO soru : islemYapilacakSoruListesi){
            if(soru.cevapBilgisi != null)
                cevaplananSoruSayisi++;
        }

        txtCevaplananSoruSayisi.setText("Cevaplanan: " + String.valueOf(cevaplananSoruSayisi));
        txtToplamSoruSayisi.setText("Tüm Sorular: " + String.valueOf(islemYapilacakSoruListesi.size()));
        txtCevaplanmayanSoruSayisi.setText("Cevaplanmayan: " + String.valueOf(islemYapilacakSoruListesi.size() - cevaplananSoruSayisi));

    }

    public void FiltreIstatistikGuncelle(){
        int alinanToplamPuan = soruDatabase.ToplamAlinanPuaniGetir(formBilgileri.getFormBilgileriId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
        int toplamSoruSayisi = soruDatabase.ToplamSoruSayisiniGetir(formBilgileri.getFormBilgileriId());
        int cevaplananSoruSayisi = soruDatabase.ToplamCevaplananSoruSayisiGetir(formBilgileri.getFormBilgileriId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);

        txtFiltreAnlikAlinanPuan.setText(String.valueOf(alinanToplamPuan));
        txtFiltreCevaplananToplamSoruSayisi.setText(String.valueOf(cevaplananSoruSayisi) + "/" + String.valueOf(toplamSoruSayisi));

        AnlikYildizlariAyarla(alinanToplamPuan);
    }

    private void AnlikYildizlariAyarla(int alinanToplamPuan) {

        List<SinifPuanIliski> denkGelenSinifListesi = sinifPuanIliskiListesi.stream().filter(a-> a.getSinifId() > 0 && a.getMinPuan() <= alinanToplamPuan).collect(Collectors.toList());
        denkGelenSinifListesi.sort(Comparator.comparing(SinifPuanIliski::getMinPuan));

        star1.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_bos));
        star2.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_bos));
        star3.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_bos));
        star4.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_bos));
        star5.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_bos));

        if(denkGelenSinifListesi.size() > 0){
            SinifPuanIliski denkGelenSinif = denkGelenSinifListesi.get(denkGelenSinifListesi.size() - 1);
            if(denkGelenSinif.getSinifId() == Enums.KOD_ALANLARI_SINIF_1_YILDIZLI){
                star1.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_dolu));
            }
            else if(denkGelenSinif.getSinifId() == Enums.KOD_ALANLARI_SINIF_2_YILDIZLI){
                star1.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_dolu));
                star2.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_dolu));
            }
            else if(denkGelenSinif.getSinifId() == Enums.KOD_ALANLARI_SINIF_3_YILDIZLI){
                star1.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_dolu));
                star2.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_dolu));
                star3.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_dolu));
            }
            else if(denkGelenSinif.getSinifId() == Enums.KOD_ALANLARI_SINIF_4_YILDIZLI){
                star1.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_dolu));
                star2.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_dolu));
                star3.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_dolu));
                star4.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_dolu));
            }
            else if(denkGelenSinif.getSinifId() == Enums.KOD_ALANLARI_SINIF_5_YILDIZLI){
                star1.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_dolu));
                star2.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_dolu));
                star3.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_dolu));
                star4.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_dolu));
                star5.setImageDrawable(getResources().getDrawable(R.drawable.ic_star_dolu));
            }
        }

    }

    public void KaydirilmayacakSorulariAyarla(){

        kaydirilmayacakSorular = new ArrayList<>();

        for(int i=0; i<goruntulenenSoruListesi.size(); i++){
            if(!goruntulenenSoruListesi.get(i).kaydirilabilirMi)
                kaydirilmayacakSorular.add(i);
        }

        kaydirilmayacakSorular.add(goruntulenenSoruListesi.size());

        touchListener = new RecyclerTouchListener(this,listSorular);
        touchListener
                .setSwipeOptionViews(R.id.edit_task)
                .setSwipeable(R.id.rowFG, R.id.rowBG, new RecyclerTouchListener.OnSwipeOptionsClickListener() {
                    @Override
                    public void onSwipeOptionClicked(int viewID, int position) {
                        switch (viewID){
                            case R.id.edit_task:
                                break;

                        }
                    }
                });

        listSorular.addOnItemTouchListener(touchListener);

    }

    public void KaydirilmayacakKategorileriAyarla(){

        touchListenerKategori = new RecyclerTouchListenerKategori(this,listeKategori);
        //touchListenerKategori.setSwipeable(R.id.layoutBackgroundKategori, R.id.rowBGKategori);
        touchListenerKategori
                .setSwipeOptionViews(R.id.edit_task)
                .setSwipeable(R.id.layoutBackgroundKategori, R.id.rowBGKategori, new RecyclerTouchListenerKategori.OnSwipeOptionsClickListener() {
                    @Override
                    public void onSwipeOptionClicked(int viewID, int position) {
                        switch (viewID){
                            case R.id.edit_task:
                                break;

                        }
                    }
                });

        listeKategori.addOnItemTouchListener(touchListenerKategori);

    }

    public void KategoriIstatistikGuncelle(int soruId){

        int islemYapilacakKategoriId = currentKategoriId;
        if(islemYapilacakKategoriId <= 0)
            islemYapilacakKategoriId = soruDatabase.GetKategoriIdBySoruId(soruId);

        int alinanToplamPuan = soruDatabase.ToplamAlinanPuaniGetirByKategoriId(islemYapilacakKategoriId, formBilgileri.getFormBilgileriId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
        int cevaplananSoruSayisi = soruDatabase.ToplamCevaplananSoruSayisiGetirByKategoriId(islemYapilacakKategoriId, formBilgileri.getFormBilgileriId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);

        for(int i=0; i<kategoriListesi.size(); i++){
            if(kategoriListesi.get(i).kategoriId == islemYapilacakKategoriId){
                kategoriListesi.get(i).puan = alinanToplamPuan;
                kategoriListesi.get(i).cevaplananSoruSayisi = cevaplananSoruSayisi;
                break;
            }
        }

        ((AdapterKategori) listeKategori.getAdapter()).kategoriListesi = kategoriListesi;
        listeKategori.getAdapter().notifyDataSetChanged();
    }

    public void KategoriIstatistikGuncelle_Kategori(int kategoriId){

        int alinanToplamPuan = soruDatabase.ToplamAlinanPuaniGetirByKategoriId(kategoriId, formBilgileri.getFormBilgileriId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
        int cevaplananSoruSayisi = soruDatabase.ToplamCevaplananSoruSayisiGetirByKategoriId(kategoriId, formBilgileri.getFormBilgileriId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);

        for(int i=0; i<kategoriListesi.size(); i++){
            if(kategoriListesi.get(i).kategoriId == kategoriId){
                kategoriListesi.get(i).puan = alinanToplamPuan;
                kategoriListesi.get(i).cevaplananSoruSayisi = cevaplananSoruSayisi;
                break;
            }
        }

        ((AdapterKategori) listeKategori.getAdapter()).kategoriListesi = kategoriListesi;
        listeKategori.getAdapter().notifyDataSetChanged();
    }

    //endregion

    boolean kapasitelerAktarilacakMi = true;

    public void SiniflandirmaBitirDialogAc(){
        FiltreAcKapat();

        dialogSiniflandirmaBitimi = new AlertDialog.Builder(ActivitySiniflandirma.this).create();
        dialogViewSiniflandirmaBitimi = getLayoutInflater().inflate(R.layout.layout_dialog_verileri_aktar, null);

        EditText edtSiniflandirmaTarihi = dialogViewSiniflandirmaBitimi.findViewById(R.id.edtSiniflandirmaTarihi);
        CheckBox chkVerilerDikkateAlinsin = dialogViewSiniflandirmaBitimi.findViewById(R.id.chkVerilerDikkateAlinsin);
        CheckBox chkVerilerDikkateAlinmasin = dialogViewSiniflandirmaBitimi.findViewById(R.id.chkVerilerDikkateAlinmasin);
        View separator2 = dialogViewSiniflandirmaBitimi.findViewById(R.id.separator2);

        chkVerilerDikkateAlinsin.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if(chkVerilerDikkateAlinsin.isChecked())
                    chkVerilerDikkateAlinmasin.setChecked(false);
                else if(chkVerilerDikkateAlinmasin.isChecked())
                    chkVerilerDikkateAlinsin.setChecked(false);
            }
        });

        chkVerilerDikkateAlinmasin.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(CompoundButton compoundButton, boolean b) {
                if(chkVerilerDikkateAlinmasin.isChecked())
                    chkVerilerDikkateAlinsin.setChecked(false);
                else if(chkVerilerDikkateAlinsin.isChecked())
                    chkVerilerDikkateAlinmasin.setChecked(false);
            }
        });

        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
            chkVerilerDikkateAlinsin.setVisibility(View.GONE);
            chkVerilerDikkateAlinmasin.setVisibility(View.GONE);
            separator2.setVisibility(View.GONE);
        }

        Button btnVerileriGonder = dialogViewSiniflandirmaBitimi.findViewById(R.id.btnVerileriGonder);

        edtSiniflandirmaTarihi.setText(DateHelper.ConvertDateToString(Calendar.getInstance().getTime()));

        edtSiniflandirmaTarihi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                final Calendar calendar = Calendar.getInstance();
                int day = calendar.get(Calendar.DAY_OF_MONTH);
                int month = calendar.get(Calendar.MONTH);
                int year = calendar.get(Calendar.YEAR);

                DatePickerDialog picker = new DatePickerDialog(ActivitySiniflandirma.this,
                        R.style.DatePickerDialogTheme,
                        new DatePickerDialog.OnDateSetListener() {
                            @Override
                            public void onDateSet(DatePicker view, int year, int monthOfYear, int dayOfMonth) {
                                String gun = String.valueOf(dayOfMonth);
                                if(dayOfMonth < 10)
                                    gun = "0" + String.valueOf(dayOfMonth);

                                String ay = String.valueOf(monthOfYear + 1);
                                if(monthOfYear + 1 < 10)
                                    ay = "0" + String.valueOf(monthOfYear + 1);

                                edtSiniflandirmaTarihi.setText(gun + "." + ay + "." + year);
                            }
                        }, year, month, day);

                picker.show();

            }
        });

        btnVerileriGonder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                dateSiniflandirma = DateHelper.ConvertStringToDate(edtSiniflandirmaTarihi.getText().toString());
                if((!chkVerilerDikkateAlinsin.isChecked() && !chkVerilerDikkateAlinmasin.isChecked()) && SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
                    GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.WARNING, "Lütfen Kapasite Aktarım Tercihi Yapınız!", ActivitySiniflandirma.this);
                }
                else{
                    dialogSiniflandirmaBitimi.dismiss();
                    if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                        kapasitelerAktarilacakMi = chkVerilerDikkateAlinsin.isChecked();
                    else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
                        kapasitelerAktarilacakMi = false;

                    new AktarimaUygunlukKontrolu().execute();
                }

            }
        });

        dialogSiniflandirmaBitimi.setView(dialogViewSiniflandirmaBitimi);
        dialogSiniflandirmaBitimi.show();
        GeneralHelper.SetAlertDialogWidth(ActivitySiniflandirma.this, 0.9f, dialogSiniflandirmaBitimi);
    }

    class RefreshOrderByTask extends AsyncTask<Void, Void, Boolean>{

        @Override
        protected void onPreExecute() {
            LoadingStart("Lütfen Bekleyiniz..");
        }

        @Override
        protected Boolean doInBackground(Void... voids) {

            try{
                List<KategoriVarsayilanSira> varsayilanKategoriSirasi = kodAlanlariDatabase.GetAllKategoriVarsayilanSira();
                if(varsayilanKategoriSirasi != null && varsayilanKategoriSirasi.size() > 0){
                    List<KodAlanlari> kodAlanlariListesi = kodAlanlariDatabase.GetKodAlanlariByKategoriId(Enums.KOD_KATEGORI_SORU_KATEGORILERI);
                    for(KodAlanlari kodAlani : kodAlanlariListesi){
                        List<KategoriVarsayilanSira> defaultOrderList = varsayilanKategoriSirasi.stream().filter(a->a.getKategoriKodAlaniId() == kodAlani.getKodAlanlariId()).collect(Collectors.toList());
                        if(defaultOrderList.size() > 0){
                            List<KategoriDTO> kategoriDTOS = kategoriListesi.stream().filter(a->a.kategoriId == kodAlani.getKodAlanlariId()).collect(Collectors.toList());
                            if(kategoriDTOS.size() > 0){
                                kategoriDTOS.get(0).sira = defaultOrderList.get(0).getSira();
                            }
                            kodAlanlariDatabase.OrderByGuncelle(kodAlani.getKodAlanlariId(), defaultOrderList.get(0).getSira());
                        }
                    }
                    return true;
                }
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getApplicationContext(), ex);
            }

            return false;
        }

        @Override
        protected void onPostExecute(Boolean isSuccess) {
            if(isSuccess){
                Collections.sort(kategoriListesi);

                ((AdapterKategori) listeKategori.getAdapter()).kategoriListesi = kategoriListesi;
                ((AdapterKategori) listeKategori.getAdapter()).notifyDataSetChanged();

                ((AdapterKategoriIkon) listeKategoriIkon.getAdapter()).kategoriListesi = kategoriListesi;
                ((AdapterKategoriIkon) listeKategoriIkon.getAdapter()).notifyDataSetChanged();
            }

            LoadingEnd();
        }

    }

    class CevapTaslagiAl extends AsyncTask<Void, Void, ApiResult>{

        CevapTaslagiAl_PostModel cevapTaslagiAl_postModel = new CevapTaslagiAl_PostModel();

        @Override
        protected void onPreExecute() {
            cevapTaslagiAl_postModel.olusturanKullaniciId = SessionUser.kullaniciBilgisi.getKullaniciId();
            cevapTaslagiAl_postModel.tesisKoduId = tesisKoduBilgisi.getTesisKoduId();
            cevapTaslagiAl_postModel.tesisOzellikId = tesisDatabase.SelectTesisOzellikByTesisOzellikId(aktifOzellikId).getTtbisOzellikId();
            cevapTaslagiAl_postModel.aktifMi = true;
            cevapTaslagiAl_postModel.iptalMi = false;
        }

        @Override
        protected ApiResult doInBackground(Void... voids) {

            try{
                ApiResult resultPost = ApiFunctions.DoHttpPost(getApplicationContext(), Enums.FORM_POST_GET_CEVAP_TASLAK_FROM_API_URL, cevapTaslagiAl_postModel);
                if(resultPost.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                    CevapTaslakDTO cevapTaslakDTO = FormFunctions.GetCevapTaslakDTOFromJson(getApplicationContext(), resultPost.jsonObject);

                    if(cevapTaslakDTO == null){
                        return null;
                    }
                    else if(cevapTaslakDTO.cevapTaslakId == -1){
                        GorevDurumuGuncelle_SiniflandirmaAsamasinda();
                        return null;
                    }
                    else if(cevapTaslakDTO.mobildeDuzenlenmeyeAcikMi){
                        IsaretlenenSorulariAta(cevapTaslakDTO.mobildeDuzenlenmekIstenenSoruIdler);
                        return resultPost;
                    }
                    else if(cevapTaslakDTO.mobildeDuzenlenmeyeAcikMi == false){
                        GorevDurumuGuncelle_VerilerGonderildi();
                        return resultPost;
                    }
                }
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getApplicationContext(), ex);
            }

            return null;
        }

        @Override
        protected void onPostExecute(ApiResult apiResult) {
            SayfayiAc();
        }

        public void SayfayiAc(){

            List<KategoriDTO> isaretliKategori = kategoriListesi.stream().filter(a->a.kategoriId == -2).collect(Collectors.toList());
            if(isaretliKategori.size() <= 0){
                List<FormIsaretliSorular> isaretliSoruListesi = soruDatabase.IsaretliSorulariGetir(tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                if(isaretliSoruListesi.size() > 0){
                    KategoriDTO kategoriIsaretliSorular = new KategoriDTO();

                    kategoriIsaretliSorular.kategoriId = -2;
                    kategoriIsaretliSorular.ikon = getResources().getDrawable(R.drawable.icon_kategori_isaretlenen_sorular);
                    kategoriIsaretliSorular.cevaplananSoruSayisi = 0;
                    kategoriIsaretliSorular.kategoriAd = "İşaretlenen Sorular";
                    kategoriIsaretliSorular.puan = 0;
                    kategoriIsaretliSorular.renk = "#2192f7";
                    kategoriIsaretliSorular.toplamSoruSayisi = isaretliSoruListesi.size();
                    kategoriIsaretliSorular.sira = -2;

                    kategoriListesi.add(kategoriIsaretliSorular);

                    isaretlenenSoruListesi = soruDatabase.SorulariGetirBySoruId(isaretliSoruListesi.stream().map(FormIsaretliSorular::getSoruId).collect(Collectors.toList()), formBilgileri.getFormBilgileriId());

                    KategoriListele();
                    KategoriIkonlariListele();
                }
            }

            Collections.sort(kategoriListesi);

            boolean cevaplanmayanlarMiAcilacak = getIntent().getBooleanExtra("cevaplanmayanlarMiAcilacak", false);

            if(cevaplanmayanlarMiAcilacak)
                KategoriyeGoreSoruGetir(kategoriListesi.get(kategoriListesi.size() - 1), true);
            else
                KategoriyeGoreSoruGetir(kategoriListesi.get(0), true);

            Handler handler = new Handler();
            handler.postDelayed(new Runnable(){
                @Override
                public void run(){

                    LoadingEnd();
                    layoutWhileLoading.setVisibility(View.GONE);

                    if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                        InitializeNotButton();

                }
            }, 1000);
        }

        public void IsaretlenenSorulariAta(String mobildeDuzenlecekler){
            String[] isaretlenenSoruIds = mobildeDuzenlecekler.split(",");
            List<FormIsaretliSorular> isaretlenenSorular = new ArrayList<>();
            for(String isaretlenSoruId : isaretlenenSoruIds){
                FormIsaretliSorular formIsaretliSorular = new FormIsaretliSorular();

                formIsaretliSorular.setSoruId(Integer.parseInt(isaretlenSoruId));
                formIsaretliSorular.setKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
                formIsaretliSorular.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());
                formIsaretliSorular.setTesisOzellikId(aktifOzellikId);

                isaretlenenSorular.add(formIsaretliSorular);
            }
            soruDatabase.FormIsaretliSoruEkle(isaretlenenSorular);
        }

    }

    class AktarimaUygunlukKontrolu extends AsyncTask<Void, Void, CevapTaslakDTO>{

        CevapTaslagiAl_PostModel cevapTaslagiAl_postModel = new CevapTaslagiAl_PostModel();

        @Override
        protected void onPreExecute() {
            LoadingStart("Gönderiliyor...");

            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                cevapTaslagiAl_postModel.olusturanKullaniciId = SessionUser.kullaniciBilgisi.getKullaniciId();
            else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
                cevapTaslagiAl_postModel.olusturanSektorTemsilcisiId = SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId();

            cevapTaslagiAl_postModel.tesisKoduId = tesisKoduBilgisi.getTesisKoduId();
            cevapTaslagiAl_postModel.tesisOzellikId = tesisDatabase.SelectTesisOzellikByTesisOzellikId(aktifOzellikId).getTtbisOzellikId();
            cevapTaslagiAl_postModel.aktifMi = true;
            cevapTaslagiAl_postModel.iptalMi = false;
        }

        @Override
        protected CevapTaslakDTO doInBackground(Void... voids) {

            try{
                ApiResult resultPost = ApiFunctions.DoHttpPost(getApplicationContext(), Enums.FORM_POST_GET_CEVAP_TASLAK_FROM_API_URL, cevapTaslagiAl_postModel);
                if(resultPost.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                    CevapTaslakDTO cevapTaslakDTO = FormFunctions.GetCevapTaslakDTOFromJson(getApplicationContext(), resultPost.jsonObject);
                    if(cevapTaslakDTO != null && cevapTaslakDTO.cevapTaslakId == -1){
                        cevapTaslakDTO = new CevapTaslakDTO();
                        cevapTaslakDTO.mobildeDuzenlenmeyeAcikMi = true;
                    }
                    return cevapTaslakDTO;
                }
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getApplicationContext(), ex);
            }

            return null;
        }

        @Override
        protected void onPostExecute(CevapTaslakDTO cevapTaslakDTO) {
            if(cevapTaslakDTO == null){
                LoadingEnd();
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.bir_hata_olustu), ActivitySiniflandirma.this);
            }
            else if(!cevapTaslakDTO.mobildeDuzenlenmeyeAcikMi){
                LoadingEnd();
                if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                    GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, "Verileri Düzenleyebilmek İçin TTBİS Cevap Karşılaştırma Sayfası Üzerinden 'Mobile Dön' İşlemi Yapmanız Gerekmektedir!", ActivitySiniflandirma.this);
                else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
                    GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, "Verileri Düzenlemek İçin Yetkiniz Bulunmamaktadır!", ActivitySiniflandirma.this);
            }
            else{
                new CevaplariGonder().execute(cevapTaslakDTO);
            }

            KontrolSession();
        }

    }

    class CevaplariGonder extends AsyncTask<CevapTaslakDTO, Void, ApiResult>{

        CevapModel cevapModel = new CevapModel();

        @Override
        protected void onPreExecute() {
            cevapModel = CevapModelOlustur();
        }

        @Override
        protected ApiResult doInBackground(CevapTaslakDTO... cevapTaslakDTOs) {

            if(cevapModel == null)
                return null;

            cevapModel.tesis_bilgileri.evrak_hareket_id = cevapTaslakDTOs[0].evrakHareketId;
            ApiResult resultPost = ApiFunctions.DoHttpPost(getApplicationContext(), Enums.FORM_POST_CEVAP, cevapModel);
            return resultPost;
        }

        @Override
        protected void onPostExecute(ApiResult resultPost) {

            if(resultPost == null){
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.bir_hata_olustu), ActivitySiniflandirma.this);
            }
            else if(resultPost.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                LogHelper.WriteLog_Information(getApplicationContext(), "Kullanıcı cevapları web uygulamasına aktardı.");
                AlertDialog alertDialog = GeneralHelper.ShowSnackDialogAndRedirect(Enums.DIALOG_MESSAGE_TYPES.SUCCESS, "Veriler TTBİS Web Platformuna Başarıyla Gönderilmiştir.", ActivitySiniflandirma.this);
                alertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
                    @Override
                    public void onDismiss(DialogInterface dialogInterface) {
                        startActivity(new Intent(ActivitySiniflandirma.this, ActivityMainNavigator.class));
                    }
                });

                List<FormIsaretliSorular> formIsaretliSorular = soruDatabase.IsaretliSorulariGetir(tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
                List<Integer> isaretliSoruIds = formIsaretliSorular.stream().map(FormIsaretliSorular::getSoruId).collect(Collectors.toList());
                soruDatabase.DeleteFormIsaretliSorular(isaretliSoruIds);

                GorevDurumuGuncelle_VerilerGonderildi();
            }
            else{
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.bir_hata_olustu), ActivitySiniflandirma.this);
            }

            LoadingEnd();
            KontrolSession();
        }

    }

    class AktarimOncesiTesisVerileriniSenkronizeEt extends AsyncTask<CevapTaslakDTO, Void, CevapTaslakDTO>{

        @Override
        protected void onPreExecute() {

        }

        @Override
        protected CevapTaslakDTO doInBackground(CevapTaslakDTO... cevapTaslakDTOS){
            try{
                List<NameValuePair> params = new ArrayList<>();
                params.add(new BasicNameValuePair("otelId", String.valueOf(tesisBilgisi.getTesisId())));
                ApiResult apiResult = ApiFunctions.DoHttpGet(getApplicationContext(), Enums.OTEL_GET_TESIS_BILGILERI_URL, params);

                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){
                    Tesis tesisYeniBilgiler = TesisFunctions.GetTesisFromJson(getApplicationContext(), apiResult.jsonObject);

                    TesisVeTesisUygulamaVerileriniGuncelle(tesisYeniBilgiler);
                    TesisRuhsatBilgileriniGuncelle(apiResult.jsonObject);
                    TesisBelgeSahipleriniGuncelle(apiResult.jsonObject);
                    TesisMalSahipleriniGuncelle(apiResult.jsonObject);
                    TesisOzellikKapasiteEkOzellikBilgileriniGuncelle(apiResult.jsonObject);
                }

                return cevapTaslakDTOS[0];
            }
            catch (Exception ex){
                return cevapTaslakDTOS[0];
            }
        }

        @Override
        protected void onPostExecute(CevapTaslakDTO cevapTaslakDTO) {
            new CevaplariGonder().execute(cevapTaslakDTO);
        }

        private void TesisVeTesisUygulamaVerileriniGuncelle(Tesis tesisYeniBilgiler){
            try{
                //region Tesis ve Tesis Uygulama Verileri Tablosunun Güncellenmesi

                TesisUygulamaVerileri mevcutTesisBilgileriUygulamada = tesisDatabase.TesisUygulamaVerileriGetir(tesisBilgisi.getTesisId());

                if((!StringHelper.DegerlerAyniMi(tesisBilgisi.getTesisAdi(), tesisYeniBilgiler.getTesisAdi()))
                        && (StringHelper.DegerlerAyniMi(tesisBilgisi.getTesisAdi(), mevcutTesisBilgileriUygulamada.getTesisAdi()))){
                    mevcutTesisBilgileriUygulamada.setTesisAdi(tesisYeniBilgiler.getTesisAdi());
                }

                if((!StringHelper.DegerlerAyniMi(tesisBilgisi.getAdres(), tesisYeniBilgiler.getAdres()))
                        && (StringHelper.DegerlerAyniMi(tesisBilgisi.getAdres(), mevcutTesisBilgileriUygulamada.getAdres()))){
                    mevcutTesisBilgileriUygulamada.setAdres(tesisYeniBilgiler.getAdres());
                }

                if((!StringHelper.DegerlerAyniMi(tesisBilgisi.getIlAdi(), tesisYeniBilgiler.getIlAdi()))
                        && (StringHelper.DegerlerAyniMi(tesisBilgisi.getIlAdi(), mevcutTesisBilgileriUygulamada.getIlAdi()))){
                    mevcutTesisBilgileriUygulamada.setIlAdi(tesisYeniBilgiler.getIlAdi());
                }

                if((!StringHelper.DegerlerAyniMi(tesisBilgisi.getIlKodu(), tesisYeniBilgiler.getIlKodu()))
                        && (StringHelper.DegerlerAyniMi(tesisBilgisi.getIlKodu(), mevcutTesisBilgileriUygulamada.getIlKodu()))){
                    mevcutTesisBilgileriUygulamada.setIlKodu(tesisYeniBilgiler.getIlKodu());
                }

                if((!StringHelper.DegerlerAyniMi(tesisBilgisi.getIlceAdi(), tesisYeniBilgiler.getIlceAdi()))
                        && (StringHelper.DegerlerAyniMi(tesisBilgisi.getIlceAdi(), mevcutTesisBilgileriUygulamada.getIlceAdi()))){
                    mevcutTesisBilgileriUygulamada.setIlceAdi(tesisYeniBilgiler.getIlceAdi());
                }

                if((!StringHelper.DegerlerAyniMi(tesisBilgisi.getIlceKodu(), tesisYeniBilgiler.getIlceKodu()))
                        && (StringHelper.DegerlerAyniMi(tesisBilgisi.getIlceKodu(), mevcutTesisBilgileriUygulamada.getIlceKodu()))){
                    mevcutTesisBilgileriUygulamada.setIlceKodu(tesisYeniBilgiler.getIlceKodu());
                }

                if((!StringHelper.DegerlerAyniMi(tesisBilgisi.getTesisIsletmeci(), tesisYeniBilgiler.getTesisIsletmeci()))
                        && (StringHelper.DegerlerAyniMi(tesisBilgisi.getTesisIsletmeci(), mevcutTesisBilgileriUygulamada.getTesisIsletmeci()))){
                    mevcutTesisBilgileriUygulamada.setTesisIsletmeci(tesisYeniBilgiler.getTesisIsletmeci());
                }

                if((!StringHelper.DegerlerAyniMi(tesisBilgisi.getEnlem(), tesisYeniBilgiler.getEnlem()))
                        && (StringHelper.DegerlerAyniMi(tesisBilgisi.getEnlem(), mevcutTesisBilgileriUygulamada.getEnlem()))){
                    mevcutTesisBilgileriUygulamada.setEnlem(tesisYeniBilgiler.getEnlem());
                }

                if((!StringHelper.DegerlerAyniMi(tesisBilgisi.getBoylam(), tesisYeniBilgiler.getBoylam()))
                        && (StringHelper.DegerlerAyniMi(tesisBilgisi.getBoylam(), mevcutTesisBilgileriUygulamada.getBoylam()))){
                    mevcutTesisBilgileriUygulamada.setBoylam(tesisYeniBilgiler.getBoylam());
                }

                if(tesisBilgisi.getDosyaTurId() != tesisYeniBilgiler.getDosyaTurId()
                        && tesisBilgisi.getDosyaTurId() == mevcutTesisBilgileriUygulamada.getDosyaTurId()){
                    mevcutTesisBilgileriUygulamada.setDosyaTurId(tesisYeniBilgiler.getDosyaTurId());
                }

                if(tesisBilgisi.getSureYil() != tesisYeniBilgiler.getSureYil()
                        && tesisBilgisi.getSureYil() == mevcutTesisBilgileriUygulamada.getSureYil()){
                    mevcutTesisBilgileriUygulamada.setSureYil(tesisYeniBilgiler.getSureYil());
                }

                tesisDatabase.TesisUygulamaBilgileriGuncelle(mevcutTesisBilgileriUygulamada);
                tesisDatabase.TesisBelgeBilgileriGuncelle(tesisYeniBilgiler);
                tesisBilgisi = tesisYeniBilgiler;

                //endregion
            }
            catch (Exception ex){

            }
        }

        private void TesisRuhsatBilgileriniGuncelle(JSONObject jsonObject){
            try{
                List<TesisRuhsatBilgileri> tesisRuhsatBilgileriYeni = TesisFunctions.GetRuhsatBilgileriListFromJson(getApplicationContext(), jsonObject);
                tesisDatabase.TesisRuhsatBilgisiSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
                tesisDatabase.TesisRuhsatBilgisiSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                tesisDatabase.TesisRuhsatBilgileriEkle(tesisRuhsatBilgileriYeni);

                for(TesisRuhsatBilgileri tesisRuhsatBilgileri : tesisRuhsatBilgileriYeni){
                    tesisRuhsatBilgileri.setTesisRuhsatBilgileriId(0);
                    tesisRuhsatBilgileri.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                    tesisDatabase.TesisRuhsatBilgileriEkle(tesisRuhsatBilgileri);
                }
            }
            catch (Exception ex){

            }
        }

        private void TesisBelgeSahipleriniGuncelle(JSONObject jsonObject){
            try{
                List<TesisBelgeSahibi> tesisBelgeSahipleriYeni = TesisFunctions.GetTesisBelgeSahibiListFromJson(getApplicationContext(), jsonObject);
                tesisDatabase.TesisBelgeSahibiSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
                tesisDatabase.TesisBelgeSahibiSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                tesisDatabase.TesisBelgeSahibiEkle(tesisBelgeSahipleriYeni);

                for(TesisBelgeSahibi tesisBelgeSahibi : tesisBelgeSahipleriYeni){
                    tesisBelgeSahibi.setTesisBelgeSahibiId(0);
                    tesisBelgeSahibi.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                    tesisDatabase.TesisBelgeSahibiEkle(tesisBelgeSahibi);
                }
            }
            catch (Exception ex){

            }
        }

        private void TesisMalSahipleriniGuncelle(JSONObject jsonObject){
            try{
                List<TesisMalSahibi> tesisMalSahipleriYeni = TesisFunctions.GetMalSahibiListFromJson(getApplicationContext(), jsonObject);
                tesisDatabase.TesisMalSahibiSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
                tesisDatabase.TesisMalSahibiSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                tesisDatabase.TesisMalSahibiEkle(tesisMalSahipleriYeni);

                for(TesisMalSahibi tesisMalSahibi : tesisMalSahipleriYeni){
                    tesisMalSahibi.setTesisMalSahibiId(0);
                    tesisMalSahibi.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                    tesisDatabase.TesisMalSahibiEkle(tesisMalSahibi);
                }
            }
            catch (Exception ex){

            }
        }

        private void TesisOzellikKapasiteEkOzellikBilgileriniGuncelle(JSONObject jsonObject){
            try{

                List<TesisOzellik> belgedeOzellikVerileri = tesisDatabase.GetTesisOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
                List<TesisOzellik> uygulamadaOzellikVerileri = tesisDatabase.GetTesisOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);

                List<TesisOzellik> tesisOzellikleriYeni = TesisFunctions.GetTesisOzellikListFromJson(getApplicationContext(), jsonObject);
                List<TesisKapasite> tesisKapasiteBilgileriYeni = TesisFunctions.GetTesisKapasiteListFromJson(getApplicationContext(), jsonObject);
                List<TesisEkOzellik> tesisEkOzellikleriYeni = TesisFunctions.GetEkOzellikListFromJson(getApplicationContext(), jsonObject);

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

                        if(tesisOzellikEski.getTesisOzellikId() == aktifOzellikId)
                            aktifOzellikId = eklenenOzellikId;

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
                        soruDatabase.UpdateCevapSenkronizasyonSonrasi(tesisKoduBilgisi.getTesisKoduId(), tesisOzellikEski.getTesisOzellikId(), eklenenOzellikId);

                        //endregion

                    }

                }
            }
            catch (Exception ex){

            }
        }
    }

    public CevapModel CevapModelOlustur(){
        UygulamaVerilerineGoreTesisSinifiniGuncelle();

        CevapModel cevapModel = new CevapModel();
        cevapModel.tesis_bilgileri = TesisBilgileriModelOlustur();
        cevapModel.tesis_form_cevap_bilgileri = TesisFormCevapBilgileriModelOlustur();

        if(cevapModel.tesis_bilgileri == null || cevapModel.tesis_form_cevap_bilgileri == null)
            return null;

        return cevapModel;
    }

    private void UygulamaVerilerineGoreTesisSinifiniGuncelle() {

        try{
            TesisOzellik tesisOzellikBilgisi = tesisDatabase.SelectTesisOzellikByTesisOzellikId(aktifOzellikId);
            int alinanToplamPuan = soruDatabase.ToplamAlinanPuaniGetir(formBilgileri.getFormBilgileriId(), tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
            List<SinifPuanIliski> denkGelenSinifListesi = sinifPuanIliskiListesi.stream().filter(a-> a.getSinifId() > 0 && a.getMinPuan() <= alinanToplamPuan).collect(Collectors.toList());
            denkGelenSinifListesi.sort(Comparator.comparing(SinifPuanIliski::getMinPuan));

            if(denkGelenSinifListesi.size() > 0){
                SinifPuanIliski denkGelenSinif = denkGelenSinifListesi.get(denkGelenSinifListesi.size() - 1);
                if(denkGelenSinif != null){
                    tesisOzellikBilgisi.setSinifId(denkGelenSinif.getSinifId());
                    tesisDatabase.TesisOzellikGuncelle(tesisOzellikBilgisi);
                }
            }
        }
        catch (Exception ex){

        }

    }

    public TesisBilgileriModel TesisBilgileriModelOlustur(){

        try{
            TesisBilgileriModel tesisBilgileriModel = new TesisBilgileriModel();

            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
                tesisBilgileriModel.tesis_kodu_id = tesisKoduBilgisi.getTesisKoduId();
                //tesisBilgileriModel.tesis_kodu_id = 1;
                tesisBilgileriModel.gorev_yazisi_id = tesisKoduBilgisi.getGorevYazisiEvrakId();
                tesisBilgileriModel.gorev_onayi_id = tesisDatabase.SelectTesisKoduKullaniciIliski(tesisKoduBilgisi.getTesisKoduId(), SessionUser.kullaniciBilgisi.getKullaniciId()).getGorevOnayiEvrakId();
                tesisBilgileriModel.siniflandirma_tarihi = DateHelper.GetISODateForJson(dateSiniflandirma);
                tesisBilgileriModel.tesis_kunye_bilgileri_belgede = AktarimIcinTesisKunyeVerileriAl(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
                tesisBilgileriModel.tesis_kunye_bilgileri_uygulamada = AktarimIcinTesisKunyeVerileriAl(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                tesisBilgileriModel.tesis_alt_isletmeci = AktarimIcinTesisAltIsletmeciVerileriAl();
                tesisBilgileriModel.tesis_belge_sahibi = AktarimIcinTesisBelgeSahibiVerileriAl();
                tesisBilgileriModel.tesis_ek_ozellik = AktarimIcinTesisEkOzellikVerileriAl();
                tesisBilgileriModel.tesis_mal_sahibi = AktarimIcinTesisMalSahibiVerileriAl();
                tesisBilgileriModel.tesis_ozellik = AktarimIcinTesisOzellikVerileriAl();
                tesisBilgileriModel.tesis_ruhsat_bilgileri = AktarimIcinTesisRuhsatBilgisiVerileriAl();
                tesisBilgileriModel.sektor_temsilcisi_id = 0;
                tesisBilgileriModel.kullanici_id = SessionUser.kullaniciBilgisi.getKullaniciId();
                tesisBilgileriModel.tesis_ozellik_id_belgede = tesisDatabase.SelectTesisOzellikByTesisOzellikId(aktifOzellikId).getTtbisOzellikId();
                tesisBilgileriModel.tesis_ozellik_id_uygulamada = aktifOzellikId;
            }
            else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
                tesisBilgileriModel.tesis_kodu_id = tesisKoduBilgisi.getTesisKoduId();
                //tesisBilgileriModel.tesis_kodu_id = 1;
                tesisBilgileriModel.gorev_yazisi_id = 0;
                tesisBilgileriModel.gorev_onayi_id = 0;
                tesisBilgileriModel.siniflandirma_tarihi = DateHelper.GetISODateForJson(dateSiniflandirma);
                tesisBilgileriModel.tesis_kunye_bilgileri_belgede = AktarimIcinTesisKunyeVerileriAl(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
                tesisBilgileriModel.tesis_kunye_bilgileri_uygulamada = AktarimIcinTesisKunyeVerileriAl(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                tesisBilgileriModel.tesis_alt_isletmeci = new ArrayList<>();
                tesisBilgileriModel.tesis_belge_sahibi = new ArrayList<>();
                tesisBilgileriModel.tesis_ek_ozellik = new ArrayList<>();
                tesisBilgileriModel.tesis_mal_sahibi = new ArrayList<>();
                tesisBilgileriModel.tesis_ozellik = new ArrayList<>();
                tesisBilgileriModel.tesis_ruhsat_bilgileri = new ArrayList<>();
                tesisBilgileriModel.sektor_temsilcisi_id = SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId();
                tesisBilgileriModel.kullanici_id = 0;
                tesisBilgileriModel.tesis_ozellik_id_belgede = tesisDatabase.SelectTesisOzellikByTesisOzellikId(aktifOzellikId).getTtbisOzellikId();
                tesisBilgileriModel.tesis_ozellik_id_uygulamada = aktifOzellikId;
            }

            return tesisBilgileriModel;
        }
        catch (Exception ex){
            return null;
        }

    }

    public TesisKunyeBilgileriModel AktarimIcinTesisKunyeVerileriAl(int degisiklikTurId){

        try{

            if(degisiklikTurId == Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE){
                TesisKunyeBilgileriModel tesisKunyeBilgileriModel = new TesisKunyeBilgileriModel();

                if(tesisBilgisi != null) {
                    tesisKunyeBilgileriModel.tesis_uygulama_bilgileri_id = 0;
                    tesisKunyeBilgileriModel.tesis_id = tesisBilgisi.getTesisId();
                    tesisKunyeBilgileriModel.dosya_tur_id = tesisBilgisi.getDosyaTurId();
                    tesisKunyeBilgileriModel.sure_yil = tesisBilgisi.getSureYil();
                    tesisKunyeBilgileriModel.tesis_adi = tesisBilgisi.getTesisAdi();
                    tesisKunyeBilgileriModel.tesis_isletmeci = tesisBilgisi.getTesisIsletmeci();
                    tesisKunyeBilgileriModel.il_kodu = tesisBilgisi.getIlKodu();
                    tesisKunyeBilgileriModel.il_adi = tesisBilgisi.getIlAdi();
                    tesisKunyeBilgileriModel.ilce_kodu = tesisBilgisi.getIlceKodu();
                    tesisKunyeBilgileriModel.ilce_adi = tesisBilgisi.getIlceAdi();
                    tesisKunyeBilgileriModel.adres = tesisBilgisi.getAdres();
                    tesisKunyeBilgileriModel.enlem = tesisBilgisi.getEnlem();
                    tesisKunyeBilgileriModel.boylam = tesisBilgisi.getBoylam();
                    tesisKunyeBilgileriModel.belge_no = tesisBilgisi.getBelgeNo();
                }

                return tesisKunyeBilgileriModel;
            }
            else if(degisiklikTurId == Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA){
                TesisUygulamaVerileri tesisUygulamaVerileri = tesisDatabase.TesisUygulamaVerileriGetir(tesisBilgisi.getTesisId());
                TesisKunyeBilgileriModel tesisKunyeBilgileriModel = new TesisKunyeBilgileriModel();

                if(tesisUygulamaVerileri != null) {

                    tesisKunyeBilgileriModel.tesis_uygulama_bilgileri_id = tesisUygulamaVerileri.getTesisUygulamaVerileriId();
                    tesisKunyeBilgileriModel.tesis_id = tesisUygulamaVerileri.getTesisId();
                    tesisKunyeBilgileriModel.belge_no = tesisBilgisi.getBelgeNo();

                    tesisKunyeBilgileriModel.dosya_tur_id = 0;
                    tesisKunyeBilgileriModel.sure_yil = 0;
                    tesisKunyeBilgileriModel.tesis_adi = "";
                    tesisKunyeBilgileriModel.tesis_isletmeci = "";
                    tesisKunyeBilgileriModel.il_kodu = "";
                    tesisKunyeBilgileriModel.il_adi = "";
                    tesisKunyeBilgileriModel.ilce_kodu = "";
                    tesisKunyeBilgileriModel.ilce_adi = "";
                    tesisKunyeBilgileriModel.adres = "";
                    tesisKunyeBilgileriModel.enlem = "";
                    tesisKunyeBilgileriModel.boylam = "";

                    if(tesisUygulamaVerileri.getDosyaTurId() != tesisBilgisi.getDosyaTurId())
                        tesisKunyeBilgileriModel.dosya_tur_id = tesisUygulamaVerileri.getDosyaTurId();

                    if(tesisUygulamaVerileri.getSureYil() != tesisBilgisi.getSureYil())
                        tesisKunyeBilgileriModel.sure_yil = tesisUygulamaVerileri.getSureYil();

                    if(!StringHelper.DegerlerAyniMi(tesisUygulamaVerileri.getTesisAdi(), tesisBilgisi.getTesisAdi()))
                        tesisKunyeBilgileriModel.tesis_adi = tesisUygulamaVerileri.getTesisAdi();

                    if(!StringHelper.DegerlerAyniMi(tesisUygulamaVerileri.getTesisIsletmeci(), tesisBilgisi.getTesisIsletmeci()))
                        tesisKunyeBilgileriModel.tesis_isletmeci = tesisUygulamaVerileri.getTesisIsletmeci();

                    if(!StringHelper.DegerlerAyniMi(tesisUygulamaVerileri.getIlKodu(), tesisBilgisi.getIlKodu()))
                        tesisKunyeBilgileriModel.il_kodu = tesisUygulamaVerileri.getIlKodu();

                    if(!StringHelper.DegerlerAyniMi(tesisUygulamaVerileri.getIlAdi(), tesisBilgisi.getIlAdi()))
                        tesisKunyeBilgileriModel.il_adi = tesisUygulamaVerileri.getIlAdi();

                    if(!StringHelper.DegerlerAyniMi(tesisUygulamaVerileri.getIlceKodu(), tesisBilgisi.getIlceKodu()))
                        tesisKunyeBilgileriModel.ilce_kodu = tesisUygulamaVerileri.getIlceKodu();

                    if(!StringHelper.DegerlerAyniMi(tesisUygulamaVerileri.getIlceAdi(), tesisBilgisi.getIlceAdi()))
                        tesisKunyeBilgileriModel.ilce_adi = tesisUygulamaVerileri.getIlceAdi();

                    if(!StringHelper.DegerlerAyniMi(tesisUygulamaVerileri.getAdres(), tesisBilgisi.getAdres()))
                        tesisKunyeBilgileriModel.adres = tesisUygulamaVerileri.getAdres();

                    if(!StringHelper.DegerlerAyniMi(tesisUygulamaVerileri.getEnlem(), tesisBilgisi.getEnlem()))
                        tesisKunyeBilgileriModel.enlem = tesisUygulamaVerileri.getEnlem();

                    if(!StringHelper.DegerlerAyniMi(tesisUygulamaVerileri.getBoylam(), tesisBilgisi.getBoylam()))
                        tesisKunyeBilgileriModel.boylam = tesisUygulamaVerileri.getBoylam();

                }

                return tesisKunyeBilgileriModel;
            }

            return new TesisKunyeBilgileriModel();
        }
        catch (Exception ex){
            return new TesisKunyeBilgileriModel();
        }

    }

    public List<TesisAltIsletici> AktarimIcinTesisAltIsletmeciVerileriAl(){
        return new ArrayList<>();
    }

    public List<TesisEkOzellik> AktarimIcinTesisEkOzellikVerileriAl(){
        return new ArrayList<>();
    }

    public List<BelgeSahibiModel> AktarimIcinTesisBelgeSahibiVerileriAl(){

        try{
            List<TesisBelgeSahibi> uygulamaVerileri = tesisDatabase.GetBelgeSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
            List<BelgeSahibiModel> aktarilacakModel = new ArrayList<>();
            for(TesisBelgeSahibi uygulamaVerisi : uygulamaVerileri){

                BelgeSahibiModel dataModel = new BelgeSahibiModel();

                dataModel.TesisBelgeSahibiId = uygulamaVerisi.getTesisBelgeSahibiId();
                dataModel.TesisId = uygulamaVerisi.getTesisId();
                dataModel.BelgeSahibi = uygulamaVerisi.getBelgeSahibiAdi();
                dataModel.BelgeSahibiTcNo = uygulamaVerisi.getBelgeSahibiTc();
                dataModel.VergiNo = uygulamaVerisi.getBelgeSahibiVkn();
                dataModel.VergiDairesi = uygulamaVerisi.getVergiDairesi();
                dataModel.Telefon = "";
                dataModel.KunyeBilgisiDegisiklikTalepTurId = uygulamaVerisi.getDegisiklikTurId();
                dataModel.AktifMi = true;
                dataModel.IptalMi = false;
                dataModel.OlusturanKullaniciId = 0;
                dataModel.OlusturulmaTarihi = DateHelper.GetISODateForJson(new Date());
                dataModel.SatirEnSonDegisiklikTarihi = DateHelper.GetISODateForJson(new Date());

                aktarilacakModel.add(dataModel);
            }

            return aktarilacakModel;
        }
        catch (Exception ex){
            return null;
        }

    }

    public List<MalSahibiModel> AktarimIcinTesisMalSahibiVerileriAl(){

        try{
            List<TesisMalSahibi> uygulamaVerileri = tesisDatabase.GetMalSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
            List<MalSahibiModel> aktarilacakModel = new ArrayList<>();
            for(TesisMalSahibi uygulamaVerisi : uygulamaVerileri){

                MalSahibiModel dataModel = new MalSahibiModel();

                dataModel.TesisMalSahibiId = uygulamaVerisi.getTesisMalSahibiId();
                dataModel.TesisId = uygulamaVerisi.getTesisId();
                dataModel.MalSahibi = uygulamaVerisi.getMalSahibiAdi();
                dataModel.KunyeBilgisiDegisiklikTalepTurId = uygulamaVerisi.getDegisiklikTurId();
                dataModel.AktifMi = true;
                dataModel.IptalMi = false;
                dataModel.OlusturanKullaniciId = 0;
                dataModel.OlusturulmaTarihi = DateHelper.GetISODateForJson(new Date());
                dataModel.SatirEnSonDegisiklikTarihi = DateHelper.GetISODateForJson(new Date());

                aktarilacakModel.add(dataModel);
            }

            return aktarilacakModel;
        }
        catch (Exception ex){
            return null;
        }

    }

    public List<OzellikModel> AktarimIcinTesisOzellikVerileriAl(){

        try{
            List<TesisOzellik> uygulamaVerileri = tesisDatabase.GetTesisOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
            List<OzellikModel> aktarilacakModel = new ArrayList<>();
            for(TesisOzellik uygulamaVerisi : uygulamaVerileri){

                OzellikModel dataModel = new OzellikModel();

                dataModel.TesisOzellikId = uygulamaVerisi.getTesisOzellikId();
                dataModel.TesisId = uygulamaVerisi.getTesisId();
                dataModel.TesisTurId = uygulamaVerisi.getTurId();
                dataModel.TesisAltTurId = uygulamaVerisi.getAltTurId();
                dataModel.TesisSinifId = uygulamaVerisi.getSinifId();
                dataModel.Kapasite = "";
                dataModel.KunyeBilgisiDegisiklikTalepTurId = uygulamaVerisi.getDegisiklikTurId();
                dataModel.AktifMi = true;
                dataModel.IptalMi = false;
                dataModel.OlusturanKullaniciId = 0;
                dataModel.OlusturulmaTarihi = DateHelper.GetISODateForJson(new Date());
                dataModel.SatirEnSonDegisiklikTarihi = DateHelper.GetISODateForJson(new Date());

                aktarilacakModel.add(dataModel);
            }

            return aktarilacakModel;
        }
        catch (Exception ex){
            return null;
        }

    }

    public List<RuhsatBilgileriModel> AktarimIcinTesisRuhsatBilgisiVerileriAl(){

        try{
            List<TesisRuhsatBilgileri> uygulamaVerileri = tesisDatabase.GetRuhsatBilgileriListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
            List<RuhsatBilgileriModel> aktarilacakModel = new ArrayList<>();
            for(TesisRuhsatBilgileri uygulamaVerisi : uygulamaVerileri){

                RuhsatBilgileriModel dataModel = new RuhsatBilgileriModel();

                dataModel.TesisRuhsatBilgileriId = uygulamaVerisi.getTesisRuhsatBilgileriId();
                dataModel.TesisId = uygulamaVerisi.getTesisId();
                dataModel.TesisAda = uygulamaVerisi.getAda();
                dataModel.TesisPafta = uygulamaVerisi.getPafta();
                dataModel.TesisParsel = uygulamaVerisi.getParsel();
                dataModel.KunyeBilgisiDegisiklikTalepTurId = uygulamaVerisi.getDegisiklikTurId();
                dataModel.AktifMi = true;
                dataModel.IptalMi = false;
                dataModel.OlusturanKullaniciId = 0;
                dataModel.OlusturulmaTarihi = DateHelper.GetISODateForJson(new Date());
                dataModel.SatirEnSonDegisiklikTarihi = DateHelper.GetISODateForJson(new Date());

                aktarilacakModel.add(dataModel);
            }

            return aktarilacakModel;
        }
        catch (Exception ex){
            return null;
        }

    }

    public List<TesisFormCevapBilgileriModel> TesisFormCevapBilgileriModelOlustur(){

        try{
            List<TesisFormCevapBilgileriModel> tesisFormCevapBilgileriModel = new ArrayList<>();
            List<CevapDTO> kullaniciyaAitCevaplar = soruDatabase.KullaniciyaAitCevaplariGetir(tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);

            String aktifOzellikString =  StringHelper.TesisOzellikStringAl(tesisDatabase.SelectTesisOzellikByTesisOzellikId(aktifOzellikId), getApplicationContext());
            int ttbisOzellikId = tesisDatabase.SelectTesisOzellikByTesisOzellikId(aktifOzellikId).getTtbisOzellikId();
            TesisOzellik ttbisOzellikSatiri = tesisDatabase.SelectTesisOzellikByTtbisOzellikId(ttbisOzellikId);
            String belgeOzellikString = StringHelper.TesisOzellikStringAl(ttbisOzellikSatiri, getApplicationContext());

            String unvanBilgisi = "";
            int olusturanKullaniciId = 0;
            int olusturanSektorTemsilcisiId = 0;
            String kullaniciAdSoyad = "";
            String sektorTemsilcisiAdSoyad = "";

            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR){
                unvanBilgisi = kodAlanlariDatabase.GetKodAlanlariById(SessionUser.kullaniciBilgisi.getUnvanId()).getKodAlanlariAd();
                olusturanKullaniciId = SessionUser.kullaniciBilgisi.getKullaniciId();
                kullaniciAdSoyad = SessionUser.kullaniciBilgisi.getAd() + " " + SessionUser.kullaniciBilgisi.getSoyad();
                if(!kapasitelerAktarilacakMi)
                    kullaniciyaAitCevaplar = kullaniciyaAitCevaplar.stream().filter(a->a.soruTipiId != Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE).collect(Collectors.toList());
            }
            else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
                unvanBilgisi = "Sektör Temsilcisi";
                olusturanSektorTemsilcisiId = SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId();
                sektorTemsilcisiAdSoyad = SessionUser.sektorTemsilcisiBilgisi.getAd() + " " + SessionUser.sektorTemsilcisiBilgisi.getSoyad();
                kullaniciyaAitCevaplar = kullaniciyaAitCevaplar.stream().filter(a->a.soruTipiId != Enums.KOD_ALANLARI_SORU_TIPI_KAPASITE).collect(Collectors.toList());
            }

            for(CevapDTO cevap : kullaniciyaAitCevaplar){

                TesisFormCevapBilgileriModel modelCevap = new TesisFormCevapBilgileriModel();
                List<String> resimler = CevabaAitFotograflariAl(cevap);

                modelCevap.soru_id = cevap.soruId;
                modelCevap.soru = cevap.soruIcerik;
                modelCevap.cevap_degeri = cevap.cevapDegeri;
                modelCevap.aciklama = cevap.getAciklama();
                modelCevap.sektor_temsilcisi_id = olusturanSektorTemsilcisiId;
                modelCevap.sektor_temsilcisi = sektorTemsilcisiAdSoyad;
                modelCevap.kullanici_id = olusturanKullaniciId;
                modelCevap.kullanici = kullaniciAdSoyad;
                modelCevap.kategori_id = cevap.kategoriId;
                modelCevap.kategori = cevap.kategoriAdi;
                modelCevap.asgari_puan = cevap.asgariPuan;
                modelCevap.azami_puan = cevap.azamiPuan;
                modelCevap.artis_puan = cevap.artisPuan;
                modelCevap.kapasite_id = cevap.kapasiteId;
                modelCevap.kapasite = cevap.getKapasiteAdi();
                modelCevap.kapasite_alt_tur_id = 0;
                modelCevap.kapasite_alt_tur = "";
                modelCevap.tesis_ozellik_id_uygulamada = aktifOzellikId;
                modelCevap.tesis_ozellik_uygulamada = aktifOzellikString;
                modelCevap.tesis_ozellik_id_belgede = ttbisOzellikId;
                modelCevap.tesis_ozellik_belgede = belgeOzellikString;
                modelCevap.cevap_aktarilmis_kullanici_id = 0;
                modelCevap.resimler = resimler;
                modelCevap.stajyer = 0;
                modelCevap.teblig_no = cevap.tebligNo;
                modelCevap.unvan = unvanBilgisi;
                modelCevap.soru_sira_no = cevap.siraNo;

                if(cevap.kapasiteId > 0){
                    modelCevap.kapasite_bilgileri = CevabaAitKapasiteListesiniGetir(cevap);
                    if(modelCevap.kapasite_bilgileri != null && modelCevap.kapasite_bilgileri.size() > 0){
                        KodAlanlari kapasiteKodAlani = kodAlanlariDatabase.GetKodAlanlariById(cevap.kapasiteId);
                        modelCevap.kapasite_alt_tur_id = kapasiteKodAlani.getKodAlanlariParentId();
                        modelCevap.kapasite_alt_tur = kodAlanlariDatabase.GetKodAlanlariById(kapasiteKodAlani.getKodAlanlariParentId()).getKodAlanlariAd();
                        tesisFormCevapBilgileriModel.add(modelCevap);
                    }
                }
                else{
                    tesisFormCevapBilgileriModel.add(modelCevap);
                }

            }

            return tesisFormCevapBilgileriModel;
        }
        catch (Exception ex){
            return null;
        }

    }

    public List<String> CevabaAitFotograflariAl(CevapDTO cevap){

        List<CevapFotografIliski> fotografListesi = soruDatabase.GetFotografByCevapId(cevap.cevapId);
        List<String> base64Fotograflar = new ArrayList<>();

        for(CevapFotografIliski fotograf : fotografListesi){

            try{
                String folder = getApplicationContext().getFilesDir() + File.separator + Enums.FOTOGRAF_FILE_PATH;
                File subFolder = new File(folder);
                File fotografFile = new File(subFolder, fotograf.getDosyaYolu());
                FileInputStream outputStream = new FileInputStream(fotografFile);
                byte[] bytes = new byte[(int) fotografFile.length()];
                outputStream.read(bytes);
                outputStream.close();
                String base64File = Base64.getEncoder().encodeToString(bytes);
                base64Fotograflar.add(base64File);
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getApplicationContext(), ex);
            }

        }

        return base64Fotograflar;

    }

    public List<TesisKapasiteBilgileriModel> CevabaAitKapasiteListesiniGetir(CevapDTO cevap){

        if(cevap.kapasiteId == 0)
            return new ArrayList<>();

        List<TesisKapasiteBilgileriModel> tesisKapasiteBilgileriModel = new ArrayList<>();
        List<KapasiteDTO> uygulamadakiKapasiteBilgileri = tesisDatabase.GetKapasiteDTOByTesisIdByOzellikId(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA, aktifOzellikId);
        List<KapasiteDTO> soruyaAitKapasiteBilgileri = uygulamadakiKapasiteBilgileri.stream().filter(k->k.KapasiteBirimiId == cevap.kapasiteId).collect(Collectors.toList());

        for(KapasiteDTO tesisKapasite : soruyaAitKapasiteBilgileri){
            TesisKapasiteBilgileriModel kapasiteModel = new TesisKapasiteBilgileriModel();

            kapasiteModel.deger1 = tesisKapasite.Deger1;
            kapasiteModel.kapasite_olcu_birimi_id1 = tesisKapasite.BirimId1;
            kapasiteModel.kapasite_olcu_birimi1 = ((tesisKapasite.Birim1 == null) ? "" : tesisKapasite.Birim1);
            kapasiteModel.deger2 = tesisKapasite.Deger2;
            kapasiteModel.kapasite_olcu_birimi_id2 = tesisKapasite.BirimId2;
            kapasiteModel.kapasite_olcu_birimi2 = ((tesisKapasite.Birim2 == null) ? "" : tesisKapasite.Birim2);
            kapasiteModel.deger3 = tesisKapasite.Deger3;
            kapasiteModel.kapasite_olcu_birimi_id3 = tesisKapasite.BirimId3;
            kapasiteModel.kapasite_olcu_birimi3 = ((tesisKapasite.Birim3 == null) ? "" : tesisKapasite.Birim3);
            kapasiteModel.cevap_deger = cevap.cevapDegeri;
            kapasiteModel.kapasite_kismi_durum_id = tesisKapasite.DurumId;
            kapasiteModel.kapasite_kismi_durum = ((tesisKapasite.Durum == null) ? "" : tesisKapasite.Durum);

            tesisKapasiteBilgileriModel.add(kapasiteModel);
        }

        return tesisKapasiteBilgileriModel;
    }

    public boolean GenerateDummyCevap(){
        List<CevapDTO> cevapDTOList = soruDatabase.KullaniciyaAitCevaplariGetir(tesisKoduBilgisi.getTesisKoduId(), aktifOzellikId);
        cevapDTOList = cevapDTOList.stream().filter(a->a.soruTipiId == Enums.KOD_ALANLARI_SORU_TIPI_COKTAN_SECMELI).collect(Collectors.toList());
        if(cevapDTOList.size() > 0)
            return true;

        int cevaplanmayanSoruSayisi = 0;

        List<Soru> soruListesi = soruDatabase.SorulariGetirByKelime("puan", formBilgileri.getFormBilgileriId());
        for(int i=0; i<soruListesi.size(); i++){

            Random rnCevaplanacakMi = new Random();
            int rnCevaplanacakMiDeger = rnCevaplanacakMi.nextInt(8);
            if(rnCevaplanacakMiDeger == 3 && cevaplanmayanSoruSayisi < 20)
                continue;

            Soru soru = soruListesi.get(i);
            List<Integer> alinabilecekDegerler = new ArrayList<>();

            int maxDeger, minDeger, artisMiktari;
            maxDeger = soru.getMaxDeger();
            minDeger = soru.getMinDeger();
            artisMiktari = soru.getArtisMiktari();

            if(maxDeger > minDeger && artisMiktari > 0){
                for(int j=minDeger; j<=maxDeger; j=j+artisMiktari){
                    alinabilecekDegerler.add(j);
                }
            }
            else if(maxDeger == minDeger && artisMiktari == 1){
                alinabilecekDegerler.add(minDeger);
            }
            else if(maxDeger == minDeger && artisMiktari == minDeger){
                alinabilecekDegerler.add(minDeger);
            }
            else if(artisMiktari == 0){
                alinabilecekDegerler.add(minDeger);
                alinabilecekDegerler.add(maxDeger);
            }

            Random rn = new Random();
            int rndCevap = rn.nextInt(alinabilecekDegerler.size());
            int cevapDegeri = alinabilecekDegerler.get(rndCevap);

            Cevap yeniCevapBilgisi = new Cevap();
            yeniCevapBilgisi.setCevapDegeri(cevapDegeri);
            yeniCevapBilgisi.setAciklama("");
            yeniCevapBilgisi.setSoruId(soru.getSoruId());
            yeniCevapBilgisi.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());

            if(i%2 == 0){
                yeniCevapBilgisi.setAciklama(String.valueOf(soru.getSira()) + " Numaralı Soru İçin Örnek Açıklama");

                if(i%20 == 0 && i>20){
                    yeniCevapBilgisi.setCevapDegeri(0);
                    yeniCevapBilgisi.setAciklama(String.valueOf(soru.getSira()) + " Numaralı Soru İçin Örnek Açıklama. Bu Soruya Cevap Verilmedi.");
                }
            }

            if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
                yeniCevapBilgisi.setOlusturanKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
            else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
                yeniCevapBilgisi.setOlusturanSektorTemsilcisiId(SessionUser.sektorTemsilcisiBilgisi.getSektorTemsilcisiId());

            yeniCevapBilgisi.setTesisOzellikId(aktifOzellikId);
            soruDatabase.CevapEkle(yeniCevapBilgisi);
        }

        return true;
    }

    public boolean GenerateIsaretliSoru(){

        List<FormIsaretliSorular> formIsaretliSorularList = new ArrayList<>();

        FormIsaretliSorular formIsaretliSorular = new FormIsaretliSorular();
        formIsaretliSorular.setTesisOzellikId(aktifOzellikId);
        formIsaretliSorular.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());
        formIsaretliSorular.setKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
        formIsaretliSorular.setSoruId(473);

        FormIsaretliSorular formIsaretliSorular1 = new FormIsaretliSorular();
        formIsaretliSorular1.setTesisOzellikId(aktifOzellikId);
        formIsaretliSorular1.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());
        formIsaretliSorular1.setKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
        formIsaretliSorular1.setSoruId(474);

        FormIsaretliSorular formIsaretliSorular2 = new FormIsaretliSorular();
        formIsaretliSorular2.setTesisOzellikId(aktifOzellikId);
        formIsaretliSorular2.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());
        formIsaretliSorular2.setKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
        formIsaretliSorular2.setSoruId(562);

        FormIsaretliSorular formIsaretliSorular3 = new FormIsaretliSorular();
        formIsaretliSorular3.setTesisOzellikId(aktifOzellikId);
        formIsaretliSorular3.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());
        formIsaretliSorular3.setKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
        formIsaretliSorular3.setSoruId(563);

        FormIsaretliSorular formIsaretliSorular4 = new FormIsaretliSorular();
        formIsaretliSorular4.setTesisOzellikId(aktifOzellikId);
        formIsaretliSorular4.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());
        formIsaretliSorular4.setKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
        formIsaretliSorular4.setSoruId(564);

        FormIsaretliSorular formIsaretliSorular5 = new FormIsaretliSorular();
        formIsaretliSorular5.setTesisOzellikId(aktifOzellikId);
        formIsaretliSorular5.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());
        formIsaretliSorular5.setKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
        formIsaretliSorular5.setSoruId(601);

        FormIsaretliSorular formIsaretliSorular6 = new FormIsaretliSorular();
        formIsaretliSorular6.setTesisOzellikId(aktifOzellikId);
        formIsaretliSorular6.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());
        formIsaretliSorular6.setKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
        formIsaretliSorular6.setSoruId(602);

        FormIsaretliSorular formIsaretliSorular7 = new FormIsaretliSorular();
        formIsaretliSorular7.setTesisOzellikId(aktifOzellikId);
        formIsaretliSorular7.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());
        formIsaretliSorular7.setKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
        formIsaretliSorular7.setSoruId(603);

        FormIsaretliSorular formIsaretliSorular8 = new FormIsaretliSorular();
        formIsaretliSorular8.setTesisOzellikId(aktifOzellikId);
        formIsaretliSorular8.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());
        formIsaretliSorular8.setKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
        formIsaretliSorular8.setSoruId(490);

        FormIsaretliSorular formIsaretliSorular9 = new FormIsaretliSorular();
        formIsaretliSorular9.setTesisOzellikId(aktifOzellikId);
        formIsaretliSorular9.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());
        formIsaretliSorular9.setKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
        formIsaretliSorular9.setSoruId(558);

        FormIsaretliSorular formIsaretliSorular10 = new FormIsaretliSorular();
        formIsaretliSorular10.setTesisOzellikId(aktifOzellikId);
        formIsaretliSorular10.setTesisKoduId(tesisKoduBilgisi.getTesisKoduId());
        formIsaretliSorular10.setKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
        formIsaretliSorular10.setSoruId(629);

        formIsaretliSorularList.add(formIsaretliSorular);
        formIsaretliSorularList.add(formIsaretliSorular1);
        formIsaretliSorularList.add(formIsaretliSorular2);
        formIsaretliSorularList.add(formIsaretliSorular3);
        formIsaretliSorularList.add(formIsaretliSorular4);
        formIsaretliSorularList.add(formIsaretliSorular5);
        formIsaretliSorularList.add(formIsaretliSorular6);
        formIsaretliSorularList.add(formIsaretliSorular7);
        formIsaretliSorularList.add(formIsaretliSorular8);
        formIsaretliSorularList.add(formIsaretliSorular9);
        formIsaretliSorularList.add(formIsaretliSorular10);

        soruDatabase.FormIsaretliSoruEkle(formIsaretliSorularList);

        return true;
    }

    @Override
    public void onBackPressed() {

        if(layoutKategori.getVisibility() == View.VISIBLE){
            layoutKategori.setVisibility(View.GONE);
            arkaPlanLayout.setVisibility(View.GONE);
            listeKategoriIkon.setVisibility(View.VISIBLE);
            arkaPlanLayout.setBackgroundColor(Color.TRANSPARENT);
            return;
        }
        else if(layoutFilter.getVisibility() == View.VISIBLE){
            layoutFilter.setVisibility(View.GONE);
            arkaPlanLayout.setVisibility(View.GONE);
            arkaPlanLayout.setBackgroundColor(Color.TRANSPARENT);
            return;
        }
        else if(layoutDefter.getVisibility() == View.VISIBLE){
            layoutDefter.setVisibility(View.GONE);
            arkaPlanLayout.setVisibility(View.GONE);
            arkaPlanLayout.setBackgroundColor(Color.TRANSPARENT);
            return;
        }
        else{
            if(KapasiteDegerKontrolu())
                super.onBackPressed();
            else return;
        }

    }

    float dX, dY;

    private static final int MAX_CLICK_DURATION = 200;
    private long startClickTime;

    @Override
    public boolean onTouch(View v, MotionEvent event) {
        switch (event.getAction()) {
            case MotionEvent.ACTION_DOWN:
                dX = fabDefterAcKapat.getX() - event.getRawX();
                dY = fabDefterAcKapat.getY() - event.getRawY();
                startClickTime = Calendar.getInstance().getTimeInMillis();
                break;
            case MotionEvent.ACTION_MOVE:
                fabDefterAcKapat.animate()
                        .x(event.getRawX() + dX)
                        .y(event.getRawY() + dY)
                        .setDuration(0)
                        .start();
                break;
            case MotionEvent.ACTION_UP: {
                long clickDuration = Calendar.getInstance().getTimeInMillis() - startClickTime;
                if(clickDuration < MAX_CLICK_DURATION) {
                    DefterAcKapat();
                }
                else{
                    float doubleX = fabDefterAcKapat.getX();
                    float doubleY = fabDefterAcKapat.getY();
                    SharedPreferencesHelper.PutFloatSharedPreferences(getApplicationContext(), "defterButtonX", doubleX);
                    SharedPreferencesHelper.PutFloatSharedPreferences(getApplicationContext(), "defterButtonY", doubleY);
                }
            }
            default:
                return false;
        }
        return true;
    }
}
