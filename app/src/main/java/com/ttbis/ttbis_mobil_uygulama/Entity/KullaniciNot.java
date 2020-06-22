package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "KullaniciNot")
public class KullaniciNot {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "KullaniciNotId")
    private int KullaniciNotId;

    @ColumnInfo(name = "KullaniciId")
    private int KullaniciId;

    @ColumnInfo(name = "TesisKoduId")
    private int TesisKoduId;

    @ColumnInfo(name = "Metin")
    private String Metin;

    public int getKullaniciNotId() {
        return KullaniciNotId;
    }

    public void setKullaniciNotId(int kullaniciNotId) {
        KullaniciNotId = kullaniciNotId;
    }

    public int getKullaniciId() {
        return KullaniciId;
    }

    public void setKullaniciId(int kullaniciId) {
        KullaniciId = kullaniciId;
    }

    public int getTesisKoduId() {
        return TesisKoduId;
    }

    public void setTesisKoduId(int tesisKoduId) {
        TesisKoduId = tesisKoduId;
    }

    public String getMetin() {
        return Metin;
    }

    public void setMetin(String metin) {
        Metin = metin;
    }
}
