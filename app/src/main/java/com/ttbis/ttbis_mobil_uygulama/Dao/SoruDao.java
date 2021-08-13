package com.ttbis.ttbis_mobil_uygulama.Dao;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;

import com.ttbis.ttbis_mobil_uygulama.Dto.CevapDTO;
import com.ttbis.ttbis_mobil_uygulama.Dto.FotografDto;
import com.ttbis.ttbis_mobil_uygulama.Dto.NotDTO;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.CevapFotografIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormIsaretliSorular;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Dto.SoruOzetDTO;

import java.util.List;

@Dao
public interface SoruDao {

    @Insert
    void InsertSoru(List<Soru> data);

    @Insert
    void InsertCevap(Cevap data);

    @Update
    void UpdateCevap(Cevap data);

    @Query("UPDATE Cevap SET TesisOzellikId =:yeniOzellikId WHERE TesisKoduId =:tesisKoduId AND TesisOzellikId =:eskiOzellikId AND OlusturanKullaniciId =:kullaniciId")
    void UpdateCevapSenkronizasyonSonrasi(int tesisKoduId, int eskiOzellikId, int yeniOzellikId, int kullaniciId);

    @Query("UPDATE Cevap SET TesisOzellikId =:yeniOzellikId WHERE TesisKoduId =:tesisKoduId AND TesisOzellikId =:eskiOzellikId AND OlusturanSektorTemsilcisiId =:sektorTemsilcisiId")
    void UpdateCevapSenkronizasyonSonrasi_SektorTemsilcisi(int tesisKoduId, int eskiOzellikId, int yeniOzellikId, int sektorTemsilcisiId);

    @Delete
    void DeleteCevap(Cevap data);

    //region Cevap Çekilen Metotlar

    @Query("SELECT c.CevapId as cevapId, c.SoruId as soruId, s.SoruTipiId as soruTipiId, s.SoruAdi as soruIcerik, c.CevapDegeri as cevapDegeri, c.Aciklama as aciklama, c.OlusturanKullaniciId as olusturanKullaniciId, (k.Ad || ' ' || k.Soyad) as olusturanKullaniciAdSoyad, fk.KodAlanlariId as kategoriId, ko.KodAlanlariAd as kategoriAdi, s.MinDeger as asgariPuan, s.MaxDeger as azamiPuan, s.ArtisMiktari as artisPuan, sk.KapasiteId as kapasiteId, kok.KodAlanlariAd as kapasiteAdi, s.TebligNo as tebligNo, s.Sira as siraNo FROM Cevap c JOIN Soru s ON c.SoruId = s.SoruId JOIN Kullanici k ON c.OlusturanKullaniciId = k.KullaniciId JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId JOIN KodAlanlari ko ON fk.KodAlanlariId = ko.KodAlanlariId LEFT JOIN SoruKapasite sk ON s.SoruId = sk.SoruId LEFT JOIN KodAlanlari kok ON sk.KapasiteId = kok.KodAlanlariId WHERE c.OlusturanKullaniciId =:kullaniciId AND c.TesisKoduId =:tesisKoduId AND c.CevapDegeri > -1 AND c.TesisOzellikId =:ozellikId")
    List<CevapDTO> KullaniciyaAitCevaplariGetir(int kullaniciId, int tesisKoduId, int ozellikId);

    @Query("SELECT c.CevapId as cevapId, c.SoruId as soruId, s.SoruTipiId as soruTipiId, s.SoruAdi as soruIcerik, c.CevapDegeri as cevapDegeri, c.Aciklama as aciklama, c.OlusturanSektorTemsilcisiId as olusturanKullaniciId, (k.Ad || ' ' || k.Soyad) as olusturanKullaniciAdSoyad, fk.KodAlanlariId as kategoriId, ko.KodAlanlariAd as kategoriAdi, s.MinDeger as asgariPuan, s.MaxDeger as azamiPuan, s.ArtisMiktari as artisPuan, sk.KapasiteId as kapasiteId, kok.KodAlanlariAd as kapasiteAdi, s.TebligNo as tebligNo, s.Sira as siraNo FROM Cevap c JOIN Soru s ON c.SoruId = s.SoruId JOIN SektorTemsilcisi k ON c.OlusturanSektorTemsilcisiId = k.SektorTemsilcisiId JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId JOIN KodAlanlari ko ON fk.KodAlanlariId = ko.KodAlanlariId LEFT JOIN SoruKapasite sk ON s.SoruId = sk.SoruId LEFT JOIN KodAlanlari kok ON sk.KapasiteId = kok.KodAlanlariId WHERE c.OlusturanSektorTemsilcisiId =:sektorTemsilcisiId AND c.TesisKoduId =:tesisKoduId AND c.CevapDegeri > -1 AND c.TesisOzellikId =:ozellikId")
    List<CevapDTO> KullaniciyaAitCevaplariGetir_SektorTemsilcisi(int sektorTemsilcisiId, int tesisKoduId, int ozellikId);

