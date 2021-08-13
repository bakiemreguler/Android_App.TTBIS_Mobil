package com.ttbis.ttbis_mobil_uygulama.Dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import androidx.room.Transaction;

import com.ttbis.ttbis_mobil_uygulama.Dto.TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.GorevDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.KapasiteDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Tesis;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisAltIsletici;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisBelgeSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisEkOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKapasite;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKodu;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisKoduKullaniciIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisMalSahibi;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisOzellik;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisRuhsatBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Entity.TesisUygulamaVerileri;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import java.util.List;

@Dao
public interface TesisDao {

    //region Tesis Tablosu İçin İşlemler

    @Insert
    void InsertTesis(Tesis data);

    @Update
    void UpdateTesis(Tesis data);

    @Query("SELECT * FROM Tesis WHERE TesisId = :tesisId")
    Tesis SelectTesisBilgisi(int tesisId);

    @Query("SELECT * FROM Tesis")
    List<Tesis> SelectTesisListesi();

    @Query("DELETE FROM Tesis")
    void DeleteAllTesis();

    @Query("DELETE FROM TesisAltIsletici")
    void DeleteAllTesisAltIsletici();

    @Query("DELETE FROM TesisBelgeSahibi")
    void DeleteAllTesisBelgeSahibi();

    @Query("DELETE FROM TesisEkOzellik")
    void DeleteAllTesisEkOzellik();

    @Query("DELETE FROM TesisOzellik")
    void DeleteAllTesisOzellik();

    @Query("DELETE FROM TesisKapasite")
    void DeleteAllTesisKapasite();

    @Query("DELETE FROM TesisKoduKullaniciIliski")
    void DeleteAllTesisKoduKullaniciIliski();

    @Query("DELETE FROM TesisKodu")
    void DeleteAllTesisKodu();

    @Query("DELETE FROM TesisMalSahibi")
    void DeleteAllTesisMalSahibi();

    @Query("DELETE FROM TesisRuhsatBilgileri")
    void DeleteAllTesisRuhsatBilgileri();

    @Query("DELETE FROM Tesis WHERE TesisId =:tesisId")
    void DeleteAllTesisByTesisId(int tesisId);

    @Query("DELETE FROM TesisAltIsletici WHERE TesisId =:tesisId")
    void DeleteAllTesisAltIsleticiByTesisId(int tesisId);

    @Query("DELETE FROM TesisBelgeSahibi WHERE TesisId =:tesisId")
    void DeleteAllTesisBelgeSahibiByTesisId(int tesisId);

    @Query("DELETE FROM TesisEkOzellik WHERE TesisId =:tesisId")
    void DeleteAllTesisEkOzellikByTesisId(int tesisId);

    @Query("DELETE FROM TesisOzellik WHERE TesisId =:tesisId")
    void DeleteAllTesisOzellikByTesisId(int tesisId);

    @Query("DELETE FROM TesisKapasite WHERE TesisId =:tesisId")
    void DeleteAllTesisKapasiteByTesisId(int tesisId);

    @Query("DELETE FROM TesisKoduKullaniciIliski WHERE TesisKoduId =:tesisKoduId")
    void DeleteAllTesisKoduKullaniciIliskiByTesisId(int tesisKoduId);

    @Query("DELETE FROM TesisKodu WHERE TesisId =:tesisId")
    void DeleteAllTesisKoduByTesisId(int tesisId);

    @Query("DELETE FROM TesisMalSahibi WHERE TesisId =:tesisId")
    void DeleteAllTesisMalSahibiByTesisId(int tesisId);

    @Query("DELETE FROM TesisRuhsatBilgileri WHERE TesisId =:tesisId")
    void DeleteAllTesisRuhsatBilgileriByTesisId(int tesisId);

    //endregion

    //region Tesis Alt Tabloları İçin Insert İşlemleri

    @Insert
    void InsertTesisUygulamaBilgileri(TesisUygulamaVerileri data);

    @Insert
    long InsertTesisOzellik(TesisOzellik data);

    @Insert
    long InsertTesisRuhsatBilgileri(TesisRuhsatBilgileri data);

    @Insert
    long InsertTesisMalSahibi(TesisMalSahibi data);

    @Insert
    long InsertTesisBelgeSahibi(TesisBelgeSahibi data);

