package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;

@Entity(tableName = "Tesis")
public class Tesis {

    //region Tablo Alanları

    @PrimaryKey
    @ColumnInfo(name = "TesisId")
    private int TesisId;

    @ColumnInfo(name = "BelgeNo")
    private String BelgeNo;

    @ColumnInfo(name = "BelgeTarihi")
    private String BelgeTarihi;

    @ColumnInfo(name = "TesisTipId")
    private int TesisTipId;

    @ColumnInfo(name = "BelgeDurumId")
    private int BelgeDurumId;

    @ColumnInfo(name = "DosyaTurId")
    private int DosyaTurId;

    @ColumnInfo(name = "TesisAdi")
    private String TesisAdi;

    @ColumnInfo(name = "TesisIsletmeci")
    private String TesisIsletmeci;

    @ColumnInfo(name = "TesisIsletmeciTcVkn")
    private String TesisIsletmeciTcVkn;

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

    //endregion

    //region Getter & Setter

    public int getTesisId() {
        return TesisId;
    }

    public void setTesisId(int tesisId) {
        TesisId = tesisId;
    }

    public String getBelgeNo() {
        return BelgeNo;
    }

    public void setBelgeNo(String belgeNo) {
        BelgeNo = belgeNo;
    }

    public String getBelgeTarihi() {
        return BelgeTarihi;
    }

    public void setBelgeTarihi(String belgeTarihi) {
        BelgeTarihi = belgeTarihi;
    }

    public int getTesisTipId() {
        return TesisTipId;
    }

    public void setTesisTipId(int tesisTipId) {
        TesisTipId = tesisTipId;
    }

    public int getBelgeDurumId() {
        return BelgeDurumId;
    }

    public void setBelgeDurumId(int belgeDurumId) {
        BelgeDurumId = belgeDurumId;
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

    public String getTesisIsletmeciTcVkn() {
        return TesisIsletmeciTcVkn;
    }

    public void setTesisIsletmeciTcVkn(String tesisIsletmeciTcVkn) {
        TesisIsletmeciTcVkn = tesisIsletmeciTcVkn;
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
        return IlAdi;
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
        return IlceAdi;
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

    //endregion

}
