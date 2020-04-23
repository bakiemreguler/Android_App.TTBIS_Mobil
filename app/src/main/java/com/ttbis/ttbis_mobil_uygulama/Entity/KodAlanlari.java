package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

import org.apache.commons.text.WordUtils;

@Entity(tableName = "KodAlanlari")
public class KodAlanlari {

    //region Tablo Alanları

    @PrimaryKey
    @ColumnInfo(name = "KodAlanlariId")
    private int KodAlanlariId;

    @ColumnInfo(name = "KodAlanlariParentId")
    private int KodAlanlariParentId;

    @ColumnInfo(name = "KodKategoriId")
    private int KodKategoriId;

    @ColumnInfo(name = "KodAlanlariAd")
    private String KodAlanlariAd;

    @ColumnInfo(name = "EkKod")
    private String EkKod;

    @ColumnInfo(name = "EkKodAciklama")
    private String EkKodAciklama;

    @ColumnInfo(name = "KodAlanlariOrderBy")
    private int KodAlanlariOrderBy;

    //endregion

    //region Getter & Setter

    public String getEkKodAciklama() {
        return EkKodAciklama;
    }

    public void setEkKodAciklama(String ekKodAciklama) {
        EkKodAciklama = ekKodAciklama;
    }

    public int getKodAlanlariId() {
        return KodAlanlariId;
    }

    public void setKodAlanlariId(int kodAlanlariId) {
        KodAlanlariId = kodAlanlariId;
    }

    public int getKodAlanlariParentId() {
        return KodAlanlariParentId;
    }

    public void setKodAlanlariParentId(int kodAlanlariParentId) {
        KodAlanlariParentId = kodAlanlariParentId;
    }

    public int getKodKategoriId() {
        return KodKategoriId;
    }

    public void setKodKategoriId(int kodKategoriId) {
        KodKategoriId = kodKategoriId;
    }

    public String getKodAlanlariAd() {
        return KodAlanlariAd;
    }

    public void setKodAlanlariAd(String kodAlanlariAd) {
        KodAlanlariAd = kodAlanlariAd;
    }

    public String getEkKod() {
        return EkKod;
    }

    public void setEkKod(String ekKod) {
        EkKod = ekKod;
    }

    public int getKodAlanlariOrderBy() {
        return KodAlanlariOrderBy;
    }

    public void setKodAlanlariOrderBy(int kodAlanlariOrderBy) {
        KodAlanlariOrderBy = kodAlanlariOrderBy;
    }

    //endregion


    @Override
    public String toString() {
        return WordUtils.capitalizeFully(KodAlanlariAd);
    }
}
