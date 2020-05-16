package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "SektorTemsilcisiTesisIliski")
public class SektorTemsilcisiTesisIliski {

    //region Tablo Alanları

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "SektorTemsilcisiTesisIliskiId")
    private int SektorTemsilcisiTesisIliskiId;

    @ColumnInfo(name = "SektorTemsilcisiId")
    private int SektorTemsilcisiId;

    @ColumnInfo(name = "TesisKoduId")
    private int TesisKoduId;

    @ColumnInfo(name = "ApiyeAktarildiMi")
    private boolean ApiyeAktarildiMi;

    //endregion


    public int getSektorTemsilcisiTesisIliskiId() {
        return SektorTemsilcisiTesisIliskiId;
    }

    public void setSektorTemsilcisiTesisIliskiId(int sektorTemsilcisiTesisIliskiId) {
        SektorTemsilcisiTesisIliskiId = sektorTemsilcisiTesisIliskiId;
    }

    public int getSektorTemsilcisiId() {
        return SektorTemsilcisiId;
    }

    public void setSektorTemsilcisiId(int sektorTemsilcisiId) {
        SektorTemsilcisiId = sektorTemsilcisiId;
    }

    public int getTesisKoduId() {
        return TesisKoduId;
    }

    public void setTesisKoduId(int tesisKoduId) {
        TesisKoduId = tesisKoduId;
    }

    public boolean isApiyeAktarildiMi() {
        return ApiyeAktarildiMi;
    }

    public void setApiyeAktarildiMi(boolean apiyeAktarildiMi) {
        ApiyeAktarildiMi = apiyeAktarildiMi;
    }
}