    @Insert
    long InsertTesisKapasite(TesisKapasite data);

    @Insert
    void InsertTesisRuhsatBilgileri(List<TesisRuhsatBilgileri> data);

    @Insert
    void InsertTesisKapasite(List<TesisKapasite> data);

    @Insert
    void InsertTesisEkOzellik(List<TesisEkOzellik> data);

    @Insert
    long InsertTesisEkOzellik(TesisEkOzellik data);

    @Insert
    void InsertTesisMalSahibi(List<TesisMalSahibi> data);

    @Insert
    void InsertTesisBelgeSahibi(List<TesisBelgeSahibi> data);

    @Insert
    void InsertTesisOzellik(List<TesisOzellik> data);

    @Insert
    void InsertTesisAltIsletici(List<TesisAltIsletici> data);

    //endregion

    //region Tesis Alt Tabloları İçin Select İşlemleri

    @Query("SELECT * FROM TesisBelgeSahibi WHERE TesisId = :tesisId AND DegisiklikTurId =:degisiklikTurId AND OlusturanKullaniciId =:kullaniciId")
    List<TesisBelgeSahibi> SelectTesisBelgeSahibi(int tesisId, int degisiklikTurId, int kullaniciId);

    @Query("SELECT * FROM TesisOzellik WHERE TesisId = :tesisId AND DegisiklikTurId =:degisiklikTurId AND OlusturanKullaniciId =:kullaniciId")
    List<TesisOzellik> SelectTesisOzellik(int tesisId, int degisiklikTurId, int kullaniciId);

    @Query("SELECT * FROM TesisOzellik WHERE TesisId = :tesisId AND OlusturanKullaniciId =:kullaniciId")
    List<TesisOzellik> SelectTesisOzellik(int tesisId, int kullaniciId);

    @Query("SELECT tk.* FROM TesisKapasite tk JOIN KodAlanlari k ON tk.KapasiteBirimId = k.KodAlanlariId WHERE tk.TesisId =:tesisId AND tk.DegisiklikTurId =:degisiklikTurId AND tk.OlusturanKullaniciId =:kullaniciId AND tk.TesisOzellikId =:ozellikId ORDER BY k.KodAlanlariOrderBy")
    List<TesisKapasite> SelectTesisKapasiteByOzellikId(int tesisId, int degisiklikTurId, int kullaniciId, int ozellikId);

    @Query("SELECT tk.TesisKapasiteId as KapasiteId, tk.TesisId as TesisId, t.DosyaTurId as DosyaTurId, k5.KodAlanlariAd as KapasiteBirimi, k5.KodAlanlariId as KapasiteBirimiId, k1.KodAlanlariAd as Birim1, k1.KodAlanlariId as BirimId1, tk.Deger1 as Deger1, k2.KodAlanlariAd as Birim2, k2.KodAlanlariId as BirimId2, tk.Deger2 as Deger2, k3.KodAlanlariAd as Birim3, k3.KodAlanlariId as BirimId3, tk.Deger3 as Deger3, tk.TesisOzellikId as OzellikId, k4.KodAlanlariId as DurumId, k4.KodAlanlariAd as Durum FROM TesisKapasite tk JOIN Tesis t ON tk.TesisId == t.TesisId LEFT JOIN KodAlanlari k1 ON tk.Birim1 == k1.KodAlanlariId LEFT JOIN KodAlanlari k2 ON tk.Birim2 == k2.KodAlanlariId LEFT JOIN KodAlanlari k3 ON tk.Birim3 == k3.KodAlanlariId LEFT JOIN KodAlanlari k4 ON tk.KismiDurumId == k4.KodAlanlariId LEFT JOIN KodAlanlari k5 ON tk.KapasiteBirimId == k5.KodAlanlariId WHERE tk.TesisId = :tesisId AND tk.DegisiklikTurId =:degisiklikTurId AND tk.OlusturanKullaniciId =:kullaniciId AND tk.TesisOzellikId =:ozellikId")
    List<KapasiteDTO> GetKapasiteDtoListesiByTesisIdByOzellikId(int tesisId, int degisiklikTurId, int kullaniciId, int ozellikId);

