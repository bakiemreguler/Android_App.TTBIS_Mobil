package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;

@Entity(tableName = "TesisMalSahibi")
public class TesisMalSahibi {

    //region Tablo Alanları

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "TesisMalSahibiId")
    private int TesisMalSahibiId;

    @ColumnInfo(name = "TesisId")
    private int TesisId;

    @ColumnInfo(name = "MalSahibiAdi")
    private String MalSahibiAdi;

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

    public int getTesisMalSahibiId() {
        return TesisMalSahibiId;
    }

    public void setTesisMalSahibiId(int tesisMalSahibiId) {
        TesisMalSahibiId = tesisMalSahibiId;
    }

    public int getTesisId() {
        return TesisId;
    }

    public void setTesisId(int tesisId) {
        TesisId = tesisId;
    }

    public String getMalSahibiAdi() {
        if(StringHelper.IsStringValid(MalSahibiAdi))
            return MalSahibiAdi;

        return "";
    }

    public void setMalSahibiAdi(String malSahibiAdi) {
        MalSahibiAdi = malSahibiAdi;
    }

    public int getDegisiklikTurId() {
        return DegisiklikTurId;
    }

    public void setDegisiklikTurId(int degisiklikTurId) {
        DegisiklikTurId = degisiklikTurId;
    }

//endregion

}
