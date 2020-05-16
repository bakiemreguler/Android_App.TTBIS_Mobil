package com.ttbis.ttbis_mobil_uygulama.Dto;

import android.content.Context;

import com.ttbis.ttbis_mobil_uygulama.Database.KodAlanlariDatabase;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisUygulamaVerileri;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;

import java.util.ArrayList;
import java.util.List;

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



    public TesisKunyeDTO(TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO tesisBelgeKunyeBilgileri, Context context){
        tesisAdi = tesisBelgeKunyeBilgileri.tesis.getTesisAdi();

        tesisId = tesisBelgeKunyeBilgileri.tesis.getTesisId();

        il = tesisBelgeKunyeBilgileri.tesis.getIlAdi();

        ilce = tesisBelgeKunyeBilgileri.tesis.getIlceAdi();

        adres = tesisBelgeKunyeBilgileri.tesis.getAdres();

        isletmeci = tesisBelgeKunyeBilgileri.tesis.getTesisIsletmeci();

        turVeSinif = StringHelper.TesisOzellikStringAl(tesisBelgeKunyeBilgileri.tesisOzellikList,context);

        belgeSahibi = StringHelper.TesisBelgeSahibiStringAl(tesisBelgeKunyeBilgileri.belgeSahibiList,context);

        malSahibi = StringHelper.TesisMalSahibiStringAl(tesisBelgeKunyeBilgileri.malSahibiList,context);

        ruhsatBilgisi = StringHelper.TesisRuhsatBilgisiStringAl(tesisBelgeKunyeBilgileri.ruhsatBilgileriList,context);

        KodAlanlariDatabase kodAlanlariDatabase = new KodAlanlariDatabase(context);
        dosyaTuru = kodAlanlariDatabase.GetKodAlanlariById(tesisBelgeKunyeBilgileri.tesis.getDosyaTurId()).getKodAlanlariAd();

        yatirimTamamlamaSuresi = tesisBelgeKunyeBilgileri.tesis.getSureYil();

        ekOzellikBilgisi= StringHelper.TesisEkOzellikBilgisiStringAl(tesisBelgeKunyeBilgileri.tesisEkOzellikList,context);
    }
    public TesisKunyeDTO(TesisUygulamaVerileri tesisUygulamaVerileri, TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO tesisKunyeBilgisi, Context context) {
        tesisAdi = tesisUygulamaVerileri.getTesisAdi();

        tesisId=tesisUygulamaVerileri.getTesisId();

        il = tesisUygulamaVerileri.getIlAdi();

        ilce = tesisUygulamaVerileri.getIlceAdi();

        adres = tesisUygulamaVerileri.getAdres();

        isletmeci = tesisUygulamaVerileri.getTesisIsletmeci();

        turVeSinif = StringHelper.TesisOzellikStringAl(tesisKunyeBilgisi.tesisOzellikList,context);

        belgeSahibi = StringHelper.TesisBelgeSahibiStringAl(tesisKunyeBilgisi.belgeSahibiList,context);

        malSahibi = StringHelper.TesisMalSahibiStringAl(tesisKunyeBilgisi.malSahibiList,context);

        ruhsatBilgisi = StringHelper.TesisRuhsatBilgisiStringAl(tesisKunyeBilgisi.ruhsatBilgileriList,context);

        KodAlanlariDatabase kodAlanlariDatabase = new KodAlanlariDatabase(context);
        dosyaTuru = kodAlanlariDatabase.GetKodAlanlariById(tesisUygulamaVerileri.getDosyaTurId()).getKodAlanlariAd();

        yatirimTamamlamaSuresi = tesisUygulamaVerileri.getSureYil();

        ekOzellikBilgisi = StringHelper.TesisEkOzellikBilgisiStringAl(tesisKunyeBilgisi.tesisEkOzellikList,context);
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
        if(!this.getTesisAdi().equals(kunyeDTO.getTesisAdi())){

            new  KunyeFarkDTO("Tesis Adı",this.getTesisAdi(),kunyeDTO.getTesisAdi());
            farkListesi.add(new  KunyeFarkDTO("Tesis Adı",this.getTesisAdi(),kunyeDTO.getTesisAdi()));
        }

        if(!this.getIl().equals(kunyeDTO.getIl())){
            farkListesi.add(new  KunyeFarkDTO("İl Adı",this.getIl(),kunyeDTO.getIl()));
        }

        if(!this.getIlce().equals(kunyeDTO.getIlce()) || !this.getIl().equals(kunyeDTO.getIl())){
            farkListesi.add(new  KunyeFarkDTO("İlçe Adı",this.getIlce(),kunyeDTO.getIlce()));
        }

        if(!this.getAdres().equals(kunyeDTO.getAdres())){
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
