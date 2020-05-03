package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "Cevap")
public class Cevap {

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "CevapId")
    private int CevapId;

    @ColumnInfo(name = "SoruId")
    private int SoruId;

    @ColumnInfo(name = "TesisKoduId")
    private int TesisKoduId;

    @ColumnInfo(name = "TesisOzellikId")
    private int TesisOzellikId;

    @ColumnInfo(name = "CevapDegeri")
    private int CevapDegeri;

    @ColumnInfo(name = "Aciklama")
    private String Aciklama;

    @ColumnInfo(name = "OlusturanKullaniciId")
    private int OlusturanKullaniciId;

    @ColumnInfo(name = "OlusturanSektorTemsilcisiId")
    private int OlusturanSektorTemsilcisiId;

    public int getCevapId() {
        return CevapId;
    }

    public void setCevapId(int cevapId) {
        CevapId = cevapId;
    }

    public int getSoruId() {
        return SoruId;
    }

    public void setSoruId(int soruId) {
        SoruId = soruId;
    }

    public int getTesisKoduId() {
        return TesisKoduId;
    }

    public void setTesisKoduId(int tesisKoduId) {
        TesisKoduId = tesisKoduId;
    }

    public int getCevapDegeri() {
        return CevapDegeri;
    }

    public void setCevapDegeri(int cevapDegeri) {
        CevapDegeri = cevapDegeri;
    }

    public String getAciklama() {
        return Aciklama;
    }

    public void setAciklama(String aciklama) {
        Aciklama = aciklama;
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
}
