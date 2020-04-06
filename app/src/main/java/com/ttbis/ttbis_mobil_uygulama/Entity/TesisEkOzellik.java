package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "TesisEkOzellik")
public class TesisEkOzellik {

    //region Tablo Alanları

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "TesisEkOzellikId")
    private int TesisEkOzellikId;

    @ColumnInfo(name = "TesisId")
    private int TesisId;

    @ColumnInfo(name = "TesisOzellikId")
    private int TesisOzellikId;

    @ColumnInfo(name = "EkOzellikKodAlanlariId")
    private int EkOzellikKodAlanlariId;

    @ColumnInfo(name = "DegisiklikTurId")
    private int DegisiklikTurId;

    //endregion

    //region Getter & Setter

    public int getTesisEkOzellikId() {
        return TesisEkOzellikId;
    }

    public void setTesisEkOzellikId(int tesisEkOzellikId) {
        TesisEkOzellikId = tesisEkOzellikId;
    }

    public int getTesisId() {
        return TesisId;
    }

    public void setTesisId(int tesisId) {
        TesisId = tesisId;
    }

    public int getTesisOzellikId() {
        return TesisOzellikId;
    }

    public void setTesisOzellikId(int tesisOzellikId) {
        TesisOzellikId = tesisOzellikId;
    }

    public int getEkOzellikKodAlanlariId() {
        return EkOzellikKodAlanlariId;
    }

    public void setEkOzellikKodAlanlariId(int ekOzellikKodAlanlariId) {
        EkOzellikKodAlanlariId = ekOzellikKodAlanlariId;
    }

    public int getDegisiklikTurId() {
        return DegisiklikTurId;
    }

    public void setDegisiklikTurId(int degisiklikTurId) {
        DegisiklikTurId = degisiklikTurId;
    }
//endregion

}
