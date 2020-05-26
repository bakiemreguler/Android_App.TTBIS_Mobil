package com.ttbis.ttbis_mobil_uygulama.Dto;

import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;

public class CevapDTO {
    public int cevapId;
    public int soruId;
    public int soruTipiId;
    public String soruIcerik;
    public int cevapDegeri;
    public String aciklama;
    public int olusturanKullaniciId;
    public String olusturanKullaniciAdSoyad;
    public int kategoriId;
    public String kategoriAdi;
    public int asgariPuan;
    public int azamiPuan;
    public int artisPuan;
    public int kapasiteId;
    public String kapasiteAdi;
    public String tebligNo;
    public int siraNo;

    public int getSoruId(){
        return soruId;
    }
    public int getSoruTipiId(){
        return soruTipiId;
    }

    public String getAciklama(){
        if(StringHelper.IsStringValid(aciklama))
            return aciklama;

        return "";
    }

    public String getKapasiteAdi(){
        if(StringHelper.IsStringValid(kapasiteAdi))
            return kapasiteAdi;

        return "";
    }
}
