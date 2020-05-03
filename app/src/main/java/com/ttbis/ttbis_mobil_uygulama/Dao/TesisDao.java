package com.ttbis.ttbis_mobil_uygulama.Dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.ttbis.ttbis_mobil_uygulama.Dto.GorevDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.KapasiteDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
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

import java.util.List;

@Dao
public interface TesisDao {

    @Insert
    void InsertTesisKodu(TesisKodu data);

    @Insert
    void InsertTesisKodu(List<TesisKodu> data);

    @Query("SELECT * FROM TesisKodu WHERE TesisKoduId =:tesisKoduId")
    TesisKodu GetTesisKoduBilgisi(int tesisKoduId);

    @Insert
    void InsertTesisKoduKullaniciIliski(TesisKoduKullaniciIliski data);

    @Insert
    void InsertTesisKoduKullaniciIliski(List<TesisKoduKullaniciIliski> data);

    @Insert
    void InsertTesis(Tesis data);

    @Update
    void UpdateTesis(Tesis data);

    @Insert
    void InsertTesisBelgeSahibi(List<TesisBelgeSahibi> data);

    @Insert
    void InsertTesisOzellik(List<TesisOzellik> data);

    @Insert
    void InsertTesisKapasite(List<TesisKapasite> data);

    @Insert
    long InsertTesisKapasite(TesisKapasite data);

    @Update
    void UpdateTesisKapasite(TesisKapasite data);

    @Delete
    void DeleteTesisKapasite(TesisKapasite data);

    @Insert
    void InsertTesisMalSahibi(List<TesisMalSahibi> data);

    @Insert
    void InsertTesisEkOzellik(List<TesisEkOzellik> data);

    @Insert
    void InsertTesisRuhsatBilgileri(List<TesisRuhsatBilgileri> data);

    @Insert
    void InsertTesisAltIsletici(List<TesisAltIsletici> data);


    @Transaction
    @Query("SELECT * FROM Tesis t"+
            " WHERE t.TesisId=:tesisId")
    TesisOzelliklerBelgeSahipleriMalSahipleriveRuhsatBilgileriDTO SelectTesisBelgeKunyeBilgileri(int tesisId);


    @Query("SELECT * FROM Tesis WHERE TesisId = :tesisId")
    Tesis   SelectTesisBilgisi(int tesisId);

    @Query("SELECT tk.TesisKoduId as TesisKoduId, tk.GorevYazisiEvrakId as GorevYazisiId, ki.GorevOnayiEvrakId as GorevOnayiId, ki.KullaniciId as KullaniciId, tk.TesisKodu as TesisKodu, t.TesisId as TesisId, t.BelgeNo as BelgeNo, t.TesisAdi as TesisAdi, t.IlAdi as Il, t.IlceAdi as Ilce, k.KodAlanlariAd as DosyaTuru, t.DosyaTurId as DosyaTurId, t.BelgeTarihi as BelgeTarihi FROM TesisKodu tk JOIN TesisKoduKullaniciIliski ki ON tk.TesisKoduId = ki.TesisKoduId JOIN Tesis t ON tk.TesisId = t.TesisId JOIN KodAlanlari k ON t.DosyaTurId = k.KodAlanlariId WHERE ki.KullaniciId =:kullaniciId")
    List<GorevDTO> SelectGorevDTOListesi(int kullaniciId);

    @Query("SELECT * FROM TesisBelgeSahibi WHERE TesisId = :tesisId AND DegisiklikTurId =:degisiklikTurId")
    List<TesisBelgeSahibi> SelectTesisBelgeSahibi(int tesisId, int degisiklikTurId);

    @Query("SELECT * FROM TesisOzellik WHERE TesisId = :tesisId AND DegisiklikTurId =:degisiklikTurId")
    List<TesisOzellik> SelectTesisOzellik(int tesisId, int degisiklikTurId);

    @Query("SELECT * FROM TesisKapasite WHERE TesisId =:tesisId AND DegisiklikTurId =:degisiklikTurId")
    List<TesisKapasite> SelectTesisKapasite(int tesisId, int degisiklikTurId);

    @Query("SELECT * FROM TesisKapasite t JOIN KodAlanlari k ON t.KapasiteBirimId = k.KodAlanlariId WHERE t.TesisId = :tesisId AND k.KodAlanlariParentId =:parentId ORDER BY k.KodAlanlariOrderBy")
    List<TesisKapasite> SelectTesisKapasiteByKodAlanlariParentId(int tesisId, int parentId);

    @Query("SELECT tk.TesisKapasiteId as KapasiteId, tk.TesisId as TesisId, t.DosyaTurId as DosyaTurId, k5.KodAlanlariAd as KapasiteBirimi, k1.KodAlanlariAd as Birim1, tk.Deger1 as Deger1, k2.KodAlanlariAd as Birim2, tk.Deger2 as Deger2, k3.KodAlanlariAd as Birim3, tk.Deger3 as Deger3, k4.KodAlanlariId as DurumId, k4.KodAlanlariAd as Durum FROM TesisKapasite tk JOIN Tesis t ON tk.TesisId == t.TesisId LEFT JOIN KodAlanlari k1 ON tk.Birim1 == k1.KodAlanlariId LEFT JOIN KodAlanlari k2 ON tk.Birim2 == k2.KodAlanlariId LEFT JOIN KodAlanlari k3 ON tk.Birim3 == k3.KodAlanlariId LEFT JOIN KodAlanlari k4 ON tk.KismiDurumId == k4.KodAlanlariId LEFT JOIN KodAlanlari k5 ON tk.KapasiteBirimId == k5.KodAlanlariId WHERE tk.TesisId = :tesisId AND tk.DegisiklikTurId = 7460")
    List<KapasiteDTO> GetKapasiteDtoListesiByTesisId(int tesisId);

