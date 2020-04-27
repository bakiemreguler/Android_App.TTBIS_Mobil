package com.ttbis.ttbis_mobil_uygulama.Fragment;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.AsyncTask;
import android.os.Bundle;
import android.text.Editable;
import android.text.InputType;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.ListView;
import android.widget.RelativeLayout;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.ttbis.ttbis_mobil_uygulama.ActivityIlkAktarim;
import com.ttbis.ttbis_mobil_uygulama.ActivitySiniflandirma;
import com.ttbis.ttbis_mobil_uygulama.ActivityTesisDetay;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterBelgeSahibi;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterMalSahibi;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterOzellik;
import com.ttbis.ttbis_mobil_uygulama.Adapter.AdapterRuhsatBilgisi;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.ApiFunctions;
import com.ttbis.ttbis_mobil_uygulama.ApiFunctions.TesisFunctions;
import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Database.TesisDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisAltIsletici;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisBelgeSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisEkOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisMalSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisRuhsatBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisUygulamaVerileri;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;
import com.ttbis.ttbis_mobil_uygulama.Helper.GeneralHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.LogHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;
import com.ttbis.ttbis_mobil_uygulama.Helper.ValidationHelper;
import com.ttbis.ttbis_mobil_uygulama.Model.ApiResult;
import com.ttbis.ttbis_mobil_uygulama.R;

import org.apache.commons.text.WordUtils;
import org.apache.http.NameValuePair;
import org.apache.http.message.BasicNameValuePair;

import java.util.ArrayList;
import java.util.List;

public class FragmentTesisKunyeBilgileri extends Fragment {

    //region Tanımlamalar

    //region Genel Değişkenler

    Tesis tesisBilgisi;
    TesisUygulamaVerileri tesisUygulamaVerileri;
    TextView txtTesisAdiBaslik;
    TesisDatabase tesisDatabase;
    KodAlanlariDatabase kodAlanlariDatabase;
    View view;
    Button btnSenkronizeEt;
    Button btnSiniflandirmayaGit;
    AlertDialog dialogLoading = null;
    View progressView = null;

    //endregion

    //region Bilgiler Kısmındaki EditText ve Spinner Tanımlamaları

    EditText edtAd;
    EditText edtAdres;
    EditText edtSureYil;
    EditText edtIsletmeci;
    Spinner spnIl;
    Spinner spnIlce;
    Spinner spnDosyaTuru;
    EditText labelOzellik;
    EditText labelBelgeSahibi;
    EditText labelMalSahibi;
    EditText labelRuhsatBilgisi;

    //endregion

    //region Ozellik Kayit Popup

    Spinner spnOzellikTur;
    Spinner spnOzellikAltTur;
    Spinner spnOzellikSinif;
    Button btnOzellikKaydet;

    //endregion

    //region Belge Sahibi Kayit Popup

    EditText edtBelgeSahibiAdi;
    EditText edtBelgeSahibiTcVkn;
    EditText edtVergiDairesi;
    Button btnBelgeSahibiKaydet;

    //endregion

    //region Mal Sahibi Kayit Popup

    EditText edtMalSahibi;
    Button btnMalSahibiKaydet;

    //endregion

    //region Ruhsat Bilgileri Kayit Popup

    EditText edtAda;
    EditText edtPafta;
    EditText edtParsel;
    Button btnRuhsatBilgisiKaydet;

    //endregion

    //region Dialog Tanımlamaları

    AlertDialog dialogYeniOzellikEkle;
    View dialogViewYeniOzellikEkle;

    AlertDialog dialogYeniBelgeSahibiEkle;
    View dialogViewYeniBelgeSahibiEkle;

    AlertDialog dialogYeniMalSahibiEkle;
    View dialogViewYeniMalSahibiEkle;

    AlertDialog dialogYeniRuhsatBilgisiEkle;
    View dialogViewYeniRuhsatBilgisiEkle;

    //endregion

    //region Çoklu Tabloların Düzenleme Butonları

    ImageView imgButtonDuzenleOzellik;
    ImageView imgButtonDuzenleBelgeSahibi;
    ImageView imgButtonDuzenleMalSahibi;
    ImageView imgButtonDuzenleRuhsatBilgisi;

    //endregion

    //region Çoklu Listelerin Tanımlanması

    ListView listOzellikBilgileri;
    ViewGroup listOzellikBilgileriHeader;

    ListView listBelgeSahipleri;
    ViewGroup listBelgeSahipleriHeader;

    ListView listMalSahipleri;
    ViewGroup listMalSahipleriHeader;

    ListView listRuhsatBilgileri;
    ViewGroup listRuhsatBilgileriHeader;

    //endregion

    //region Veri Olmayan Durumlarda Çıkacak Olan Layoutların Tanımlanması

    RelativeLayout emptyOzellik;
    RelativeLayout emptyBelgeSahibi;
    RelativeLayout emptyMalSahibi;
    RelativeLayout emptyRuhsat;

    //endregion

    //region Çoklu Listelere Ait Layout Tanımlamaları

    RelativeLayout layoutOzellik;
    RelativeLayout layoutBelgeSahibi;
    RelativeLayout layoutMalSahibi;
    RelativeLayout layoutRuhsatBilgileri;

    //endregion

    //endregion

