package com.ttbis.ttbis_mobil_uygulama.Dto;

import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;

public class GorevDTO {

    public int TesisKoduId;
    public int GorevYazisiId;
    public int GorevOnayiId;
    public int KullaniciId;
    public int SektorTemsilcisiId;
    public String TesisKodu;
    public int TesisId;
    public String BelgeNo;
    public String TesisAdi;
    public String Il;
    public String Ilce;
    public String TurSinif;
    public String EkOzellik;
    public String DosyaTuru;
    public int DosyaTurId;
    public String BelgeTarihi;
    public String OncelikDurumu;
    public String BelgeDurumu;
    public int GorevDurumu;
    public boolean SektorApiyeAktardiMi;

    public String getOncelikDurumu(){
        if(StringHelper.IsStringValid(OncelikDurumu))
            return OncelikDurumu;

        return "";
    }

}
