package com.ttbis.ttbis_mobil_uygulama;

import androidx.annotation.RequiresApi;
import androidx.appcompat.app.ActionBar;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.ItemTouchHelper;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;

import android.app.AlertDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.StrictMode;
import android.provider.MediaStore;
import android.text.Html;
import android.view.View;
import android.view.animation.AlphaAnimation;
import android.view.animation.Animation;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import android.widget.Toast;

import com.github.aakira.expandablelayout.ExpandableRelativeLayout;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterKategori;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterKategoriIkon;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterSoru;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterSoruKapasite;
import com.ttbis.ttbis_mobil_uygulama.Database.FormDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.SoruDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.CevapFotografIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormKategoriIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.FileHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ItemMoveCallback;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ModelAramaSonucu;
import com.ttbis.ttbis_mobil_uygulama.Model.SessionUser;

import org.apache.commons.text.WordUtils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class ActivitySiniflandirma extends AppCompatActivity {

    //region Tanımlamalar

    TextView lblToplamSorular;
    TextView lblCevaplananSorular;
    TextView lblCevaplanmayanSorular;
    TextView txtToplamSoruSayisi;
    TextView txtCevaplananSoruSayisi;
    TextView txtCevaplanmayanSoruSayisi;
    TextView txtKategoriBasligi;
    TextView txtSoruAciklama;
    LinearLayout linkToplamSorular;
    LinearLayout linkCevaplananSorular;
    LinearLayout linkCevaplanmayanSorular;
    ExpandableRelativeLayout layoutKategori;
    RelativeLayout layoutFilter;
    RelativeLayout arkaPlanLayout;
    RelativeLayout layoutKategoriIkonlari;
    RelativeLayout layoutIstatistik;
    RelativeLayout layoutSoruAciklama;
    RecyclerView listeKategori;
    RecyclerView listeKategoriIkon;
    RecyclerView listSorular;
//    ListView listKapasiteSorulari;
    RecyclerView.SmoothScroller smoothScroller;

    KodAlanlariDatabase kodAlanlariDatabase;
    SoruDatabase soruDatabase;
    TesisDatabase tesisDatabase;
    FormDatabase formDatabase;

    AlertDialog dialogNotEkle;
    View dialogViewNotEkle;

    AlertDialog dialogFotografSecimi;
    View dialogViewFotografSecimi;

    EditText edtAraSoruNo;
    EditText edtAraTebligNo;
    Button btnAramaYap;

    public int currentKategoriId = 0;
    public Tesis tesisBilgisi;
    public FormBilgileri formBilgileri;
    List<KodAlanlari> kategoriListesi = new ArrayList<>();

    Button linkKunyeBilgileri;

    Uri uploadPhotoUri = null;
    Soru aktifSoru = null;

    //endregion

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_siniflandirma);

        ShowActionBar();
        InitializeComponents();
        KategoriListele();
        KategoriIkonlariListele();
        InitializeListSorular();
        InitializeSoruArama();
        InitializeFiltreButtons();

        KategoriyeGoreSoruGetir(kategoriListesi.get(0), true);
    }

    private void InitializeFiltreButtons() {

        linkKunyeBilgileri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(ActivitySiniflandirma.this, ActivityTesisDetay.class);
                intent.putExtra("tesisId", tesisBilgisi.getTesisId());
                startActivity(intent);
            }
        });

    }

    public void SoruAciklamasiniGoster(Soru soru, int position){
        layoutIstatistik.setVisibility(View.GONE);
        layoutSoruAciklama.setVisibility(View.VISIBLE);
        txtSoruAciklama.setText(Html.fromHtml(soru.getAciklama()));
        ScrollToTop(position);
    }

    public void SoruAciklamasiniGizle(){
        layoutIstatistik.setVisibility(View.VISIBLE);
        layoutSoruAciklama.setVisibility(View.GONE);
        txtSoruAciklama.setText("");
    }

    private void InitializeSoruArama() {

        /*edtAraSoruNo.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence charSequence, int i, int i1, int i2) {
                edtAraTebligNo.setText("");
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
                edtAraSoruNo.setText("");
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });*/

        btnAramaYap.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                ModelAramaSonucu modelAramaSonucu = null;

                if(!edtAraSoruNo.getText().toString().isEmpty())
                    modelAramaSonucu = soruDatabase.SoruGetirBySiraNo(Integer.parseInt(edtAraSoruNo.getText().toString()), formBilgileri.getFormBilgileriId());
                else if(!edtAraTebligNo.getText().toString().isEmpty())
                    modelAramaSonucu = soruDatabase.SoruGetirByTebligNo(edtAraTebligNo.getText().toString(), formBilgileri.getFormBilgileriId());

                if(modelAramaSonucu != null){
                    ScrollToTopAramaSonucu(modelAramaSonucu);
                }
                else{
                    Toast.makeText(getApplicationContext(), "Soru Bulunamadı!", Toast.LENGTH_LONG).show();
                }

            }
        });

    }

    public void KategoriyeGoreSoruGetir(KodAlanlari kodAlanlari, boolean isOnCreate){

        currentKategoriId = kodAlanlari.getKodAlanlariId();

        List<Soru> sorular = soruDatabase.SorulariGetirByKategoriId(kodAlanlari.getKodAlanlariId(), formBilgileri.getFormBilgileriId());
        AdapterSoru soruAdapter = new AdapterSoru(ActivitySiniflandirma.this, sorular);
        soruAdapter.setHasStableIds(true);
        listSorular.setAdapter(soruAdapter);

        /*List<Soru> kapasiteSorulari = soruDatabase.KapasiteSorulariniGetirByKategoriId(kodAlanlari.getKodAlanlariId(), formBilgileri.getFormBilgileriId());
        AdapterSoruKapasite soruKapasiteAdapter = new AdapterSoruKapasite(ActivitySiniflandirma.this, kapasiteSorulari);
        listKapasiteSorulari.setAdapter(soruKapasiteAdapter);

        GeneralHelper.SetListViewHeight(listKapasiteSorulari);*/

        txtToplamSoruSayisi.setText(String.valueOf(sorular.size()));
        txtKategoriBasligi.setText(WordUtils.capitalizeFully(kodAlanlari.getKodAlanlariAd()));

        List<Cevap> listeCevaplar = soruDatabase.GetAllCevaplarByKategoriId(currentKategoriId);
        txtCevaplananSoruSayisi.setText(String.valueOf(listeCevaplar.size()));
        txtCevaplanmayanSoruSayisi.setText(String.valueOf(sorular.size() - listeCevaplar.size()));

        if(!isOnCreate)
            KategoriAcKapat();
    }

    public void SoruyaNotGirisi(Soru selectedSoru){

        Cevap verilenCevap = soruDatabase.GetCevapBySoruId(selectedSoru.getSoruId());

        dialogNotEkle = new AlertDialog.Builder(this).create();
        dialogViewNotEkle = getLayoutInflater().inflate(R.layout.layout_dialog_soru_not_girisi, null);

        TextView textViewBaslikDialog = dialogViewNotEkle.findViewById(R.id.textViewBaslikDialog);
        EditText edtNot = dialogViewNotEkle.findViewById(R.id.edtNot);
        Button btnKaydet = dialogViewNotEkle.findViewById(R.id.btnKaydet);

        if(verilenCevap != null)
            edtNot.setText(verilenCevap.getAciklama());

        textViewBaslikDialog.setText(String.valueOf(selectedSoru.getSira()) + ". Soru İçin Not Girişi");

        btnKaydet.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(verilenCevap == null){
                    Cevap cevap = new Cevap();
                    cevap.setSoruId(selectedSoru.getSoruId());
                    cevap.setAciklama(edtNot.getText().toString());
                    cevap.setCevapDegeri(0);
                    cevap.setOlusturanKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
                    cevap.setTesisKoduId(0);
                    soruDatabase.CevapEkle(cevap);
                }
                else{
                    verilenCevap.setAciklama(edtNot.getText().toString());
                    soruDatabase.UpdateCevap(verilenCevap);
                }

                dialogNotEkle.dismiss();
                listSorular.getAdapter().notifyDataSetChanged();

                SoruAciklamasiniGizle();

            }
        });

        dialogNotEkle.setView(dialogViewNotEkle);
        dialogNotEkle.show();

    }

    public void SoruyaFotografGirisi(Soru selectedSoru){

        aktifSoru = selectedSoru;

        dialogFotografSecimi = new AlertDialog.Builder(this).create();
        dialogViewFotografSecimi = getLayoutInflater().inflate(R.layout.layout_dialog_kamera_secimi, null);

        LinearLayout layoutSecimKamera = dialogViewFotografSecimi.findViewById(R.id.layoutSecimKamera);
        LinearLayout layoutSecimGaleri = dialogViewFotografSecimi.findViewById(R.id.layoutSecimGaleri);

        layoutSecimKamera.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                KamerayaBaglan();
                dialogFotografSecimi.dismiss();
            }
        });

        layoutSecimGaleri.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                GaleriyeBaglan();
                dialogFotografSecimi.dismiss();
            }
        });

        dialogFotografSecimi.setView(dialogViewFotografSecimi);
        dialogFotografSecimi.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialogFotografSecimi.show();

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

    @Override
    public void onActivityResult(int requestCode, int resultCode, Intent data){

        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == Enums.INTENT_REQUEST_CAMERA && resultCode == RESULT_OK)
        {
            Bitmap photo = null;
            try {
                photo = MediaStore.Images.Media.getBitmap(getContentResolver(), uploadPhotoUri);
                String path = FileHelper.FotografYukle(getApplicationContext(), photo);
                if(!path.isEmpty() && aktifSoru != null){
                    Cevap verilenCevap = soruDatabase.GetCevapBySoruId(aktifSoru.getSoruId());
                    if(verilenCevap == null){
                        Cevap cevap = new Cevap();
                        cevap.setSoruId(aktifSoru.getSoruId());
                        cevap.setCevapDegeri(0);
                        cevap.setOlusturanKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
                        cevap.setTesisKoduId(0);
                        soruDatabase.CevapEkle(cevap);

                        verilenCevap = soruDatabase.GetCevapBySoruId(aktifSoru.getSoruId());
                    }
                    CevapFotografIliski cevapFotografIliski = new CevapFotografIliski();
                    cevapFotografIliski.setCevapId(verilenCevap.getCevapId());
                    cevapFotografIliski.setDosyaYolu(path);
                    soruDatabase.FotografEkle(cevapFotografIliski);
                    listSorular.getAdapter().notifyDataSetChanged();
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
                String path = FileHelper.FotografYukle(getApplicationContext(), photo);
                if(!path.isEmpty() && aktifSoru != null){
                    Cevap verilenCevap = soruDatabase.GetCevapBySoruId(aktifSoru.getSoruId());
                    if(verilenCevap == null){
                        Cevap cevap = new Cevap();
                        cevap.setSoruId(aktifSoru.getSoruId());
                        cevap.setCevapDegeri(0);
                        cevap.setOlusturanKullaniciId(SessionUser.kullaniciBilgisi.getKullaniciId());
                        cevap.setTesisKoduId(0);
                        soruDatabase.CevapEkle(cevap);

                        verilenCevap = soruDatabase.GetCevapBySoruId(aktifSoru.getSoruId());
                    }
                    CevapFotografIliski cevapFotografIliski = new CevapFotografIliski();
                    cevapFotografIliski.setCevapId(verilenCevap.getCevapId());
                    cevapFotografIliski.setDosyaYolu(path);
                    soruDatabase.FotografEkle(cevapFotografIliski);
                    listSorular.getAdapter().notifyDataSetChanged();
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

    }

    public void ScrollToTop(int position){

        smoothScroller = new LinearSmoothScroller(getApplicationContext()) {
            @Override protected int getVerticalSnapPreference() {
                return LinearSmoothScroller.SNAP_TO_START;
            }

            @Override
            protected void onStop() {
                super.onStop();

                AdapterSoru.MyViewHolder holder = (AdapterSoru.MyViewHolder) listSorular.findViewHolderForAdapterPosition(position);
                if(holder != null){
                    RelativeLayout layoutSoruContainer = holder.itemView.findViewById(R.id.layoutSoruContainer);
                    RelativeLayout layoutTop = holder.itemView.findViewById(R.id.layoutTop);
                    TextView txtSoruBaslik = holder.itemView.findViewById(R.id.txtSoruNumarasi);
                    ImageView imgNotEkle = holder.itemView.findViewById(R.id.imgNotEkle);
                    ImageView imgKamera = holder.itemView.findViewById(R.id.imgKamera);
                    ImageView imgSoruAciklamasi = holder.itemView.findViewById(R.id.imgSoruAciklamasi);

                    Animation anim = new AlphaAnimation(0.0f, 1.0f);
                    anim.setDuration(100);
                    anim.setStartOffset(20);
                    anim.setRepeatMode(Animation.REVERSE);
                    anim.setRepeatCount(5);
                    layoutSoruContainer.startAnimation(anim);

                    holder.itemView.setBackgroundColor(getResources().getColor(R.color.colorSelectedSoruBold));
                    layoutTop.setBackgroundColor(getResources().getColor(R.color.colorSelectedSoruLight));
                    txtSoruBaslik.setBackgroundColor(getResources().getColor(R.color.colorSelectedSoruBold));

                    if(imgNotEkle != null && imgNotEkle.getDrawable() == getResources().getDrawable(R.drawable.ic_soru_yorum_passive))
                    {
                        imgNotEkle.setImageDrawable(getResources().getDrawable(R.drawable.ic_soru_yorum_passive_selected));
                    }

                    if(imgKamera != null && imgKamera.getDrawable() == getResources().getDrawable(R.drawable.ic_soru_photo_passive))
                    {
                        imgKamera.setImageDrawable(getResources().getDrawable(R.drawable.ic_soru_photo_passive_selected));
                    }

                    if(imgSoruAciklamasi != null && imgSoruAciklamasi.getDrawable() == getResources().getDrawable(R.drawable.ic_soru_info_passive))
                    {
                        imgSoruAciklamasi.setImageDrawable(getResources().getDrawable(R.drawable.ic_soru_info_passive_selected));
                    }
                }

                layoutFilter.setVisibility(View.GONE);
                arkaPlanLayout.setBackgroundColor(Color.TRANSPARENT);

            }
        };

        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) listSorular.getLayoutManager();
        smoothScroller.setTargetPosition(position);
        linearLayoutManager.startSmoothScroll(smoothScroller);

    }

    public void ScrollToTopAramaSonucu(ModelAramaSonucu modelAramaSonucu){

        if(modelAramaSonucu.kategoriId != currentKategoriId)
            KategoriyeGoreSoruGetir(kodAlanlariDatabase.GetKodAlanlariById(modelAramaSonucu.kategoriId), true);

        smoothScroller = new LinearSmoothScroller(getApplicationContext()) {
            @Override protected int getVerticalSnapPreference() {
                return LinearSmoothScroller.SNAP_TO_START;
            }

            @Override
            protected void onStop() {
                super.onStop();

                layoutFilter.setVisibility(View.GONE);
                arkaPlanLayout.setBackgroundColor(Color.TRANSPARENT);

                Handler handler = new Handler();
                handler.postDelayed(new Runnable(){
                    @Override
                    public void run(){
                        AdapterSoru.MyViewHolder holder = (AdapterSoru.MyViewHolder) listSorular.findViewHolderForAdapterPosition(modelAramaSonucu.positionSoru);
                        if(holder != null){
                            RelativeLayout layoutSoruContainer = holder.itemView.findViewById(R.id.layoutSoruContainer);
                            RelativeLayout layoutTop = holder.itemView.findViewById(R.id.layoutTop);
                            TextView txtSoruBaslik = holder.itemView.findViewById(R.id.txtSoruNumarasi);

                            Animation anim = new AlphaAnimation(0.0f, 1.0f);
                            anim.setDuration(100);
                            anim.setStartOffset(20);
                            anim.setRepeatMode(Animation.REVERSE);
                            anim.setRepeatCount(5);
                            layoutSoruContainer.startAnimation(anim);

                            holder.itemView.setBackgroundColor(getResources().getColor(R.color.colorSelectedSoruBold));
                            layoutTop.setBackgroundColor(getResources().getColor(R.color.colorSelectedSoruLight));
                            txtSoruBaslik.setBackgroundColor(getResources().getColor(R.color.colorSelectedSoruBold));
                        }
                    }
                }, 1000);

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
        AdapterKategoriIkon kategoriIkonAdapter = new AdapterKategoriIkon(this, kategoriListesi);
        listeKategoriIkon.setAdapter(kategoriIkonAdapter);

        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this);
        linearLayoutManager.setOrientation(LinearLayoutManager.VERTICAL);
        listeKategoriIkon.setLayoutManager(linearLayoutManager);
    }

    private void InitializeComponents() {

        lblToplamSorular = findViewById(R.id.lblToplamSorular);
        lblCevaplananSorular = findViewById(R.id.lblCevaplananSorular);
        lblCevaplanmayanSorular = findViewById(R.id.lblCevaplanmayanSorular);
        txtToplamSoruSayisi = findViewById(R.id.txtToplamSoruSayisi);
        txtCevaplananSoruSayisi = findViewById(R.id.txtCevaplananSoruSayisi);
        txtCevaplanmayanSoruSayisi = findViewById(R.id.txtCevaplanmayanSoruSayisi);
        linkToplamSorular = findViewById(R.id.linkToplamSorular);
        linkCevaplananSorular = findViewById(R.id.linkCevaplananSorular);
        linkCevaplanmayanSorular = findViewById(R.id.linkCevaplanmayanSorular);
        layoutKategori = findViewById(R.id.layoutKategori);
        layoutFilter = findViewById(R.id.layoutFilter);
        arkaPlanLayout = findViewById(R.id.arkaPlanLayout);
        layoutKategoriIkonlari = findViewById(R.id.layoutKategoriIkonlari);
        listeKategori = findViewById(R.id.listeKategori);
        listeKategoriIkon = findViewById(R.id.listeKategoriIkon);
        listSorular = findViewById(R.id.listSorular);
//        listKapasiteSorulari = findViewById(R.id.listKapasiteSorulari);
        edtAraSoruNo = findViewById(R.id.edtAraSoruNo);
        edtAraTebligNo = findViewById(R.id.edtAraTebligNo);
        btnAramaYap = findViewById(R.id.btnAramaYap);
        layoutIstatistik = findViewById(R.id.layoutIstatistik);
        layoutSoruAciklama = findViewById(R.id.layoutSoruAciklama);
        txtSoruAciklama = findViewById(R.id.txtSoruAciklama);
        txtKategoriBasligi = findViewById(R.id.txtKategoriBasligi);
        kodAlanlariDatabase = new KodAlanlariDatabase(getApplicationContext());
        soruDatabase = new SoruDatabase(getApplicationContext());
        tesisDatabase = new TesisDatabase(getApplicationContext());
        formDatabase = new FormDatabase(getApplicationContext());

        int tesisId = getIntent().getIntExtra("tesisId", 0);
        if(tesisId > 0)
            tesisBilgisi = tesisDatabase.GetTesisBilgisi(tesisId);

        List<TesisOzellik> ozelliks = tesisDatabase.GetTesisOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);
        int tesisTurId = ozelliks.get(0).getAltTurId();
        formBilgileri = formDatabase.SelectFormBilgileriByTesisTurId(tesisTurId);

        linkKunyeBilgileri = findViewById(R.id.linkKunyeBilgileri);

        List<FormKategoriIliski> kategoriIliskiListesi = formDatabase.SelectFormKategoriBilgileri(formBilgileri.getFormBilgileriId());

        for(FormKategoriIliski formKategoriIliski:kategoriIliskiListesi){
            kategoriListesi.add(kodAlanlariDatabase.GetKodAlanlariById(formKategoriIliski.getKodAlanlariId()));
        }

    }

    @RequiresApi(api = Build.VERSION_CODES.N)
    public void SorulariAyir(View view) {
        LinearLayout clickedLink = (LinearLayout) view;

        linkCevaplananSorular.setBackgroundColor(getResources().getColor(R.color.colorGraySoft));
        linkCevaplanmayanSorular.setBackgroundColor(getResources().getColor(R.color.colorGraySoft));
        linkToplamSorular.setBackgroundColor(getResources().getColor(R.color.colorGraySoft));
        lblToplamSorular.setTextColor(getResources().getColor(R.color.colorSecondary));
        txtToplamSoruSayisi.setTextColor(getResources().getColor(R.color.colorSecondary));
        lblCevaplananSorular.setTextColor(getResources().getColor(R.color.colorSecondary));
        txtCevaplananSoruSayisi.setTextColor(getResources().getColor(R.color.colorSecondary));
        lblCevaplanmayanSorular.setTextColor(getResources().getColor(R.color.colorSecondary));
        txtCevaplanmayanSoruSayisi.setTextColor(getResources().getColor(R.color.colorSecondary));

        clickedLink.setBackgroundColor(getResources().getColor(R.color.colorSecondary));

        List<Soru> tumSorular = soruDatabase.SorulariGetirByKategoriId(currentKategoriId, formBilgileri.getFormBilgileriId());
        List<Integer> tumSorularIds = tumSorular.stream().map(Soru::getSoruId).collect(Collectors.toList());

        List<Cevap> listeCevaplar = soruDatabase.GetAllCevaplarByKategoriId(currentKategoriId);
        List<Soru> cevaplanmayanSorular = new ArrayList<>();
        List<Soru> cevaplananSorular = new ArrayList<>();

        for(Cevap cevap:listeCevaplar){

            Soru soru = tumSorular
                    .stream()
                    .filter(s -> s.getSoruId() == cevap.getSoruId())
                    .collect(Collectors.toList()).get(0);

            if(tumSorularIds.contains(cevap.getSoruId()))
                cevaplananSorular.add(soru);

        }

        for(Soru soru:tumSorular){
            if(!cevaplananSorular.contains(soru))
                cevaplanmayanSorular.add(soru);
        }

        if(clickedLink == linkToplamSorular){
            lblToplamSorular.setTextColor(getResources().getColor(R.color.colorWhite));
            txtToplamSoruSayisi.setTextColor(getResources().getColor(R.color.colorWhite));

            List<Soru> sorular = tumSorular;
            AdapterSoru soruAdapter = new AdapterSoru(ActivitySiniflandirma.this, sorular);
            soruAdapter.setHasStableIds(true);
            listSorular.setAdapter(soruAdapter);
        }
        else if(clickedLink == linkCevaplananSorular){
            lblCevaplananSorular.setTextColor(getResources().getColor(R.color.colorWhite));
            txtCevaplananSoruSayisi.setTextColor(getResources().getColor(R.color.colorWhite));

            List<Soru> sorular = cevaplananSorular;
            AdapterSoru soruAdapter = new AdapterSoru(ActivitySiniflandirma.this, sorular);
            soruAdapter.setHasStableIds(true);
            listSorular.setAdapter(soruAdapter);
        }
        else if(clickedLink == linkCevaplanmayanSorular){
            lblCevaplanmayanSorular.setTextColor(getResources().getColor(R.color.colorWhite));
            txtCevaplanmayanSoruSayisi.setTextColor(getResources().getColor(R.color.colorWhite));

            List<Soru> sorular = cevaplanmayanSorular;
            AdapterSoru soruAdapter = new AdapterSoru(ActivitySiniflandirma.this, sorular);
            soruAdapter.setHasStableIds(true);
            listSorular.setAdapter(soruAdapter);
        }
    }

    public void KategoriAcKapat() {

        layoutKategori.toggle();
        if(layoutKategori.isExpanded()){
            listeKategoriIkon.setVisibility(View.VISIBLE);
            arkaPlanLayout.setBackgroundColor(Color.TRANSPARENT);
        }
        else{
            listeKategoriIkon.setVisibility(View.GONE);
            arkaPlanLayout.setBackgroundColor(Color.parseColor("#99000000"));
        }

    }

    public void FiltreAcKapat() {

        if(layoutFilter.getVisibility() == View.VISIBLE)
            layoutFilter.setVisibility(View.GONE);
        else
            layoutFilter.setVisibility(View.VISIBLE);

        if(layoutKategori.isExpanded()){
            layoutKategori.toggle();
            listeKategoriIkon.setVisibility(View.VISIBLE);
        }

        if(layoutFilter.getVisibility() == View.GONE){
            arkaPlanLayout.setBackgroundColor(Color.TRANSPARENT);
        }
        else{
            arkaPlanLayout.setBackgroundColor(Color.parseColor("#99000000"));
        }

    }

    public void GuncelleKategoriVerileri(){
        listeKategori.getAdapter().notifyDataSetChanged();
    }

    public void SiniflandirmayiBitir(View view) {
        Intent intent = new Intent(ActivitySiniflandirma.this, ActivitySiniflandirmaOzeti.class);
        intent.putExtra("tesisId", tesisBilgisi.getTesisId());
        startActivity(intent);
    }

    public void NotlaraGit(View view) {
        startActivity(new Intent(ActivitySiniflandirma.this, ActivityNotlar.class));
    }
}
