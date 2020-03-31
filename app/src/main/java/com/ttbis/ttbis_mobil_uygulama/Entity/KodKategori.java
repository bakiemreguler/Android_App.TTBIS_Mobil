package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "KodKategori")
public class KodKategori {

    //region Tablo Alanları

    @PrimaryKey
    @ColumnInfo(name = "KodKategoriId")
    private int KodKategoriId;

    @ColumnInfo(name = "KodKategoriAd")
    private String KodKategoriAd;

    @ColumnInfo(name = "KodKategoriAciklama")
    private String KodKategoriAciklama;

    //endregion

    //region Getter & Setter

    public int getKodKategoriId() {
        return KodKategoriId;
    }

    public void setKodKategoriId(int kodKategoriId) {
        KodKategoriId = kodKategoriId;
    }

    public String getKodKategoriAd() {
        return KodKategoriAd;
    }

    public void setKodKategoriAd(String kodKategoriAd) {
        KodKategoriAd = kodKategoriAd;
    }

    public String getKodKategoriAciklama() {
        return KodKategoriAciklama;
    }

    public void setKodKategoriAciklama(String kodKategoriAciklama) {
        KodKategoriAciklama = kodKategoriAciklama;
    }

    //endregion

}
