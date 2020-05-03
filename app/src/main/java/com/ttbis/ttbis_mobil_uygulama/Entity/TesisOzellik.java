package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;

import org.apache.commons.text.WordUtils;

@Entity(tableName = "TesisOzellik")
public class TesisOzellik {

    //region Tablo Alanları

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "TesisOzellikId")
    private int TesisOzellikId;

    @ColumnInfo(name = "TesisId")
    private int TesisId;

    @ColumnInfo(name = "TtbisOzellikId")
    private int TtbisOzellikId;

    @ColumnInfo(name = "TurId")
    private int TurId;

    @ColumnInfo(name = "AltTurId")
    private int AltTurId;

    @ColumnInfo(name = "SinifId")
    private int SinifId;

    @ColumnInfo(name = "DegisiklikTurId")
    private int DegisiklikTurId;

    @ColumnInfo(name = "OlusturanKullaniciId")
    private int OlusturanKullaniciId;

    @ColumnInfo(name = "OlusturanSektorTemsilcisiId")
    private int OlusturanSektorTemsilcisiId;

    //endregion

    //region Getter & Setter


    public int getTtbisOzellikId() {
        return TtbisOzellikId;
    }

    public void setTtbisOzellikId(int ttbisOzellikId) {
        TtbisOzellikId = ttbisOzellikId;
    }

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

    public int getTesisOzellikId() {
        return TesisOzellikId;
    }

    public void setTesisOzellikId(int tesisOzellikId) {
        TesisOzellikId = tesisOzellikId;
    }

    public int getTesisId() {
        return TesisId;
    }

    public void setTesisId(int tesisId) {
        TesisId = tesisId;
    }

    public int getTurId() {
        return TurId;
    }

    public void setTurId(int turId) {
        TurId = turId;
    }

    public int getAltTurId() {
        return AltTurId;
    }

    public void setAltTurId(int altTurId) {
        AltTurId = altTurId;
    }

    public int getSinifId() {
        return SinifId;
    }

    public void setSinifId(int sinifId) {
        SinifId = sinifId;
    }

    public int getDegisiklikTurId() {
        return DegisiklikTurId;
    }

    public void setDegisiklikTurId(int degisiklikTurId) {
        DegisiklikTurId = degisiklikTurId;
    }

//endregion

}
