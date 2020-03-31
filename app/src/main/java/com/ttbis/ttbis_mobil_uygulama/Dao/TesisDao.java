package com.ttbis.ttbis_mobil_uygulama.Dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import com.ttbis.ttbis_mobil_uygulama.Dto.KapasiteDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.TesisDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisAltIsletici;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisBelgeSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisEkOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisMalSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisRuhsatBilgileri;

import java.util.List;

@Dao
public interface TesisDao {

    @Insert
    void InsertTesis(Tesis data);

    @Insert
    void InsertTesisBelgeSahibi(List<TesisBelgeSahibi> data);

    @Insert
    void InsertTesisOzellik(List<TesisOzellik> data);

    @Insert
    void InsertTesisKapasite(List<TesisKapasite> data);

    @Insert
    void InsertTesisMalSahibi(List<TesisMalSahibi> data);

    @Insert
    void InsertTesisEkOzellik(List<TesisEkOzellik> data);

    @Insert
    void InsertTesisRuhsatBilgileri(List<TesisRuhsatBilgileri> data);

    @Insert
    void InsertTesisAltIsletici(List<TesisAltIsletici> data);

    @Query("DELETE FROM Tesis")
    void DeleteAllTesis();

    @Query("DELETE FROM TesisBelgeSahibi")
    void DeleteAllTesisBelgeSahibi();

    @Query("DELETE FROM TesisOzellik")
    void DeleteAllTesisOzellik();

    @Query("DELETE FROM TesisKapasite")
    void DeleteAllTesisKapasite();

    @Query("DELETE FROM TesisMalSahibi")
    void DeleteAllTesisMalSahibi();

    @Query("DELETE FROM TesisRuhsatBilgileri")
    void DeleteAllTesisRuhsatBilgileri();

    @Query("DELETE FROM TesisAltIsletici")
    void DeleteAllTesisAltIsletici();

    @Query("DELETE FROM TesisEkOzellik")
    void DeleteAllTesisEkOzellik();

    @Query("SELECT * FROM Tesis WHERE TesisId = :tesisId")
    Tesis SelectTesisBilgisi(int tesisId);

    @Query("SELECT t.TesisId as TesisId, t.BelgeNo as BelgeNo, t.TesisAdi as TesisAdi, t.IlAdi as Il, t.IlceAdi as Ilce, t.DosyaTurId as DosyaTurId,k.KodAlanlariAd as DosyaTuru, t.BelgeTarihi as BelgeTarihi FROM Tesis t JOIN KodAlanlari k ON t.DosyaTurId = k.KodAlanlariId")
    List<TesisDTO> SelectTesisDTOListesi();

    @Query("SELECT * FROM TesisBelgeSahibi WHERE TesisId = :tesisId")
    List<TesisBelgeSahibi> SelectTesisBelgeSahibi(int tesisId);

    @Query("SELECT * FROM TesisOzellik WHERE TesisId = :tesisId")
    List<TesisOzellik> SelectTesisOzellik(int tesisId);

    @Query("SELECT * FROM TesisKapasite WHERE TesisId = :tesisId")
    List<TesisKapasite> SelectTesisKapasite(int tesisId);

    @Query("SELECT tk.TesisKapasiteId as KapasiteId, tk.TesisId as TesisId, t.DosyaTurId as DosyaTurId, k5.KodAlanlariAd as KapasiteBirimi, k1.KodAlanlariAd as Birim1, tk.Deger1 as Deger1, k2.KodAlanlariAd as Birim2, tk.Deger2 as Deger2, k3.KodAlanlariAd as Birim3, tk.Deger3 as Deger3, k4.KodAlanlariId as DurumId, k4.KodAlanlariAd as Durum FROM TesisKapasite tk JOIN Tesis t ON tk.TesisId == t.TesisId LEFT JOIN KodAlanlari k1 ON tk.Birim1 == k1.KodAlanlariId LEFT JOIN KodAlanlari k2 ON tk.Birim2 == k2.KodAlanlariId LEFT JOIN KodAlanlari k3 ON tk.Birim3 == k3.KodAlanlariId LEFT JOIN KodAlanlari k4 ON tk.KismiDurumId == k4.KodAlanlariId LEFT JOIN KodAlanlari k5 ON tk.KapasiteBirimId == k5.KodAlanlariId WHERE tk.TesisId = :tesisId")
    List<KapasiteDTO> GetKapasiteDtoListesiByTesisId(int tesisId);

    @Query("SELECT * FROM TesisMalSahibi WHERE TesisId = :tesisId")
    List<TesisMalSahibi> SelectTesisMalSahibi(int tesisId);

    @Query("SELECT * FROM TesisRuhsatBilgileri WHERE TesisId = :tesisId")
    List<TesisRuhsatBilgileri> SelectTesisRuhsatBilgileri(int tesisId);

    @Query("SELECT * FROM TesisAltIsletici WHERE TesisId = :tesisId")
    List<TesisAltIsletici> SelectTesisAltIsletici(int tesisId);

    @Query("SELECT * FROM TesisEkOzellik WHERE TesisId = :tesisId")
    List<TesisEkOzellik> SelectTesisEkOzellik(int tesisId);

    @Delete
    void DeleteTesisOzellik(TesisOzellik tesisOzellik);

    @Delete
    void DeleteTesisRuhsatBilgileri(TesisRuhsatBilgileri ruhsatBilgileri);

    @Delete
    void DeleteTesisMalSahibi(TesisMalSahibi malSahibi);

    @Delete
    void DeleteTesisBelgeSahibi(TesisBelgeSahibi belgeSahibi);

    @Query("SELECT MAX(TesisOzellikId) FROM TesisOzellik")
    long SelectMaxTesisOzellikId();

    @Query("SELECT MAX(TesisRuhsatBilgileriId) FROM TesisRuhsatBilgileri")
    long SelectMaxTesisRuhsatBilgileriId();

    @Query("SELECT MAX(TesisMalSahibiId) FROM TesisMalSahibi")
    long SelectMaxTesisMalSahibiId();

    @Query("SELECT MAX(TesisBelgeSahibiId) FROM TesisBelgeSahibi")
    long SelectMaxTesisBelgeSahibiId();

    @Insert
    void InsertTesisOzellik(TesisOzellik data);

    @Insert
    void InsertTesisRuhsatBilgileri(TesisRuhsatBilgileri data);

    @Insert
    void InsertTesisMalSahibi(TesisMalSahibi data);

    @Insert
    void InsertTesisBelgeSahibi(TesisBelgeSahibi data);


}
