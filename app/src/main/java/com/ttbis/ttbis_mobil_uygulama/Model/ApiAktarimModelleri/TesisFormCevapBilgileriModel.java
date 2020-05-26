package com.ttbis.ttbis_mobil_uygulama.Model.ApiAktarimModelleri;

import java.util.List;

public class TesisFormCevapBilgileriModel {

    public int soru_id;
    public String soru;
    public int cevap_degeri;
    public String aciklama;
    public int sektor_temsilcisi_id;
    public String sektor_temsilcisi;
    public int kullanici_id;
    public String kullanici;
    public int kategori_id;
    public String kategori;
    public int asgari_puan;
    public int azami_puan;
    public int artis_puan;
    public int kapasite_alt_tur_id;
    public String kapasite_alt_tur;
    public int kapasite_id;
    public String kapasite;
    public int tesis_ozellik_id_uygulamada; //Yeni
    public String tesis_ozellik_uygulamada; //Yeni
    public int tesis_ozellik_id_belgede; //Yeni
    public String tesis_ozellik_belgede; //Yeni
    public List<TesisKapasiteBilgileriModel> kapasite_bilgileri;
    public int cevap_aktarilmis_kullanici_id;
    public List<String> resimler;
    public int stajyer;
    public String teblig_no;
    public String unvan;
    public int soru_sira_no;

}
