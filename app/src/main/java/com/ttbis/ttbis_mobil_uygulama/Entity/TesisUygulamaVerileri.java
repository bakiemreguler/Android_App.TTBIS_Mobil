package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;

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

    @ColumnInfo(name = "OlusturanKullaniciId")
    private int OlusturanKullaniciId;

    @ColumnInfo(name = "OlusturanSektorTemsilcisiId")
    private int OlusturanSektorTemsilcisiId;

    public int getOlusturanKullaniciId() {
        return OlusturanKullaniciId;
    }

    public void setOlusturanKullaniciId(int olusturanKullaniciId) {
        OlusturanKullaniciId = olusturanKullaniciId;
    }

    public int getOlusturanSektorTemsilcisiId() {
        return OlusturanSektorTemsilcisiId;
    }

    public void setOlusturanSektorTemsilcisiId(int olusturanSektorTemsilcisiId) {
        OlusturanSektorTemsilcisiId = olusturanSektorTemsilcisiId;
    }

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
        if(StringHelper.IsStringValid(TesisAdi))
            return TesisAdi;

        return "";
    }

    public void setTesisAdi(String tesisAdi) {
        TesisAdi = tesisAdi;
    }

    public String getTesisIsletmeci() {
        if(StringHelper.IsStringValid(TesisIsletmeci))
            return TesisIsletmeci;

        return "";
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
        if(StringHelper.IsStringValid(IlKodu))
            return IlKodu;

        return "";
    }

    public void setIlKodu(String ilKodu) {
        IlKodu = ilKodu;
    }

    public String getIlAdi() {
        if(StringHelper.IsStringValid(IlAdi))
            return IlAdi;

        return "";
    }

    public void setIlAdi(String ilAdi) {
        IlAdi = ilAdi;
    }

    public String getIlceKodu() {
        if(StringHelper.IsStringValid(IlceKodu))
            return IlceKodu;

        return "";
    }

    public void setIlceKodu(String ilceKodu) {
        IlceKodu = ilceKodu;
    }

    public String getIlceAdi() {
        if(StringHelper.IsStringValid(IlceAdi))
            return IlceAdi;

        return "";
    }

    public void setIlceAdi(String ilceAdi) {
        IlceAdi = ilceAdi;
    }

    public String getAdres() {
        if(StringHelper.IsStringValid(Adres))
            return Adres;

        return "";
    }

    public void setAdres(String adres) {
        Adres = adres;
    }

    public String getEnlem() {
        if(StringHelper.IsStringValid(Enlem))
            return Enlem;

        return "";
    }

    public void setEnlem(String enlem) {
        Enlem = enlem;
    }

    public String getBoylam() {
        if(StringHelper.IsStringValid(Boylam))
            return Boylam;

        return "";
    }

    public void setBoylam(String boylam) {
        Boylam = boylam;
    }
}
