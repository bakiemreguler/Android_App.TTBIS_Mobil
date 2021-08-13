package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "TesisKoduKullaniciIliski")
public class TesisKoduKullaniciIliski {

    //region Tablo Alanları

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "TesisKoduKullaniciIliskiId")
    private int TesisKoduKullaniciIliskiId;

    @ColumnInfo(name = "TesisKoduId")
    private int TesisKoduId;

    @ColumnInfo(name = "KullaniciId")
    private int KullaniciId;

    @ColumnInfo(name = "GorevOnayiEvrakId")
    private int GorevOnayiEvrakId;

    @ColumnInfo(name = "GorevDurumu")
    private int GorevDurumu;

    @ColumnInfo(name = "IptalMi")
    private int IptalMi;

    //endregion


    public int getIptalMi() {
        return IptalMi;
    }

    public void setIptalMi(int iptalMi) {
        IptalMi = iptalMi;
    }

    public int getTesisKoduKullaniciIliskiId() {
        return TesisKoduKullaniciIliskiId;
    }

    public void setTesisKoduKullaniciIliskiId(int tesisKoduKullaniciIliskiId) {
        TesisKoduKullaniciIliskiId = tesisKoduKullaniciIliskiId;
    }

    public int getTesisKoduId() {
        return TesisKoduId;
    }

    public void setTesisKoduId(int tesisKoduId) {
        TesisKoduId = tesisKoduId;
    }

    public int getKullaniciId() {
        return KullaniciId;
    }

    public void setKullaniciId(int kullaniciId) {
        KullaniciId = kullaniciId;
    }

    public int getGorevOnayiEvrakId() {
        return GorevOnayiEvrakId;
    }

    public void setGorevOnayiEvrakId(int gorevOnayiEvrakId) {
        GorevOnayiEvrakId = gorevOnayiEvrakId;
    }

    public int getGorevDurumu() {
        return GorevDurumu;
    }

    public void setGorevDurumu(int gorevDurumu) {
        GorevDurumu = gorevDurumu;
    }
}
