package com.ttbis.ttbis_mobil_uygulama.Entity;

import androidx.room.Embedded;
import androidx.room.Relation;

import java.util.List;

public class CevapVeFotograflar {
    @Embedded
    public Cevap cevap;

    @Relation(parentColumn = "CevapId",entityColumn = "CevapId",entity = CevapFotografIliski.class)
    public List<CevapFotografIliski> fotograflar;
    public CevapVeFotograflar(){};
}
