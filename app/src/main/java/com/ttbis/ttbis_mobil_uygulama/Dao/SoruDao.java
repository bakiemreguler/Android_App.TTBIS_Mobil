package com.ttbis.ttbis_mobil_uygulama.Dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.ttbis.ttbis_mobil_uygulama.Dto.NotDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.CevapFotografIliski;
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

    @Delete
    void DeleteCevap(Cevap data);

    @Query("DELETE FROM Cevap")
    void DeleteAllCevaplar();

    @Query("SELECT * FROM Soru ORDER BY sira")
    List<Soru> GetAllSorular();

    @Query("SELECT s.SoruId, s.Sira, s.SoruAdi, s.Aciklama, s.ArtisMiktari, s.MaxDeger, s.MinDeger, s.SoruTipiId, s.TebligNo, s.FormKategoriId, s.FormKategoriIliskiId FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId JOIN FormBilgileri fb ON fk.FormBilgileriId = fb.FormBilgileriId WHERE fb.FormBilgileriId =:formBilgileriId AND fk.KodAlanlariId =:kategoriId AND s.SoruTipiId != 14226 ORDER BY s.Sira")
    List<Soru> GetAllSorularByKategoriId(int kategoriId, int formBilgileriId);

    @Query("SELECT s.SoruId, s.Sira, s.SoruAdi, s.Aciklama, s.ArtisMiktari, s.MaxDeger, s.MinDeger, s.SoruTipiId, s.TebligNo, s.FormKategoriId, s.FormKategoriIliskiId FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId JOIN FormBilgileri fb ON fk.FormBilgileriId = fb.FormBilgileriId WHERE fb.FormBilgileriId =:formBilgileriId AND s.SoruAdi LIKE :kelime AND s.SoruTipiId != 14226 ORDER BY s.Sira")
    List<Soru> GetSorularByKelime(String kelime, int formBilgileriId);

    @Query("SELECT s.SoruId, s.Sira, s.SoruAdi, s.Aciklama, s.ArtisMiktari, s.MaxDeger, s.MinDeger, s.SoruTipiId, s.TebligNo, s.FormKategoriId, s.FormKategoriIliskiId FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId JOIN FormBilgileri fb ON fk.FormBilgileriId = fb.FormBilgileriId WHERE fb.FormBilgileriId =:formBilgileriId AND fk.KodAlanlariId =:kategoriId AND s.SoruTipiId =:soruTipiId ORDER BY s.Sira")
    List<Soru> GetAllSorularByKategoriIdAndSoruTipi(int kategoriId, int formBilgileriId, int soruTipiId);

    @Query("SELECT fk.KodAlanlariId FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId JOIN FormBilgileri fb ON fk.FormBilgileriId = fb.FormBilgileriId WHERE fb.FormBilgileriId =:formBilgileriId AND s.Sira =:sira ORDER BY s.Sira")
    int GetKategoriIdBySiraNo(int sira, int formBilgileriId);

    @Query("SELECT fk.KodAlanlariId FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId JOIN FormBilgileri fb ON fk.FormBilgileriId = fb.FormBilgileriId WHERE fb.FormBilgileriId =:formBilgileriId AND s.TebligNo =:tebligNo ORDER BY s.Sira")
    int GetKategoriIdByTebligNo(String tebligNo, int formBilgileriId);

    @Query("SELECT s.SoruId, s.Sira, s.SoruAdi, s.Aciklama, s.ArtisMiktari, s.MaxDeger, s.MinDeger, s.SoruTipiId, s.TebligNo, s.FormKategoriId, s.FormKategoriIliskiId FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId JOIN FormBilgileri fb ON fk.FormBilgileriId = fb.FormBilgileriId WHERE fb.FormBilgileriId =:formBilgileriId AND fk.KodAlanlariId =:kategoriId AND s.Sira =:sira ORDER BY s.Sira")
    List<Soru> GetAllSorularByKategoriIdAndSiraNo(int kategoriId, int sira, int formBilgileriId);

    @Query("SELECT s.SoruId, s.Sira, s.SoruAdi, s.Aciklama, s.ArtisMiktari, s.MaxDeger, s.MinDeger, s.SoruTipiId, s.TebligNo, s.FormKategoriId, s.FormKategoriIliskiId FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId JOIN FormBilgileri fb ON fk.FormBilgileriId = fb.FormBilgileriId WHERE fb.FormBilgileriId =:formBilgileriId AND fk.KodAlanlariId =:kategoriId AND s.TebligNo =:tebligNo ORDER BY s.Sira")
    List<Soru> GetAllSorularByKategoriIdAndTebligNo(int kategoriId, String tebligNo, int formBilgileriId);

    @Query("SELECT * FROM Cevap")
    List<Cevap> GetAllCevaplar();

    @Query("SELECT * FROM Cevap c JOIN Soru s ON c.SoruId = s.SoruId" +
            " JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId WHERE fk.KodAlanlariId =:kategoriId")
    List<Cevap> GetAllCevaplarByKategoriId(int kategoriId);

    @Query("SELECT * FROM Cevap WHERE SoruId =:soruId")
    Cevap GetCevapBySoruId(int soruId);

    @Query("SELECT s.Sira as soruNo, c.Aciklama as aciklama,s.TebligNo as tebligNo  FROM Cevap c" +
            " JOIN Soru s ON s.SoruId=c.SoruId"+" WHERE c.OlusturanKullaniciId=:kullaniciId AND c.Aciklama IS NOT NULL AND c.Aciklama != ''")
    List<NotDTO> GetNotlarByOlusturanKullaniciId(int kullaniciId);

    //region Fotoğraf İşlemleri

    @Insert
    void InsertCevapFotograf(CevapFotografIliski data);

    @Query("SELECT * FROM CevapFotografIliski WHERE CevapId =:cevapId")
    List<CevapFotografIliski> GetFotografByCevapId(int cevapId);

    @Transaction
    @Query("SELECT s.Sira as soruNo ,cf.DosyaYolu as fotografYolu,cf.CevapFotografIliskiId as cevapFotografId ,0 as seciliMi FROM CevapFotografIliski cf JOIN Cevap c on c.CevapId=cf.CevapId JOIN Soru s on c.SoruId=s.SoruId")
    List<FotografDto> GetSorularFotograflari();

    @Query("delete from CevapFotografIliski  where CevapFotografIliskiId in (:cevapFotografIdList)")
    void deleteFotograflar(List<Integer> cevapFotografIdList);

    //endregion

    @Query("SELECT SUM(MaxDeger) FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId")
    int GetAlinabilecekMaksimumPuan(int formBilgileriId);

    @Query("SELECT SUM(CevapDegeri) FROM Cevap c JOIN Soru s ON c.SoruId == s.SoruId JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND c.CevapDegeri > 0")
    int GetAlinanToplamPuan(int formBilgileriId);

    @Query("SELECT SUM(CevapDegeri) FROM Cevap c JOIN Soru s ON c.SoruId == s.SoruId JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND fk.KodAlanlariId =:kategoriId AND c.CevapDegeri > 0")
    int GetAlinanToplamPuanByKategoriId(int kategoriId, int formBilgileriId);

    @Query("SELECT COUNT(CevapId) FROM Cevap c JOIN Soru s ON c.SoruId == s.SoruId JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND s.SoruTipiId != 14226")
    int GetCevaplananSoruSayisi(int formBilgileriId);

    @Query("SELECT COUNT(CevapId) FROM Cevap c JOIN Soru s ON c.SoruId == s.SoruId JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND fk.KodAlanlariId =:kategoriId AND s.SoruTipiId != 14226")
    int GetCevaplananSoruSayisiByKategoriId(int kategoriId, int formBilgileriId);

    @Query("SELECT COUNT(SoruId) FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND s.SoruTipiId != 14226")
    int GetToplamSoruSayisi(int formBilgileriId);

    @Query("SELECT COUNT(SoruId) FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND fk.KodAlanlariId =:kategoriId AND s.SoruTipiId != 14226")
    int GetToplamSoruSayisiByKategoriId(int kategoriId, int formBilgileriId);
}
