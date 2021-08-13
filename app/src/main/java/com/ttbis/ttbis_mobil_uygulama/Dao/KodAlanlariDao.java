package com.ttbis.ttbis_mobil_uygulama.Dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import com.ttbis.ttbis_mobil_uygulama.Entity.KategoriVarsayilanSira;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodKategori;
import com.ttbis.ttbis_mobil_uygulama.Entity.SinifPuanIliski;

import java.util.List;

@Dao
public interface KodAlanlariDao {

    //region KodAlanları İşlemleri

    @Insert
    void InsertKodAlanlari(List<KodAlanlari> data);

    @Update
    void UpdateKodAlanlari(KodAlanlari data);

    @Query("DELETE FROM KodAlanlari")
    void DeleteAllKodAlanlari();

    @Query("SELECT * FROM KodAlanlari ORDER BY KodAlanlariId")
    List<KodAlanlari> GetAllKodAlanlari();

    @Query("SELECT * FROM KodAlanlari WHERE KodAlanlariId = :id")
    KodAlanlari GetKodAlanlariByKodAlanlariId(int id);

    @Query("SELECT * FROM KodAlanlari WHERE KodAlanlariId IN (:id)")
    List<KodAlanlari> GetKodAlanlariByKodAlanlariId(List<Integer> id);

    @Query("SELECT * FROM KodAlanlari WHERE KodKategoriId = :kodKategoriId")
    List<KodAlanlari> GetKodAlanlariByKodKategoriId(int kodKategoriId);

    @Query("SELECT * FROM KodAlanlari WHERE KodAlanlariParentId = :parentId")
    List<KodAlanlari> GetKodAlanlariByParentId(int parentId);

    @Query("SELECT * FROM KodAlanlari WHERE KodKategoriId = :kodKategoriId AND KodAlanlariParentId = :parentId")
    List<KodAlanlari> GetKodAlanlariByKategoriAndParentId(int kodKategoriId, int parentId);

    @Query("SELECT * FROM KodAlanlari WHERE KodKategoriId = :kodKategoriId AND EkKod = :ekKod")
    List<KodAlanlari> GetKodAlanlariByKategoriAndEkKod(int kodKategoriId, String ekKod);

    //endregion

    //region KodKategori İşlemleri

    @Insert
    void InsertKodKategori(List<KodKategori> data);

    @Query("DELETE FROM KodKategori")
    void DeleteAllKodKategori();

    @Query("SELECT * FROM KodKategori ORDER BY KodKategoriId")
    List<KodKategori> GetAllKodKategori();

    //endregion

    //region Sınıf Puan İlişki İşlemleri

    @Insert
    void InsertSinifPuanIliski(List<SinifPuanIliski> data);

    @Query("SELECT * FROM SinifPuanIliski WHERE TurId= :turId AND AltTurId =:altTurId ORDER BY MinPuan ASC")
    List<SinifPuanIliski> GetAllSinifPuanIliski(int turId, int altTurId);

    @Query("DELETE FROM SinifPuanIliski")
    void DeleteAllSinifPuanIliski();

    //endregion

    //region Kategori Varsayilan Siralama İşlemleri

    @Insert
    void InsertKategoriVarsayilanSira(List<KategoriVarsayilanSira> data);

    @Query("SELECT * FROM KategoriVarsayilanSira")
    List<KategoriVarsayilanSira> GetAllKategoriVarsayilanSira();

    @Query("DELETE FROM KategoriVarsayilanSira")
    void DeleteAllKategoriVarsayilanSira();

    //endregion

}
