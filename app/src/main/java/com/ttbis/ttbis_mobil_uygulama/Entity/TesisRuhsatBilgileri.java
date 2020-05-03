package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;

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
        if(StringHelper.IsStringValid(Ada))
            return Ada;

        return "";
    }

    public void setAda(String ada) {
        Ada = ada;
    }

    public String getPafta() {
        if(StringHelper.IsStringValid(Pafta))
            return Pafta;

        return "";
    }

    public void setPafta(String pafta) {
        Pafta = pafta;
    }

    public String getParsel() {
        if(StringHelper.IsStringValid(Parsel))
            return Parsel;

        return "";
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
