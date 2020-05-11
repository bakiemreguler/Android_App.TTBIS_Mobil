package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "Kullanici")
public class Kullanici {

    //region Tablo Alanları

    @PrimaryKey
    @ColumnInfo(name = "KullaniciId")
    private int KullaniciId;

    @ColumnInfo(name = "UnvanId")
    private int UnvanId;

    @ColumnInfo(name = "KadroId")
    private int KadroId;

    @ColumnInfo(name = "KullaniciAd")
    private String KullaniciAd;

    @ColumnInfo(name = "Sifre")
    private String Sifre;

    @ColumnInfo(name = "SifreIv")
    private String SifreIv;

    @ColumnInfo(name = "Ad")
    private String Ad;

    @ColumnInfo(name = "Soyad")
    private String Soyad;

    @ColumnInfo(name = "MailAdres")
    private String MailAdres;

    @ColumnInfo(name = "KidemSirasi")
    private int KidemSirasi;

    //endregion

    //region Getter & Setter


    public String getSifreIv() {
        return SifreIv;
    }

    public void setSifreIv(String sifreIv) {
        SifreIv = sifreIv;
    }

    public int getKullaniciId() {
        return KullaniciId;
    }

    public void setKullaniciId(int kullaniciId) {
        KullaniciId = kullaniciId;
    }

    public int getUnvanId() {
        return UnvanId;
    }

    public void setUnvanId(int unvanId) {
        UnvanId = unvanId;
    }

    public int getKadroId() {
        return KadroId;
    }

    public void setKadroId(int kadroId) {
        KadroId = kadroId;
    }

    public String getKullaniciAd() {
        return KullaniciAd;
    }

    public void setKullaniciAd(String kullaniciAd) {
        KullaniciAd = kullaniciAd;
    }

    public String getSifre() {
        return Sifre;
    }

    public void setSifre(String sifre) {
        Sifre = sifre;
    }

    public String getAd() {
        return Ad;
    }

    public void setAd(String ad) {
        Ad = ad;
    }

    public String getSoyad() {
        return Soyad;
    }

    public void setSoyad(String soyad) {
        Soyad = soyad;
    }

    public String getMailAdres() {
        return MailAdres;
    }

    public void setMailAdres(String mailAdres) {
        MailAdres = mailAdres;
    }

    public int getKidemSirasi() {
        return KidemSirasi;
    }

    public void setKidemSirasi(int kidemSirasi) {
        KidemSirasi = kidemSirasi;
    }

    //endregion

}
