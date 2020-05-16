package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "SektorTemsilcisi")
public class SektorTemsilcisi {

    //region Tablo Alanları

    @PrimaryKey
    @ColumnInfo(name = "SektorTemsilcisiId")
    private int SektorTemsilcisiId;

    @ColumnInfo(name = "KullaniciAdi")
    private String KullaniciAdi;

    @ColumnInfo(name = "Ad")
    private String Ad;

    @ColumnInfo(name = "Soyad")
    private String Soyad;

    //endregion


    public int getSektorTemsilcisiId() {
        return SektorTemsilcisiId;
    }

    public void setSektorTemsilcisiId(int sektorTemsilcisiId) {
        SektorTemsilcisiId = sektorTemsilcisiId;
    }

    public String getKullaniciAdi() {
        return KullaniciAdi;
    }

    public void setKullaniciAdi(String kullaniciAdi) {
        KullaniciAdi = kullaniciAdi;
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
}
