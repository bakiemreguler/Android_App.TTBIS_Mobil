package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "FormIsaretliSorular")
public class FormIsaretliSorular {

    //region Tablo Alanları

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "FormIsaretliSorularId")
    private int FormIsaretliSorularId;

    @ColumnInfo(name = "SoruId")
    private int SoruId;

    @ColumnInfo(name = "KullaniciId")
    private int KullaniciId;

    @ColumnInfo(name = "TesisKoduId")
    private int TesisKoduId;

    @ColumnInfo(name = "TesisOzellikId")
    private int TesisOzellikId;

    //endregion


    public int getFormIsaretliSorularId() {
        return FormIsaretliSorularId;
    }

    public void setFormIsaretliSorularId(int formIsaretliSorularId) {
        FormIsaretliSorularId = formIsaretliSorularId;
    }

    public int getSoruId() {
        return SoruId;
    }

    public void setSoruId(int soruId) {
        SoruId = soruId;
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

    public int getTesisOzellikId() {
        return TesisOzellikId;
    }

    public void setTesisOzellikId(int tesisOzellikId) {
        TesisOzellikId = tesisOzellikId;
    }
}
