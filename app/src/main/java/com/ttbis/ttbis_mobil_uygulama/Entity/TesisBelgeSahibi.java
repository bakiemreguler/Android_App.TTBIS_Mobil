package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;

@Entity(tableName = "TesisBelgeSahibi")
public class    TesisBelgeSahibi {

    //region Tablo Alanları

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "TesisBelgeSahibiId")
    private int TesisBelgeSahibiId;

    @ColumnInfo(name = "TesisId")
    private int TesisId;

    @ColumnInfo(name = "BelgeSahibiAdi")
    private String BelgeSahibiAdi;

    @ColumnInfo(name = "BelgeSahibiTc")
    private String BelgeSahibiTc;

    @ColumnInfo(name = "BelgeSahibiVkn")
    private String BelgeSahibiVkn;

    @ColumnInfo(name = "VergiDairesi")
    private String VergiDairesi;

    @ColumnInfo(name = "DegisiklikTurId")
    private int DegisiklikTurId;

    @ColumnInfo(name = "OlusturanKullaniciId")
    private int OlusturanKullaniciId;

    @ColumnInfo(name = "OlusturanSektorTemsilcisiId")
    private int OlusturanSektorTemsilcisiId;

    //endregion

    //region Getter & Setter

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

    public int getTesisBelgeSahibiId() {
        return TesisBelgeSahibiId;
    }

    public void setTesisBelgeSahibiId(int tesisBelgeSahibiId) {
        TesisBelgeSahibiId = tesisBelgeSahibiId;
    }

    public int getTesisId() {
        return TesisId;
    }

    public void setTesisId(int tesisId) {
        TesisId = tesisId;
    }

    public String getBelgeSahibiAdi() {
        if(StringHelper.IsStringValid(BelgeSahibiAdi))
            return BelgeSahibiAdi;

        return "";
    }

    public void setBelgeSahibiAdi(String belgeSahibiAdi) {
        BelgeSahibiAdi = belgeSahibiAdi;
    }

    public String getBelgeSahibiTc() {
        if(StringHelper.IsStringValid(BelgeSahibiTc))
            return BelgeSahibiTc;

        return "";
    }

    public void setBelgeSahibiTc(String belgeSahibiTc) {
        BelgeSahibiTc = belgeSahibiTc;
    }

    public String getBelgeSahibiVkn() {
        if(StringHelper.IsStringValid(BelgeSahibiVkn))
            return BelgeSahibiVkn;

        return "";
    }

    public void setBelgeSahibiVkn(String belgeSahibiVkn) {
        BelgeSahibiVkn = belgeSahibiVkn;
    }

    public String getVergiDairesi() {
        if(StringHelper.IsStringValid(VergiDairesi))
            return VergiDairesi;

        return "";
    }

    public void setVergiDairesi(String vergiDairesi) {
        VergiDairesi = vergiDairesi;
    }

    public int getDegisiklikTurId() {
        return DegisiklikTurId;
    }

    public void setDegisiklikTurId(int degisiklikTurId) {
        DegisiklikTurId = degisiklikTurId;
    }

//endregion

}
