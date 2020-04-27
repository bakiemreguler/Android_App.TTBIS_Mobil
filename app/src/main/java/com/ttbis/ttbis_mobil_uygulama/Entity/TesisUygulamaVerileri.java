package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "TesisUygulamaVerileri")
public class TesisUygulamaVerileri {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "TesisUygulamaVerileriId")
    private int TesisUygulamaVerileriId;

    @ColumnInfo(name = "TesisId")
    private int TesisId;

    @ColumnInfo(name = "DosyaTurId")
    private int DosyaTurId;

    @ColumnInfo(name = "TesisAdi")
    private String TesisAdi;

    @ColumnInfo(name = "TesisIsletmeci")
    private String TesisIsletmeci;

    @ColumnInfo(name = "SureYil")
    private int SureYil;

    @ColumnInfo(name = "IlKodu")
    private String IlKodu;

    @ColumnInfo(name = "IlAdi")
    private String IlAdi;

    @ColumnInfo(name = "IlceKodu")
    private String IlceKodu;

    @ColumnInfo(name = "IlceAdi")
    private String IlceAdi;

    @ColumnInfo(name = "Adres")
    private String Adres;

    @ColumnInfo(name = "Enlem")
    private String Enlem;

    @ColumnInfo(name = "Boylam")
    private String Boylam;

    public int getTesisUygulamaVerileriId() {
        return TesisUygulamaVerileriId;
    }

    public void setTesisUygulamaVerileriId(int tesisUygulamaVerileriId) {
        TesisUygulamaVerileriId = tesisUygulamaVerileriId;
    }

    public int getTesisId() {
        return TesisId;
    }

    public void setTesisId(int tesisId) {
        TesisId = tesisId;
    }

    public int getDosyaTurId() {
        return DosyaTurId;
    }

    public void setDosyaTurId(int dosyaTurId) {
        DosyaTurId = dosyaTurId;
    }

    public String getTesisAdi() {
        return TesisAdi;
    }

    public void setTesisAdi(String tesisAdi) {
        TesisAdi = tesisAdi;
    }

    public String getTesisIsletmeci() {
        return TesisIsletmeci;
    }

    public void setTesisIsletmeci(String tesisIsletmeci) {
        TesisIsletmeci = tesisIsletmeci;
    }

    public int getSureYil() {
        return SureYil;
    }

    public void setSureYil(int sureYil) {
        SureYil = sureYil;
    }

    public String getIlKodu() {
        return IlKodu;
    }

    public void setIlKodu(String ilKodu) {
        IlKodu = ilKodu;
    }

    public String getIlAdi() {
        return IlAdi;
    }

    public void setIlAdi(String ilAdi) {
        IlAdi = ilAdi;
    }

    public String getIlceKodu() {
        return IlceKodu;
    }

    public void setIlceKodu(String ilceKodu) {
        IlceKodu = ilceKodu;
    }

    public String getIlceAdi() {
        return IlceAdi;
    }

    public void setIlceAdi(String ilceAdi) {
        IlceAdi = ilceAdi;
    }

    public String getAdres() {
        return Adres;
    }

    public void setAdres(String adres) {
        Adres = adres;
    }

    public String getEnlem() {
        return Enlem;
    }

    public void setEnlem(String enlem) {
        Enlem = enlem;
    }

    public String getBoylam() {
        return Boylam;
    }

    public void setBoylam(String boylam) {
        Boylam = boylam;
    }
}
