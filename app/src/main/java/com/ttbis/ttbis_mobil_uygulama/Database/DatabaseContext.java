package com.ttbis.ttbis_mobil_uygulama.Database;

import android.content.Context;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;

import com.ttbis.ttbis_mobil_uygulama.Dao.BildirimDao;
import com.ttbis.ttbis_mobil_uygulama.Dao.EvrakDao;
import com.ttbis.ttbis_mobil_uygulama.Dao.FormDao;
import com.ttbis.ttbis_mobil_uygulama.Dao.KodAlanlariDao;
import com.ttbis.ttbis_mobil_uygulama.Dao.KullaniciDao;
import com.ttbis.ttbis_mobil_uygulama.Dao.SoruDao;
import com.ttbis.ttbis_mobil_uygulama.Dao.TesisDao;
import com.ttbis.ttbis_mobil_uygulama.Entity.Bildirim;
import com.ttbis.ttbis_mobil_uygulama.Entity.Cevap;
import com.ttbis.ttbis_mobil_uygulama.Entity.CevapFotografIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.Evrak;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormBilgileri;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormIsaretliSorular;
import com.ttbis.ttbis_mobil_uygulama.Entity.FormKategoriIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.KategoriVarsayilanSira;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodAlanlari;
import com.ttbis.ttbis_mobil_uygulama.Entity.KodKategori;
import com.ttbis.ttbis_mobil_uygulama.Entity.Kullanici;
import com.ttbis.ttbis_mobil_uygulama.Entity.KullaniciNot;
import com.ttbis.ttbis_mobil_uygulama.Entity.SektorTemsilcisi;
import com.ttbis.ttbis_mobil_uygulama.Entity.SektorTemsilcisiTesisIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.SinifPuanIliski;
import com.ttbis.ttbis_mobil_uygulama.Entity.Soru;
import com.ttbis.ttbis_mobil_uygulama.Entity.SoruKapasite;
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

@Database(entities = {
        Kullanici.class,
        KodAlanlari.class,
        KodKategori.class,
        Tesis.class,
        Evrak.class,
        TesisKapasite.class,
        TesisBelgeSahibi.class,
        TesisOzellik.class,
        TesisEkOzellik.class,
        TesisMalSahibi.class,
        TesisRuhsatBilgileri.class,
        TesisAltIsletici.class,
        Soru.class,
        Cevap.class,
        FormBilgileri.class,
        FormKategoriIliski.class,
        SoruKapasite.class,
        CevapFotografIliski.class,
        TesisKodu.class,
        TesisKoduKullaniciIliski.class,
        TesisUygulamaVerileri.class,
        FormIsaretliSorular.class,
        SinifPuanIliski.class,
        SektorTemsilcisi.class,
        SektorTemsilcisiTesisIliski.class,
        Bildirim.class,
        KullaniciNot.class,
        KategoriVarsayilanSira.class}
        , version = 4, exportSchema = false)

public abstract class DatabaseContext extends RoomDatabase {

    public abstract KullaniciDao kullaniciDao();
    public abstract KodAlanlariDao kodAlanlariDao();
    public abstract EvrakDao evrakDao();
    public abstract TesisDao tesisDao();
    public abstract SoruDao soruDao();
    public abstract FormDao formDao();
    public abstract BildirimDao bildirimDao();

    private static volatile DatabaseContext INSTANCE;

    static DatabaseContext getInstance(Context context){
        if(INSTANCE == null){
            synchronized (DatabaseContext.class){
                if(INSTANCE == null){
                    INSTANCE = Room.databaseBuilder(context.getApplicationContext(),
                            DatabaseContext.class, "TTBISMOBILDB")
                            .allowMainThreadQueries()
                            .addMigrations(MIGRATION_1_2)
                            .addMigrations(MIGRATION_2_3)
                            .addMigrations(MIGRATION_3_4)
                            .build();
                }
            }
        }
        return INSTANCE;
    }

    static final Migration MIGRATION_1_2 = new Migration(1, 2) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            database.execSQL("CREATE TABLE KullaniciNot (KullaniciNotId INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, KullaniciId INTEGER NOT NULL DEFAULT 0, TesisKoduId INTEGER NOT NULL DEFAULT 0, Metin TEXT)");
        }
    };

    static final Migration MIGRATION_2_3 = new Migration(2, 3) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            database.execSQL("CREATE TABLE KategoriVarsayilanSira (KategoriVarsayilanSiraId INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL, KategoriKodAlaniId INTEGER NOT NULL DEFAULT 0, Sira INTEGER NOT NULL DEFAULT 0)");
        }
    };

    static final Migration MIGRATION_3_4 = new Migration(3, 4) {
        @Override
        public void migrate(SupportSQLiteDatabase database) {
            database.execSQL("ALTER TABLE TesisKodu ADD COLUMN IptalMi INTEGER NOT NULL DEFAULT 0");
            database.execSQL("ALTER TABLE TesisKoduKullaniciIliski ADD COLUMN IptalMi INTEGER NOT NULL DEFAULT 0");
        }
    };

}
