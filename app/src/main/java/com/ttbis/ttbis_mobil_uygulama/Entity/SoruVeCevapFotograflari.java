package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.Embedded;
import androidx.room.Relation;

import java.util.List;

public class SoruVeCevapFotograflari {
    @Embedded
    public Soru soru;

        @Relation(parentColumn = "SoruId",
            entityColumn = "SoruId",entity = Cevap.class)
    public List<CevapVeFotograflar> CevaplarveFotograflari;

    public SoruVeCevapFotograflari(){}
}