    @Query("SELECT * FROM TesisMalSahibi WHERE TesisId = :tesisId AND DegisiklikTurId =:degisiklikTurId")
    List<TesisMalSahibi> SelectTesisMalSahibi(int tesisId, int degisiklikTurId);

    @Query("SELECT * FROM TesisRuhsatBilgileri WHERE TesisId = :tesisId AND DegisiklikTurId =:degisiklikTurId")
    List<TesisRuhsatBilgileri> SelectTesisRuhsatBilgileri(int tesisId, int degisiklikTurId);

    @Query("SELECT * FROM TesisAltIsletici WHERE TesisId = :tesisId")
    List<TesisAltIsletici> SelectTesisAltIsletici(int tesisId);

    @Query("SELECT * FROM TesisEkOzellik WHERE TesisId = :tesisId")
    List<TesisEkOzellik> SelectTesisEkOzellik(int tesisId);

    @Query("DELETE FROM TesisOzellik WHERE TesisId = :tesisId AND DegisiklikTurId =:degisiklikTurId")
    void DeleteTesisOzellik(int tesisId, int degisiklikTurId);

    @Query("DELETE FROM TesisOzellik WHERE TesisOzellikId = :tesisOzellikId")
    void DeleteTesisOzellikByTesisOzellikId(int tesisOzellikId);

    @Query("DELETE FROM TesisRuhsatBilgileri WHERE TesisId = :tesisId AND DegisiklikTurId =:degisiklikTurId")
    void DeleteTesisRuhsatBilgileri(int tesisId, int degisiklikTurId);

    @Query("DELETE FROM TesisRuhsatBilgileri WHERE TesisRuhsatBilgileriId = :ruhsatId")
    void DeleteTesisRuhsatBilgileriByRuhsatId(int ruhsatId);

    @Query("DELETE FROM TesisMalSahibi WHERE TesisId = :tesisId AND DegisiklikTurId =:degisiklikTurId")
    void DeleteTesisMalSahibi(int tesisId, int degisiklikTurId);

    @Query("DELETE FROM TesisMalSahibi WHERE TesisMalSahibiId = :malSahibiId")
    void DeleteTesisMalSahibiByMalSahibiId(int malSahibiId);

    @Query("DELETE FROM TesisBelgeSahibi WHERE TesisId = :tesisId AND DegisiklikTurId =:degisiklikTurId")
    void DeleteTesisBelgeSahibi(int tesisId, int degisiklikTurId);

    @Delete
    void DeleteTesisBelgeSahibi(TesisBelgeSahibi tesisBelgeSahibi);

    @Delete
    void DeleteTesisOzellik(TesisOzellik tesisOzellik);

    @Delete
    void DeleteTesisMalSahibi(TesisMalSahibi tesisMalSahibi);

    @Delete
    void DeleteTesisRuhsatBilgileri(TesisRuhsatBilgileri tesisRuhsatBilgileri);

    @Query("DELETE FROM TesisBelgeSahibi WHERE TesisBelgeSahibiId = :belgeSahibiId")
    void DeleteTesisBelgeSahibiByBelgeSahibiId(int belgeSahibiId);

    @Query("SELECT MAX(TesisOzellikId) FROM TesisOzellik")
    long SelectMaxTesisOzellikId();

    @Query("SELECT MAX(TesisRuhsatBilgileriId) FROM TesisRuhsatBilgileri")
    long SelectMaxTesisRuhsatBilgileriId();

    @Query("SELECT MAX(TesisMalSahibiId) FROM TesisMalSahibi")
    long SelectMaxTesisMalSahibiId();

    @Query("SELECT MAX(TesisBelgeSahibiId) FROM TesisBelgeSahibi")
    long SelectMaxTesisBelgeSahibiId();

    @Insert
    long InsertTesisOzellik(TesisOzellik data);

    @Insert
    long InsertTesisRuhsatBilgileri(TesisRuhsatBilgileri data);

    @Insert
    long InsertTesisMalSahibi(TesisMalSahibi data);

    @Insert
    long InsertTesisBelgeSahibi(TesisBelgeSahibi data);

    @Update
    void UpdateTesisOzellik(TesisOzellik data);

    @Update
    void UpdateTesisRuhsatBilgileri(TesisRuhsatBilgileri data);

    @Update
    void UpdateTesisMalSahibi(TesisMalSahibi data);

    @Update
    void UpdateTesisBelgeSahibi(TesisBelgeSahibi data);

    @Insert
    void InsertTesisUygulamaBilgileri(TesisUygulamaVerileri data);

    @Update
    void UpdateTesisUygulamaBilgileri(TesisUygulamaVerileri data);

    @Query("SELECT * FROM TesisUygulamaVerileri WHERE TesisId = :tesisId")
    List<TesisUygulamaVerileri> SelectTesisUygulamaBilgileri(int tesisId);


}