    @Query("SELECT * FROM Cevap c JOIN Soru s ON c.SoruId = s.SoruId" +
            " JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId WHERE fk.KodAlanlariId =:kategoriId AND c.TesisKoduId =:tesisKoduId AND c.OlusturanKullaniciId =:kullaniciId AND c.TesisOzellikId =:ozellikId AND s.SoruTipiId != 14226")
    List<Cevap> GetAllCevaplarByKategoriId(int kategoriId, int tesisKoduId, int kullaniciId, int ozellikId);

    @Query("SELECT * FROM Cevap c JOIN Soru s ON c.SoruId = s.SoruId" +
                  " JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId WHERE fk.KodAlanlariId =:kategoriId AND c.TesisKoduId =:tesisKoduId AND c.OlusturanSektorTemsilcisiId =:sektorTemsilcisiId AND c.TesisOzellikId =:ozellikId AND s.SoruTipiId != 14226")
    List<Cevap> GetAllCevaplarByKategoriId_SektorTemsilcisi(int kategoriId, int tesisKoduId, int sektorTemsilcisiId, int ozellikId);

    @Query("SELECT * FROM Cevap WHERE SoruId =:soruId AND TesisKoduId =:tesisKoduId AND OlusturanKullaniciId =:kullaniciId AND TesisOzellikId =:ozellikId")
    Cevap GetCevapBySoruId(int soruId, int tesisKoduId, int kullaniciId, int ozellikId);

    @Query("SELECT * FROM Cevap WHERE SoruId =:soruId AND TesisKoduId =:tesisKoduId AND OlusturanSektorTemsilcisiId =:sektorTemsilcisiId AND TesisOzellikId =:ozellikId")
    Cevap GetCevapBySoruId_SektorTemsilcisi(int soruId, int tesisKoduId, int sektorTemsilcisiId, int ozellikId);

    @Query("SELECT s.Sira as soruNo, c.Aciklama as aciklama,s.TebligNo as tebligNo,c.TesisOzellikId as tesisOzellikId,s.SoruTipiId as soruTipId  FROM Cevap c" +
            " JOIN Soru s ON s.SoruId=c.SoruId"+" WHERE c.OlusturanKullaniciId=:kullaniciId AND c.TesisKoduId =:tesisKoduId AND c.Aciklama IS NOT NULL AND c.Aciklama != '' AND c.TesisOzellikId =:ozellikId")
    List<NotDTO> GetNotlarByOlusturanKullaniciId(int kullaniciId, int tesisKoduId, int ozellikId);

    @Query("SELECT s.Sira as soruNo, c.Aciklama as aciklama,s.TebligNo as tebligNo,c.TesisOzellikId as tesisOzellikId,s.SoruTipiId as soruTipId  FROM Cevap c" +
            " JOIN Soru s ON s.SoruId=c.SoruId"+" WHERE c.OlusturanSektorTemsilcisiId=:sektorTemsilcisiId AND c.TesisKoduId =:tesisKoduId AND c.Aciklama IS NOT NULL AND c.Aciklama != '' AND c.TesisOzellikId =:ozellikId")
    List<NotDTO> GetNotlarByOlusturanKullaniciId_SektorTemsilcisi(int sektorTemsilcisiId, int tesisKoduId, int ozellikId);

