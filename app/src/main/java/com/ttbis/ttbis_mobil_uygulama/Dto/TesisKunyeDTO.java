package com.ttbis.ttbis_mobil_uygulama.Dto;

import android.content.Context;

import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisUygulamaVerileri;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class TesisKunyeDTO {


    private String tesisAdi;
    private int tesisId;
    private String il;
    private String ilce;
    private String adres;
    private String isletmeci;
    private String turVeSinif;
    private String belgeSahibi;
    private String malSahibi;
    private String ruhsatBilgisi;
    private String dosyaTuru;

    private int yatirimTamamlamaSuresi;

    private String ekOzellikBilgisi;

    Locale trlocale= new Locale("tr", "TR");


    public TesisKunyeDTO(TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO tesisBelgeKunyeBilgileri, Context context){
        tesisAdi = tesisBelgeKunyeBilgileri.tesis.getTesisAdi().toLowerCase();

        tesisId = tesisBelgeKunyeBilgileri.tesis.getTesisId();

        il = tesisBelgeKunyeBilgileri.tesis.getIlAdi().toLowerCase();

        ilce = tesisBelgeKunyeBilgileri.tesis.getIlceAdi().toLowerCase();

        adres = tesisBelgeKunyeBilgileri.tesis.getAdres().toLowerCase();

        isletmeci = tesisBelgeKunyeBilgileri.tesis.getTesisIsletmeci().toLowerCase();

        turVeSinif = StringHelper.TesisOzellikStringAl(tesisBelgeKunyeBilgileri.tesisOzellikList,context).toLowerCase();

        belgeSahibi = StringHelper.TesisBelgeSahibiStringAl(tesisBelgeKunyeBilgileri.belgeSahibiList,context).toLowerCase();

        malSahibi = StringHelper.TesisMalSahibiStringAl(tesisBelgeKunyeBilgileri.malSahibiList,context).toLowerCase();

        ruhsatBilgisi = StringHelper.TesisRuhsatBilgisiStringAl(tesisBelgeKunyeBilgileri.ruhsatBilgileriList,context).toLowerCase();

        KodAlanlariDatabase kodAlanlariDatabase = new KodAlanlariDatabase(context);
        dosyaTuru = kodAlanlariDatabase.GetKodAlanlariById(tesisBelgeKunyeBilgileri.tesis.getDosyaTurId()).getKodAlanlariAd().toLowerCase();

        yatirimTamamlamaSuresi = tesisBelgeKunyeBilgileri.tesis.getSureYil();

        ekOzellikBilgisi= StringHelper.TesisEkOzellikBilgisiStringAl(tesisBelgeKunyeBilgileri.tesisEkOzellikList,context).toLowerCase();
    }
    public TesisKunyeDTO(TesisUygulamaVerileri tesisUygulamaVerileri, TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO tesisKunyeBilgisi, Context context) {
        tesisAdi = tesisUygulamaVerileri.getTesisAdi().toLowerCase();

        tesisId=tesisUygulamaVerileri.getTesisId();

        il = tesisUygulamaVerileri.getIlAdi().toLowerCase();

        ilce = tesisUygulamaVerileri.getIlceAdi().toLowerCase();

        adres = tesisUygulamaVerileri.getAdres().toLowerCase();

        isletmeci = tesisUygulamaVerileri.getTesisIsletmeci().toLowerCase();

        turVeSinif = StringHelper.TesisOzellikStringAl(tesisKunyeBilgisi.tesisOzellikList,context).toLowerCase();

        belgeSahibi = StringHelper.TesisBelgeSahibiStringAl(tesisKunyeBilgisi.belgeSahibiList,context).toLowerCase();

        malSahibi = StringHelper.TesisMalSahibiStringAl(tesisKunyeBilgisi.malSahibiList,context).toLowerCase();

        ruhsatBilgisi = StringHelper.TesisRuhsatBilgisiStringAl(tesisKunyeBilgisi.ruhsatBilgileriList,context).toLowerCase();

        KodAlanlariDatabase kodAlanlariDatabase = new KodAlanlariDatabase(context);
        dosyaTuru = kodAlanlariDatabase.GetKodAlanlariById(tesisUygulamaVerileri.getDosyaTurId()).getKodAlanlariAd().toLowerCase();

        yatirimTamamlamaSuresi = tesisUygulamaVerileri.getSureYil();

        ekOzellikBilgisi = StringHelper.TesisEkOzellikBilgisiStringAl(tesisKunyeBilgisi.tesisEkOzellikList,context).toLowerCase();
    }


    public String getTesisAdi() {
        return tesisAdi;
    }

    public void setTesisAdi(String tesisAdi) {
        this.tesisAdi = tesisAdi;
    }

    public int getTesisId() {
        return tesisId;
    }

    public void setTesisId(int tesisId) {
        this.tesisId = tesisId;
    }

    public String getIl() {
        return il;
    }

    public void setIl(String il) {
        this.il = il;
    }

    public String getIlce() {
        return ilce;
    }

    public void setIlce(String ilce) {
        this.ilce = ilce;
    }

    public String getAdres() {
        return adres;
    }

    public void setAdres(String adres) {
        this.adres = adres;
    }

    public String getIsletmeci() {
        return isletmeci;
    }

    public void setIsletmeci(String isletmeci) {
        this.isletmeci = isletmeci;
    }

    public String getTurVeSinif() {
        return turVeSinif;
    }

    public void setTurVeSinif(String turVeSinif) {
        this.turVeSinif = turVeSinif;
    }

    public String getBelgeSahibi() {
        return belgeSahibi;
    }

    public void setBelgeSahibi(String belgeSahibi) {
        this.belgeSahibi = belgeSahibi;
    }

    public String getMalSahibi() {
        return malSahibi;
    }

    public void setMalSahibi(String malSahibi) {
        this.malSahibi = malSahibi;
    }

    public String getRuhsatBilgisi() {
        return ruhsatBilgisi;
    }

    public void setRuhsatBilgisi(String ruhsatBilgisi) {
        this.ruhsatBilgisi = ruhsatBilgisi;
    }

    public int getYatirimTamamlamaSuresi() {
        return yatirimTamamlamaSuresi;
    }

    public void setYatirimTamamlamaSuresi(int yatirimTamamlamaSuresi) {
        this.yatirimTamamlamaSuresi = yatirimTamamlamaSuresi;
    }

    public String getDosyaTuru() {
        return dosyaTuru;
    }

    public void setDosyaTuru(String dosyaTuru) {
        this.dosyaTuru = dosyaTuru;
    }

    public String getEkOzellikBilgisi() {
        return ekOzellikBilgisi;
    }

    public void setEkOzellikBilgisi(String ekOzellikBilgisi) {
        this.ekOzellikBilgisi = ekOzellikBilgisi;
    }
    public List<KunyeFarkDTO> farklariBul(TesisKunyeDTO kunyeDTO){
        List<KunyeFarkDTO> farkListesi = new ArrayList<KunyeFarkDTO>();
        if(!this.getTesisAdi().toLowerCase(trlocale).equals(kunyeDTO.getTesisAdi().toLowerCase(trlocale))){

            new  KunyeFarkDTO("Tesis Adı",this.getTesisAdi(),kunyeDTO.getTesisAdi());
            farkListesi.add(new  KunyeFarkDTO("Tesis Adı",this.getTesisAdi(),kunyeDTO.getTesisAdi()));
        }

        if(!this.getIl().equals(kunyeDTO.getIl())){
            farkListesi.add(new  KunyeFarkDTO("İl Adı",this.getIl(),kunyeDTO.getIl()));
        }

        if(!this.getIlce().equals(kunyeDTO.getIlce()) || !this.getIl().equals(kunyeDTO.getIl())){
            farkListesi.add(new  KunyeFarkDTO("İlçe Adı",this.getIlce(),kunyeDTO.getIlce()));
        }

        if(!this.getAdres().toLowerCase(trlocale).equals(kunyeDTO.getAdres().toLowerCase(trlocale))){
            farkListesi.add(new  KunyeFarkDTO("Adres",this.getAdres(),kunyeDTO.getAdres()));
        }

        if(!this.getIsletmeci().equals(kunyeDTO.getIsletmeci())){
            farkListesi.add(new  KunyeFarkDTO("İşletmeci",this.getIsletmeci(),kunyeDTO.getIsletmeci()));
        }

        if(!this.getTurVeSinif().equals(kunyeDTO.getTurVeSinif())){
            farkListesi.add(new  KunyeFarkDTO("Tür ve Sınıf",this.getTurVeSinif(),kunyeDTO.getTurVeSinif()));

        }

        if(!this.getBelgeSahibi().equals(kunyeDTO.getBelgeSahibi())){
            farkListesi.add(new  KunyeFarkDTO("Belge Sahibi",this.getBelgeSahibi(),kunyeDTO.getBelgeSahibi()));
        }

        if(!this.getMalSahibi().equals(kunyeDTO.getMalSahibi())){
            farkListesi.add(new  KunyeFarkDTO("Mal Sahibi",this.getMalSahibi(),kunyeDTO.getMalSahibi()));
        }

        if(!this.getRuhsatBilgisi().equals(kunyeDTO.getRuhsatBilgisi())){
            farkListesi.add(new  KunyeFarkDTO("Ruhsat Bilgisi",this.getRuhsatBilgisi(),kunyeDTO.getRuhsatBilgisi()));
        }

        if(!this.getDosyaTuru().equals(kunyeDTO.getDosyaTuru())){
            farkListesi.add(new  KunyeFarkDTO("Dosya Türü",this.getDosyaTuru(),kunyeDTO.getDosyaTuru()));
        }
        if(this.getYatirimTamamlamaSuresi() != kunyeDTO.getYatirimTamamlamaSuresi()){
            farkListesi.add(new  KunyeFarkDTO("Yatırım Tamamlama Süresi",String.valueOf(this.getYatirimTamamlamaSuresi()),String.valueOf(kunyeDTO.getYatirimTamamlamaSuresi())));
        }
        if(!this.getEkOzellikBilgisi().equals(kunyeDTO.getEkOzellikBilgisi())){
            farkListesi.add(new  KunyeFarkDTO("Ek Özellik Bilgisi",String.valueOf(this.getEkOzellikBilgisi()),String.valueOf(kunyeDTO.getEkOzellikBilgisi())));
        }
        return farkListesi;
    }


}
