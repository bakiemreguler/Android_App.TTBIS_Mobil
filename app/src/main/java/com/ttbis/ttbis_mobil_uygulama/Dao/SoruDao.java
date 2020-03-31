package com.ttbis.ttbis_mobil_uygulama.Dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;

import java.util.List;

@Dao
public interface SoruDao {

    @Insert
    void InsertSoru(List<Soru> data);

    @Insert
    void InsertCevap(List<Cevap> data);

    @Insert
    void InsertCevap(Cevap data);

    @Update
    void UpdateCevap(Cevap data);

    @Query("SELECT * FROM Soru ORDER BY sira")
    List<Soru> GetAllSorular();

    @Query("SELECT * FROM Cevap")
    List<Cevap> GetAllCevaplar();

    @Query("SELECT * FROM Cevap WHERE SoruId =:soruId")
    Cevap GetCevapBySoruId(int soruId);

}