    @Query("SELECT s.Sira as soruNo,c.Aciklama as aciklama,s.TebligNo as tebligNo,c.TesisOzellikId as tesisOzellikId,s.SoruTipiId as soruTipId FROM Cevap c " +
            "JOIN Soru s ON s.SoruId=c.SoruId WHERE c.OlusturanKullaniciId=:kullaniciId and c.Aciklama is not null and c.Aciklama !='' ")
    List<NotDTO> GetNotlarByOlusturanKullaniciId(int kullaniciId);

    @Query("SELECT s.Sira as soruNo,c.Aciklama as aciklama,s.TebligNo as tebligNo,c.TesisOzellikId as tesisOzellikId,s.SoruTipiId as soruTipId FROM Cevap c " +
            "JOIN Soru s ON s.SoruId=c.SoruId WHERE c.OlusturanSektorTemsilcisiId=:sektorTemsilcisiId and c.Aciklama is not null and c.Aciklama !='' ")
    List<NotDTO> GetNotlarByOlusturanKullaniciId_SektorTemsilcisi(int sektorTemsilcisiId);

    @Query("SELECT fk.FormBilgileriId FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId WHERE s.SoruId =:soruId")
    int GetFormBilgileriIdBySoruId(int soruId);

    //endregion

    @Query("SELECT s.SoruId, s.Sira, s.SoruAdi, s.Aciklama, s.ArtisMiktari, s.MaxDeger, s.MinDeger, s.SoruTipiId, s.TebligNo, s.FormKategoriId, s.FormKategoriIliskiId FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId JOIN FormBilgileri fb ON fk.FormBilgileriId = fb.FormBilgileriId WHERE fb.FormBilgileriId =:formBilgileriId AND s.SoruTipiId =:soruTipiId")
    List<Soru> GetAllSorularBySoruTipiId(int soruTipiId, int formBilgileriId);

    @Query("SELECT s.SoruId, s.Sira, s.SoruAdi, s.Aciklama, s.ArtisMiktari, s.MaxDeger, s.MinDeger, s.SoruTipiId, s.TebligNo, s.FormKategoriId, s.FormKategoriIliskiId FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId JOIN FormBilgileri fb ON fk.FormBilgileriId = fb.FormBilgileriId WHERE fb.FormBilgileriId =:formBilgileriId AND fk.KodAlanlariId =:kategoriId AND s.SoruTipiId != 14226 ORDER BY s.Sira")
    List<Soru> GetAllSorularByKategoriId(int kategoriId, int formBilgileriId);

    @Query("SELECT s.SoruId, s.Sira, s.SoruAdi, s.Aciklama, s.ArtisMiktari, s.MaxDeger, s.MinDeger, s.SoruTipiId, s.TebligNo, s.FormKategoriId, s.FormKategoriIliskiId FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId JOIN FormBilgileri fb ON fk.FormBilgileriId = fb.FormBilgileriId WHERE fb.FormBilgileriId =:formBilgileriId AND s.SoruAdi LIKE :kelime AND s.SoruTipiId != 14226 ORDER BY s.Sira")
    List<Soru> GetSorularByKelime(String kelime, int formBilgileriId);

    @Query("SELECT s.SoruId, s.Sira, s.SoruAdi, s.Aciklama, s.ArtisMiktari, s.MaxDeger, s.MinDeger, s.SoruTipiId, s.TebligNo, s.FormKategoriId, s.FormKategoriIliskiId FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId JOIN FormBilgileri fb ON fk.FormBilgileriId = fb.FormBilgileriId WHERE fb.FormBilgileriId =:formBilgileriId AND s.SoruTipiId != 14226 AND SoruId NOT IN(SELECT c.SoruId FROM Cevap c JOIN Soru s ON c.SoruId = s.SoruId JOIN Kullanici k ON c.OlusturanKullaniciId = k.KullaniciId JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId JOIN KodAlanlari ko ON fk.KodAlanlariId = ko.KodAlanlariId LEFT JOIN SoruKapasite sk ON s.SoruId = sk.SoruId LEFT JOIN KodAlanlari kok ON sk.KapasiteId = kok.KodAlanlariId WHERE c.OlusturanKullaniciId =:kullaniciId AND c.TesisKoduId =:tesisKoduId AND c.TesisOzellikId =:ozellikId) ORDER BY s.Sira")
    List<Soru> CevaplanmayanTumSorulariGetir(int formBilgileriId, int tesisKoduId, int ozellikId, int kullaniciId);

