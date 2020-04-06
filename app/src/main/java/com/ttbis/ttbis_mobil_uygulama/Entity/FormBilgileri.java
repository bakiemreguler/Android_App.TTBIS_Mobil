package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "FormBilgileri")
public class FormBilgileri {

    //region Tablo Alanları

    @PrimaryKey
    @ColumnInfo(name = "FormBilgileriId")
    private int FormBilgileriId;

    @ColumnInfo(name = "FormAdi")
    private String FormAdi;

    @ColumnInfo(name = "TesisTurId")
    private int TesisTurId;

    @ColumnInfo(name = "FormSoruTaslakId")
    private int FormSoruTaslakId;

    @ColumnInfo(name = "MaxFotografSayisi")
    private int MaxFotografSayisi;

    @ColumnInfo(name = "FormAciklama")
    private String FormAciklama;

    //endregion


    public int getFormBilgileriId() {
        return FormBilgileriId;
    }

    public void setFormBilgileriId(int formBilgileriId) {
        FormBilgileriId = formBilgileriId;
    }

    public String getFormAdi() {
        return FormAdi;
    }

    public void setFormAdi(String formAdi) {
        FormAdi = formAdi;
    }

    public int getTesisTurId() {
        return TesisTurId;
    }

    public void setTesisTurId(int tesisTurId) {
        TesisTurId = tesisTurId;
    }

    public int getFormSoruTaslakId() {
        return FormSoruTaslakId;
    }

    public void setFormSoruTaslakId(int formSoruTaslakId) {
        FormSoruTaslakId = formSoruTaslakId;
    }

    public int getMaxFotografSayisi() {
        return MaxFotografSayisi;
    }

    public void setMaxFotografSayisi(int maxFotografSayisi) {
        MaxFotografSayisi = maxFotografSayisi;
    }

    public String getFormAciklama() {
        return FormAciklama;
    }

    public void setFormAciklama(String formAciklama) {
        FormAciklama = formAciklama;
    }
}
