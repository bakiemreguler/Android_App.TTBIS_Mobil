package com.ttbis.ttbis_mobil_uygulama.Dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.ttbis.ttbis_mobil_uygulama.Dto.FotografDto;
import com.ttbis.ttbis_mobil_uygulama.Dto.NotDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.SoruOzetDTO;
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


    @Query("Select s.SoruAdi as soruAdi,s.Sira as soruNo,s.TebligNo as tebligNo,c.CevapDegeri as puan,k.KodAlanlariAd as kategori from Soru s " +
            " join FormKategoriIliski fk on s.FormKategoriIliskiId = fk.FormKategoriIliskiId" +
            " join KodAlanlari as k on fk.KodAlanlariId =k.KodAlanlariId" +
            " join Cevap c on s.SoruId=c.SoruId " +
            " where c.CevapDegeri>0 and c.OlusturanKullaniciId= :olusturanKullaniciId and c.TesisKoduId=:tesisKoduId and fk.FormBilgileriId=:formBilgileriId order by s.Sira")
    List<SoruOzetDTO> CevapPuaniSifirdanBuyukSorulariGetir(int olusturanKullaniciId, int tesisKoduId,int formBilgileriId);





    @Query("SELECT * FROM Cevap c JOIN Soru s ON c.SoruId = s.SoruId" +
            " JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId WHERE fk.KodAlanlariId =:kategoriId AND c.TesisKoduId =:tesisKoduId")
    List<Cevap> GetAllCevaplarByKategoriId(int kategoriId, int tesisKoduId);

    @Query("SELECT * FROM Cevap WHERE SoruId =:soruId AND TesisKoduId =:tesisKoduId")
    Cevap GetCevapBySoruId(int soruId, int tesisKoduId);

    @Query("SELECT s.Sira as soruNo, c.Aciklama as aciklama,s.TebligNo as tebligNo  FROM Cevap c" +
            " JOIN Soru s ON s.SoruId=c.SoruId"+" WHERE c.OlusturanKullaniciId=:kullaniciId AND c.TesisKoduId =:tesisKoduId AND c.Aciklama IS NOT NULL AND c.Aciklama != ''")
    List<NotDTO> GetNotlarByOlusturanKullaniciId(int kullaniciId, int tesisKoduId);

    //region Fotoğraf İşlemleri

    @Insert
    void InsertCevapFotograf(CevapFotografIliski data);

    @Query("SELECT * FROM CevapFotografIliski WHERE CevapId =:cevapId")
    List<CevapFotografIliski> GetFotografByCevapId(int cevapId);

    @Transaction
    @Query("SELECT s.Sira as soruNo ,cf.DosyaYolu as fotografYolu,cf.CevapFotografIliskiId as cevapFotografId ,0 as seciliMi FROM CevapFotografIliski cf JOIN Cevap c on c.CevapId=cf.CevapId JOIN Soru s on c.SoruId=s.SoruId WHERE c.TesisKoduId =:tesisKoduId order by lower(soruNo) asc" )
    List<FotografDto> GetSorularFotograflari(int tesisKoduId);

    @Query("delete from CevapFotografIliski  where CevapFotografIliskiId in (:cevapFotografIdList)")
    void deleteFotograflar(List<Integer> cevapFotografIdList);

    //endregion

    @Query("SELECT SUM(MaxDeger) FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId")
    int GetAlinabilecekMaksimumPuan(int formBilgileriId);

    @Query("SELECT SUM(CevapDegeri) FROM Cevap c JOIN Soru s ON c.SoruId == s.SoruId JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND c.CevapDegeri > 0 AND c.TesisKoduId =:tesisKoduId")
    int GetAlinanToplamPuan(int formBilgileriId, int tesisKoduId);

    @Query("SELECT SUM(CevapDegeri) FROM Cevap c JOIN Soru s ON c.SoruId == s.SoruId JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND fk.KodAlanlariId =:kategoriId AND c.CevapDegeri > 0 AND c.TesisKoduId =:tesisKoduId")
    int GetAlinanToplamPuanByKategoriId(int kategoriId, int formBilgileriId, int tesisKoduId);

    @Query("SELECT COUNT(CevapId) FROM Cevap c JOIN Soru s ON c.SoruId == s.SoruId JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND s.SoruTipiId != 14226 AND c.TesisKoduId =:tesisKoduId")
    int GetCevaplananSoruSayisi(int formBilgileriId, int tesisKoduId);

    @Query("SELECT COUNT(CevapId) FROM Cevap c JOIN Soru s ON c.SoruId == s.SoruId JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND fk.KodAlanlariId =:kategoriId AND c.TesisKoduId =:tesisKoduId AND s.SoruTipiId != 14226")
    int GetCevaplananSoruSayisiByKategoriId(int kategoriId, int formBilgileriId, int tesisKoduId);

    @Query("SELECT COUNT(SoruId) FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND s.SoruTipiId != 14226")
    int GetToplamSoruSayisi(int formBilgileriId);

    @Query("SELECT COUNT(SoruId) FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND fk.KodAlanlariId =:kategoriId AND s.SoruTipiId != 14226")
    int GetToplamSoruSayisiByKategoriId(int kategoriId, int formBilgileriId);

    @Query("SELECT fk.KodAlanlariId FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE s.SoruId =:soruId")
    int GetKategoriIdBySoruId(int soruId);




}
