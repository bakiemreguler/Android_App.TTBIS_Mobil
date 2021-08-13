package com.ttbis.ttbis_mobil_uygulama.Dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.ttbis.ttbis_mobil_uygulama.Entity.Kullanici;
import com.ttbis.ttbis_mobil_uygulama.Entity.KullaniciNot;
import com.ttbis.ttbis_mobil_uygulama.Entity.SektorTemsilcisi;
import com.ttbis.ttbis_mobil_uygulama.Entity.SektorTemsilcisiTesisIliski;

import java.util.List;

@Dao
public interface KullaniciDao {

    @Insert
    void InsertKullanici(Kullanici data);

    @Update
    void UpdateKullanici(Kullanici data);

    @Query("SELECT * FROM Kullanici ORDER BY KullaniciId")
    List<Kullanici> GetAllKullanicilar();

    @Query("SELECT * FROM Kullanici WHERE KullaniciId = :id")
    List<Kullanici> GetKullaniciById(int id);

    @Query("SELECT * FROM Kullanici WHERE KullaniciAd =:kullaniciAdi")
    List<Kullanici> GetKullaniciByKullaniciAdi(String kullaniciAdi);

    @Insert
    void InsertSektorTemsilcisi(SektorTemsilcisi data);

    @Query("SELECT * FROM SektorTemsilcisi ORDER BY SektorTemsilcisiId")
    List<SektorTemsilcisi> GetAllSektorTemsilcisi();

    @Query("SELECT * FROM SektorTemsilcisi WHERE SektorTemsilcisiId = :id")
    List<SektorTemsilcisi> GetSektorTemsilcisiById(int id);

    @Query("SELECT * FROM SektorTemsilcisi WHERE KullaniciAdi =:kullaniciAdi")
    List<SektorTemsilcisi> GetSektorTemsilcisiByKullaniciAdi(String kullaniciAdi);

    @Insert
    void InsertSektorTemsilcisiTesisIliski(SektorTemsilcisiTesisIliski data);

    @Update
    void UpdateSektorTemsilcisiTesisIliski(SektorTemsilcisiTesisIliski data);

    @Query("SELECT * FROM SektorTemsilcisiTesisIliski WHERE SektorTemsilcisiId = :id AND TesisKoduId =:tesisKoduId")
    List<SektorTemsilcisiTesisIliski> GetSektorTemsilcisiTesisIliski(int id, int tesisKoduId);

    @Insert
    void InsertKullaniciNot(KullaniciNot data);

    @Update
    void UpdateKullaniciNot(KullaniciNot data);

    @Query("SELECT * FROM KullaniciNot WHERE KullaniciId = :kullaniciId AND TesisKoduId =:tesisKoduId")
    List<KullaniciNot> GetKullaniciNot(int kullaniciId, int tesisKoduId);

}