    @Query("SELECT s.SoruId, s.Sira, s.SoruAdi, s.Aciklama, s.ArtisMiktari, s.MaxDeger, s.MinDeger, s.SoruTipiId, s.TebligNo, s.FormKategoriId, s.FormKategoriIliskiId FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId JOIN FormBilgileri fb ON fk.FormBilgileriId = fb.FormBilgileriId WHERE fb.FormBilgileriId =:formBilgileriId AND s.SoruId IN (:soruIds) ORDER BY s.Sira")
    List<Soru> GetSorularBySoruId(List<Integer> soruIds, int formBilgileriId);

    @Query("SELECT s.SoruId, s.Sira, s.SoruAdi, s.Aciklama, s.ArtisMiktari, s.MaxDeger, s.MinDeger, s.SoruTipiId, s.TebligNo, s.FormKategoriId, s.FormKategoriIliskiId FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId JOIN FormBilgileri fb ON fk.FormBilgileriId = fb.FormBilgileriId WHERE fb.FormBilgileriId =:formBilgileriId AND s.SoruId =:soruId")
    Soru GetSoruBySoruId(int soruId, int formBilgileriId);

    @Query("SELECT s.SoruId, s.Sira, s.SoruAdi, s.Aciklama, s.ArtisMiktari, s.MaxDeger, s.MinDeger, s.SoruTipiId, s.TebligNo, s.FormKategoriId, s.FormKategoriIliskiId FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId JOIN FormBilgileri fb ON fk.FormBilgileriId = fb.FormBilgileriId WHERE fb.FormBilgileriId =:formBilgileriId AND fk.KodAlanlariId =:kategoriId AND s.SoruTipiId =:soruTipiId ORDER BY s.Sira")
    List<Soru> GetAllSorularByKategoriIdAndSoruTipi(int kategoriId, int formBilgileriId, int soruTipiId);

    @Query("SELECT fk.KodAlanlariId FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId JOIN FormBilgileri fb ON fk.FormBilgileriId = fb.FormBilgileriId WHERE fb.FormBilgileriId =:formBilgileriId AND s.Sira =:sira ORDER BY s.Sira")
    int GetKategoriIdBySiraNo(int sira, int formBilgileriId);

    @Query("SELECT fk.KodAlanlariId FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId = fk.FormKategoriIliskiId JOIN FormBilgileri fb ON fk.FormBilgileriId = fb.FormBilgileriId WHERE fb.FormBilgileriId =:formBilgileriId AND s.TebligNo =:tebligNo ORDER BY s.Sira")
    int GetKategoriIdByTebligNo(String tebligNo, int formBilgileriId);

    //region Form İşaretli Sorular Tablosu

    @Insert
    void InsertFormIsaretliSorular(List<FormIsaretliSorular> data);

    @Query("DELETE FROM FormIsaretliSorular WHERE SoruId IN (:sorular)")
    void DeleteFormIsaretliSorular(List<Integer> sorular);

    @Query("SELECT * FROM FormIsaretliSorular WHERE TesisKoduId =:tesisKoduId AND KullaniciId =:kullaniciId AND TesisOzellikId =:ozellikId")
    List<FormIsaretliSorular> IsaretliSorulariGetir(int tesisKoduId, int kullaniciId, int ozellikId);

    //endregion

    //region Fotoğraf İşlemleri

    @Insert
    void InsertCevapFotograf(CevapFotografIliski data);

    @Query("SELECT * FROM CevapFotografIliski WHERE CevapId =:cevapId")
    List<CevapFotografIliski> GetFotografByCevapId(int cevapId);

    @Transaction
    @Query("SELECT s.SoruId as soruId,s.Sira as soruNo ,cf.DosyaYolu as fotografYolu,cf.CevapFotografIliskiId as cevapFotografId ,0 as seciliMi FROM CevapFotografIliski cf JOIN Cevap c on c.CevapId=cf.CevapId JOIN Soru s on c.SoruId=s.SoruId WHERE c.TesisKoduId =:tesisKoduId AND c.OlusturanKullaniciId =:kullaniciId AND c.TesisOzellikId =:ozellikId order by lower(soruNo) asc" )
    List<FotografDto> GetSorularFotograflari(int tesisKoduId, int kullaniciId, int ozellikId);