    //region Sayfa İlk Açıldığında Çalışacak OnCreateView Metodu

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {

        view = inflater.inflate(R.layout.layout_fragment_tesis_kunye_bilgileri, container, false);

        InitializeComponents();
        InitializeTesisUygulamaVerileri();
        InitializeKunyeBilgileriDegisiklikIslemleri();

        //region Tesis Bilgileri Atama İşlemi

        if(tesisBilgisi != null){
            int ilKodAlaniId = kodAlanlariDatabase.GetKodAlanlariByKategoriAndEkKod(Enums.KOD_KATEGORI_IL, tesisBilgisi.getIlKodu()).getKodAlanlariId();
            DosyaTuruSpinnerDoldur();
            IlSpinnerDoldur();
            IlceSpinnerDoldur(ilKodAlaniId, false);
            DegerleriAta();
        }

        //endregion

        //region Özellik Düzenleme Butonu

        imgButtonDuzenleOzellik.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(imgButtonDuzenleOzellik.getBackground().getConstantState().equals(getResources().getDrawable(R.drawable.bordered_background_success).getConstantState())){
                    tesisDatabase.TesisOzellikSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                    layoutOzellik.setVisibility(View.GONE);
                    imgButtonDuzenleOzellik.setBackground(getResources().getDrawable(R.drawable.bordered_background_error));
                    imgButtonDuzenleOzellik.setImageDrawable(getResources().getDrawable(R.drawable.ic_edit_primary));
                    OzellikYazisiniAta();
                }
                else{
                    UygulamadaOzellikYoksaBelgedekiniUygulamadaOlarakKaydet();
                    OzellikListele();
                    LayoutGorunurYap(layoutOzellik);
                    imgButtonDuzenleOzellik.setBackground(getResources().getDrawable(R.drawable.bordered_background_success));
                    imgButtonDuzenleOzellik.setImageDrawable(getResources().getDrawable(R.drawable.ic_geridon));
                }
            }
        });

        //endregion

        //region Belge Sahibi Düzenleme Butonu

        imgButtonDuzenleBelgeSahibi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(imgButtonDuzenleBelgeSahibi.getBackground().getConstantState().equals(getResources().getDrawable(R.drawable.bordered_background_success).getConstantState())){
                    tesisDatabase.TesisBelgeSahibiSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                    layoutBelgeSahibi.setVisibility(View.GONE);
                    imgButtonDuzenleBelgeSahibi.setBackground(getResources().getDrawable(R.drawable.bordered_background_error));
                    imgButtonDuzenleBelgeSahibi.setImageDrawable(getResources().getDrawable(R.drawable.ic_edit_primary));
                    BelgeSahibiYazisiniAta();
                }
                else{
                    UygulamadaBelgeSahibiYoksaBelgedekiniUygulamadaOlarakKaydet();
                    BelgeSahibiListele();
                    LayoutGorunurYap(layoutBelgeSahibi);
                    imgButtonDuzenleBelgeSahibi.setBackground(getResources().getDrawable(R.drawable.bordered_background_success));
                    imgButtonDuzenleBelgeSahibi.setImageDrawable(getResources().getDrawable(R.drawable.ic_geridon));
                }
            }
        });

        //endregion

        //region Mal Sahibi Düzenleme Butonu

        imgButtonDuzenleMalSahibi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(imgButtonDuzenleMalSahibi.getBackground().getConstantState().equals(getResources().getDrawable(R.drawable.bordered_background_success).getConstantState())){
                    tesisDatabase.TesisMalSahibiSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                    layoutMalSahibi.setVisibility(View.GONE);
                    imgButtonDuzenleMalSahibi.setBackground(getResources().getDrawable(R.drawable.bordered_background_error));
                    imgButtonDuzenleMalSahibi.setImageDrawable(getResources().getDrawable(R.drawable.ic_edit_primary));
                    MalSahibiYazisiniAta();
                }
                else{
                    UygulamadaMalSahibiYoksaBelgedekiniUygulamadaOlarakKaydet();
                    MalSahibiListele();
                    LayoutGorunurYap(layoutMalSahibi);
                    imgButtonDuzenleMalSahibi.setBackground(getResources().getDrawable(R.drawable.bordered_background_success));
                    imgButtonDuzenleMalSahibi.setImageDrawable(getResources().getDrawable(R.drawable.ic_geridon));
                }
            }
        });

        //endregion

        //region Ruhsat Bilgisi Düzenleme Butonu

        imgButtonDuzenleRuhsatBilgisi.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {

                if(imgButtonDuzenleRuhsatBilgisi.getBackground().getConstantState().equals(getResources().getDrawable(R.drawable.bordered_background_success).getConstantState())){
                    tesisDatabase.TesisRuhsatBilgisiSil(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                    layoutRuhsatBilgileri.setVisibility(View.GONE);
                    imgButtonDuzenleRuhsatBilgisi.setBackground(getResources().getDrawable(R.drawable.bordered_background_error));
                    imgButtonDuzenleRuhsatBilgisi.setImageDrawable(getResources().getDrawable(R.drawable.ic_edit_primary));
                    RuhsatBilgisiYazisiniAta();
                }
                else{
                    UygulamadaRuhsatBilgileriYoksaBelgedekiniUygulamadaOlarakKaydet();
                    RuhsatBilgisiListele();
                    LayoutGorunurYap(layoutRuhsatBilgileri);
                    imgButtonDuzenleRuhsatBilgisi.setBackground(getResources().getDrawable(R.drawable.bordered_background_success));
                    imgButtonDuzenleRuhsatBilgisi.setImageDrawable(getResources().getDrawable(R.drawable.ic_geridon));
                }
            }
        });

        //endregion

        //region Senkronize Et Butonu

        btnSenkronizeEt.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                new TesisBilgileriSenkronizeEt().execute();
            }
        });

        //endregion

        //region Sınıflandırmaya Git Butonu

        btnSiniflandirmayaGit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent intent = new Intent(getActivity(), ActivitySiniflandirma.class);
                intent.putExtra("tesisId", tesisBilgisi.getTesisId());
                intent.putExtra("tesisKoduId", ((ActivityTesisDetay) getActivity()).tesisKoduId);
                startActivity(intent);
            }
        });

        //endregion

        return view;

    }

    private void InitializeTesisUygulamaVerileri() {
        TesisUygulamaVerileri mevcutTesisUygulamaVerileri = tesisDatabase.TesisUygulamaVerileriGetir(tesisBilgisi.getTesisId());
        if(mevcutTesisUygulamaVerileri == null){
            TesisUygulamaVerileri eklenecekTesisUygulamaVerileri = new TesisUygulamaVerileri();
            eklenecekTesisUygulamaVerileri.setTesisId(tesisBilgisi.getTesisId());
            eklenecekTesisUygulamaVerileri.setAdres(tesisBilgisi.getAdres());
            eklenecekTesisUygulamaVerileri.setBoylam(tesisBilgisi.getBoylam());
            eklenecekTesisUygulamaVerileri.setDosyaTurId(tesisBilgisi.getDosyaTurId());
            eklenecekTesisUygulamaVerileri.setEnlem(tesisBilgisi.getEnlem());
            eklenecekTesisUygulamaVerileri.setIlAdi(tesisBilgisi.getIlAdi());
            eklenecekTesisUygulamaVerileri.setIlceAdi(tesisBilgisi.getIlceAdi());
            eklenecekTesisUygulamaVerileri.setIlKodu(tesisBilgisi.getIlKodu());
            eklenecekTesisUygulamaVerileri.setSureYil(tesisBilgisi.getSureYil());
            eklenecekTesisUygulamaVerileri.setTesisAdi(tesisBilgisi.getTesisAdi());
            eklenecekTesisUygulamaVerileri.setTesisIsletmeci(tesisBilgisi.getTesisIsletmeci());
            tesisUygulamaVerileri = tesisDatabase.TesisUygulamaBilgileriEkle(eklenecekTesisUygulamaVerileri);
        }
        else{
            tesisUygulamaVerileri = mevcutTesisUygulamaVerileri;
        }
    }

    //endregion

    //region Yardımcı ve Tanımlayıcı Metotlar

    private void InitializeComponents(){

        try{
            ActivityTesisDetay activityTesisDetay = (ActivityTesisDetay) getActivity();

            btnSenkronizeEt = view.findViewById(R.id.btnSenkronizeEt);
            btnSiniflandirmayaGit = view.findViewById(R.id.btnSiniflandirmayaGit);

            edtAd = (EditText) view.findViewById(R.id.edtAd);
            edtAdres = (EditText) view.findViewById(R.id.edtAdres);
            edtSureYil = (EditText) view.findViewById(R.id.edtSureYil);
            edtIsletmeci = (EditText) view.findViewById(R.id.edtIsletmeci);
            spnIl = (Spinner) view.findViewById(R.id.spnIl);
            spnIlce = (Spinner) view.findViewById(R.id.spnIlce);
            spnDosyaTuru = (Spinner) view.findViewById(R.id.spnDosyaTuru);
            txtTesisAdiBaslik = (TextView) view.findViewById(R.id.txtTesisAdiBaslik);

            listOzellikBilgileri = (ListView) view.findViewById(R.id.listOzellikBilgileri);
            listBelgeSahipleri = (ListView) view.findViewById(R.id.listBelgeSahipleri);
            listMalSahipleri = (ListView) view.findViewById(R.id.listMalSahipleri);
            listRuhsatBilgileri = (ListView) view.findViewById(R.id.listRuhsatBilgileri);

            emptyOzellik = (RelativeLayout) view.findViewById(R.id.emptyOzellik);
            emptyBelgeSahibi = (RelativeLayout) view.findViewById(R.id.emptyBelgeSahipleri);
            emptyMalSahibi = (RelativeLayout) view.findViewById(R.id.emptyMalSahibi);
            emptyRuhsat = (RelativeLayout) view.findViewById(R.id.emptyRuhsat);

            listRuhsatBilgileri.setEmptyView(emptyRuhsat);
            listOzellikBilgileri.setEmptyView(emptyOzellik);
            listBelgeSahipleri.setEmptyView(emptyBelgeSahibi);
            listMalSahipleri.setEmptyView(emptyMalSahibi);

            tesisDatabase = new TesisDatabase(getActivity().getApplicationContext());
            kodAlanlariDatabase = new KodAlanlariDatabase(getActivity().getApplicationContext());
            tesisBilgisi = activityTesisDetay.tesisBilgisi;

            labelOzellik = view.findViewById(R.id.labelOzellik);
            labelBelgeSahibi = view.findViewById(R.id.labelBelgeSahibi);
            labelMalSahibi = view.findViewById(R.id.labelMalSahibi);
            labelRuhsatBilgisi = view.findViewById(R.id.labelRuhsatBilgisi);

            layoutOzellik = view.findViewById(R.id.layoutOzellik);
            layoutBelgeSahibi = view.findViewById(R.id.layoutBelgeSahibi);
            layoutMalSahibi = view.findViewById(R.id.layoutMalSahibi);
            layoutRuhsatBilgileri = view.findViewById(R.id.layoutRuhsatBilgileri);

            imgButtonDuzenleOzellik = view.findViewById(R.id.imgButtonDuzenleOzellik);
            imgButtonDuzenleBelgeSahibi = view.findViewById(R.id.imgButtonDuzenleBelgeSahibi);
            imgButtonDuzenleMalSahibi = view.findViewById(R.id.imgButtonDuzenleMalSahibi);
            imgButtonDuzenleRuhsatBilgisi = view.findViewById(R.id.imgButtonDuzenleRuhsatBilgisi);
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    private void DegerleriAta(){

        try{
            DegerAta(edtAd, tesisUygulamaVerileri.getTesisAdi());
            DegerAta(edtAdres, tesisUygulamaVerileri.getAdres());
            DegerAta(edtSureYil, String.valueOf(tesisUygulamaVerileri.getSureYil()));
            DegerAta(edtIsletmeci, tesisUygulamaVerileri.getTesisIsletmeci());

            txtTesisAdiBaslik.setText(WordUtils.capitalizeFully(tesisBilgisi.getTesisAdi()) + " (" + tesisBilgisi.getBelgeNo() + ")");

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

            for (int i = 0; i < spnDosyaTuru.getCount(); i++) {
                KodAlanlari kodAlanlari = (KodAlanlari) spnDosyaTuru.getItemAtPosition(i);
                if (kodAlanlari.getKodAlanlariId() == tesisUygulamaVerileri.getDosyaTurId()) {
                    spnDosyaTuru.setSelection(i);
                    break;
                }
            }

            OzellikYazisiniAta();
            MalSahibiYazisiniAta();
            BelgeSahibiYazisiniAta();
            RuhsatBilgisiYazisiniAta();
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    private void DegerleriSenkronizeEt(){

        try{
            if(!edtAd.isEnabled())
                DegerAta(edtAd, tesisBilgisi.getTesisAdi());

            if(!edtAdres.isEnabled())
                DegerAta(edtAdres, tesisBilgisi.getAdres());

            if(!edtSureYil.isEnabled())
                DegerAta(edtSureYil, String.valueOf(tesisBilgisi.getSureYil()));

            if(!edtIsletmeci.isEnabled())
                DegerAta(edtIsletmeci, tesisBilgisi.getTesisIsletmeci());

            txtTesisAdiBaslik.setText(WordUtils.capitalizeFully(tesisBilgisi.getTesisAdi()) + " (" + tesisBilgisi.getBelgeNo() + ")");

            if(!spnIl.isEnabled() && !spnIlce.isEnabled()){
                for (int i = 0; i < spnIl.getCount(); i++) {
                    KodAlanlari kodAlanlari = (KodAlanlari) spnIl.getItemAtPosition(i);
                    if (kodAlanlari.getEkKod().equals(tesisBilgisi.getIlKodu())) {
                        spnIl.setSelection(i);
                        break;
                    }
                }

                for (int i = 0; i < spnIlce.getCount(); i++) {
                    KodAlanlari kodAlanlari = (KodAlanlari) spnIlce.getItemAtPosition(i);
                    if (kodAlanlari.getEkKod().equals(tesisBilgisi.getIlceKodu())) {
                        spnIlce.setSelection(i);
                        break;
                    }
                }
            }

            if(!spnDosyaTuru.isEnabled()){
                for (int i = 0; i < spnDosyaTuru.getCount(); i++) {
                    KodAlanlari kodAlanlari = (KodAlanlari) spnDosyaTuru.getItemAtPosition(i);
                    if (kodAlanlari.getKodAlanlariId() == tesisBilgisi.getDosyaTurId()) {
                        spnDosyaTuru.setSelection(i);
                        break;
                    }
                }
            }

            OzellikYazisiniAta();
            MalSahibiYazisiniAta();
            BelgeSahibiYazisiniAta();
            RuhsatBilgisiYazisiniAta();
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    private void DegerAta(EditText editText, String deger){

        try{
            if(StringHelper.IsStringValid(deger) && !deger.equals("0")){
                editText.setText(WordUtils.capitalizeFully(deger));
            }
            else{
                editText.setText("");
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    private void BelgeVerisiniGeriAta(View inputInfo){

        if(inputInfo == edtAd){
            DegerAta(edtAd, tesisBilgisi.getTesisAdi());
        }
        else if(inputInfo == spnDosyaTuru){
            for (int i = 0; i < spnDosyaTuru.getCount(); i++) {
                KodAlanlari kodAlanlari = (KodAlanlari) spnDosyaTuru.getItemAtPosition(i);
                if (kodAlanlari.getKodAlanlariId() == tesisBilgisi.getDosyaTurId()) {
                    spnDosyaTuru.setSelection(i);
                    break;
                }
            }
        }
        else if(inputInfo == spnIl){
            for (int i = 0; i < spnIl.getCount(); i++) {
                KodAlanlari kodAlanlari = (KodAlanlari) spnIl.getItemAtPosition(i);
                if (kodAlanlari.getEkKod().equals(tesisBilgisi.getIlKodu())) {
                    spnIl.setSelection(i);
                    break;
                }
            }
        }
        else if(inputInfo == spnIlce){
            for (int i = 0; i < spnIlce.getCount(); i++) {
                KodAlanlari kodAlanlari = (KodAlanlari) spnIlce.getItemAtPosition(i);
                if (kodAlanlari.getEkKod().equals(tesisBilgisi.getIlceKodu())) {
                    spnIlce.setSelection(i);
                    break;
                }
            }
        }
        else if(inputInfo == edtAdres){
            DegerAta(edtAdres, tesisBilgisi.getAdres());
        }
        else if(inputInfo == edtIsletmeci){
            DegerAta(edtIsletmeci, tesisBilgisi.getTesisIsletmeci());
        }
        else if(inputInfo == edtSureYil){
            DegerAta(edtSureYil, String.valueOf(tesisBilgisi.getSureYil()));
        }

    }

    private void ListViewHeightAyarla(){
        GeneralHelper.SetListViewHeight(listRuhsatBilgileri);
        GeneralHelper.SetListViewHeight(listMalSahipleri);
        GeneralHelper.SetListViewHeight(listOzellikBilgileri);
        GeneralHelper.SetListViewHeight(listBelgeSahipleri);
    }

    private View IslemYapilacakEditTextBul(ImageView buttonDuzenle){

        switch (buttonDuzenle.getTag().toString()){
            case "duzenleAd":
                return edtAd;
            case "duzenleTur":
                return spnDosyaTuru;
            case "duzenleIl":
                return spnIl;
            case "duzenleIlce":
                return spnIlce;
            case "duzenleAdres":
                return edtAdres;
            case "duzenleIsletmeci":
                return edtIsletmeci;
            case "duzenleSureYil":
                return edtSureYil;
            default:
                return null;
        }

    }

    private void LayoutGorunurYap(RelativeLayout gorunecekLayout){
        List<RelativeLayout> bakilacaklar = new ArrayList<>();
        bakilacaklar.add(layoutBelgeSahibi);
        bakilacaklar.add(layoutMalSahibi);
        bakilacaklar.add(layoutRuhsatBilgileri);
        bakilacaklar.add(layoutOzellik);

        for(RelativeLayout layout:bakilacaklar){
            layout.setVisibility(View.GONE);
        }

        gorunecekLayout.setVisibility(View.VISIBLE);
    }

    //endregion

    //region Tesis Künye Verilerinin Yanında Bulunan Düzenleme Butonları

    private void PasifYap(ImageView buttonDuzenle){

        try{
            Drawable pasifButonBackground = getResources().getDrawable(R.drawable.bordered_background_error);
            Drawable pasifEditTextBackground = getResources().getDrawable(R.drawable.edittext_input_passive);
            Drawable pasifButonResim = getResources().getDrawable(R.drawable.ic_edit_primary);
            Drawable pasifSpinnerBackground = getResources().getDrawable(R.drawable.spinner_passive);

            buttonDuzenle.setBackground(pasifButonBackground);
            buttonDuzenle.setImageDrawable(pasifButonResim);

            View editTextIslemYapilacak = IslemYapilacakEditTextBul(buttonDuzenle);

            if(editTextIslemYapilacak != null){
                editTextIslemYapilacak.setEnabled(false);

                if(editTextIslemYapilacak instanceof EditText){
                    editTextIslemYapilacak.setBackground(pasifEditTextBackground);
                    editTextIslemYapilacak.clearFocus();
                }
                else if(editTextIslemYapilacak instanceof Spinner){
                    editTextIslemYapilacak.setBackground(pasifSpinnerBackground);
                }

                BelgeVerisiniGeriAta(editTextIslemYapilacak);
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    private void AktifYap(ImageView buttonDuzenle){

        try{
            Drawable aktifButonBackground = getResources().getDrawable(R.drawable.bordered_background_success);
            Drawable aktifEditTextBackground = getResources().getDrawable(R.drawable.edittext_input_active);
            Drawable aktifButonResim = getResources().getDrawable(R.drawable.ic_geridon);
            Drawable aktifSpinnerBackground = getResources().getDrawable(R.drawable.spinner_active);

            buttonDuzenle.setBackground(aktifButonBackground);
            buttonDuzenle.setImageDrawable(aktifButonResim);

            View editTextIslemYapilacak = IslemYapilacakEditTextBul(buttonDuzenle);

            if(editTextIslemYapilacak != null){
                editTextIslemYapilacak.setEnabled(true);

                if(editTextIslemYapilacak instanceof EditText){
                    editTextIslemYapilacak.setBackground(aktifEditTextBackground);
                    editTextIslemYapilacak.requestFocus();
                }
                else if(editTextIslemYapilacak instanceof Spinner){
                    editTextIslemYapilacak.setBackground(aktifSpinnerBackground);
                }
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    public void AktifPasifYap(View imageView){

        try{
            ImageView buttonDuzenle = (ImageView) imageView; // Tıklanan Buton

            if(buttonDuzenle.getBackground().getConstantState().equals(getResources().getDrawable(R.drawable.bordered_background_success).getConstantState())){
                PasifYap(buttonDuzenle);
            }
            else{
                AktifYap(buttonDuzenle);
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    //endregion

    //region Künye Bilgileri Değişiklik İşlemleri

    public void InitializeKunyeBilgileriDegisiklikIslemleri(){

        //region Ad Değişikliği

        edtAd.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence girilenDeger, int i, int i1, int i2) {
                tesisUygulamaVerileri.setTesisAdi(girilenDeger.toString());
                tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);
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
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        //endregion

        //region Süre Yıl Değişikliği

        edtSureYil.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence charSequence, int i, int i1, int i2) {

            }

            @Override
            public void onTextChanged(CharSequence girilenDeger, int i, int i1, int i2) {
                tesisUygulamaVerileri.setSureYil(Integer.parseInt(girilenDeger.toString()));
                tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);
            }

            @Override
            public void afterTextChanged(Editable editable) {

            }
        });

        //endregion

    }

    //endregion

    //region İl, İlçe ve Dosya Türü Comboboxlarının Doldurulduğu Metotlar

    public void IlSpinnerDoldur(){

        try{
            List<KodAlanlari> ilListesi = kodAlanlariDatabase.GetKodAlanlariByKategoriId(Enums.KOD_KATEGORI_IL);

            ArrayAdapter adapter = new ArrayAdapter(getActivity(), R.layout.layout_spinner_text, ilListesi);
            adapter.setDropDownViewResource(R.layout.layout_spinner_dropdown);
            spnIl.setAdapter(adapter);

            spnIl.setEnabled(false);

            spnIl.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {

                    tesisUygulamaVerileri.setIlAdi(((KodAlanlari)spnIl.getSelectedItem()).getKodAlanlariAd());
                    tesisUygulamaVerileri.setIlKodu(((KodAlanlari)spnIl.getSelectedItem()).getEkKod());
                    tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);

                    String secilenIl = ((KodAlanlari) spnIl.getSelectedItem()).getEkKod();
                    String secilenIlce = ((KodAlanlari) spnIlce.getSelectedItem()).getEkKod();
                    if(!(secilenIl.equals(tesisBilgisi.getIlKodu()) && secilenIlce.equals(tesisBilgisi.getIlceKodu()))){
                        KodAlanlari selectedIlBilgileri = (KodAlanlari) spnIl.getSelectedItem();
                        IlceSpinnerDoldur(selectedIlBilgileri.getKodAlanlariId(), true);
                    }

                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    public void IlceSpinnerDoldur(int ilId, boolean enabled){

        try{
            List<KodAlanlari> ilceListesi = kodAlanlariDatabase.GetKodAlanlariByParentId(ilId);

            ArrayAdapter adapter = new ArrayAdapter(getActivity(), R.layout.layout_spinner_text, ilceListesi);
            adapter.setDropDownViewResource(R.layout.layout_spinner_dropdown);
            spnIlce.setAdapter(adapter);

            spnIlce.setEnabled(enabled);

            spnIlce.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {

                    tesisUygulamaVerileri.setIlceAdi(((KodAlanlari)spnIlce.getSelectedItem()).getKodAlanlariAd());
                    tesisUygulamaVerileri.setIlceKodu(((KodAlanlari)spnIlce.getSelectedItem()).getEkKod());
                    tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);

                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    public void DosyaTuruSpinnerDoldur(){

        try{
            List<KodAlanlari> dosyaTurListesi = kodAlanlariDatabase.GetKodAlanlariByKategoriId(Enums.KOD_KATEGORI_DOSYA_TURLERI);

            ArrayAdapter adapter = new ArrayAdapter(getActivity(), R.layout.layout_spinner_text, dosyaTurListesi);
            adapter.setDropDownViewResource(R.layout.layout_spinner_dropdown);
            spnDosyaTuru.setAdapter(adapter);

            spnDosyaTuru.setEnabled(false);

            spnDosyaTuru.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {

                    tesisUygulamaVerileri.setDosyaTurId(((KodAlanlari)spnDosyaTuru.getSelectedItem()).getKodAlanlariId());
                    tesisDatabase.TesisUygulamaBilgileriGuncelle(tesisUygulamaVerileri);

                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    private void KodAlanlariSpinnerDoldur(Spinner spinner, int kodKategoriId, int parentId){

        try{
            List<KodAlanlari> kodAlanlariListesi = new ArrayList<>();

            if(parentId > 0){
                kodAlanlariListesi = kodAlanlariDatabase.GetKodAlanlariByKategoriAndParentId(kodKategoriId, parentId);
            }
            else{
                kodAlanlariListesi = kodAlanlariDatabase.GetKodAlanlariByKategoriId(kodKategoriId);
            }

            if(kodAlanlariListesi.size() > 0){
                ArrayAdapter adapter = new ArrayAdapter(getActivity(), R.layout.layout_spinner_text, kodAlanlariListesi);
                adapter.setDropDownViewResource(R.layout.layout_spinner_dropdown);
                spinner.setAdapter(adapter);

                spinner.setEnabled(true);
                spinner.setBackground(getActivity().getResources().getDrawable(R.drawable.spinner_active));
            }
            else{
                spinner.setAdapter(null);
                spinner.setEnabled(false);
                spinner.setBackground(getActivity().getResources().getDrawable(R.drawable.spinner_passive));
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    //endregion

    //region Tesis Özellik İşlemleri

    public void OzellikListele(){

        try{
            List<TesisOzellik> ozellikListesi = tesisDatabase.GetTesisOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
            if(ozellikListesi != null){
                if(listOzellikBilgileriHeader == null){
                    listOzellikBilgileriHeader = (ViewGroup) getActivity().getLayoutInflater().inflate(R.layout.list_layout_ozellik_header, listOzellikBilgileriHeader, false);
                    listOzellikBilgileri.addHeaderView(listOzellikBilgileriHeader);
                }

                AdapterOzellik adapter = new AdapterOzellik(getActivity(), ozellikListesi);
                listOzellikBilgileri.setAdapter(adapter);
                ListViewHeightAyarla();
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    private void OzellikYazisiniAta() {
        List<TesisOzellik> uygulamadaOzellikListesi = tesisDatabase.GetTesisOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        List<TesisOzellik> belgedeOzellikListesi = tesisDatabase.GetTesisOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

        if(uygulamadaOzellikListesi.size() > 0)
            DegerAta(labelOzellik, StringHelper.TesisOzellikStringAl(uygulamadaOzellikListesi, getContext()));
        else
            DegerAta(labelOzellik, StringHelper.TesisOzellikStringAl(belgedeOzellikListesi, getContext()));
    }

    public void OzellikEkleDialogAc(View view){

        try{
            dialogYeniOzellikEkle = new AlertDialog.Builder(getActivity()).create();
            dialogViewYeniOzellikEkle = getLayoutInflater().inflate(R.layout.layout_dialog_yeni_ozellik_ekle, null);

            spnOzellikTur = (Spinner) dialogViewYeniOzellikEkle.findViewById(R.id.spnOzellikTur);
            spnOzellikAltTur = (Spinner) dialogViewYeniOzellikEkle.findViewById(R.id.spnOzellikAltTur);
            spnOzellikSinif = (Spinner) dialogViewYeniOzellikEkle.findViewById(R.id.spnOzellikSinif);
            btnOzellikKaydet = (Button) dialogViewYeniOzellikEkle.findViewById(R.id.btnKaydet);

            KodAlanlariSpinnerDoldur(spnOzellikTur, Enums.KOD_KATEGORI_OZELLIK_TURLERI, 0);

            spnOzellikTur.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    KodAlanlariSpinnerDoldur(spnOzellikAltTur, Enums.KOD_KATEGORI_OZELLIK_ALT_TURLERI, ((KodAlanlari)spnOzellikTur.getSelectedItem()).getKodAlanlariId());
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });

            spnOzellikAltTur.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
                @Override
                public void onItemSelected(AdapterView<?> adapterView, View view, int i, long l) {
                    KodAlanlariSpinnerDoldur(spnOzellikSinif, Enums.KOD_KATEGORI_OZELLIK_SINIFLARI, 0);
                }

                @Override
                public void onNothingSelected(AdapterView<?> adapterView) {

                }
            });

            btnOzellikKaydet.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    KodAlanlari secilenTur = (KodAlanlari)spnOzellikTur.getSelectedItem();
                    KodAlanlari secilenAltTur = (KodAlanlari)spnOzellikAltTur.getSelectedItem();
                    KodAlanlari secilenSinif = (KodAlanlari)spnOzellikSinif.getSelectedItem();

                    TesisOzellik tesisOzellik = new TesisOzellik();

                    tesisOzellik.setTurId(secilenTur.getKodAlanlariId());

                    if(secilenAltTur != null)
                        tesisOzellik.setAltTurId(secilenAltTur.getKodAlanlariId());
                    if(secilenSinif != null)
                        tesisOzellik.setSinifId(secilenSinif.getKodAlanlariId());

                    tesisOzellik.setTesisId(tesisBilgisi.getTesisId());
                    tesisOzellik.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);

                    if(tesisDatabase.TesisOzellikEkle(tesisOzellik)){
                        OzellikListele();
                        OzellikYazisiniAta();
                        dialogYeniOzellikEkle.dismiss();
                    }
                    else{
                        GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.bir_hata_olustu), getActivity());
                    }

                }
            });

            dialogYeniOzellikEkle.setView(dialogViewYeniOzellikEkle);
            dialogYeniOzellikEkle.show();
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    private void UygulamadaOzellikYoksaBelgedekiniUygulamadaOlarakKaydet() {
        List<TesisOzellik> uygulamadaOzellikListesi = tesisDatabase.GetTesisOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        List<TesisOzellik> belgedeOzellikListesi = tesisDatabase.GetTesisOzellikListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

        if(uygulamadaOzellikListesi.size() == 0){
            for(TesisOzellik tesisOzellik : belgedeOzellikListesi){
                tesisOzellik.setTesisOzellikId(0);
                tesisOzellik.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                tesisDatabase.TesisOzellikEkle(tesisOzellik);
            }
        }
    }

    //endregion

    //region Tesis Belge Sahibi İşlemleri

    public void BelgeSahibiListele(){

        try{
            List<TesisBelgeSahibi> belgeSahibiListesi = tesisDatabase.GetBelgeSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
            if(belgeSahibiListesi != null){
                if(listBelgeSahipleriHeader == null){
                    listBelgeSahipleriHeader = (ViewGroup) getActivity().getLayoutInflater().inflate(R.layout.list_layout_belge_sahibi_header, listBelgeSahipleri, false);
                    listBelgeSahipleri.addHeaderView(listBelgeSahipleriHeader);
                }

                AdapterBelgeSahibi adapter = new AdapterBelgeSahibi(getActivity(), belgeSahibiListesi);
                listBelgeSahipleri.setAdapter(adapter);
                ListViewHeightAyarla();
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    public void BelgeSahibiEkleDialogAc(View view){

        try{
            dialogYeniBelgeSahibiEkle = new AlertDialog.Builder(getActivity()).create();
            dialogViewYeniBelgeSahibiEkle = getLayoutInflater().inflate(R.layout.layout_dialog_yeni_belge_sahibi_ekle, null);

            edtBelgeSahibiAdi = (EditText) dialogViewYeniBelgeSahibiEkle.findViewById(R.id.edtBelgeSahibiAdi);
            edtBelgeSahibiTcVkn = (EditText) dialogViewYeniBelgeSahibiEkle.findViewById(R.id.edtBelgeSahibiTcVkn);
            edtVergiDairesi = (EditText) dialogViewYeniBelgeSahibiEkle.findViewById(R.id.edtVergiDairesi);
            btnBelgeSahibiKaydet = (Button) dialogViewYeniBelgeSahibiEkle.findViewById(R.id.btnKaydet);

            btnBelgeSahibiKaydet.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    if(ValidateBelgeSahibi()){
                        TesisBelgeSahibi tesisBelgeSahibi = new TesisBelgeSahibi();

                        tesisBelgeSahibi.setTesisId(tesisBilgisi.getTesisId());
                        tesisBelgeSahibi.setBelgeSahibiAdi(edtBelgeSahibiAdi.getText().toString());
                        tesisBelgeSahibi.setVergiDairesi(edtVergiDairesi.getText().toString());

                        String kimlikBilgisi = edtBelgeSahibiTcVkn.getText().toString();
                        if(kimlikBilgisi.trim().length() == 10)
                            tesisBelgeSahibi.setBelgeSahibiVkn(edtBelgeSahibiTcVkn.getText().toString());
                        else if(kimlikBilgisi.trim().length() == 11)
                            tesisBelgeSahibi.setBelgeSahibiTc(edtBelgeSahibiTcVkn.getText().toString());

                        tesisBelgeSahibi.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);

                        if(tesisDatabase.TesisBelgeSahibiEkle(tesisBelgeSahibi)){
                            BelgeSahibiListele();
                            BelgeSahibiYazisiniAta();
                            GeneralHelper.HideKeyboard(getActivity());
                            dialogYeniBelgeSahibiEkle.dismiss();
                        }
                        else{
                            GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.bir_hata_olustu), getActivity());
                        }
                    }

                }
            });

            dialogYeniBelgeSahibiEkle.setView(dialogViewYeniBelgeSahibiEkle);
            dialogYeniBelgeSahibiEkle.show();
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    public boolean ValidateBelgeSahibi(){

        try{
            List<EditText> requiredFields = new ArrayList<>();
            requiredFields.add(edtBelgeSahibiAdi);
            requiredFields.add(edtVergiDairesi);
            requiredFields.add(edtBelgeSahibiTcVkn);

            if(ValidationHelper.CheckRequiredEdittext(requiredFields, getActivity().getApplicationContext())){
                if(edtBelgeSahibiTcVkn.getText().toString().length() == 10 && ValidationHelper.VknDogrulama(edtBelgeSahibiTcVkn.getText().toString())){
                    ValidationHelper.ToggleEdittextBackground(edtBelgeSahibiTcVkn, getActivity().getApplicationContext(), true);
                    return true;
                }
                else if(edtBelgeSahibiTcVkn.getText().toString().length() == 11 && ValidationHelper.TcDogrulama(edtBelgeSahibiTcVkn.getText().toString())){
                    ValidationHelper.ToggleEdittextBackground(edtBelgeSahibiTcVkn, getActivity().getApplicationContext(), true);
                    return true;
                }
                else{
                    ValidationHelper.ToggleEdittextBackground(edtBelgeSahibiTcVkn, getActivity().getApplicationContext(), false);
                }
            }

            return false;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
            return false;
        }

    }

    private void BelgeSahibiYazisiniAta() {
        List<TesisBelgeSahibi> uygulamadaBelgeSahipleri = tesisDatabase.GetBelgeSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        List<TesisBelgeSahibi> belgedeBelgeSahipleri = tesisDatabase.GetBelgeSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

        if(uygulamadaBelgeSahipleri.size() > 0)
            DegerAta(labelBelgeSahibi, StringHelper.TesisBelgeSahibiStringAl(uygulamadaBelgeSahipleri, getContext()));
        else
            DegerAta(labelBelgeSahibi, StringHelper.TesisBelgeSahibiStringAl(belgedeBelgeSahipleri, getContext()));
    }

    private void UygulamadaBelgeSahibiYoksaBelgedekiniUygulamadaOlarakKaydet() {
        List<TesisBelgeSahibi> uygulamadaBelgeSahipleri = tesisDatabase.GetBelgeSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        List<TesisBelgeSahibi> belgedeBelgeSahipleri = tesisDatabase.GetBelgeSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

        if(uygulamadaBelgeSahipleri.size() == 0){
            for(TesisBelgeSahibi tesisBelgeSahibi : belgedeBelgeSahipleri){
                tesisBelgeSahibi.setTesisBelgeSahibiId(0);
                tesisBelgeSahibi.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                tesisDatabase.TesisBelgeSahibiEkle(tesisBelgeSahibi);
            }
        }
    }

    //endregion

    //region Tesis Mal Sahibi İşlemleri

    public void MalSahibiListele(){

        try{
            List<TesisMalSahibi> malSahibiListesi = tesisDatabase.GetMalSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
            if(malSahibiListesi != null){
                if(listMalSahipleriHeader == null){
                    listMalSahipleriHeader = (ViewGroup) getActivity().getLayoutInflater().inflate(R.layout.list_layout_mal_sahibi_header, listMalSahipleri, false);
                    listMalSahipleri.addHeaderView(listMalSahipleriHeader);
                }

                AdapterMalSahibi adapter = new AdapterMalSahibi(getActivity(), malSahibiListesi);
                listMalSahipleri.setAdapter(adapter);
                ListViewHeightAyarla();
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    public void MalSahibiEkleDialogAc(View view){

        try{
            dialogYeniMalSahibiEkle = new AlertDialog.Builder(getActivity()).create();
            dialogViewYeniMalSahibiEkle = getLayoutInflater().inflate(R.layout.layout_dialog_yeni_mal_sahibi_ekle, null);

            edtMalSahibi = (EditText) dialogViewYeniMalSahibiEkle.findViewById(R.id.edtMalSahibi);
            btnMalSahibiKaydet = (Button) dialogViewYeniMalSahibiEkle.findViewById(R.id.btnKaydet);

            btnMalSahibiKaydet.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    if(ValidateMalSahibi()){
                        TesisMalSahibi tesisMalSahibi = new TesisMalSahibi();

                        tesisMalSahibi.setTesisId(tesisBilgisi.getTesisId());
                        tesisMalSahibi.setMalSahibiAdi(edtMalSahibi.getText().toString());
                        tesisMalSahibi.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);

                        if(tesisDatabase.TesisMalSahibiEkle(tesisMalSahibi)){
                            MalSahibiListele();
                            MalSahibiYazisiniAta();
                            GeneralHelper.HideKeyboard(getActivity());
                            dialogYeniMalSahibiEkle.dismiss();
                        }
                        else{
                            GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.bir_hata_olustu), getActivity());
                        }
                    }

                }
            });

            dialogYeniMalSahibiEkle.setView(dialogViewYeniMalSahibiEkle);
            dialogYeniMalSahibiEkle.show();
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    private void UygulamadaMalSahibiYoksaBelgedekiniUygulamadaOlarakKaydet() {
        List<TesisMalSahibi> uygulamadaMalSahipleri = tesisDatabase.GetMalSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        List<TesisMalSahibi> belgedeMalSahipleri = tesisDatabase.GetMalSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

        if(uygulamadaMalSahipleri.size() == 0){
            for(TesisMalSahibi tesisMalSahibi : belgedeMalSahipleri){
                tesisMalSahibi.setTesisMalSahibiId(0);
                tesisMalSahibi.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                tesisDatabase.TesisMalSahibiEkle(tesisMalSahibi);
            }
        }
    }

    private void MalSahibiYazisiniAta() {
        List<TesisMalSahibi> uygulamadaMalSahipleri = tesisDatabase.GetMalSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        List<TesisMalSahibi> belgedeMalSahipleri = tesisDatabase.GetMalSahibiListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

        if(uygulamadaMalSahipleri.size() > 0)
            DegerAta(labelMalSahibi, StringHelper.TesisMalSahibiStringAl(uygulamadaMalSahipleri, getContext()));
        else
            DegerAta(labelMalSahibi, StringHelper.TesisMalSahibiStringAl(belgedeMalSahipleri, getContext()));
    }

    public boolean ValidateMalSahibi(){

        try{
            List<EditText> requiredFields = new ArrayList<>();
            requiredFields.add(edtMalSahibi);

            if(ValidationHelper.CheckRequiredEdittext(requiredFields, getActivity().getApplicationContext())){
                return true;
            }

            return false;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
            return false;
        }

    }

    //endregion

    //region Tesis Ruhsat Bilgileri İşlemleri

    public void RuhsatBilgisiListele(){

        try{
            List<TesisRuhsatBilgileri> ruhsatBilgileri = tesisDatabase.GetRuhsatBilgileriListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
            if(ruhsatBilgileri != null){
                if(listRuhsatBilgileriHeader == null){
                    listRuhsatBilgileriHeader = (ViewGroup) getActivity().getLayoutInflater().inflate(R.layout.list_layout_ruhsat_bilgileri_header, listRuhsatBilgileriHeader, false);
                    listRuhsatBilgileri.addHeaderView(listRuhsatBilgileriHeader);
                }

                AdapterRuhsatBilgisi adapter = new AdapterRuhsatBilgisi(getActivity(), ruhsatBilgileri);
                listRuhsatBilgileri.setAdapter(adapter);
                ListViewHeightAyarla();
            }
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    public void RuhsatBilgisiEkleDialogAc(View view){

        try{
            dialogYeniRuhsatBilgisiEkle = new AlertDialog.Builder(getActivity()).create();
            dialogViewYeniRuhsatBilgisiEkle = getLayoutInflater().inflate(R.layout.layout_dialog_yeni_ruhsat_bilgisi_ekle, null);

            edtAda = (EditText) dialogViewYeniRuhsatBilgisiEkle.findViewById(R.id.edtAda);
            edtPafta = (EditText) dialogViewYeniRuhsatBilgisiEkle.findViewById(R.id.edtPafta);
            edtParsel = (EditText) dialogViewYeniRuhsatBilgisiEkle.findViewById(R.id.edtParsel);
            btnRuhsatBilgisiKaydet = (Button) dialogViewYeniRuhsatBilgisiEkle.findViewById(R.id.btnKaydet);

            btnRuhsatBilgisiKaydet.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View view) {

                    if(ValidateRuhsatBilgileri()){
                        TesisRuhsatBilgileri tesisRuhsatBilgileri = new TesisRuhsatBilgileri();

                        tesisRuhsatBilgileri.setTesisId(tesisBilgisi.getTesisId());
                        tesisRuhsatBilgileri.setAda(edtAda.getText().toString());
                        tesisRuhsatBilgileri.setPafta(edtPafta.getText().toString());
                        tesisRuhsatBilgileri.setParsel(edtParsel.getText().toString());
                        tesisRuhsatBilgileri.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);

                        if(tesisDatabase.TesisRuhsatBilgileriEkle(tesisRuhsatBilgileri)){
                            RuhsatBilgisiListele();
                            RuhsatBilgisiYazisiniAta();
                            GeneralHelper.HideKeyboard(getActivity());
                            dialogYeniRuhsatBilgisiEkle.dismiss();
                        }
                        else{
                            GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.bir_hata_olustu), getActivity());
                        }
                    }

                }
            });

            dialogYeniRuhsatBilgisiEkle.setView(dialogViewYeniRuhsatBilgisiEkle);
            dialogYeniRuhsatBilgisiEkle.show();
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
        }

    }

    public boolean ValidateRuhsatBilgileri(){

        try{
            List<EditText> requiredFields = new ArrayList<>();
            requiredFields.add(edtAda);
            requiredFields.add(edtPafta);
            requiredFields.add(edtParsel);

            if(ValidationHelper.CheckRequiredEdittext(requiredFields, getActivity().getApplicationContext())){
                return true;
            }

            return false;
        }
        catch (Exception ex){
            LogHelper.WriteLog_Exception(getActivity().getApplicationContext(), ex);
            return false;
        }

    }

    private void UygulamadaRuhsatBilgileriYoksaBelgedekiniUygulamadaOlarakKaydet() {
        List<TesisRuhsatBilgileri> uygulamadaRuhsatBilgileri = tesisDatabase.GetRuhsatBilgileriListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        List<TesisRuhsatBilgileri> belgedeRuhsatBilgileri = tesisDatabase.GetRuhsatBilgileriListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

        if(uygulamadaRuhsatBilgileri.size() == 0){
            for(TesisRuhsatBilgileri tesisRuhsatBilgileri : belgedeRuhsatBilgileri){
                tesisRuhsatBilgileri.setTesisRuhsatBilgileriId(0);
                tesisRuhsatBilgileri.setDegisiklikTurId(Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
                tesisDatabase.TesisRuhsatBilgileriEkle(tesisRuhsatBilgileri);
            }
        }
    }

    private void RuhsatBilgisiYazisiniAta() {
        List<TesisRuhsatBilgileri> uygulamadaRuhsatBilgileri = tesisDatabase.GetRuhsatBilgileriListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_UYGULAMADA);
        List<TesisRuhsatBilgileri> belgedeRuhsatBilgileri = tesisDatabase.GetRuhsatBilgileriListesi(tesisBilgisi.getTesisId(), Enums.KOD_ALANLARI_DEGISIKLIK_TURU_BELGEDE);

        if(uygulamadaRuhsatBilgileri.size() > 0)
            DegerAta(labelRuhsatBilgisi, StringHelper.TesisRuhsatBilgisiStringAl(uygulamadaRuhsatBilgileri, getContext()));
        else
            DegerAta(labelRuhsatBilgisi, StringHelper.TesisRuhsatBilgisiStringAl(belgedeRuhsatBilgileri, getContext()));
    }

    //endregion

    //region Loading Metotları

    public void LoadingStart(String text){
        dialogLoading = new AlertDialog.Builder(getActivity()).create();
        LayoutInflater layoutInflater = getLayoutInflater();
        progressView = layoutInflater.inflate(R.layout.layout_dialog_loading, null);

        if(!text.trim().isEmpty()){
            TextView txtInfo = (TextView) progressView.findViewById(R.id.txtProgress_login);
            txtInfo.setText(text);
        }

        dialogLoading.setView(progressView);
        dialogLoading.getWindow().setBackgroundDrawable(new ColorDrawable(Color.TRANSPARENT));
        dialogLoading.setCancelable(false);
        dialogLoading.setCanceledOnTouchOutside(false);
        dialogLoading.show();
    }

    public void LoadingEnd(){
        if(progressView != null){
            dialogLoading.dismiss();
        }
    }

    //endregion

    //region Async Api Metotları

    class TesisBilgileriSenkronizeEt extends AsyncTask<Void, Void, Tesis> {

        @Override
        protected void onPreExecute() {
            LoadingStart("Bilgiler Güncelleniyor...");
        }

        @Override
        protected Tesis doInBackground(Void... voids) {

            try{
                List<NameValuePair> params = new ArrayList<>();
                params.add(new BasicNameValuePair("otelId", String.valueOf(tesisBilgisi.getTesisId())));
                ApiResult apiResult = ApiFunctions.DoHttpGet(getContext(), Enums.OTEL_GET_TESIS_BILGILERI_URL, params);

                if(apiResult.app_result_code == Enums.APP_RESULT_CODES.SUCCESSFUL){

                    Tesis tesis = TesisFunctions.GetTesisFromJson(getContext(), apiResult.jsonObject);
                    List<TesisMalSahibi> tesisMalSahipleri = TesisFunctions.GetMalSahibiListFromJson(getContext(), apiResult.jsonObject);
                    List<TesisBelgeSahibi> tesisBelgeSahipleri = TesisFunctions.GetTesisBelgeSahibiListFromJson(getContext(), apiResult.jsonObject);
                    List<TesisOzellik> tesisOzellikleri = TesisFunctions.GetTesisOzellikListFromJson(getContext(), apiResult.jsonObject);
                    List<TesisRuhsatBilgileri> tesisRuhsatBilgileri = TesisFunctions.GetRuhsatBilgileriListFromJson(getContext(), apiResult.jsonObject);

                    if(tesisDatabase.TesisBelgeBilgileriGuncelle(tesis) &&
                            tesisDatabase.BelgedekiMalSahipleriniGuncelle(tesisMalSahipleri, tesis.getTesisId()) &&
                            tesisDatabase.BelgedekiBelgeSahipleriniGuncelle(tesisBelgeSahipleri, tesis.getTesisId()) &&
                            tesisDatabase.BelgedekiOzellikBilgileriniGuncelle(tesisOzellikleri, tesis.getTesisId()) &&
                            tesisDatabase.BelgedekiRuhsatBilgisiniGuncelle(tesisRuhsatBilgileri, tesis.getTesisId())){

                        return tesis;

                    }

                }

                return null;
            }
            catch (Exception ex){
                LogHelper.WriteLog_Exception(getContext(), ex);
                return null;
            }

        }

        @Override
        protected void onPostExecute(Tesis tesis) {

            if(tesis != null){
                tesisBilgisi = tesis;

                if(!spnIl.isEnabled() && !spnIlce.isEnabled()){
                    int ilKodAlaniId = kodAlanlariDatabase.GetKodAlanlariByKategoriAndEkKod(Enums.KOD_KATEGORI_IL, tesisBilgisi.getIlKodu()).getKodAlanlariId();
                    IlSpinnerDoldur();
                    IlceSpinnerDoldur(ilKodAlaniId, false);
                }

                if(!spnDosyaTuru.isEnabled()){
                    DosyaTuruSpinnerDoldur();
                }

                DegerleriSenkronizeEt();
            }
            else{
                GeneralHelper.ShowSnackDialog(Enums.DIALOG_MESSAGE_TYPES.ERROR, getResources().getString(R.string.aktarim_hatasi), getActivity());
            }

            LoadingEnd();

        }

    }

    //endregionz

}