    @Query("SELECT tk.* FROM TesisKapasite tk JOIN KodAlanlari k ON tk.KapasiteBirimId = k.KodAlanlariId WHERE tk.TesisId =:tesisId AND tk.DegisiklikTurId =:degisiklikTurId AND tk.OlusturanKullaniciId =:kullaniciId ORDER BY k.KodAlanlariOrderBy")
    List<TesisKapasite> SelectTesisKapasite(int tesisId, int degisiklikTurId, int kullaniciId);

    @Query("SELECT tk.* FROM TesisKapasite tk JOIN KodAlanlari k ON tk.KapasiteBirimId = k.KodAlanlariId WHERE tk.TesisId =:tesisId AND tk.TesisOzellikId=:tesisOzellikId AND tk.DegisiklikTurId =:degisiklikTurId AND tk.OlusturanKullaniciId =:kullaniciId ORDER BY k.KodAlanlariOrderBy")
    List<TesisKapasite> SelectTesisKapasite(int tesisId,int tesisOzellikId ,int degisiklikTurId, int kullaniciId);

    @Query("SELECT tk.* FROM TesisKapasite tk JOIN KodAlanlari k ON tk.KapasiteBirimId = k.KodAlanlariId WHERE tk.TesisId =:tesisId AND tk.TesisOzellikId=:tesisOzellikId AND tk.DegisiklikTurId =:degisiklikTurId AND tk.KismiDurumId=:kismiDurumId AND tk.OlusturanKullaniciId =:kullaniciId ORDER BY k.KodAlanlariOrderBy")
    List<TesisKapasite> SelectTesisKapasite(int tesisId,int tesisOzellikId ,int degisiklikTurId, int kullaniciId,int kismiDurumId);

    @Query("SELECT tk.TesisKapasiteId as KapasiteId, tk.TesisId as TesisId, t.DosyaTurId as DosyaTurId, k5.KodAlanlariAd as KapasiteBirimi, k5.KodAlanlariId as KapasiteBirimiId, k1.KodAlanlariAd as Birim1, k1.KodAlanlariId as BirimId1, tk.Deger1 as Deger1, k2.KodAlanlariAd as Birim2, k2.KodAlanlariId as BirimId2, tk.Deger2 as Deger2, k3.KodAlanlariAd as Birim3, k3.KodAlanlariId as BirimId3, tk.Deger3 as Deger3, k4.KodAlanlariId as DurumId, tk.TesisOzellikId as OzellikId, k4.KodAlanlariAd as Durum FROM TesisKapasite tk JOIN Tesis t ON tk.TesisId == t.TesisId LEFT JOIN KodAlanlari k1 ON tk.Birim1 == k1.KodAlanlariId LEFT JOIN KodAlanlari k2 ON tk.Birim2 == k2.KodAlanlariId LEFT JOIN KodAlanlari k3 ON tk.Birim3 == k3.KodAlanlariId LEFT JOIN KodAlanlari k4 ON tk.KismiDurumId == k4.KodAlanlariId LEFT JOIN KodAlanlari k5 ON tk.KapasiteBirimId == k5.KodAlanlariId WHERE tk.TesisId = :tesisId AND tk.DegisiklikTurId =:degisiklikTurId AND tk.OlusturanKullaniciId =:kullaniciId")
    List<KapasiteDTO> GetKapasiteDtoListesiByTesisId(int tesisId, int degisiklikTurId, int kullaniciId);

    @Query("SELECT * FROM TesisMalSahibi WHERE TesisId = :tesisId AND DegisiklikTurId =:degisiklikTurId AND OlusturanKullaniciId =:kullaniciId")
    List<TesisMalSahibi> SelectTesisMalSahibi(int tesisId, int degisiklikTurId, int kullaniciId);

    @Query("SELECT * FROM TesisRuhsatBilgileri WHERE TesisId = :tesisId AND DegisiklikTurId =:degisiklikTurId AND OlusturanKullaniciId =:kullaniciId")
    List<TesisRuhsatBilgileri> SelectTesisRuhsatBilgileri(int tesisId, int degisiklikTurId, int kullaniciId);

    @Query("SELECT * FROM TesisAltIsletici WHERE TesisId = :tesisId AND OlusturanKullaniciId =:kullaniciId")
    List<TesisAltIsletici> SelectTesisAltIsletici(int tesisId, int kullaniciId);

