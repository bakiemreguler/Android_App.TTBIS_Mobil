package com.ttbis.ttbis_mobil_uygulama.Dto;

import android.graphics.drawable.Drawable;

public class KategoriDTO implements Comparable<KategoriDTO> {
    public int kategoriId;
    public String kategoriAd;
    public Drawable ikon;
    public String renk;
    public int toplamSoruSayisi;
    public int cevaplananSoruSayisi;
    public int puan;
    public Integer sira;

    @Override
    public int compareTo(KategoriDTO kategoriDTO) {
        return this.sira.compareTo(kategoriDTO.sira);
    }
}
