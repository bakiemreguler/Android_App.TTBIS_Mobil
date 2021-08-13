package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "TesisKodu")
public class TesisKodu {

    //region Tablo Alanları

    @PrimaryKey
    @ColumnInfo(name = "TesisKoduId")
    private int TesisKoduId;

    @ColumnInfo(name = "TesisKodu")
    private String TesisKodu;

    @ColumnInfo(name = "TesisId")
    private int TesisId;

    @ColumnInfo(name = "GorevYazisiEvrakId")
    private int GorevYazisiEvrakId;

    @ColumnInfo(name = "OncelikDurumu")
    private String OncelikDurumu;

    @ColumnInfo(name = "IptalMi")
    private int IptalMi;

    //endregion


    public int getIptalMi() {
        return IptalMi;
    }

    public void setIptalMi(int iptalMi) {
        IptalMi = iptalMi;
    }

    public String getOncelikDurumu() {
        return OncelikDurumu;
    }

    public void setOncelikDurumu(String oncelikDurumu) {
        OncelikDurumu = oncelikDurumu;
    }

    public int getTesisKoduId() {
        return TesisKoduId;
    }

    public void setTesisKoduId(int tesisKoduId) {
        TesisKoduId = tesisKoduId;
    }

    public String getTesisKodu() {
        return TesisKodu;
    }

    public void setTesisKodu(String tesisKodu) {
        TesisKodu = tesisKodu;
    }

    public int getTesisId() {
        return TesisId;
    }

    public void setTesisId(int tesisId) {
        TesisId = tesisId;
    }

    public int getGorevYazisiEvrakId() {
        return GorevYazisiEvrakId;
    }

    public void setGorevYazisiEvrakId(int gorevYazisiEvrakId) {
        GorevYazisiEvrakId = gorevYazisiEvrakId;
    }
}
