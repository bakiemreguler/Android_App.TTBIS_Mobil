package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "FormKategoriIliski")
public class FormKategoriIliski {

    //region Tablo Alanları

    @PrimaryKey
    @ColumnInfo(name = "FormKategoriIliskiId")
    private int FormKategoriIliskiId;

    @ColumnInfo(name = "FormBilgileriId")
    private int FormBilgileriId;

    @ColumnInfo(name = "KodAlanlariId")
    private int KodAlanlariId;

    //endregion


    public int getFormKategoriIliskiId() {
        return FormKategoriIliskiId;
    }

    public void setFormKategoriIliskiId(int formKategoriIliskiId) {
        FormKategoriIliskiId = formKategoriIliskiId;
    }

    public int getFormBilgileriId() {
        return FormBilgileriId;
    }

    public void setFormBilgileriId(int formBilgileriId) {
        FormBilgileriId = formBilgileriId;
    }

    public int getKodAlanlariId() {
        return KodAlanlariId;
    }

    public void setKodAlanlariId(int kodAlanlariId) {
        KodAlanlariId = kodAlanlariId;
    }
}
