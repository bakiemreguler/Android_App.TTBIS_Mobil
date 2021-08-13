package com.ttbis.ttbis_mobil_uygulama.Dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;

import com.ttbis.ttbis_mobil_uygulama.Entity.FormBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormKategoriIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.SoruKapasite;

import java.util.List;

@Dao
public interface FormDao {

    @Insert
    void InsertFormBilgileri(FormBilgileri data);
/*
    @Query("UPDATE FormBilgileri SET FormBilgileriId = 6 WHERE FormBilgileriId = 8")
    void FormBilgileriEskiyeAl();

    @Query("UPDATE FormKategoriIliski SET FormBilgileriId = 6 WHERE FormBilgileriId = 8")
    void FormBilgileriEskiyeAl2();*/

    @Insert
    void InsertFormKategoriBilgileri(List<FormKategoriIliski> data);

    @Insert
    void InsertSoruKapasiteBilgileri(List<SoruKapasite> data);

    @Query("SELECT * FROM FormBilgileri WHERE TesisTurId =:tesisAltTurId ORDER BY FormBilgileriId DESC")
    List<FormBilgileri> GetFormBilgileriByTesisTurId(int tesisAltTurId);

    @Query("SELECT * FROM FormBilgileri WHERE FormBilgileriId =:formBilgileriId")
    FormBilgileri GetFormBilgileri(int formBilgileriId);

    @Query("SELECT * FROM FormKategoriIliski WHERE FormBilgileriId =:formBilgileriId")
    List<FormKategoriIliski> GetFormKategoriBilgileri(int formBilgileriId);

    @Query("SELECT * FROM FormKategoriIliski WHERE FormBilgileriId =:formBilgileriId AND KodAlanlariId =:kategoriId")
    List<FormKategoriIliski> SelectFormKategoriBilgileriByKategoriId(int formBilgileriId, int kategoriId);

    @Query("SELECT * FROM SoruKapasite WHERE SoruId =:soruId")
    List<SoruKapasite> GetSoruKapasiteBilgileri(int soruId);

    @Query("SELECT * FROM SoruKapasite WHERE SoruId IN (:soruId)")
    List<SoruKapasite> GetSoruKapasiteBilgileri(List<Integer> soruId);

    @Query("DELETE FROM FormBilgileri")
    void DeleteAllFormBilgileri();

    @Query("DELETE FROM FormBilgileri WHERE FormBilgileriId =:formBilgileriId")
    void DeleteFormBilgisiById(int formBilgileriId);

    @Query("DELETE FROM FormKategoriIliski")
    void DeleteAllFormKategoriIliski();

}
