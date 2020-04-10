package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "CevapFotografIliski")
public class CevapFotografIliski {
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "CevapFotografIliskiId")
    private int CevapFotografIliskiId;

    @ColumnInfo(name = "CevapId")
    private int CevapId;

    @ColumnInfo(name = "DosyaYolu")
    private String DosyaYolu;

    public int getCevapFotografIliskiId() {
        return CevapFotografIliskiId;
    }

    public void setCevapFotografIliskiId(int cevapFotografIliskiId) {
        CevapFotografIliskiId = cevapFotografIliskiId;
    }

    public int getCevapId() {
        return CevapId;
    }

    public void setCevapId(int cevapId) {
        CevapId = cevapId;
    }

    public String getDosyaYolu() {
        return DosyaYolu;
    }

    public void setDosyaYolu(String dosyaYolu) {
        DosyaYolu = dosyaYolu;
    }
}