    @Transaction
    @Query("SELECT s.SoruId as soruId,s.Sira as soruNo ,cf.DosyaYolu as fotografYolu,cf.CevapFotografIliskiId as cevapFotografId ,0 as seciliMi FROM CevapFotografIliski cf JOIN Cevap c on c.CevapId=cf.CevapId JOIN Soru s on c.SoruId=s.SoruId WHERE c.TesisKoduId =:tesisKoduId AND c.OlusturanSektorTemsilcisiId =:sektorTemsilcisiId AND c.TesisOzellikId =:ozellikId order by lower(soruNo) asc" )
    List<FotografDto> GetSorularFotograflari_SektorTemsilcisi(int tesisKoduId, int sektorTemsilcisiId, int ozellikId);

    @Query("delete from CevapFotografIliski  where CevapFotografIliskiId in (:cevapFotografIdList)")
    void deleteFotograflar(List<Integer> cevapFotografIdList);

    @Query("UPDATE CevapFotografIliski SET CevapId =:yeniCevapId WHERE CevapId =:eskiCevapId")
    void UpdateFotograflar_KapasiteSilmeSonrasi(int yeniCevapId, int eskiCevapId);

    @Query("delete from CevapFotografIliski where CevapId =:cevapId")
    void DeleteFotografByCevapId(int cevapId);

    //endregion

    @Query("SELECT SUM(CevapDegeri) FROM Cevap c JOIN Soru s ON c.SoruId == s.SoruId JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND c.CevapDegeri > 0 AND c.TesisKoduId =:tesisKoduId AND c.OlusturanKullaniciId =:kullaniciId AND c.TesisOzellikId =:ozellikId")
    int GetAlinanToplamPuan(int formBilgileriId, int tesisKoduId, int kullaniciId, int ozellikId);

    @Query("SELECT SUM(CevapDegeri) FROM Cevap c JOIN Soru s ON c.SoruId == s.SoruId JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND c.CevapDegeri > 0 AND c.TesisKoduId =:tesisKoduId AND c.OlusturanSektorTemsilcisiId =:sektorTemsilcisiId AND c.TesisOzellikId =:ozellikId")
    int GetAlinanToplamPuan_SektorTemsilcisi(int formBilgileriId, int tesisKoduId, int sektorTemsilcisiId, int ozellikId);

    @Query("SELECT SUM(CevapDegeri) FROM Cevap c JOIN Soru s ON c.SoruId == s.SoruId JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND fk.KodAlanlariId =:kategoriId AND c.CevapDegeri > 0 AND c.TesisKoduId =:tesisKoduId AND c.OlusturanKullaniciId =:kullaniciId AND c.TesisOzellikId =:ozellikId")
    int GetAlinanToplamPuanByKategoriId(int kategoriId, int formBilgileriId, int tesisKoduId, int kullaniciId, int ozellikId);

    @Query("SELECT SUM(CevapDegeri) FROM Cevap c JOIN Soru s ON c.SoruId == s.SoruId JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND fk.KodAlanlariId =:kategoriId AND c.CevapDegeri > 0 AND c.TesisKoduId =:tesisKoduId AND c.OlusturanSektorTemsilcisiId =:sektorTemsilcisiId AND c.TesisOzellikId =:ozellikId")
    int GetAlinanToplamPuanByKategoriId_SektorTemsilcisi(int kategoriId, int formBilgileriId, int tesisKoduId, int sektorTemsilcisiId, int ozellikId);

    @Query("SELECT COUNT(CevapId) FROM Cevap c JOIN Soru s ON c.SoruId == s.SoruId JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND s.SoruTipiId != 14226 AND c.TesisKoduId =:tesisKoduId AND c.OlusturanKullaniciId =:kullaniciId AND c.TesisOzellikId =:ozellikId")
    int GetCevaplananSoruSayisi(int formBilgileriId, int tesisKoduId, int kullaniciId, int ozellikId);

    @Query("SELECT COUNT(CevapId) FROM Cevap c JOIN Soru s ON c.SoruId == s.SoruId JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND s.SoruTipiId != 14226 AND c.TesisKoduId =:tesisKoduId AND c.OlusturanSektorTemsilcisiId =:sektorTemsilcisiId AND c.TesisOzellikId =:ozellikId")
    int GetCevaplananSoruSayisi_SektorTemsilcisi(int formBilgileriId, int tesisKoduId, int sektorTemsilcisiId, int ozellikId);

