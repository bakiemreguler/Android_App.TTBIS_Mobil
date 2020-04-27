package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "SoruKapasite")
public class SoruKapasite {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "SoruKapasiteId")
    private int SoruKapasiteId;

    @ColumnInfo(name = "SoruId")
    private int SoruId;

    @ColumnInfo(name = "KapasiteId")
    private int KapasiteId;

    public int getSoruKapasiteId() {
        return SoruKapasiteId;
    }

    public void setSoruKapasiteId(int soruKapasiteId) {
        SoruKapasiteId = soruKapasiteId;
    }

    public int getSoruId() {
        return SoruId;
    }

    public void setSoruId(int soruId) {
        SoruId = soruId;
    }

    public int getKapasiteId() {
        return KapasiteId;
    }

    public void setKapasiteId(int kapasiteId) {
        KapasiteId = kapasiteId;
    }
}
