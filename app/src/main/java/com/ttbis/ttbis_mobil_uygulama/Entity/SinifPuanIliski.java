package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "SinifPuanIliski")
public class SinifPuanIliski {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "SinifPuanIliskiId")
    private int SinifPuanIliskiId;

    @ColumnInfo(name = "TurId")
    private int TurId;

    @ColumnInfo(name = "AltTurId")
    private int AltTurId;

    @ColumnInfo(name = "SinifId")
    private int SinifId;

    @ColumnInfo(name = "MinPuan")
    private int MinPuan;

    public int getSinifPuanIliskiId() {
        return SinifPuanIliskiId;
    }

    public void setSinifPuanIliskiId(int sinifPuanIliskiId) {
        SinifPuanIliskiId = sinifPuanIliskiId;
    }

    public int getTurId() {
        return TurId;
    }

    public void setTurId(int turId) {
        TurId = turId;
    }

    public int getAltTurId() {
        return AltTurId;
    }

    public void setAltTurId(int altTurId) {
        AltTurId = altTurId;
    }

    public int getSinifId() {
        return SinifId;
    }

    public void setSinifId(int sinifId) {
        SinifId = sinifId;
    }

    public int getMinPuan() {
        return MinPuan;
    }

    public void setMinPuan(int minPuan) {
        MinPuan = minPuan;
    }
}