    @Query("SELECT COUNT(CevapId) FROM Cevap c JOIN Soru s ON c.SoruId == s.SoruId JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND fk.KodAlanlariId =:kategoriId AND c.TesisKoduId =:tesisKoduId AND s.SoruTipiId != 14226 AND c.OlusturanKullaniciId =:kullaniciId AND c.TesisOzellikId =:ozellikId")
    int GetCevaplananSoruSayisiByKategoriId(int kategoriId, int formBilgileriId, int tesisKoduId, int kullaniciId, int ozellikId);

    @Query("SELECT COUNT(CevapId) FROM Cevap c JOIN Soru s ON c.SoruId == s.SoruId JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND fk.KodAlanlariId =:kategoriId AND c.TesisKoduId =:tesisKoduId AND s.SoruTipiId != 14226 AND c.OlusturanSektorTemsilcisiId =:sektorTemsilcisiId AND c.TesisOzellikId =:ozellikId")
    int GetCevaplananSoruSayisiByKategoriId_SektorTemsilcisi(int kategoriId, int formBilgileriId, int tesisKoduId, int sektorTemsilcisiId, int ozellikId);

    @Query("SELECT COUNT(SoruId) FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND s.SoruTipiId != 14226")
    int GetToplamSoruSayisi(int formBilgileriId);

    @Query("SELECT COUNT(SoruId) FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE fk.FormBilgileriId =:formBilgileriId AND fk.KodAlanlariId =:kategoriId AND s.SoruTipiId != 14226")
    int GetToplamSoruSayisiByKategoriId(int kategoriId, int formBilgileriId);

    @Query("SELECT fk.KodAlanlariId FROM Soru s JOIN FormKategoriIliski fk ON s.FormKategoriIliskiId == fk.FormKategoriIliskiId WHERE s.SoruId =:soruId")
    int GetKategoriIdBySoruId(int soruId);

    @Query("Select s.SoruAdi as soruAdi,s.Sira as soruNo,s.TebligNo as tebligNo,c.CevapDegeri as puan,k.KodAlanlariAd as kategori from Soru s " +
            " join FormKategoriIliski fk on s.FormKategoriIliskiId = fk.FormKategoriIliskiId" +
            " join KodAlanlari as k on fk.KodAlanlariId =k.KodAlanlariId" +
            " join Cevap c on s.SoruId=c.SoruId " +
            " where c.CevapDegeri>0 and c.OlusturanKullaniciId= :olusturanKullaniciId and c.TesisKoduId=:tesisKoduId and fk.FormBilgileriId=:formBilgileriId and c.TesisOzellikId =:ozellikId order by s.Sira")
    List<SoruOzetDTO> CevapPuaniSifirdanBuyukSorulariGetir(int olusturanKullaniciId, int tesisKoduId,int formBilgileriId, int ozellikId);

    @Query("Select s.SoruAdi as soruAdi,s.Sira as soruNo,s.TebligNo as tebligNo,c.CevapDegeri as puan,k.KodAlanlariAd as kategori from Soru s " +
            " join FormKategoriIliski fk on s.FormKategoriIliskiId = fk.FormKategoriIliskiId" +
            " join KodAlanlari as k on fk.KodAlanlariId =k.KodAlanlariId" +
            " join Cevap c on s.SoruId=c.SoruId " +
            " where c.CevapDegeri>0 and c.OlusturanSektorTemsilcisiId= :sektorTemsilcisiId and c.TesisKoduId=:tesisKoduId and fk.FormBilgileriId=:formBilgileriId and c.TesisOzellikId =:ozellikId order by s.Sira")
    List<SoruOzetDTO> CevapPuaniSifirdanBuyukSorulariGetir_SektorTemsilcisi(int sektorTemsilcisiId, int tesisKoduId,int formBilgileriId, int ozellikId);

    //region Delete Metotları

    @Query("DELETE FROM Soru")
    void DeleteAllSoru();

    @Query("DELETE FROM SoruKapasite")
    void DeleteAllSoruKapasite();

    //endregion
}
