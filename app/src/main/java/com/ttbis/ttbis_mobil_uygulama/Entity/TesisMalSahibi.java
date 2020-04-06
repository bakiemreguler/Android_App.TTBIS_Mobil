package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "TesisMalSahibi")
public class TesisMalSahibi {

    //region Tablo Alanları

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "TesisMalSahibiId")
    private int TesisMalSahibiId;

    @ColumnInfo(name = "TesisId")
    private int TesisId;

    @ColumnInfo(name = "MalSahibiAdi")
    private String MalSahibiAdi;

    @ColumnInfo(name = "DegisiklikTurId")
    private int DegisiklikTurId;

    //endregion

    //region Getter & Setter

    public int getTesisMalSahibiId() {
        return TesisMalSahibiId;
    }

    public void setTesisMalSahibiId(int tesisMalSahibiId) {
        TesisMalSahibiId = tesisMalSahibiId;
    }

    public int getTesisId() {
        return TesisId;
    }

    public void setTesisId(int tesisId) {
        TesisId = tesisId;
    }

    public String getMalSahibiAdi() {
        return MalSahibiAdi;
    }

    public void setMalSahibiAdi(String malSahibiAdi) {
        MalSahibiAdi = malSahibiAdi;
    }

    public int getDegisiklikTurId() {
        return DegisiklikTurId;
    }

    public void setDegisiklikTurId(int degisiklikTurId) {
        DegisiklikTurId = degisiklikTurId;
    }

//endregion

}
