package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "TesisRuhsatBilgileri")
public class TesisRuhsatBilgileri {

    //region Tablo Alanları

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "TesisRuhsatBilgileriId")
    private int TesisRuhsatBilgileriId;

    @ColumnInfo(name = "TesisId")
    private int TesisId;

    @ColumnInfo(name = "Ada")
    private String Ada;

    @ColumnInfo(name = "Pafta")
    private String Pafta;

    @ColumnInfo(name = "Parsel")
    private String Parsel;

    @ColumnInfo(name = "DegisiklikTurId")
    private int DegisiklikTurId;

    //endregion

    //region Getter & Setter

    public int getTesisRuhsatBilgileriId() {
        return TesisRuhsatBilgileriId;
    }

    public void setTesisRuhsatBilgileriId(int tesisRuhsatBilgileriId) {
        TesisRuhsatBilgileriId = tesisRuhsatBilgileriId;
    }

    public int getTesisId() {
        return TesisId;
    }

    public void setTesisId(int tesisId) {
        TesisId = tesisId;
    }

    public String getAda() {
        return Ada;
    }

    public void setAda(String ada) {
        Ada = ada;
    }

    public String getPafta() {
        return Pafta;
    }

    public void setPafta(String pafta) {
        Pafta = pafta;
    }

    public String getParsel() {
        return Parsel;
    }

    public void setParsel(String parsel) {
        Parsel = parsel;
    }

    public int getDegisiklikTurId() {
        return DegisiklikTurId;
    }

    public void setDegisiklikTurId(int degisiklikTurId) {
        DegisiklikTurId = degisiklikTurId;
    }

//endregion

}
