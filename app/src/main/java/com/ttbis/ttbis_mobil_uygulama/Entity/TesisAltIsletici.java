package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "TesisAltIsletici")
public class TesisAltIsletici {

    //region Tablo Alanları

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "TesisAltIsleticiId")
    private int TesisAltIsleticiId;

    @ColumnInfo(name = "TesisId")
    private int TesisId;

    @ColumnInfo(name = "KapasiteBirimId")
    private int KapasiteBirimId;

    @ColumnInfo(name = "Unite")
    private String Unite;

    @ColumnInfo(name = "Unvan")
    private String Unvan;

    @ColumnInfo(name = "SerhEdilsinMi")
    private boolean SerhEdilsinMi;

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

    public int getTesisAltIsleticiId() {
        return TesisAltIsleticiId;
    }

    public void setTesisAltIsleticiId(int tesisAltIsleticiId) {
        TesisAltIsleticiId = tesisAltIsleticiId;
    }

    public int getTesisId() {
        return TesisId;
    }

    public void setTesisId(int tesisId) {
        TesisId = tesisId;
    }

    public int getKapasiteBirimId() {
        return KapasiteBirimId;
    }

    public void setKapasiteBirimId(int kapasiteBirimId) {
        KapasiteBirimId = kapasiteBirimId;
    }

    public String getUnite() {
        return Unite;
    }

    public void setUnite(String unite) {
        Unite = unite;
    }

    public boolean isSerhEdilsinMi() {
        return SerhEdilsinMi;
    }

    public void setSerhEdilsinMi(boolean serhEdilsinMi) {
        SerhEdilsinMi = serhEdilsinMi;
    }

    public String getUnvan() {
        return Unvan;
    }

    public void setUnvan(String unvan) {
        Unvan = unvan;
    }

    public int getDegisiklikTurId() {
        return DegisiklikTurId;
    }

    public void setDegisiklikTurId(int degisiklikTurId) {
        DegisiklikTurId = degisiklikTurId;
    }

    //endregion

}
