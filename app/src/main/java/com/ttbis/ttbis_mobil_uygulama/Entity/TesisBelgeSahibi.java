package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "TesisBelgeSahibi")
public class    TesisBelgeSahibi {

    //region Tablo Alanları

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "TesisBelgeSahibiId")
    private int TesisBelgeSahibiId;

    @ColumnInfo(name = "TesisId")
    private int TesisId;

    @ColumnInfo(name = "BelgeSahibiAdi")
    private String BelgeSahibiAdi;

    @ColumnInfo(name = "BelgeSahibiTc")
    private String BelgeSahibiTc;

    @ColumnInfo(name = "BelgeSahibiVkn")
    private String BelgeSahibiVkn;

    @ColumnInfo(name = "VergiDairesi")
    private String VergiDairesi;

    @ColumnInfo(name = "DegisiklikTurId")
    private int DegisiklikTurId;

    //endregion

    //region Getter & Setter

    public int getTesisBelgeSahibiId() {
        return TesisBelgeSahibiId;
    }

    public void setTesisBelgeSahibiId(int tesisBelgeSahibiId) {
        TesisBelgeSahibiId = tesisBelgeSahibiId;
    }

    public int getTesisId() {
        return TesisId;
    }

    public void setTesisId(int tesisId) {
        TesisId = tesisId;
    }

    public String getBelgeSahibiAdi() {
        return BelgeSahibiAdi;
    }

    public void setBelgeSahibiAdi(String belgeSahibiAdi) {
        BelgeSahibiAdi = belgeSahibiAdi;
    }

    public String getBelgeSahibiTc() {
        return BelgeSahibiTc;
    }

    public void setBelgeSahibiTc(String belgeSahibiTc) {
        BelgeSahibiTc = belgeSahibiTc;
    }

    public String getBelgeSahibiVkn() {
        return BelgeSahibiVkn;
    }

    public void setBelgeSahibiVkn(String belgeSahibiVkn) {
        BelgeSahibiVkn = belgeSahibiVkn;
    }

    public String getVergiDairesi() {
        return VergiDairesi;
    }

    public void setVergiDairesi(String vergiDairesi) {
        VergiDairesi = vergiDairesi;
    }

    public int getDegisiklikTurId() {
        return DegisiklikTurId;
    }

    public void setDegisiklikTurId(int degisiklikTurId) {
        DegisiklikTurId = degisiklikTurId;
    }

//endregion

}
