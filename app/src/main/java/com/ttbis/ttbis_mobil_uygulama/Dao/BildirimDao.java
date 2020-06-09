package com.ttbis.ttbis_mobil_uygulama.Dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.ttbis.ttbis_mobil_uygulama.Entity.Bildirim;

import java.util.List;

@Dao
public interface BildirimDao {

    @Insert
    void InsertBildirim(List<Bildirim> data);

    @Insert
    void InsertBildirim(Bildirim data);

    @Update
    void UpdateBildirim(Bildirim data);

    @Query("SELECT * FROM Bildirim WHERE KullaniciId =:kullaniciId ORDER BY BildirimId DESC")
    List<Bildirim> SelectBildirimByKullaniciId(int kullaniciId);

    @Query("SELECT * FROM Bildirim WHERE BildirimId =:bildirimId")
    Bildirim SelectBildirimByBildirimId(int bildirimId);

}