    @Query("SELECT * FROM TesisEkOzellik WHERE TesisId = :tesisId AND OlusturanKullaniciId =:kullaniciId AND DegisiklikTurId =:degisiklikTurId")
    List<TesisEkOzellik> SelectTesisEkOzellik(int tesisId, int degisiklikTurId, int kullaniciId);

    @Query("SELECT * FROM TesisUygulamaVerileri WHERE TesisId = :tesisId AND OlusturanKullaniciId =:kullaniciId")
    List<TesisUygulamaVerileri> SelectTesisUygulamaBilgileri(int tesisId, int kullaniciId);

    @Query("SELECT * FROM TesisOzellik WHERE TesisOzellikId = :tesisOzellikId")
    TesisOzellik SelectTesisOzellikByTesisOzellikId(int tesisOzellikId);

    @Query("SELECT * FROM TesisOzellik WHERE TtbisOzellikId = :ttbisOzellikId AND DegisiklikTurId = 7460")
    TesisOzellik SelectTesisOzellikByTtbisOzellikId(int ttbisOzellikId);

    //endregion

    //region Tesis Alt Tabloları İçin Select İşlemleri - Sektör Temsilcisi

    @Query("SELECT * FROM TesisBelgeSahibi WHERE TesisId = :tesisId AND DegisiklikTurId =:degisiklikTurId AND OlusturanSektorTemsilcisiId =:sektorTemsilcisiId")
    List<TesisBelgeSahibi> SelectTesisBelgeSahibi_SektorTemsilcisi(int tesisId, int degisiklikTurId, int sektorTemsilcisiId);

    @Query("SELECT * FROM TesisOzellik WHERE TesisId = :tesisId AND DegisiklikTurId =:degisiklikTurId AND OlusturanSektorTemsilcisiId =:sektorTemsilcisiId")
    List<TesisOzellik> SelectTesisOzellik_SektorTemsilcisi(int tesisId, int degisiklikTurId, int sektorTemsilcisiId);

    @Query("SELECT tk.* FROM TesisKapasite tk JOIN KodAlanlari k ON tk.KapasiteBirimId = k.KodAlanlariId WHERE tk.TesisId =:tesisId AND tk.DegisiklikTurId =:degisiklikTurId AND tk.OlusturanSektorTemsilcisiId =:sektorTemsilcisiId AND tk.TesisOzellikId =:ozellikId")
    List<TesisKapasite> SelectTesisKapasiteByOzellikId_SektorTemsilcisi(int tesisId, int degisiklikTurId, int sektorTemsilcisiId, int ozellikId);

    @Query("SELECT tk.TesisKapasiteId as KapasiteId, tk.TesisId as TesisId, t.DosyaTurId as DosyaTurId, k5.KodAlanlariAd as KapasiteBirimi, k5.KodAlanlariId as KapasiteBirimiId, k1.KodAlanlariAd as Birim1, k1.KodAlanlariId as BirimId1, tk.Deger1 as Deger1, k2.KodAlanlariAd as Birim2, k2.KodAlanlariId as BirimId2, tk.Deger2 as Deger2, k3.KodAlanlariAd as Birim3, k3.KodAlanlariId as BirimId3, tk.Deger3 as Deger3, tk.TesisOzellikId as OzellikId, k4.KodAlanlariId as DurumId, k4.KodAlanlariAd as Durum FROM TesisKapasite tk JOIN Tesis t ON tk.TesisId == t.TesisId LEFT JOIN KodAlanlari k1 ON tk.Birim1 == k1.KodAlanlariId LEFT JOIN KodAlanlari k2 ON tk.Birim2 == k2.KodAlanlariId LEFT JOIN KodAlanlari k3 ON tk.Birim3 == k3.KodAlanlariId LEFT JOIN KodAlanlari k4 ON tk.KismiDurumId == k4.KodAlanlariId LEFT JOIN KodAlanlari k5 ON tk.KapasiteBirimId == k5.KodAlanlariId WHERE tk.TesisId = :tesisId AND tk.DegisiklikTurId =:degisiklikTurId AND tk.OlusturanSektorTemsilcisiId =:sektorTemsilcisiId AND tk.TesisOzellikId =:ozellikId")
    List<KapasiteDTO> GetKapasiteDtoListesiByTesisIdByOzellikId_SektorTemsilcisi(int tesisId, int degisiklikTurId, int sektorTemsilcisiId, int ozellikId);

