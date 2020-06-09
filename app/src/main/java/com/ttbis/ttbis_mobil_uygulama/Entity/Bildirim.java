package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "Bildirim")
public class Bildirim {

    @PrimaryKey
    @ColumnInfo(name = "BildirimId")
    private int BildirimId;

    @ColumnInfo(name = "KullaniciId")
    private int KullaniciId;

    @ColumnInfo(name = "BildirimTipId")
    private int BildirimTipId;

    @ColumnInfo(name = "EvrakId")
    private int EvrakId;

    @ColumnInfo(name = "Baslik")
    private String Baslik;

    @ColumnInfo(name = "Icerik")
    private String Icerik;

    @ColumnInfo(name = "Tarih")
    private String Tarih;

    public String getTarih() {
        return Tarih;
    }

    public void setTarih(String tarih) {
        Tarih = tarih;
    }

    public int getBildirimId() {
        return BildirimId;
    }

    public void setBildirimId(int bildirimId) {
        BildirimId = bildirimId;
    }

    public int getKullaniciId() {
        return KullaniciId;
    }

    public void setKullaniciId(int kullaniciId) {
        KullaniciId = kullaniciId;
    }

    public int getBildirimTipId() {
        return BildirimTipId;
    }

    public void setBildirimTipId(int bildirimTipId) {
        BildirimTipId = bildirimTipId;
    }

    public int getEvrakId() {
        return EvrakId;
    }

    public void setEvrakId(int evrakId) {
        EvrakId = evrakId;
    }

    public String getBaslik() {
        return Baslik;
    }

    public void setBaslik(String baslik) {
        Baslik = baslik;
    }

    public String getIcerik() {
        return Icerik;
    }

    public void setIcerik(String icerik) {
        Icerik = icerik;
    }
}
