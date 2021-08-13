package com.ttbis.ttbis_mobil_uygulama;

import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.content.Intent;
import android.graphics.Color;
import android.net.Uri;
import android.os.AsyncTask;
import android.os.Bundle;
import android.os.Environment;
import android.os.StrictMode;
import android.text.Html;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.TextUtils;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.util.Log;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.github.clans.fab.FloatingActionMenu;
import com.github.clans.fab.FloatingActionButton;
import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.Document;
import com.itextpdf.text.Element;
import com.itextpdf.text.Font;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.html.HtmlTags;
import com.itextpdf.text.html.simpleparser.HTMLWorker;
import com.itextpdf.text.html.simpleparser.StyleSheet;
import com.itextpdf.text.pdf.BaseFont;
import com.itextpdf.text.pdf.PdfWriter;
import com.itextpdf.text.pdf.draw.LineSeparator;
import com.itextpdf.tool.xml.XMLWorker;
import com.itextpdf.tool.xml.XMLWorkerHelper;
import com.itextpdf.tool.xml.css.CSS;
import com.itextpdf.tool.xml.css.CssFile;
import com.itextpdf.tool.xml.css.StyleAttrCSSResolver;
import com.itextpdf.tool.xml.html.CssAppliersImpl;
import com.itextpdf.tool.xml.html.Tags;
import com.itextpdf.tool.xml.parser.XMLParser;
import com.itextpdf.tool.xml.pipeline.css.CSSResolver;
import com.itextpdf.tool.xml.pipeline.css.CssResolverPipeline;
import com.itextpdf.tool.xml.pipeline.end.PdfWriterPipeline;
import com.itextpdf.tool.xml.pipeline.html.HtmlPipeline;
import com.itextpdf.tool.xml.pipeline.html.HtmlPipelineContext;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterSiniflandirmaOzetiKunye;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterSiniflandirmaOzetiSorular;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Dto.KunyeFarkDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.SoruOzetDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.TesisKunyeDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.SinifPuanIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisUygulamaVerileri;
import com.ttbis.ttbis_mobil_uygulama.Helper.CustomHtmlFontImp;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.FileHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.MoveViewTouchListener;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import org.apache.commons.text.WordUtils;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ActivitySiniflandirmaOzetiYeni extends ActivityBase {

    RecyclerView liste;
    ViewGroup headerView;
    private List<SoruOzetDTO> sorular;
    private Map<String, List<SoruOzetDTO>> kategoriBazliSorular;

    public int tesisId = 0;
    public Tesis tesisBilgisi;
    public  int tesisKoduId;
    public int formBilgileriId;
    public int ozellikId;

    LinearLayout currentTab;

    LinearLayout layoutSorular;
    LinearLayout layoutKunyeBilgileri;
    LinearLayout layoutKapasiteBilgileri;

    LinearLayout layoutTabSorular;
    LinearLayout layoutTabKunyeBilgileri;
    LinearLayout layoutTabKapasiteBilgileri;

    ImageView imgTabSorular;
    ImageView imgTabKunyeBilgileri;
    ImageView imgTabKapasiteBilgileri;
    TextView txtTabSorular;
    TextView txtTabKunyeBilgileri;
    TextView txtTabKapasiteBilgileri;

    TextView txtToplamSoruSayisi;
    TextView txtCevaplananSoruSayisi;
    TextView txtAlinanPuan;

    LinearLayout layoutYildiz;

    SoruDatabase soruDatabase;
    KodAlanlariDatabase kodAlanlariDatabase;
    TesisDatabase tesisDatabase;

    ImageView star1;
    ImageView star2;
    ImageView star3;
    ImageView star4;
    ImageView star5;

    TextView txtBaslik;

    private TesisKunyeDTO tesisBelgeKunye;
    private TesisKunyeDTO tesisUygulamaKunye;
    private List<KunyeFarkDTO> farkListesi;

    ListView listeKunyeFarklari;

    TextView tvBelgeKapasite;
    TextView tvUygulamaKapasite;
    private int tesisBelgeDosyaTuruId;
    private int tesisUygulamaDosyaTuruId;

    FloatingActionMenu islemlerMenu;
    FloatingActionButton fabPdfCiktisi, fabCevaplanmayanSorular;

    int alinanToplamPuan = 0;
    int toplamSoruSayisi = 0;
    int cevaplananSoruSayisi = 0;

    RelativeLayout layoutPasif;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_siniflandirma_ozeti_yeni);

        InitializeComponents();
        ShowActionBar();

        liste = findViewById(R.id.listKarsilastirmaSorular);
        liste.setHasFixedSize(true);
        SorulariGetir();
        LinearLayoutManager layoutManager = new LinearLayoutManager(getApplicationContext());
        liste.setLayoutManager(layoutManager);

        AdapterSiniflandirmaOzetiSorular adapter = new AdapterSiniflandirmaOzetiSorular(getApplicationContext(), kategoriBazliSorular);
        liste.setAdapter(adapter);

        Intent intent = getIntent();
        if(intent.getIntExtra("baslangic", 0) == 3)
            TabDegistir(layoutTabKapasiteBilgileri);
        else
            TabDegistir(layoutTabSorular);

        alinanToplamPuan = soruDatabase.ToplamAlinanPuaniGetir(formBilgileriId, tesisKoduId, ozellikId);
        toplamSoruSayisi = soruDatabase.ToplamSoruSayisiniGetir(formBilgileriId);
        cevaplananSoruSayisi = soruDatabase.ToplamCevaplananSoruSayisiGetir(formBilgileriId, tesisKoduId, ozellikId);

        AnlikYildizlariAyarla(alinanToplamPuan);
        txtCevaplananSoruSayisi.setText(Html.fromHtml("<b>Cevaplanan Soru Sayısı: </b>" + String.valueOf(cevaplananSoruSayisi)));
        txtToplamSoruSayisi.setText(Html.fromHtml("<b>Toplam Soru Sayısı: </b>" + String.valueOf(toplamSoruSayisi)));
        txtAlinanPuan.setText(Html.fromHtml("<b>Alınan Toplam Puan: </b>" + String.valueOf(alinanToplamPuan)));

        txtBaslik.setText("Sınıflandırma Özeti | " + WordUtils.capitalizeFully(tesisBilgisi.getTesisAdi()) + " (" + tesisBilgisi.getBelgeNo() + ")");

        TesisKunyeBilgileriniGetir();
        farkListesi  = tesisBelgeKunye.farklariBul(tesisUygulamaKunye);
        if (headerView == null) {
            headerView = (ViewGroup) getLayoutInflater().inflate(R.layout.list_layout_siniflandirma_ozeti_kunye_header, listeKunyeFarklari, false);
            listeKunyeFarklari.addHeaderView(headerView);
        }
        AdapterSiniflandirmaOzetiKunye adapterKunyeFark = new AdapterSiniflandirmaOzetiKunye(ActivitySiniflandirmaOzetiYeni.this, farkListesi);
        listeKunyeFarklari.setAdapter(adapterKunyeFark);

        this.tesisBelgeDosyaTuruId = tesisDatabase.GetTesisDosyaTuruId(tesisId);
        this.tesisUygulamaDosyaTuruId = tesisDatabase.GetTesisUygulamaDosyaTuruId(tesisId);

        KapasiteBilgileriniGetir();
        SektorTemsilcisiIcinKisitla();

        fabPdfCiktisi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new TaskGeneratePdf().execute();
            }
        });

        fabPdfCiktisi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                islemlerMenu.close(false);
                fabPdfCiktisi.setLabelText(" ");
                fabCevaplanmayanSorular.setLabelText(" ");
                layoutPasif.setVisibility(View.GONE);
                new TaskGeneratePdf().execute();
            }
        });

        fabCevaplanmayanSorular.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                islemlerMenu.close(false);
                fabPdfCiktisi.setLabelText(" ");
                fabCevaplanmayanSorular.setLabelText(" ");
                layoutPasif.setVisibility(View.GONE);
                Intent intent_siniflandirma = new Intent(ActivitySiniflandirmaOzetiYeni.this, ActivitySiniflandirma.class);
                intent_siniflandirma.putExtra("cevaplanmayanlarMiAcilacak", true);
                intent_siniflandirma.putExtra("tesisId", tesisId);
                intent_siniflandirma.putExtra("tesisKoduId", tesisKoduId);
                intent_siniflandirma.putExtra("formBilgileriId", formBilgileriId);
                intent_siniflandirma.putExtra("ozellikId", ozellikId);

                startActivity(intent_siniflandirma);
            }
        });

        StrictMode.VmPolicy.Builder builder = new StrictMode.VmPolicy.Builder();
        StrictMode.setVmPolicy(builder.build());
    }

    private void InitializeComponents(){
        Intent intent = getIntent();
        tesisId = intent.getIntExtra("tesisId", 0);
        tesisKoduId = intent.getIntExtra("tesisKoduId",0);
        formBilgileriId = intent.getIntExtra("formBilgileriId",0);
        ozellikId = intent.getIntExtra("ozellikId",0);
        tesisDatabase = new TesisDatabase(getApplicationContext());
        tesisBilgisi = tesisDatabase.GetTesisBilgisi(tesisId);

        layoutSorular = findViewById(R.id.layoutSorular);
        layoutKunyeBilgileri = findViewById(R.id.layoutKunyeBilgileri);
        layoutKapasiteBilgileri = findViewById(R.id.layoutKapasiteBilgileri);

        layoutTabSorular = findViewById(R.id.layoutTabFormSorulari);
        layoutTabKunyeBilgileri = findViewById(R.id.layoutTabKunyeBilgileriFark);
        layoutTabKapasiteBilgileri = findViewById(R.id.layoutTabKapasiteBilgileriFark);

        imgTabSorular = findViewById(R.id.imgTabFormSorulari);
        imgTabKunyeBilgileri = findViewById(R.id.imgTabKunyeBilgileriFark);
        imgTabKapasiteBilgileri = findViewById(R.id.imgTabKapasiteBilgileriFark);
        txtTabSorular = findViewById(R.id.txtTabFormSorulari);
        txtTabKunyeBilgileri = findViewById(R.id.txtTabKunyeBilgileriFark);
        txtTabKapasiteBilgileri = findViewById(R.id.txtTabKapasiteBilgileriFark);
        txtBaslik = findViewById(R.id.txtBaslik);

        txtToplamSoruSayisi = findViewById(R.id.txtToplamSoruSayisi);
        txtCevaplananSoruSayisi = findViewById(R.id.txtCevaplananSoruSayisi);
        txtAlinanPuan = findViewById(R.id.txtAlinanPuan);
        layoutYildiz = findViewById(R.id.layoutYildiz);

        star1 = findViewById(R.id.star1);
        star2 = findViewById(R.id.star2);
        star3 = findViewById(R.id.star3);
        star4 = findViewById(R.id.star4);
        star5 = findViewById(R.id.star5);

        txtTabSorular.setZ(10);
        txtTabKunyeBilgileri.setZ(10);
        txtTabKapasiteBilgileri.setZ(10);

        listeKunyeFarklari = findViewById(R.id.listKarsilastirmaKunye);

        soruDatabase = new SoruDatabase(getApplicationContext());
        kodAlanlariDatabase = new KodAlanlariDatabase(getApplicationContext());

        tvBelgeKapasite = findViewById(R.id.tvBelgeKapasite);
        tvUygulamaKapasite  = findViewById(R.id.tvUygulamaKapasite);

        fabPdfCiktisi = findViewById(R.id.fabPdfCiktisi);
        fabCevaplanmayanSorular = findViewById(R.id.fabCevaplanmayanSorular);
        islemlerMenu = findViewById(R.id.islemlerMenu);

        layoutPasif = findViewById(R.id.layoutPasif);

        islemlerMenu.setAnimated(false);
        islemlerMenu.setIconAnimated(false);
        islemlerMenu.setAnimationDelayPerItem(0);
        islemlerMenu.getMenuIconView().setImageResource(R.drawable.ic_fab_islemler);

        islemlerMenu.setOnMenuToggleListener(new FloatingActionMenu.OnMenuToggleListener() {
            @Override
            public void onMenuToggle(boolean opened) {
                if (opened){
                    fabPdfCiktisi.setLabelText("Özeti Pdf Olarak İndir");
                    fabCevaplanmayanSorular.setLabelText("Cevaplanmayan Soru Kategorisine Git");
                    layoutPasif.setVisibility(View.VISIBLE);
                }
                else{
                    fabPdfCiktisi.setLabelText(" ");
                    fabCevaplanmayanSorular.setLabelText(" ");
                    layoutPasif.setVisibility(View.GONE);
                }
            }
        });

        layoutPasif.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (islemlerMenu.isOpened()) {
                    islemlerMenu.close(false);
                    fabPdfCiktisi.setLabelText(" ");
                    fabCevaplanmayanSorular.setLabelText(" ");
                    layoutPasif.setVisibility(View.GONE);
                }
            }
        });
    }

    private void SektorTemsilcisiIcinKisitla() {
        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI){
            layoutTabKunyeBilgileri.setVisibility(View.GONE);
            layoutTabKapasiteBilgileri.setVisibility(View.GONE);

            LinearLayout.LayoutParams paramsKunye = (LinearLayout.LayoutParams) layoutTabKunyeBilgileri.getLayoutParams();
            paramsKunye.weight = 0.0f;
            layoutTabKunyeBilgileri.setLayoutParams(paramsKunye);

            LinearLayout.LayoutParams paramsKapasite = (LinearLayout.LayoutParams) layoutTabKapasiteBilgileri.getLayoutParams();
            paramsKapasite.weight = 0.0f;
            layoutTabKapasiteBilgileri.setLayoutParams(paramsKapasite);

            LinearLayout.LayoutParams paramsFormSoru = (LinearLayout.LayoutParams) layoutTabSorular.getLayoutParams();
            paramsFormSoru.weight = 3f;
            layoutTabSorular.setLayoutParams(paramsFormSoru);
        }
    }

    private void SorulariGetir(){
        ActivitySiniflandirmaOzetiYeni activity =(ActivitySiniflandirmaOzetiYeni) ActivitySiniflandirmaOzetiYeni.this;
        int tesisKoduId = activity.tesisKoduId;
        int formBilgileriId = activity.formBilgileriId;
        int ozellikId = activity.ozellikId;
        SoruDatabase soruDatabase = new SoruDatabase(getApplicationContext());
        sorular = soruDatabase.SoruOzetBilgileriGetir(tesisKoduId,formBilgileriId, ozellikId);
        this.kategoriBazliSorular = sorular.stream()
                .collect(Collectors.groupingBy(SoruOzetDTO::getKategori, LinkedHashMap::new, Collectors.toList()));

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

    public void TabDegistir(View view) {
        LinearLayout clickedLayout = (LinearLayout) view;
        if(clickedLayout != currentTab){
            currentTab = clickedLayout;

            layoutSorular.setVisibility(View.GONE);
            layoutKunyeBilgileri.setVisibility(View.GONE);
            layoutKapasiteBilgileri.setVisibility(View.GONE);

            if(view.getId() == R.id.layoutTabFormSorulari)
                layoutSorular.setVisibility(View.VISIBLE);
            else if(view.getId() == R.id.layoutTabKunyeBilgileriFark)
                layoutKunyeBilgileri.setVisibility(View.VISIBLE);
            else if(view.getId() == R.id.layoutTabKapasiteBilgileriFark)
                layoutKapasiteBilgileri.setVisibility(View.VISIBLE);

            if (clickedLayout == layoutTabSorular) {
                imgTabSorular.setZ(3);
                imgTabKunyeBilgileri.setZ(2);
                imgTabKapasiteBilgileri.setZ(1);

                layoutTabSorular.setZ(3);
                layoutTabKunyeBilgileri.setZ(2);
                layoutTabKapasiteBilgileri.setZ(1);

                imgTabSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.cevaplanmamisSoruTopMenuYeni), android.graphics.PorterDuff.Mode.SRC_IN);
                imgTabKunyeBilgileri.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGrayC), android.graphics.PorterDuff.Mode.SRC_IN);
                imgTabKapasiteBilgileri.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGraySoft), android.graphics.PorterDuff.Mode.SRC_IN);

                txtTabSorular.setTextColor(Color.parseColor("#7f7f7f"));
                txtTabKunyeBilgileri.setTextColor(Color.parseColor("#7f7f7f"));
                txtTabKapasiteBilgileri.setTextColor(Color.parseColor("#7f7f7f"));

                txtTabSorular.setTextColor(getResources().getColor(R.color.colorWhite));
            }
            else if (clickedLayout == layoutTabKunyeBilgileri) {
                imgTabSorular.setZ(1);
                imgTabKunyeBilgileri.setZ(3);
                imgTabKapasiteBilgileri.setZ(2);

                layoutTabSorular.setZ(1);
                layoutTabKunyeBilgileri.setZ(3);
                layoutTabKapasiteBilgileri.setZ(2);

                imgTabSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGraySoft), android.graphics.PorterDuff.Mode.SRC_IN);
                imgTabKunyeBilgileri.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.cevaplanmamisSoruTopMenuYeni), android.graphics.PorterDuff.Mode.SRC_IN);
                imgTabKapasiteBilgileri.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGrayC), android.graphics.PorterDuff.Mode.SRC_IN);

                txtTabSorular.setTextColor(Color.parseColor("#7f7f7f"));
                txtTabKunyeBilgileri.setTextColor(Color.parseColor("#7f7f7f"));
                txtTabKapasiteBilgileri.setTextColor(Color.parseColor("#7f7f7f"));

                txtTabKunyeBilgileri.setTextColor(getResources().getColor(R.color.colorWhite));
            }
            else if (clickedLayout == layoutTabKapasiteBilgileri) {
                imgTabSorular.setZ(1);
                imgTabKunyeBilgileri.setZ(2);
                imgTabKapasiteBilgileri.setZ(3);

                layoutTabSorular.setZ(1);
                layoutTabKunyeBilgileri.setZ(2);
                layoutTabKapasiteBilgileri.setZ(3);

                imgTabSorular.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGraySoft), android.graphics.PorterDuff.Mode.SRC_IN);
                imgTabKunyeBilgileri.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.colorGrayC), android.graphics.PorterDuff.Mode.SRC_IN);
                imgTabKapasiteBilgileri.setColorFilter(ContextCompat.getColor(getApplicationContext(), R.color.cevaplanmamisSoruTopMenuYeni), android.graphics.PorterDuff.Mode.SRC_IN);

                txtTabSorular.setTextColor(Color.parseColor("#7f7f7f"));
                txtTabKunyeBilgileri.setTextColor(Color.parseColor("#7f7f7f"));
                txtTabKapasiteBilgileri.setTextColor(Color.parseColor("#7f7f7f"));

                txtTabKapasiteBilgileri.setTextColor(getResources().getColor(R.color.colorWhite));
            }
        }
    }

    private void AnlikYildizlariAyarla(int alinanToplamPuan) {

        List<SinifPuanIliski> sinifPuanIliskiListesi;

        TesisOzellik ozellikBilgisi = tesisDatabase.SelectTesisOzellikByTesisOzellikId(ozellikId);
        sinifPuanIliskiListesi = kodAlanlariDatabase.GetAllSinifPuanIliski(ozellikBilgisi.getTurId(), ozellikBilgisi.getAltTurId());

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

    private void TesisKunyeBilgileriniGetir() {
        TesisDatabase tesisDatabase = new TesisDatabase(getApplicationContext());
        TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO tesisBelgeKunyeBilgisi = tesisDatabase.TesisBelgeKunyeBilgileriGetir(tesisId);
        TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO tesisUygulamaKunyeBilgisi = tesisDatabase.TesisUygulamaKunyeBilgileriGetir(tesisId);
        TesisUygulamaVerileri tesisUygulamaVerileri = tesisDatabase.TesisUygulamaVerileriGetir(tesisId);
        this.tesisUygulamaKunye = new TesisKunyeDTO(tesisUygulamaVerileri,tesisUygulamaKunyeBilgisi, getApplicationContext());
        this.tesisBelgeKunye = new TesisKunyeDTO(tesisBelgeKunyeBilgisi, getApplicationContext());
    }

    private void KapasiteBilgileriniGetir(){

        TesisDatabase tesisDatabase = new TesisDatabase(getApplicationContext());
        int ttbisOzellikId = tesisDatabase.SelectTesisOzellikByTesisOzellikId(ozellikId).getTtbisOzellikId();
        List<TesisOzellik> belgedekiOzellikler = tesisDatabase.GetTesisOzellikListesi(tesisId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
        TesisOzellik belgedekiOzellik = belgedekiOzellikler.stream().filter(a->a.getTtbisOzellikId() == ttbisOzellikId).collect(Collectors.toList()).get(0);

        List<TesisKapasite> belgedekiKapasiteler= tesisDatabase.GetKapasiteBilgisi(tesisId,belgedekiOzellik.getTesisOzellikId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

        List<TesisKapasite> uygulamadakiKapasiteler= tesisDatabase.GetKapasiteBilgisi(tesisId,ozellikId, Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        List<Pair<String, Boolean>> belgeStringList;
        List<Pair<String, Boolean>> uygulamaStringList;
        if(tesisBelgeDosyaTuruId==Enums.KOD_ALANLARI_DOSYA_TURU_KTIB){
            belgeStringList = KTIBKapasiteFarkStringBul(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE,belgedekiOzellik.getTesisOzellikId(), uygulamadakiKapasiteler);
        }
        else {
            belgeStringList = KTIBOlmayanFarkStringBul(belgedekiKapasiteler,uygulamadakiKapasiteler);
        }
        if(tesisUygulamaDosyaTuruId==Enums.KOD_ALANLARI_DOSYA_TURU_KTIB){
            uygulamaStringList = KTIBKapasiteFarkStringBul(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA,ozellikId,belgedekiKapasiteler);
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
                kapasite.setSpan(fcsYellow,0,kapasite.length(), Spanned.SPAN_EXCLUSIVE_EXCLUSIVE);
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



        List<Pair<String, Boolean>> belgeStringListIsletmede =  StringHelper.KapasiteStringListGetir(kapasiteveFarkListesiIsletmede,getApplicationContext());
        List<Pair<String, Boolean>> belgeStringListYatirimda =  StringHelper.KapasiteStringListGetir(kapasiteveFarkListesiYatirimda,getApplicationContext());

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
        return StringHelper.KapasiteStringListGetir(belgeKapasiteveFarkListesi,getApplicationContext());
    }

    //region Pdf Çıktı İşlemleri

    private String GeneratePdf(){

        try{
            String path = FileHelper.CreateFolderForPdf();
            String htmlString = GenerateHtml();

            Document document = GetDocument();
            PdfWriter.getInstance(document, new FileOutputStream(path));
            document.open();

            HTMLWorker htmlWorker = new HTMLWorker(document);
            htmlWorker.setStyleSheet(GetCssFile());
            htmlWorker.parse(new StringReader(htmlString));

            document.close();

            return path;
        }
        catch (Exception ex){
            return "";
        }

    }

    private String GenerateHtml(){
        String htmlString = "<html><body>";

        String adSoyad = "";
        if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.KONTROLOR)
            adSoyad = SessionUser.kullaniciBilgisi.getAd() + " " + SessionUser.kullaniciBilgisi.getSoyad();
        else if(SessionUser.kullaniciTipi == Enums.GIRIS_TIPLERI.SEKTOR_TEMSILCISI)
            adSoyad = SessionUser.sektorTemsilcisiBilgisi.getAd() + " " + SessionUser.sektorTemsilcisiBilgisi.getSoyad();

        htmlString += "<table border='1' class='tblBaslik'>";
        htmlString += "<tr><td align='center' colspan='2'><b>Sınıflandırma Özeti | " + WordUtils.capitalizeFully(tesisBilgisi.getTesisAdi()) + "(" + tesisBilgisi.getBelgeNo() + ")" + "</b></td></tr>";
        htmlString += "<tr><td align='center' colspan='2'><p><br /></p></td></tr>";
        htmlString += "<tr><td class='tdBaslik1'><b>Cevaplayan Kullanıcı</b></td><td class='tdBaslik3' align='left'>" + adSoyad + "</td></tr>";
        htmlString += "<tr><td class='tdBaslik1'><b>Toplam Soru Sayısı</b></td><td class='tdBaslik3' align='left'>" + String.valueOf(toplamSoruSayisi) + "</td></tr>";
        htmlString += "<tr><td class='tdBaslik1'><b>Cevaplanan Soru Sayısı</b></td><td class='tdBaslik3' align='left'>" + String.valueOf(cevaplananSoruSayisi) + "</td></tr>";
        htmlString += "<tr><td class='tdBaslik1'><b>Alınan Toplam Puan</b></td><td class='tdBaslik3' align='left'>" + String.valueOf(alinanToplamPuan) + "</td></tr>";
        htmlString += "<tr><td align='center' colspan='2'><p><br /></p></td></tr>";
        htmlString += "</table>";

        htmlString += "<table border='1' class='tbl'>";
        sorular = soruDatabase.SoruOzetBilgileriGetir(tesisKoduId,formBilgileriId,ozellikId);
        List<String> kategoriler = sorular.stream().map(a->a.getKategori()).distinct().collect(Collectors.toList());
        for(String kategori : kategoriler){
            htmlString += "<tr><td colspan='2' class='kategoriBaslik' valign='middle'><b>" + WordUtils.capitalizeFully(kategori) + "</b></td></tr>";
            List<SoruOzetDTO> kategoriBazliSorular = sorular.stream().filter(a->a.getKategori().equals(kategori)).collect(Collectors.toList());
            for(SoruOzetDTO soruOzetDTO : kategoriBazliSorular){
                htmlString += "<tr><td class='tdBuyuk'><b>" + String.valueOf(soruOzetDTO.getSoruNo()) + ".</b> " + soruOzetDTO.getSoruAdi() + "</td><td align='center' class='tdKucuk' style='text-align:center'>" + String.valueOf(soruOzetDTO.getPuan()) + "</td></tr>";
            }
        }
        htmlString += "</table></body></html>";

        return FormatHtml(htmlString);
    }

    private Document GetDocument(){
        Document document = new Document();

        document.setPageSize(PageSize.A4);
        document.addCreationDate();
        document.addAuthor("TTBİS Mobil");
        document.addCreator("TTBİS Mobil");

        return document;
    }

    private String FormatHtml(String htmlString){
        htmlString = htmlString.replaceAll("&lsquo;", "");
        htmlString = htmlString.replaceAll("&quot;", "");
        htmlString = htmlString.replaceAll("&nbsp;", "tempnbsp;");
        htmlString = htmlString.replaceAll("&amp;", "&");
        htmlString = htmlString.replaceAll("&", "&amp;");
        htmlString = htmlString.replaceAll("tempnbsp;", "&nbsp;");
        htmlString = htmlString.replaceAll("<br>", "<br />");

        return htmlString;
    }

    private StyleSheet GetCssFile(){
        FontFactory.register("/res/font/fontregular.ttf", "ff");
        StyleSheet css = new StyleSheet();
        css.loadTagStyle("body", "face", "ff");
        css.loadTagStyle("body", "encoding", "Identity-H");
        css.loadTagStyle("body", "size", "12pt");
        css.loadStyle("kategoriBaslik", "color", "#ffffff");
        css.loadStyle("kategoriBaslik", HtmlTags.BGCOLOR, "#b7252a");
        css.loadStyle("tbl", "width", "100%");
        css.loadStyle("tdBuyuk", "width", "85%");
        css.loadStyle("tdKucuk", "width", "15%");
        css.loadStyle("tdKucuk", HtmlTags.TEXTALIGN, HtmlTags.ALIGN_CENTER);
        css.loadStyle("tblBaslik", "width", "100%");
        css.loadStyle("tblBaslik", HtmlTags.BGCOLOR, "#E3F2FD");
        css.loadStyle("tblBaslik", "color", "#000000");
        css.loadStyle("tdBaslik1", "width", "25%");
        css.loadStyle("tdBaslik3", "width", "75%");

        return css;
    }

    public class TaskGeneratePdf extends AsyncTask<Void, Void, String>{

        @Override
        protected void onPreExecute() {
            LoadingStart("Pdf Oluşturuluyor...");
        }

        @Override
        protected String doInBackground(Void... voids) {
            String pdfPath = GeneratePdf();
            return pdfPath;
        }

        @Override
        protected void onPostExecute(String result) {
            LoadingEnd();
            if(!result.isEmpty()){
                File file = new File(result);
                Intent target = new Intent(Intent.ACTION_VIEW);
                target.setDataAndType(Uri.fromFile(file), "application/pdf");
                target.setFlags(Intent.FLAG_ACTIVITY_NO_HISTORY);

                Intent intent = Intent.createChooser(target, "Pdf Görüntüle");
                startActivity(intent);
            }
            else{
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.bir_hata_olustu), ActivitySiniflandirmaOzetiYeni.this);
            }
        }

    }

    //endregion

}
