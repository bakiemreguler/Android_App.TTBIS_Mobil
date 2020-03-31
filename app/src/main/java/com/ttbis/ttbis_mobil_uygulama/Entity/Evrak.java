package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "Evrak")
public class Evrak {

    //region Tablo Alanları

    @PrimaryKey
    @ColumnInfo(name = "EvrakId")
    private int EvrakId;

    @ColumnInfo(name = "TesisId")
    private int TesisId;

    @ColumnInfo(name = "EvrakTipiId")
    private int EvrakTipiId;

    @ColumnInfo(name = "DosyaYolu")
    private String DosyaYolu;

    @ColumnInfo(name = "EvrakTarihi")
    private String EvrakTarihi;

    @ColumnInfo(name = "EvrakSayi")
    private String EvrakSayi;

    @ColumnInfo(name = "Boyut")
    private int Boyut;

    //endregion

    //region Getter & Setter

    public int getEvrakId() {
        return EvrakId;
    }

    public void setEvrakId(int evrakId) {
        EvrakId = evrakId;
    }

    public int getTesisId() {
        return TesisId;
    }

    public void setTesisId(int tesisId) {
        TesisId = tesisId;
    }

    public int getEvrakTipiId() {
        return EvrakTipiId;
    }

    public void setEvrakTipiId(int evrakTipiId) {
        EvrakTipiId = evrakTipiId;
    }

    public String getDosyaYolu() {
        return DosyaYolu;
    }

    public void setDosyaYolu(String dosyaYolu) {
        DosyaYolu = dosyaYolu;
    }

    public String getEvrakTarihi() {
        return EvrakTarihi;
    }

    public void setEvrakTarihi(String evrakTarihi) {
        EvrakTarihi = evrakTarihi;
    }

    public String getEvrakSayi() {
        return EvrakSayi;
    }

    public void setEvrakSayi(String evrakSayi) {
        EvrakSayi = evrakSayi;
    }

    public int getBoyut() {
        return Boyut;
    }

    public void setBoyut(int boyut) {
        Boyut = boyut;
    }

    //endregion

}