    @Query("SELECT tk.* FROM TesisKapasite tk JOIN KodAlanlari k ON tk.KapasiteBirimId = k.KodAlanlariId WHERE tk.TesisId =:tesisId AND tk.DegisiklikTurId =:degisiklikTurId AND tk.OlusturanSektorTemsilcisiId =:sektorTemsilcisiId ORDER BY k.KodAlanlariOrderBy")
    List<TesisKapasite> SelectTesisKapasite_SektorTemsilcisi(int tesisId, int degisiklikTurId, int sektorTemsilcisiId);

    @Query("SELECT tk.* FROM TesisKapasite tk JOIN KodAlanlari k ON tk.KapasiteBirimId = k.KodAlanlariId WHERE tk.TesisId =:tesisId AND tk.TesisOzellikId=:tesisOzellikId AND tk.DegisiklikTurId =:degisiklikTurId AND tk.OlusturanSektorTemsilcisiId =:sektorTemsilcisiId ORDER BY k.KodAlanlariOrderBy")
    List<TesisKapasite> SelectTesisKapasite_SektorTemsilcisi(int tesisId,int tesisOzellikId ,int degisiklikTurId, int sektorTemsilcisiId);

    @Query("SELECT tk.* FROM TesisKapasite tk JOIN KodAlanlari k ON tk.KapasiteBirimId = k.KodAlanlariId WHERE tk.TesisId =:tesisId AND tk.TesisOzellikId=:tesisOzellikId AND tk.DegisiklikTurId =:degisiklikTurId AND tk.KismiDurumId=:kismiDurumId AND tk.OlusturanSektorTemsilcisiId =:sektorTemsilcisiId ORDER BY k.KodAlanlariOrderBy")
    List<TesisKapasite> SelectTesisKapasite_SektorTemsilcisi(int tesisId,int tesisOzellikId ,int degisiklikTurId, int sektorTemsilcisiId,int kismiDurumId);

    @Query("SELECT tk.TesisKapasiteId as KapasiteId, tk.TesisId as TesisId, t.DosyaTurId as DosyaTurId, k5.KodAlanlariAd as KapasiteBirimi, k5.KodAlanlariId as KapasiteBirimiId, k1.KodAlanlariAd as Birim1, k1.KodAlanlariId as BirimId1, tk.Deger1 as Deger1, k2.KodAlanlariAd as Birim2, k2.KodAlanlariId as BirimId2, tk.Deger2 as Deger2, k3.KodAlanlariAd as Birim3, k3.KodAlanlariId as BirimId3, tk.Deger3 as Deger3, k4.KodAlanlariId as DurumId, tk.TesisOzellikId as OzellikId, k4.KodAlanlariAd as Durum FROM TesisKapasite tk JOIN Tesis t ON tk.TesisId == t.TesisId LEFT JOIN KodAlanlari k1 ON tk.Birim1 == k1.KodAlanlariId LEFT JOIN KodAlanlari k2 ON tk.Birim2 == k2.KodAlanlariId LEFT JOIN KodAlanlari k3 ON tk.Birim3 == k3.KodAlanlariId LEFT JOIN KodAlanlari k4 ON tk.KismiDurumId == k4.KodAlanlariId LEFT JOIN KodAlanlari k5 ON tk.KapasiteBirimId == k5.KodAlanlariId WHERE tk.TesisId = :tesisId AND tk.DegisiklikTurId =:degisiklikTurId AND tk.OlusturanSektorTemsilcisiId =:sektorTemsilcisiId")
    List<KapasiteDTO> GetKapasiteDtoListesiByTesisId_SektorTemsilcisi(int tesisId, int degisiklikTurId, int sektorTemsilcisiId);

    @Query("SELECT * FROM TesisMalSahibi WHERE TesisId = :tesisId AND DegisiklikTurId =:degisiklikTurId AND OlusturanSektorTemsilcisiId =:sektorTemsilcisiId")
    List<TesisMalSahibi> SelectTesisMalSahibi_SektorTemsilcisi(int tesisId, int degisiklikTurId, int sektorTemsilcisiId);

