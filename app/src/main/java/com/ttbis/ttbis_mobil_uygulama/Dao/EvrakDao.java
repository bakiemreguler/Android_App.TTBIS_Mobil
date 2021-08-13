package com.ttbis.ttbis_mobil_uygulama.Dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.ttbis.ttbis_mobil_uygulama.Dto.EvrakDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Evrak;

import java.util.List;

@Dao
public interface EvrakDao {

    @Insert
    void InsertEvrak(List<Evrak> data);

    @Insert
    void InsertEvrak(Evrak data);

    @Query("SELECT e.EvrakId as EvrakId, k.KodAlanlariAd as EvrakTipi, t.TesisAdi as TesisAdi, e.EvrakSayi as Sayi, e.EvrakTarihi as Tarih, e.DosyaYolu as DosyaYolu, e.Boyut as Boyut, 0 as checked FROM Evrak e JOIN KodAlanlari k ON e.EvrakTipiId = k.KodAlanlariId JOIN Tesis t ON e.TesisId = t.TesisId WHERE t.TesisId = :tesisId")
    List<EvrakDTO> GetEvrakListesiByTesisId(int tesisId);

    @Query("DELETE FROM Evrak")
    void DeleteAllEvrak();

    @Query("SELECT * FROM Evrak WHERE EvrakId =:evrakId")
    Evrak GetEvrakByEvrakId(int evrakId);

}
