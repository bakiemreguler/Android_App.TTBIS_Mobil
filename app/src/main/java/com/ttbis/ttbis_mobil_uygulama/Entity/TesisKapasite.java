package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.annotation.Nullable;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "TesisKapasite")
public class TesisKapasite {

    //region Tablo Alanları

    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "TesisKapasiteId")
    private int TesisKapasiteId;

    @ColumnInfo(name = "TesisId")
    private int TesisId;

    @ColumnInfo(name = "TesisOzellikId")
    private int TesisOzellikId;

    @ColumnInfo(name = "KapasiteTurId")
    private int KapasiteTurId;

    @ColumnInfo(name = "KapasiteBirimId")
    private int KapasiteBirimId;

    @ColumnInfo(name = "Deger1")
    private int Deger1;

    @ColumnInfo(name = "Birim1")
    private int Birim1;

    @ColumnInfo(name = "Deger2")
    private int Deger2;

    @ColumnInfo(name = "Birim2")
    private int Birim2;

    @ColumnInfo(name = "Deger3")
    private int Deger3;

    @ColumnInfo(name = "Birim3")
    private int Birim3;

    @ColumnInfo(name = "KismiDurumId")
    private int KismiDurumId;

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

    public int getTesisKapasiteId() {
        return TesisKapasiteId;
    }

    public void setTesisKapasiteId(int tesisKapasiteId) {
        TesisKapasiteId = tesisKapasiteId;
    }

    public int getTesisId() {
        return TesisId;
    }

    public void setTesisId(int tesisId) {
        TesisId = tesisId;
    }

    public int getTesisOzellikId() {
        return TesisOzellikId;
    }

    public void setTesisOzellikId(int tesisOzellikId) {
        TesisOzellikId = tesisOzellikId;
    }

    public int getKapasiteTurId() {
        return KapasiteTurId;
    }

    public void setKapasiteTurId(int kapasiteTurId) {
        KapasiteTurId = kapasiteTurId;
    }

    public int getKapasiteBirimId() {
        return KapasiteBirimId;
    }

    public void setKapasiteBirimId(int kapasiteBirimId) {
        KapasiteBirimId = kapasiteBirimId;
    }

    public int getDeger1() {
        return Deger1;
    }

    public void setDeger1(int deger1) {
        Deger1 = deger1;
    }

    public int getBirim1() {
        return Birim1;
    }

    public void setBirim1(int birim1) {
        Birim1 = birim1;
    }

    public int getDeger2() {
        return Deger2;
    }

    public void setDeger2(int deger2) {
        Deger2 = deger2;
    }

    public int getBirim2() {
        return Birim2;
    }

    public void setBirim2(int birim2) {
        Birim2 = birim2;
    }

    public int getDeger3() {
        return Deger3;
    }

    public void setDeger3(int deger3) {
        Deger3 = deger3;
    }

    public int getBirim3() {
        return Birim3;
    }

    public void setBirim3(int birim3) {
        Birim3 = birim3;
    }

    public int getKismiDurumId() {
        return KismiDurumId;
    }

    public void setKismiDurumId(int kismiDurumId) {
        KismiDurumId = kismiDurumId;
    }

    public int getDegisiklikTurId() {
        return DegisiklikTurId;
    }

    public void setDegisiklikTurId(int degisiklikTurId) {
        DegisiklikTurId = degisiklikTurId;
    }
//endregion

    @Override
    public boolean equals(@Nullable Object obj) {
        if (this == obj) return true;
        if (obj == null) return false;
        if (this.getClass() != obj.getClass()) return false;
        TesisKapasite tesisKapasite =  (TesisKapasite) obj;
        if(tesisKapasite.getBirim1()==this.getBirim1()&&
           tesisKapasite.getBirim2()==this.getBirim2()&&
           tesisKapasite.getBirim3()==this.getBirim3()&&
           tesisKapasite.getDeger1()==this.getDeger1()&&
           tesisKapasite.getDeger2()==this.getDeger2()&&
                tesisKapasite.getDeger3()==this.getDeger3()&&
                tesisKapasite.getKapasiteBirimId()==this.getKapasiteBirimId()&&
                tesisKapasite.getKapasiteTurId()==this.getKapasiteTurId()&&
                tesisKapasite.getKismiDurumId()==this.getKismiDurumId()&&
                tesisKapasite.getTesisId()==this.getTesisId()
        )   return true;
    return false;
    }
}
