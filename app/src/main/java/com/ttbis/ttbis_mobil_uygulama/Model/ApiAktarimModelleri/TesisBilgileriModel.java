package com.ttbis.ttbis_mobil_uygulama.Model.ApiAktarimModelleri;

import com.ttbis.ttbis_mobil_uygulama.Entity.TesisAltIsletici;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisBelgeSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisEkOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisMalSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisRuhsatBilgileri;

import java.util.Date;
import java.util.List;

public class TesisBilgileriModel {

    public int tesis_kodu_id;
    public int tesis_ozellik_id_uygulamada; //Yeni
    public int tesis_ozellik_id_belgede; //Yeni
    public int gorev_yazisi_id;
    public int gorev_onayi_id;
    public String siniflandirma_tarihi;
    public int sektor_temsilcisi_id; //Yeni
    public int kullanici_id; //Yeni
    public int evrak_hareket_id; //Yeni
    public TesisKunyeBilgileriModel tesis_kunye_bilgileri_uygulamada; //Yeni
    public TesisKunyeBilgileriModel tesis_kunye_bilgileri_belgede; //Yeni
    public List<TesisAltIsletici> tesis_alt_isletmeci;
    public List<BelgeSahibiModel> tesis_belge_sahibi;
    public List<TesisEkOzellik> tesis_ek_ozellik;
    public List<MalSahibiModel> tesis_mal_sahibi;
    public List<OzellikModel> tesis_ozellik;
    public List<RuhsatBilgileriModel> tesis_ruhsat_bilgileri;

}