    @Query("SELECT * FROM TesisRuhsatBilgileri WHERE TesisId = :tesisId AND DegisiklikTurId =:degisiklikTurId AND OlusturanSektorTemsilcisiId =:sektorTemsilcisiId")
    List<TesisRuhsatBilgileri> SelectTesisRuhsatBilgileri_SektorTemsilcisi(int tesisId, int degisiklikTurId, int sektorTemsilcisiId);

    @Query("SELECT * FROM TesisAltIsletici WHERE TesisId = :tesisId AND OlusturanSektorTemsilcisiId =:sektorTemsilcisiId")
    List<TesisAltIsletici> SelectTesisAltIsletici_SektorTemsilcisi(int tesisId, int sektorTemsilcisiId);

    @Query("SELECT * FROM TesisEkOzellik WHERE TesisId = :tesisId AND OlusturanSektorTemsilcisiId =:sektorTemsilcisiId AND DegisiklikTurId =:degisiklikTurId")
    List<TesisEkOzellik> SelectTesisEkOzellik_SektorTemsilcisi(int tesisId, int degisiklikTurId, int sektorTemsilcisiId);

    @Query("SELECT * FROM TesisUygulamaVerileri WHERE TesisId = :tesisId AND OlusturanSektorTemsilcisiId =:sektorTemsilcisiId")
    List<TesisUygulamaVerileri> SelectTesisUygulamaBilgileri_SektorTemsilcisi(int tesisId, int sektorTemsilcisiId);

    //endregion

    //region Tesis Alt Tabloları İçin Update İşlemleri

    @Update
    void UpdateTesisOzellik(TesisOzellik data);

    @Update
    void UpdateTesisEkOzellik(TesisEkOzellik data);

    @Update
    void UpdateTesisRuhsatBilgileri(TesisRuhsatBilgileri data);

    @Update
    void UpdateTesisMalSahibi(TesisMalSahibi data);

    @Update
    void UpdateTesisBelgeSahibi(TesisBelgeSahibi data);

    @Update
    void UpdateTesisKapasite(TesisKapasite data);

    @Query("UPDATE TesisKapasite SET TesisOzellikId =:yeniOzellikId WHERE OlusturanKullaniciId =:kullaniciId AND TesisId =:tesisId AND DegisiklikTurId =:degisiklikTurId AND TesisOzellikId =:eskiOzellikId")
    void UpdateTesisKapasite(int tesisId, int degisiklikTurId, int kullaniciId, int eskiOzellikId, int yeniOzellikId);

    @Query("UPDATE TesisKapasite SET TesisOzellikId =:yeniOzellikId WHERE OlusturanSektorTemsilcisiId =:sektorTemsilcisiId AND TesisId =:tesisId AND DegisiklikTurId =:degisiklikTurId AND TesisOzellikId =:eskiOzellikId")
    void UpdateTesisKapasite_SektorTemsilcisi(int tesisId, int degisiklikTurId, int sektorTemsilcisiId, int eskiOzellikId, int yeniOzellikId);

    @Update
    void UpdateTesisUygulamaBilgileri(TesisUygulamaVerileri data);

    //endregion

    //region Tesis Alt Tabloları İçin Delete İşlemleri

    @Delete
    void DeleteTesisBelgeSahibi(TesisBelgeSahibi tesisBelgeSahibi);

    @Delete
    void DeleteTesisOzellik(TesisOzellik tesisOzellik);

    @Delete
    void DeleteTesisEkOzellik(TesisEkOzellik tesisEkOzellik);

    @Delete
    void DeleteTesisMalSahibi(TesisMalSahibi tesisMalSahibi);

    @Delete
    void DeleteTesisRuhsatBilgileri(TesisRuhsatBilgileri tesisRuhsatBilgileri);

    @Delete
    void DeleteTesisKapasite(TesisKapasite data);

    @Query("DELETE FROM TesisBelgeSahibi WHERE TesisId =:tesisId AND DegisiklikTurId =:degisiklikTurId AND OlusturanKullaniciId =:kullaniciId")
    void DeleteTesisBelgeSahibiBelgedeUygulamada(int tesisId, int degisiklikTurId, int kullaniciId);

