package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "KategoriVarsayilanSira")
public class KategoriVarsayilanSira {

    //region Tablo Alanları

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "KategoriVarsayilanSiraId")
    private int KategoriVarsayilanSiraId;

    @ColumnInfo(name = "KategoriKodAlaniId")
    private int KategoriKodAlaniId;

    @ColumnInfo(name = "Sira")
    private int Sira;

    //endregion

    public int getKategoriVarsayilanSiraId() {
        return KategoriVarsayilanSiraId;
    }

    public void setKategoriVarsayilanSiraId(int kategoriVarsayilanSiraId) {
        KategoriVarsayilanSiraId = kategoriVarsayilanSiraId;
    }

    public int getKategoriKodAlaniId() {
        return KategoriKodAlaniId;
    }

    public void setKategoriKodAlaniId(int kategoriKodAlaniId) {
        KategoriKodAlaniId = kategoriKodAlaniId;
    }

    public int getSira() {
        return Sira;
    }

    public void setSira(int sira) {
        Sira = sira;
    }
}
