package com.ttbis.ttbis_mobil_uygulama.Dto;

import android.widget.ListView;

import androidx.recyclerview.widget.RecyclerView;

import com.ttbis.ttbis_mobil_uygulama.Adapter.MyGridView;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.CevapFotografIliski;
import com.ttbis.ttbis_mobil_uygulama.Helper.Enums;

import java.util.List;

public class SoruDTO {
    public int soruId;
    public String soruAdi;
    public int soruTipiId;
    public String aciklama;
    public int sira;
    public String tebligNo;

    public List<Integer> alinabilecekDegerler;
    public Cevap cevapBilgisi;
    public List<CevapFotografIliski> fotograflar;
    public MyGridView gridCevapTablosu;

    public RecyclerView listKapasiteTablosu;
    public String belgeKapasitesi;

    public boolean kaydirilabilirMi;
    public Enums.SORU_GORUNUMLERI soruGorunumu;
}