    @Query("DELETE FROM TesisOzellik WHERE TesisId =:tesisId AND DegisiklikTurId =:degisiklikTurId AND OlusturanKullaniciId =:kullaniciId")
    void DeleteTesisOzellikBelgedeUygulamada(int tesisId, int degisiklikTurId, int kullaniciId);

    @Query("DELETE FROM TesisEkOzellik WHERE TesisId =:tesisId AND DegisiklikTurId =:degisiklikTurId AND OlusturanKullaniciId =:kullaniciId")
    void DeleteTesisEkOzellikBelgedeUygulamada(int tesisId, int degisiklikTurId, int kullaniciId);

    @Query("DELETE FROM TesisMalSahibi WHERE TesisId =:tesisId AND DegisiklikTurId =:degisiklikTurId AND OlusturanKullaniciId =:kullaniciId")
    void DeleteTesisMalSahibiBelgedeUygulamada(int tesisId, int degisiklikTurId, int kullaniciId);

    @Query("DELETE FROM TesisRuhsatBilgileri WHERE TesisId =:tesisId AND DegisiklikTurId =:degisiklikTurId AND OlusturanKullaniciId =:kullaniciId")
    void DeleteTesisRuhsatBilgileriBelgedeUygulamada(int tesisId, int degisiklikTurId, int kullaniciId);

    @Query("DELETE FROM TesisKapasite WHERE TesisId =:tesisId AND DegisiklikTurId =:degisiklikTurId AND OlusturanKullaniciId =:kullaniciId")
    void DeleteTesisKapasiteBelgedeUygulamada(int tesisId, int degisiklikTurId, int kullaniciId);

    //endregion

    //region Tesis Alt Tabloları İçin Delete İşlemleri - Sektör Temsilcisi

    @Query("DELETE FROM TesisBelgeSahibi WHERE TesisId =:tesisId AND DegisiklikTurId =:degisiklikTurId AND OlusturanSektorTemsilcisiId =:sektorTemsilcisiId")
    void DeleteTesisBelgeSahibiBelgedeUygulamada_SektorTemsilcisi(int tesisId, int degisiklikTurId, int sektorTemsilcisiId);

    @Query("DELETE FROM TesisOzellik WHERE TesisId =:tesisId AND DegisiklikTurId =:degisiklikTurId AND OlusturanSektorTemsilcisiId =:sektorTemsilcisiId")
    void DeleteTesisOzellikBelgedeUygulamada_SektorTemsilcisi(int tesisId, int degisiklikTurId, int sektorTemsilcisiId);

    @Query("DELETE FROM TesisEkOzellik WHERE TesisId =:tesisId AND DegisiklikTurId =:degisiklikTurId AND OlusturanSektorTemsilcisiId =:sektorTemsilcisiId")
    void DeleteTesisEkOzellikBelgedeUygulamada_SektorTemsilcisi(int tesisId, int degisiklikTurId, int sektorTemsilcisiId);

    @Query("DELETE FROM TesisMalSahibi WHERE TesisId =:tesisId AND DegisiklikTurId =:degisiklikTurId AND OlusturanSektorTemsilcisiId =:sektorTemsilcisiId")
    void DeleteTesisMalSahibiBelgedeUygulamada_SektorTemsilcisi(int tesisId, int degisiklikTurId, int sektorTemsilcisiId);

    @Query("DELETE FROM TesisRuhsatBilgileri WHERE TesisId =:tesisId AND DegisiklikTurId =:degisiklikTurId AND OlusturanSektorTemsilcisiId =:sektorTemsilcisiId")
    void DeleteTesisRuhsatBilgileriBelgedeUygulamada_SektorTemsilcisi(int tesisId, int degisiklikTurId, int sektorTemsilcisiId);

    @Query("DELETE FROM TesisKapasite WHERE TesisId =:tesisId AND DegisiklikTurId =:degisiklikTurId AND OlusturanSektorTemsilcisiId =:sektorTemsilcisiId")
    void DeleteTesisKapasiteBelgedeUygulamada_SektorTemsilcisi(int tesisId, int degisiklikTurId, int sektorTemsilcisiId);

    //endregion

    //region Tesis Kodu ve Görev İşlemleri

    @Insert
    void InsertTesisKodu(List<TesisKodu> data);

    @Insert
    void InsertTesisKodu(TesisKodu data);

    @Update
    void UpdateTesisKodu(TesisKodu data);

