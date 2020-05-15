package com.ttbis.ttbis_mobil_uygulama.Dto;

import androidx.room.Embedded;
import androidx.room.Relation;

import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisBelgeSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisEkOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisMalSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisRuhsatBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Helper.StringHelper;

import java.util.List;

public class TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO {
        @Embedded
        public Tesis tesis;
        @Relation(parentColumn = "TesisId",entityColumn = "TesisId",entity = TesisOzellik.class)
        public List<TesisOzellik> tesisOzellikList;

        @Relation(parentColumn = "TesisId",entityColumn = "TesisId",entity = TesisBelgeSahibi.class)
        public List<TesisBelgeSahibi> belgeSahibiList;

        @Relation(parentColumn = "TesisId",entityColumn = "TesisId",entity = TesisMalSahibi.class)
        public List<TesisMalSahibi> malSahibiList;

        @Relation(parentColumn = "TesisId",entityColumn = "TesisId",entity = TesisRuhsatBilgileri.class)
        public List<TesisRuhsatBilgileri> ruhsatBilgileriList;

        @Relation(parentColumn = "TesisId",entityColumn = "TesisId",entity = TesisEkOzellik.class)
        public List<TesisEkOzellik> tesisEkOzellikList;

}
