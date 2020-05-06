package com.ttbis.ttbis_mobil_uygulama.Dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.ttbis.ttbis_mobil_uygulama.Entity.Kullanici;

import java.util.List;

@Dao
public interface KullaniciDao {

    @Insert
    void InsertKullanici(Kullanici data);

    @Query("SELECT * FROM Kullanici ORDER BY KullaniciId")
    List<Kullanici> GetAllKullanicilar();

    @Query("SELECT * FROM Kullanici WHERE KullaniciId = :id")
    List<Kullanici> GetKullaniciById(int id);

    @Query("SELECT * FROM Kullanici WHERE KullaniciAd =:kullaniciAdi AND Sifre =:sifre")
    List<Kullanici> GetKullaniciByKullaniciAdiVeSifre(String kullaniciAdi, String sifre);

}