    @Update
    void UpdateTesisKoduKullaniciIliski(TesisKoduKullaniciIliski data);

    @Insert
    void InsertTesisKoduKullaniciIliski(List<TesisKoduKullaniciIliski> data);

    @Insert
    void InsertTesisKoduKullaniciIliski(TesisKoduKullaniciIliski data);

    @Query("SELECT * FROM TesisKoduKullaniciIliski WHERE TesisKoduId =:tesisKoduId AND KullaniciId =:kullaniciId")
    List<TesisKoduKullaniciIliski> SelectTesisKoduKullaniciIliski(int tesisKoduId, int kullaniciId);

    @Query("SELECT * FROM TesisKoduKullaniciIliski WHERE KullaniciId =:kullaniciId")
    List<TesisKoduKullaniciIliski> SelectTesisKoduKullaniciIliski(int kullaniciId);

    @Query("SELECT * FROM TesisKodu WHERE TesisKoduId =:tesisKoduId")
    TesisKodu GetTesisKoduBilgisi(int tesisKoduId);

    @Query("SELECT * FROM TesisKodu WHERE TesisId =:tesisId")
    TesisKodu GetTesisKoduBilgisiByTesisId(int tesisId);

    @Query("SELECT tk.TesisKoduId as TesisKoduId, tk.GorevYazisiEvrakId as GorevYazisiId, ki.GorevOnayiEvrakId as GorevOnayiId, ki.KullaniciId as KullaniciId, 0 as SektorTemsilcisiId, tk.TesisKodu as TesisKodu, t.TesisId as TesisId, t.BelgeNo as BelgeNo, t.TesisAdi as TesisAdi, t.IlAdi as Il, t.IlceAdi as Ilce, k.KodAlanlariAd as DosyaTuru, t.DosyaTurId as DosyaTurId, t.BelgeTarihi as BelgeTarihi, tk.OncelikDurumu as OncelikDurumu, k2.KodAlanlariAd as BelgeDurumu, ki.GorevDurumu as GorevDurumu, 0 as SektorApiyeAktardiMi FROM TesisKodu tk JOIN TesisKoduKullaniciIliski ki ON tk.TesisKoduId = ki.TesisKoduId JOIN Tesis t ON tk.TesisId = t.TesisId JOIN KodAlanlari k ON t.DosyaTurId = k.KodAlanlariId JOIN KodAlanlari k2 ON t.BelgeDurumId = k2.KodAlanlariId WHERE ki.KullaniciId =:kullaniciId AND ki.IptalMi == 0 ORDER BY ki.GorevDurumu")
    List<GorevDTO> SelectGorevDTOListesi(int kullaniciId);

    @Query("SELECT tk.TesisKoduId as TesisKoduId, tk.GorevYazisiEvrakId as GorevYazisiId, 0 as GorevOnayiId, 0 as KullaniciId, si.SektorTemsilcisiId as SektorTemsilcisiId, tk.TesisKodu as TesisKodu, t.TesisId as TesisId, t.BelgeNo as BelgeNo, t.TesisAdi as TesisAdi, t.IlAdi as Il, t.IlceAdi as Ilce, k.KodAlanlariAd as DosyaTuru, t.DosyaTurId as DosyaTurId, t.BelgeTarihi as BelgeTarihi, tk.OncelikDurumu as OncelikDurumu, k2.KodAlanlariAd as BelgeDurumu, 1 as GorevDurumu, si.ApiyeAktarildiMi as SektorApiyeAktardiMi FROM TesisKodu tk JOIN SektorTemsilcisiTesisIliski si ON tk.TesisKoduId = si.TesisKoduId JOIN Tesis t ON tk.TesisId = t.TesisId JOIN KodAlanlari k ON t.DosyaTurId = k.KodAlanlariId JOIN KodAlanlari k2 ON t.BelgeDurumId = k2.KodAlanlariId WHERE si.SektorTemsilcisiId =:sektorTemsilcisiId")
    List<GorevDTO> SelectGorevDTOListesi_SektorTemsilcisi(int sektorTemsilcisiId);

    //endregion

    @Transaction
    @Query("SELECT * FROM Tesis t"+
            " WHERE t.TesisId=:tesisId")
    TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO SelectTesisBelgeKunyeBilgileri(int tesisId);



}
