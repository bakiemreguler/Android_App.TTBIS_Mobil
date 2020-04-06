package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "Soru")
public class Soru {

    //region Tablo Alanları

    @PrimaryKey
    @ColumnInfo(name = "SoruId")
    private int SoruId;

    @ColumnInfo(name = "FormKategoriIliskiId")
    private int FormKategoriIliskiId;

    @ColumnInfo(name = "FormKategoriId")
    private int FormKategoriId;

    @ColumnInfo(name = "SoruAdi")
    private String SoruAdi;

    @ColumnInfo(name = "SoruTipiId")
    private int SoruTipiId;

    @ColumnInfo(name = "Aciklama")
    private String Aciklama;

    @ColumnInfo(name = "MinDeger")
    private int MinDeger;

    @ColumnInfo(name = "MaxDeger")
    private int MaxDeger;

    @ColumnInfo(name = "ArtisMiktari")
    private int ArtisMiktari;

    @ColumnInfo(name = "Sira")
    private int Sira;

    @ColumnInfo(name = "TebligNo")
    private String TebligNo;

    //endregion


    public int getSoruId() {
        return SoruId;
    }

    public void setSoruId(int soruId) {
        SoruId = soruId;
    }

    public int getFormKategoriId() {
        return FormKategoriId;
    }

    public void setFormKategoriId(int formKategoriId) {
        FormKategoriId = formKategoriId;
    }

    public String getSoruAdi() {
        return SoruAdi;
    }

    public void setSoruAdi(String soruAdi) {
        SoruAdi = soruAdi;
    }

    public int getSoruTipiId() {
        return SoruTipiId;
    }

    public void setSoruTipiId(int soruTipiId) {
        SoruTipiId = soruTipiId;
    }

    public String getAciklama() {
        return Aciklama;
    }

    public void setAciklama(String aciklama) {
        Aciklama = aciklama;
    }

    public int getMinDeger() {
        return MinDeger;
    }

    public void setMinDeger(int minDeger) {
        MinDeger = minDeger;
    }

    public int getMaxDeger() {
        return MaxDeger;
    }

    public void setMaxDeger(int maxDeger) {
        MaxDeger = maxDeger;
    }

    public int getArtisMiktari() {
        return ArtisMiktari;
    }

    public void setArtisMiktari(int artisMiktari) {
        ArtisMiktari = artisMiktari;
    }

    public int getSira() {
        return Sira;
    }

    public void setSira(int sira) {
        Sira = sira;
    }

    public String getTebligNo() {
        return TebligNo;
    }

    public void setTebligNo(String tebligNo) {
        TebligNo = tebligNo;
    }

    public int getFormKategoriIliskiId() {
        return FormKategoriIliskiId;
    }

    public void setFormKategoriIliskiId(int formKategoriIliskiId) {
        FormKategoriIliskiId = formKategoriIliskiId;
    }
}
